package org.apache.commons.compress.harmony.unpack200;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.compress.harmony.pack200.BHSDCodec;
import org.apache.commons.compress.harmony.pack200.Codec;
import org.apache.commons.compress.harmony.unpack200.bytecode.Attribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPClass;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPDouble;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPFieldRef;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPFloat;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPInteger;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPInterfaceMethodRef;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPLong;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPMethodRef;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPNameAndType;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPString;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPUTF8;
import org.apache.commons.compress.harmony.unpack200.bytecode.NewAttribute;
import org.apache.commons.compress.utils.ParsingUtils;

/* JADX INFO: loaded from: classes.dex */
public class NewAttributeBands extends BandSet {
    private final AttributeLayout attributeLayout;
    protected List<AttributeLayoutElement> attributeLayoutElements;
    private int backwardsCallCount;

    public interface AttributeLayoutElement {
        void addToAttribute(int i7, NewAttribute newAttribute);

        void readBands(InputStream inputStream, int i7);
    }

    public class Call extends LayoutElement {
        private Callable callable;
        private final int callableIndex;

        public Call(int i7) {
            super();
            this.callableIndex = i7;
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void addToAttribute(int i7, NewAttribute newAttribute) {
            this.callable.addNextToAttribute(newAttribute);
        }

        public Callable getCallable() {
            return this.callable;
        }

        public int getCallableIndex() {
            return this.callableIndex;
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void readBands(InputStream inputStream, int i7) {
            if (this.callableIndex > 0) {
                this.callable.addCount(i7);
            }
        }

        public void setCallable(Callable callable) {
            this.callable = callable;
            if (this.callableIndex < 1) {
                callable.setBackwardsCallable();
            }
        }
    }

    public static class Callable implements AttributeLayoutElement {
        private final List<LayoutElement> body;
        private int count;
        private int index;
        private boolean isBackwardsCallable;
        private boolean isFirstCallable;

        public Callable(List<LayoutElement> list) {
            this.body = list;
        }

        public void addCount(int i7) {
            this.count += i7;
        }

        public void addNextToAttribute(NewAttribute newAttribute) {
            Iterator<LayoutElement> it = this.body.iterator();
            while (it.hasNext()) {
                it.next().addToAttribute(this.index, newAttribute);
            }
            this.index++;
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void addToAttribute(int i7, NewAttribute newAttribute) {
            if (this.isFirstCallable) {
                Iterator<LayoutElement> it = this.body.iterator();
                while (it.hasNext()) {
                    it.next().addToAttribute(this.index, newAttribute);
                }
                this.index++;
            }
        }

        public List<LayoutElement> getBody() {
            return this.body;
        }

        public boolean isBackwardsCallable() {
            return this.isBackwardsCallable;
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void readBands(InputStream inputStream, int i7) {
            int i10 = this.isFirstCallable ? i7 + this.count : this.count;
            Iterator<LayoutElement> it = this.body.iterator();
            while (it.hasNext()) {
                it.next().readBands(inputStream, i10);
            }
        }

        public void setBackwardsCallable() {
            this.isBackwardsCallable = true;
        }

        public void setFirstCallable(boolean z10) {
            this.isFirstCallable = z10;
        }
    }

    public class Integral extends LayoutElement {
        private int[] band;
        private final String tag;

        public Integral(String str) {
            super();
            this.tag = str;
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void addToAttribute(int i7, NewAttribute newAttribute) {
            int i10 = this.band[i7];
            if (this.tag.equals("B") || this.tag.equals("FB")) {
                newAttribute.addInteger(1, i10);
                return;
            }
            if (this.tag.equals("SB")) {
                newAttribute.addInteger(1, (byte) i10);
                return;
            }
            if (this.tag.equals("H") || this.tag.equals("FH")) {
                newAttribute.addInteger(2, i10);
                return;
            }
            if (this.tag.equals("SH")) {
                newAttribute.addInteger(2, (short) i10);
                return;
            }
            if (this.tag.equals("I") || this.tag.equals("FI") || this.tag.equals("SI")) {
                newAttribute.addInteger(4, i10);
                return;
            }
            if (this.tag.equals("V") || this.tag.equals("FV") || this.tag.equals("SV")) {
                return;
            }
            if (this.tag.startsWith("PO")) {
                newAttribute.addBCOffset(getLength(this.tag.substring(2).toCharArray()[0]), i10);
                return;
            }
            if (this.tag.startsWith("P")) {
                newAttribute.addBCIndex(getLength(this.tag.substring(1).toCharArray()[0]), i10);
                return;
            }
            if (!this.tag.startsWith("OS")) {
                if (this.tag.startsWith("O")) {
                    newAttribute.addBCLength(getLength(this.tag.substring(1).toCharArray()[0]), i10);
                }
            } else {
                int length = getLength(this.tag.substring(2).toCharArray()[0]);
                if (length == 1) {
                    i10 = (byte) i10;
                } else if (length == 2) {
                    i10 = (short) i10;
                }
                newAttribute.addBCLength(length, i10);
            }
        }

        public String getTag() {
            return this.tag;
        }

        public int getValue(int i7) {
            return this.band[i7];
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void readBands(InputStream inputStream, int i7) {
            this.band = NewAttributeBands.this.decodeBandInt(NewAttributeBands.this.attributeLayout.getName() + "_" + this.tag, inputStream, NewAttributeBands.this.getCodec(this.tag), i7);
        }
    }

    public static abstract class LayoutElement implements AttributeLayoutElement {
        private LayoutElement() {
        }

        public int getLength(char c5) {
            if (c5 == 'B') {
                return 1;
            }
            if (c5 == 'V') {
                return 0;
            }
            if (c5 != 'H') {
                return c5 != 'I' ? 0 : 4;
            }
            return 2;
        }
    }

    public class Reference extends LayoutElement {
        private Object band;
        private final int length;
        private final String tag;

        public Reference(String str) {
            super();
            this.tag = str;
            this.length = getLength(str.charAt(str.length() - 1));
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void addToAttribute(int i7, NewAttribute newAttribute) {
            if (this.tag.startsWith("KI")) {
                newAttribute.addToBody(this.length, ((CPInteger[]) this.band)[i7]);
                return;
            }
            if (this.tag.startsWith("KJ")) {
                newAttribute.addToBody(this.length, ((CPLong[]) this.band)[i7]);
                return;
            }
            if (this.tag.startsWith("KF")) {
                newAttribute.addToBody(this.length, ((CPFloat[]) this.band)[i7]);
                return;
            }
            if (this.tag.startsWith("KD")) {
                newAttribute.addToBody(this.length, ((CPDouble[]) this.band)[i7]);
                return;
            }
            if (this.tag.startsWith("KS")) {
                newAttribute.addToBody(this.length, ((CPString[]) this.band)[i7]);
                return;
            }
            if (this.tag.startsWith("RC")) {
                newAttribute.addToBody(this.length, ((CPClass[]) this.band)[i7]);
                return;
            }
            if (this.tag.startsWith("RS")) {
                newAttribute.addToBody(this.length, ((CPUTF8[]) this.band)[i7]);
                return;
            }
            if (this.tag.startsWith("RD")) {
                newAttribute.addToBody(this.length, ((CPNameAndType[]) this.band)[i7]);
                return;
            }
            if (this.tag.startsWith("RF")) {
                newAttribute.addToBody(this.length, ((CPFieldRef[]) this.band)[i7]);
                return;
            }
            if (this.tag.startsWith("RM")) {
                newAttribute.addToBody(this.length, ((CPMethodRef[]) this.band)[i7]);
            } else if (this.tag.startsWith("RI")) {
                newAttribute.addToBody(this.length, ((CPInterfaceMethodRef[]) this.band)[i7]);
            } else if (this.tag.startsWith("RU")) {
                newAttribute.addToBody(this.length, ((CPUTF8[]) this.band)[i7]);
            }
        }

        public String getTag() {
            return this.tag;
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void readBands(InputStream inputStream, int i7) {
            if (this.tag.startsWith("KI")) {
                NewAttributeBands newAttributeBands = NewAttributeBands.this;
                this.band = newAttributeBands.parseCPIntReferences(newAttributeBands.attributeLayout.getName(), inputStream, Codec.UNSIGNED5, i7);
                return;
            }
            if (this.tag.startsWith("KJ")) {
                NewAttributeBands newAttributeBands2 = NewAttributeBands.this;
                this.band = newAttributeBands2.parseCPLongReferences(newAttributeBands2.attributeLayout.getName(), inputStream, Codec.UNSIGNED5, i7);
                return;
            }
            if (this.tag.startsWith("KF")) {
                NewAttributeBands newAttributeBands3 = NewAttributeBands.this;
                this.band = newAttributeBands3.parseCPFloatReferences(newAttributeBands3.attributeLayout.getName(), inputStream, Codec.UNSIGNED5, i7);
                return;
            }
            if (this.tag.startsWith("KD")) {
                NewAttributeBands newAttributeBands4 = NewAttributeBands.this;
                this.band = newAttributeBands4.parseCPDoubleReferences(newAttributeBands4.attributeLayout.getName(), inputStream, Codec.UNSIGNED5, i7);
                return;
            }
            if (this.tag.startsWith("KS")) {
                NewAttributeBands newAttributeBands5 = NewAttributeBands.this;
                this.band = newAttributeBands5.parseCPStringReferences(newAttributeBands5.attributeLayout.getName(), inputStream, Codec.UNSIGNED5, i7);
                return;
            }
            if (this.tag.startsWith("RC")) {
                NewAttributeBands newAttributeBands6 = NewAttributeBands.this;
                this.band = newAttributeBands6.parseCPClassReferences(newAttributeBands6.attributeLayout.getName(), inputStream, Codec.UNSIGNED5, i7);
                return;
            }
            if (this.tag.startsWith("RS")) {
                NewAttributeBands newAttributeBands7 = NewAttributeBands.this;
                this.band = newAttributeBands7.parseCPSignatureReferences(newAttributeBands7.attributeLayout.getName(), inputStream, Codec.UNSIGNED5, i7);
                return;
            }
            if (this.tag.startsWith("RD")) {
                NewAttributeBands newAttributeBands8 = NewAttributeBands.this;
                this.band = newAttributeBands8.parseCPDescriptorReferences(newAttributeBands8.attributeLayout.getName(), inputStream, Codec.UNSIGNED5, i7);
                return;
            }
            if (this.tag.startsWith("RF")) {
                NewAttributeBands newAttributeBands9 = NewAttributeBands.this;
                this.band = newAttributeBands9.parseCPFieldRefReferences(newAttributeBands9.attributeLayout.getName(), inputStream, Codec.UNSIGNED5, i7);
                return;
            }
            if (this.tag.startsWith("RM")) {
                NewAttributeBands newAttributeBands10 = NewAttributeBands.this;
                this.band = newAttributeBands10.parseCPMethodRefReferences(newAttributeBands10.attributeLayout.getName(), inputStream, Codec.UNSIGNED5, i7);
            } else if (this.tag.startsWith("RI")) {
                NewAttributeBands newAttributeBands11 = NewAttributeBands.this;
                this.band = newAttributeBands11.parseCPInterfaceMethodRefReferences(newAttributeBands11.attributeLayout.getName(), inputStream, Codec.UNSIGNED5, i7);
            } else if (this.tag.startsWith("RU")) {
                NewAttributeBands newAttributeBands12 = NewAttributeBands.this;
                this.band = newAttributeBands12.parseCPUTF8References(newAttributeBands12.attributeLayout.getName(), inputStream, Codec.UNSIGNED5, i7);
            }
        }
    }

    public class Replication extends LayoutElement {
        private final Integral countElement;
        private final List<LayoutElement> layoutElements;

        public Replication(String str, String str2) throws IOException {
            super();
            this.layoutElements = new ArrayList();
            this.countElement = NewAttributeBands.this.new Integral(str);
            StringReader stringReader = new StringReader(str2);
            while (true) {
                LayoutElement nextLayoutElement = NewAttributeBands.this.readNextLayoutElement(stringReader);
                if (nextLayoutElement == null) {
                    return;
                } else {
                    this.layoutElements.add(nextLayoutElement);
                }
            }
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void addToAttribute(int i7, NewAttribute newAttribute) {
            this.countElement.addToAttribute(i7, newAttribute);
            int value = 0;
            for (int i10 = 0; i10 < i7; i10++) {
                value += this.countElement.getValue(i10);
            }
            long value2 = this.countElement.getValue(i7);
            for (int i11 = value; i11 < ((long) value) + value2; i11++) {
                Iterator<LayoutElement> it = this.layoutElements.iterator();
                while (it.hasNext()) {
                    it.next().addToAttribute(i11, newAttribute);
                }
            }
        }

        public Integral getCountElement() {
            return this.countElement;
        }

        public List<LayoutElement> getLayoutElements() {
            return this.layoutElements;
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void readBands(InputStream inputStream, int i7) {
            this.countElement.readBands(inputStream, i7);
            int value = 0;
            for (int i10 = 0; i10 < i7; i10++) {
                value += this.countElement.getValue(i10);
            }
            Iterator<LayoutElement> it = this.layoutElements.iterator();
            while (it.hasNext()) {
                it.next().readBands(inputStream, value);
            }
        }
    }

    public class Union extends LayoutElement {
        private int[] caseCounts;
        private final List<LayoutElement> defaultCaseBody;
        private int defaultCount;
        private final List<UnionCase> unionCases;
        private final Integral unionTag;

        public Union(String str, List<UnionCase> list, List<LayoutElement> list2) {
            super();
            this.unionTag = NewAttributeBands.this.new Integral(str);
            this.unionCases = list;
            this.defaultCaseBody = list2;
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void addToAttribute(int i7, NewAttribute newAttribute) {
            this.unionTag.addToAttribute(i7, newAttribute);
            int[] iArr = this.unionTag.band;
            int value = this.unionTag.getValue(i7);
            int i10 = 0;
            boolean z10 = true;
            for (UnionCase unionCase : this.unionCases) {
                if (unionCase.hasTag(value)) {
                    for (int i11 = 0; i11 < i7; i11++) {
                        if (unionCase.hasTag(iArr[i11])) {
                            i10++;
                        }
                    }
                    unionCase.addToAttribute(i10, newAttribute);
                    z10 = false;
                }
            }
            if (z10) {
                int i12 = 0;
                for (int i13 = 0; i13 < i7; i13++) {
                    Iterator<UnionCase> it = this.unionCases.iterator();
                    boolean z11 = false;
                    while (it.hasNext()) {
                        if (it.next().hasTag(iArr[i13])) {
                            z11 = true;
                        }
                    }
                    if (!z11) {
                        i12++;
                    }
                }
                List<LayoutElement> list = this.defaultCaseBody;
                if (list != null) {
                    Iterator<LayoutElement> it2 = list.iterator();
                    while (it2.hasNext()) {
                        it2.next().addToAttribute(i12, newAttribute);
                    }
                }
            }
        }

        public List<LayoutElement> getDefaultCaseBody() {
            return this.defaultCaseBody;
        }

        public List<UnionCase> getUnionCases() {
            return this.unionCases;
        }

        public Integral getUnionTag() {
            return this.unionTag;
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void readBands(InputStream inputStream, int i7) {
            this.unionTag.readBands(inputStream, i7);
            int[] iArr = this.unionTag.band;
            this.caseCounts = new int[this.unionCases.size()];
            for (int i10 = 0; i10 < this.caseCounts.length; i10++) {
                UnionCase unionCase = this.unionCases.get(i10);
                for (int i11 : iArr) {
                    if (unionCase.hasTag(i11)) {
                        int[] iArr2 = this.caseCounts;
                        iArr2[i10] = iArr2[i10] + 1;
                    }
                }
                unionCase.readBands(inputStream, this.caseCounts[i10]);
            }
            for (int i12 : iArr) {
                Iterator<UnionCase> it = this.unionCases.iterator();
                boolean z10 = false;
                while (it.hasNext()) {
                    if (it.next().hasTag(i12)) {
                        z10 = true;
                    }
                }
                if (!z10) {
                    this.defaultCount++;
                }
            }
            List<LayoutElement> list = this.defaultCaseBody;
            if (list != null) {
                Iterator<LayoutElement> it2 = list.iterator();
                while (it2.hasNext()) {
                    it2.next().readBands(inputStream, this.defaultCount);
                }
            }
        }
    }

    public class UnionCase extends LayoutElement {
        private List<LayoutElement> body;
        private final List<Integer> tags;

        public UnionCase(List<Integer> list) {
            super();
            this.tags = list;
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void addToAttribute(int i7, NewAttribute newAttribute) {
            List<LayoutElement> list = this.body;
            if (list != null) {
                Iterator<LayoutElement> it = list.iterator();
                while (it.hasNext()) {
                    it.next().addToAttribute(i7, newAttribute);
                }
            }
        }

        public List<LayoutElement> getBody() {
            List<LayoutElement> list = this.body;
            return list == null ? Collections.EMPTY_LIST : list;
        }

        public boolean hasTag(int i7) {
            return this.tags.contains(Integer.valueOf(i7));
        }

        @Override // org.apache.commons.compress.harmony.unpack200.NewAttributeBands.AttributeLayoutElement
        public void readBands(InputStream inputStream, int i7) {
            List<LayoutElement> list = this.body;
            if (list != null) {
                Iterator<LayoutElement> it = list.iterator();
                while (it.hasNext()) {
                    it.next().readBands(inputStream, i7);
                }
            }
        }

        public boolean hasTag(long j) {
            return this.tags.contains(Integer.valueOf((int) j));
        }

        public UnionCase(List<Integer> list, List<LayoutElement> list2) {
            super();
            this.tags = list;
            this.body = list2;
        }
    }

    public NewAttributeBands(Segment segment, AttributeLayout attributeLayout) throws IOException {
        super(segment);
        this.attributeLayout = attributeLayout;
        parseLayout();
        attributeLayout.setBackwardsCallCount(this.backwardsCallCount);
    }

    private Attribute getOneAttribute(int i7, List<AttributeLayoutElement> list) {
        NewAttribute newAttribute = new NewAttribute(this.segment.getCpBands().cpUTF8Value(this.attributeLayout.getName()), this.attributeLayout.getIndex());
        Iterator<AttributeLayoutElement> it = list.iterator();
        while (it.hasNext()) {
            it.next().addToAttribute(i7, newAttribute);
        }
        return newAttribute;
    }

    private StringReader getStreamUpToMatchingBracket(StringReader stringReader) throws IOException {
        StringBuilder sb = new StringBuilder();
        int i7 = -1;
        while (i7 != 0) {
            int i10 = stringReader.read();
            if (i10 == -1) {
                break;
            }
            char c5 = (char) i10;
            if (c5 == ']') {
                i7++;
            }
            if (c5 == '[') {
                i7--;
            }
            if (i7 != 0) {
                sb.append(c5);
            }
        }
        return new StringReader(sb.toString());
    }

    private void parseLayout() throws IOException {
        if (this.attributeLayoutElements != null) {
            return;
        }
        this.attributeLayoutElements = new ArrayList();
        StringReader stringReader = new StringReader(this.attributeLayout.getLayout());
        while (true) {
            AttributeLayoutElement nextAttributeElement = readNextAttributeElement(stringReader);
            if (nextAttributeElement == null) {
                resolveCalls();
                return;
            }
            this.attributeLayoutElements.add(nextAttributeElement);
        }
    }

    private List<LayoutElement> readBody(StringReader stringReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            LayoutElement nextLayoutElement = readNextLayoutElement(stringReader);
            if (nextLayoutElement == null) {
                return arrayList;
            }
            arrayList.add(nextLayoutElement);
        }
    }

    private AttributeLayoutElement readNextAttributeElement(StringReader stringReader) throws IOException {
        stringReader.mark(1);
        int i7 = stringReader.read();
        if (i7 == -1) {
            return null;
        }
        if (i7 == 91) {
            return new Callable(readBody(getStreamUpToMatchingBracket(stringReader)));
        }
        stringReader.reset();
        return readNextLayoutElement(stringReader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LayoutElement readNextLayoutElement(StringReader stringReader) throws IOException {
        int i7 = stringReader.read();
        List<LayoutElement> body = null;
        if (i7 == -1) {
            return null;
        }
        if (i7 == 40) {
            int iIntValue = readNumber(stringReader).intValue();
            stringReader.read();
            return new Call(iIntValue);
        }
        if (i7 != 66) {
            if (i7 != 70) {
                if (i7 != 75) {
                    if (i7 != 86 && i7 != 72 && i7 != 73) {
                        switch (i7) {
                            case 78:
                                char c5 = (char) stringReader.read();
                                stringReader.read();
                                return new Replication("" + c5, readUpToMatchingBracket(stringReader));
                            case 79:
                                stringReader.mark(1);
                                if (stringReader.read() == 83) {
                                    return new Integral("OS" + ((char) stringReader.read()));
                                }
                                stringReader.reset();
                                return new Integral("O" + ((char) stringReader.read()));
                            case 80:
                                stringReader.mark(1);
                                if (stringReader.read() == 79) {
                                    return new Integral("PO" + ((char) stringReader.read()));
                                }
                                stringReader.reset();
                                return new Integral("P" + ((char) stringReader.read()));
                            default:
                                switch (i7) {
                                    case 82:
                                        break;
                                    case 83:
                                        break;
                                    case 84:
                                        String string = "" + ((char) stringReader.read());
                                        if (string.equals("S")) {
                                            StringBuilder sbA = n.f.a(string);
                                            sbA.append((char) stringReader.read());
                                            string = sbA.toString();
                                        }
                                        ArrayList arrayList = new ArrayList();
                                        while (true) {
                                            UnionCase nextUnionCase = readNextUnionCase(stringReader);
                                            if (nextUnionCase == null) {
                                                stringReader.read();
                                                stringReader.read();
                                                stringReader.read();
                                                stringReader.mark(1);
                                                if (((char) stringReader.read()) != ']') {
                                                    stringReader.reset();
                                                    body = readBody(getStreamUpToMatchingBracket(stringReader));
                                                }
                                                return new Union(string, arrayList, body);
                                            }
                                            arrayList.add(nextUnionCase);
                                        }
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                    }
                }
                StringBuilder sb = new StringBuilder("");
                sb.append((char) i7);
                sb.append((char) stringReader.read());
                char c10 = (char) stringReader.read();
                sb.append(c10);
                if (c10 == 'N') {
                    sb.append((char) stringReader.read());
                }
                return new Reference(sb.toString());
            }
            return new Integral(new String(new char[]{(char) i7, (char) stringReader.read()}));
        }
        return new Integral(new String(new char[]{(char) i7}));
    }

    private UnionCase readNextUnionCase(StringReader stringReader) throws IOException {
        Integer number;
        stringReader.mark(2);
        stringReader.read();
        int i7 = stringReader.read();
        if (((char) i7) == ')' || i7 == -1) {
            stringReader.reset();
            return null;
        }
        stringReader.reset();
        stringReader.read();
        ArrayList arrayList = new ArrayList();
        do {
            number = readNumber(stringReader);
            if (number != null) {
                arrayList.add(number);
                stringReader.read();
            }
        } while (number != null);
        stringReader.read();
        stringReader.mark(1);
        if (((char) stringReader.read()) == ']') {
            return new UnionCase(arrayList);
        }
        stringReader.reset();
        return new UnionCase(arrayList, readBody(getStreamUpToMatchingBracket(stringReader)));
    }

    private Integer readNumber(StringReader stringReader) throws IOException {
        stringReader.mark(1);
        int i7 = 0;
        boolean z10 = ((char) stringReader.read()) == '-';
        if (!z10) {
            stringReader.reset();
        }
        stringReader.mark(100);
        while (true) {
            int i10 = stringReader.read();
            if (i10 == -1 || !Character.isDigit((char) i10)) {
                break;
            }
            i7++;
        }
        stringReader.reset();
        if (i7 == 0) {
            return null;
        }
        char[] cArr = new char[i7];
        if (stringReader.read(cArr) == i7) {
            return Integer.valueOf(ParsingUtils.parseIntValue((z10 ? "-" : "").concat(new String(cArr))));
        }
        throw new IOException("Error reading from the input stream");
    }

    private String readUpToMatchingBracket(StringReader stringReader) throws IOException {
        StringBuilder sb = new StringBuilder();
        int i7 = -1;
        while (i7 != 0) {
            int i10 = stringReader.read();
            if (i10 == -1) {
                break;
            }
            char c5 = (char) i10;
            if (c5 == ']') {
                i7++;
            }
            if (c5 == '[') {
                i7--;
            }
            if (i7 != 0) {
                sb.append(c5);
            }
        }
        return sb.toString();
    }

    private void resolveCalls() {
        int iResolveCallsForElement = 0;
        for (int i7 = 0; i7 < this.attributeLayoutElements.size(); i7++) {
            AttributeLayoutElement attributeLayoutElement = this.attributeLayoutElements.get(i7);
            if (attributeLayoutElement instanceof Callable) {
                Callable callable = (Callable) attributeLayoutElement;
                if (i7 == 0) {
                    callable.setFirstCallable(true);
                }
                Iterator it = callable.body.iterator();
                while (it.hasNext()) {
                    iResolveCallsForElement += resolveCallsForElement(i7, callable, (LayoutElement) it.next());
                }
            }
        }
        this.backwardsCallCount = iResolveCallsForElement;
    }

    private int resolveCallsForElement(int i7, Callable callable, LayoutElement layoutElement) {
        int iResolveCallsForElement = 0;
        if (layoutElement instanceof Call) {
            Call call = (Call) layoutElement;
            int i10 = call.callableIndex;
            if (i10 == 0) {
                call.setCallable(callable);
                return 1;
            }
            if (i10 <= 0) {
                for (int i11 = i7 - 1; i11 >= 0; i11--) {
                    AttributeLayoutElement attributeLayoutElement = this.attributeLayoutElements.get(i11);
                    if ((attributeLayoutElement instanceof Callable) && (i10 = i10 + 1) == 0) {
                        call.setCallable((Callable) attributeLayoutElement);
                        return 1;
                    }
                }
                return 1;
            }
            for (int i12 = i7 + 1; i12 < this.attributeLayoutElements.size(); i12++) {
                AttributeLayoutElement attributeLayoutElement2 = this.attributeLayoutElements.get(i12);
                if ((attributeLayoutElement2 instanceof Callable) && (i10 = i10 - 1) == 0) {
                    call.setCallable((Callable) attributeLayoutElement2);
                    return 0;
                }
            }
        } else if (layoutElement instanceof Replication) {
            Iterator it = ((Replication) layoutElement).layoutElements.iterator();
            while (it.hasNext()) {
                iResolveCallsForElement += resolveCallsForElement(i7, callable, (LayoutElement) it.next());
            }
        }
        return iResolveCallsForElement;
    }

    public int getBackwardsCallCount() {
        return this.backwardsCallCount;
    }

    public BHSDCodec getCodec(String str) {
        if (str.indexOf(79) >= 0) {
            return Codec.BRANCH5;
        }
        if (str.indexOf(80) >= 0) {
            return Codec.BCI5;
        }
        if (str.indexOf(83) < 0 || str.indexOf("KS") >= 0 || str.indexOf("RS") >= 0) {
            return str.indexOf(66) >= 0 ? Codec.BYTE1 : Codec.UNSIGNED5;
        }
        return Codec.SIGNED5;
    }

    public List<Attribute> parseAttributes(InputStream inputStream, int i7) {
        Iterator<AttributeLayoutElement> it = this.attributeLayoutElements.iterator();
        while (it.hasNext()) {
            it.next().readBands(inputStream, i7);
        }
        ArrayList arrayList = new ArrayList(i7);
        for (int i10 = 0; i10 < i7; i10++) {
            arrayList.add(getOneAttribute(i10, this.attributeLayoutElements));
        }
        return arrayList;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void read(InputStream inputStream) {
    }

    public void setBackwardsCalls(int[] iArr) {
        parseLayout();
        int i7 = 0;
        for (AttributeLayoutElement attributeLayoutElement : this.attributeLayoutElements) {
            if (attributeLayoutElement instanceof Callable) {
                Callable callable = (Callable) attributeLayoutElement;
                if (callable.isBackwardsCallable()) {
                    callable.addCount(iArr[i7]);
                    i7++;
                }
            }
        }
    }

    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void unpack() {
    }
}
