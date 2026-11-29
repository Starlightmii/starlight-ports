package org.apache.commons.compress.harmony.unpack200;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.IntToDoubleFunction;
import org.apache.commons.compress.harmony.pack200.Codec;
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

/* JADX INFO: loaded from: classes.dex */
public class CpBands extends BandSet {
    private static final String EMPTY_STRING = "";
    private int classOffset;
    private String[] cpClass;
    private int[] cpClassInts;
    private String[] cpDescriptor;
    private int[] cpDescriptorNameInts;
    private int[] cpDescriptorTypeInts;
    private double[] cpDouble;
    private String[] cpFieldClass;
    private int[] cpFieldClassInts;
    private String[] cpFieldDescriptor;
    private int[] cpFieldDescriptorInts;
    private float[] cpFloat;
    private String[] cpIMethodClass;
    private int[] cpIMethodClassInts;
    private String[] cpIMethodDescriptor;
    private int[] cpIMethodDescriptorInts;
    private int[] cpInt;
    private long[] cpLong;
    private String[] cpMethodClass;
    private int[] cpMethodClassInts;
    private String[] cpMethodDescriptor;
    private int[] cpMethodDescriptorInts;
    private String[] cpSignature;
    private int[] cpSignatureInts;
    private String[] cpString;
    private int[] cpStringInts;
    private String[] cpUTF8;
    private int descrOffset;
    private final Map<String, CPNameAndType> descriptorsToCPNameAndTypes;
    private int doubleOffset;
    private final Map<Double, CPDouble> doublesToCPDoubles;
    private int fieldOffset;
    private int floatOffset;
    private final Map<Float, CPFloat> floatsToCPFloats;
    private int imethodOffset;
    private int intOffset;
    private final Map<Integer, CPInteger> integersToCPIntegers;
    private int longOffset;
    private final Map<Long, CPLong> longsToCPLongs;
    private Map<String, Integer> mapClass;
    private Map<String, Integer> mapDescriptor;
    private Map<String, Integer> mapSignature;
    private Map<String, Integer> mapUTF8;
    private int methodOffset;
    private final SegmentConstantPool pool;
    private int signatureOffset;
    private int stringOffset;
    private final Map<String, CPClass> stringsToCPClass;
    private final Map<String, CPString> stringsToCPStrings;
    private final Map<String, CPUTF8> stringsToCPUTF8;

    public CpBands(Segment segment) {
        super(segment);
        this.pool = new SegmentConstantPool(this);
        this.stringsToCPUTF8 = new HashMap();
        this.stringsToCPStrings = new HashMap();
        this.longsToCPLongs = new HashMap();
        this.integersToCPIntegers = new HashMap();
        this.floatsToCPFloats = new HashMap();
        this.stringsToCPClass = new HashMap();
        this.doublesToCPDoubles = new HashMap();
        this.descriptorsToCPNameAndTypes = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CPClass lambda$cpClassValue$0(int i7, int i10, String str) {
        return new CPClass(cpUTF8Value(i7), i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ double lambda$parseCpDouble$1(long[] jArr, int i7) {
        return Double.longBitsToDouble(jArr[i7]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$parseCpString$2(int i7) {
        return this.cpUTF8[this.cpStringInts[i7]];
    }

    private void parseCpClass(InputStream inputStream) {
        int cpClassCount = this.header.getCpClassCount();
        this.cpClassInts = decodeBandInt("cp_Class", inputStream, Codec.UDELTA5, cpClassCount);
        this.cpClass = new String[cpClassCount];
        this.mapClass = new HashMap(cpClassCount);
        for (int i7 = 0; i7 < cpClassCount; i7++) {
            String[] strArr = this.cpClass;
            String str = this.cpUTF8[this.cpClassInts[i7]];
            strArr[i7] = str;
            this.mapClass.put(str, Integer.valueOf(i7));
        }
    }

    private void parseCpDescriptor(InputStream inputStream) {
        int cpDescriptorCount = this.header.getCpDescriptorCount();
        this.cpDescriptorNameInts = decodeBandInt("cp_Descr_name", inputStream, Codec.DELTA5, cpDescriptorCount);
        this.cpDescriptorTypeInts = decodeBandInt("cp_Descr_type", inputStream, Codec.UDELTA5, cpDescriptorCount);
        String[] references = getReferences(this.cpDescriptorNameInts, this.cpUTF8);
        String[] references2 = getReferences(this.cpDescriptorTypeInts, this.cpSignature);
        this.cpDescriptor = new String[cpDescriptorCount];
        this.mapDescriptor = new HashMap(cpDescriptorCount);
        for (int i7 = 0; i7 < cpDescriptorCount; i7++) {
            this.cpDescriptor[i7] = references[i7] + ":" + references2[i7];
            this.mapDescriptor.put(this.cpDescriptor[i7], Integer.valueOf(i7));
        }
    }

    private void parseCpDouble(InputStream inputStream) {
        final long[] flags = parseFlags("cp_Double", inputStream, this.header.getCpDoubleCount(), Codec.UDELTA5, Codec.DELTA5);
        double[] dArr = new double[flags.length];
        this.cpDouble = dArr;
        Arrays.setAll(dArr, new IntToDoubleFunction() { // from class: org.apache.commons.compress.harmony.unpack200.d
            @Override // java.util.function.IntToDoubleFunction
            public final double applyAsDouble(int i7) {
                return CpBands.lambda$parseCpDouble$1(flags, i7);
            }
        });
    }

    private void parseCpField(InputStream inputStream) {
        int cpFieldCount = this.header.getCpFieldCount();
        this.cpFieldClassInts = decodeBandInt("cp_Field_class", inputStream, Codec.DELTA5, cpFieldCount);
        this.cpFieldDescriptorInts = decodeBandInt("cp_Field_desc", inputStream, Codec.UDELTA5, cpFieldCount);
        this.cpFieldClass = new String[cpFieldCount];
        this.cpFieldDescriptor = new String[cpFieldCount];
        for (int i7 = 0; i7 < cpFieldCount; i7++) {
            this.cpFieldClass[i7] = this.cpClass[this.cpFieldClassInts[i7]];
            this.cpFieldDescriptor[i7] = this.cpDescriptor[this.cpFieldDescriptorInts[i7]];
        }
    }

    private void parseCpFloat(InputStream inputStream) {
        int cpFloatCount = this.header.getCpFloatCount();
        int[] iArrDecodeBandInt = decodeBandInt("cp_Float", inputStream, Codec.UDELTA5, cpFloatCount);
        this.cpFloat = new float[cpFloatCount];
        for (int i7 = 0; i7 < cpFloatCount; i7++) {
            this.cpFloat[i7] = Float.intBitsToFloat(iArrDecodeBandInt[i7]);
        }
    }

    private void parseCpIMethod(InputStream inputStream) {
        int cpIMethodCount = this.header.getCpIMethodCount();
        this.cpIMethodClassInts = decodeBandInt("cp_Imethod_class", inputStream, Codec.DELTA5, cpIMethodCount);
        this.cpIMethodDescriptorInts = decodeBandInt("cp_Imethod_desc", inputStream, Codec.UDELTA5, cpIMethodCount);
        this.cpIMethodClass = new String[cpIMethodCount];
        this.cpIMethodDescriptor = new String[cpIMethodCount];
        for (int i7 = 0; i7 < cpIMethodCount; i7++) {
            this.cpIMethodClass[i7] = this.cpClass[this.cpIMethodClassInts[i7]];
            this.cpIMethodDescriptor[i7] = this.cpDescriptor[this.cpIMethodDescriptorInts[i7]];
        }
    }

    private void parseCpInt(InputStream inputStream) {
        this.cpInt = decodeBandInt("cpInt", inputStream, Codec.UDELTA5, this.header.getCpIntCount());
    }

    private void parseCpLong(InputStream inputStream) {
        this.cpLong = parseFlags("cp_Long", inputStream, this.header.getCpLongCount(), Codec.UDELTA5, Codec.DELTA5);
    }

    private void parseCpMethod(InputStream inputStream) {
        int cpMethodCount = this.header.getCpMethodCount();
        this.cpMethodClassInts = decodeBandInt("cp_Method_class", inputStream, Codec.DELTA5, cpMethodCount);
        this.cpMethodDescriptorInts = decodeBandInt("cp_Method_desc", inputStream, Codec.UDELTA5, cpMethodCount);
        this.cpMethodClass = new String[cpMethodCount];
        this.cpMethodDescriptor = new String[cpMethodCount];
        for (int i7 = 0; i7 < cpMethodCount; i7++) {
            this.cpMethodClass[i7] = this.cpClass[this.cpMethodClassInts[i7]];
            this.cpMethodDescriptor[i7] = this.cpDescriptor[this.cpMethodDescriptorInts[i7]];
        }
    }

    private void parseCpSignature(InputStream inputStream) {
        int cpSignatureCount = this.header.getCpSignatureCount();
        int[] iArrDecodeBandInt = decodeBandInt("cp_Signature_form", inputStream, Codec.DELTA5, cpSignatureCount);
        this.cpSignatureInts = iArrDecodeBandInt;
        String[] references = getReferences(iArrDecodeBandInt, this.cpUTF8);
        this.cpSignature = new String[cpSignatureCount];
        this.mapSignature = new HashMap();
        int i7 = 0;
        for (int i10 = 0; i10 < cpSignatureCount; i10++) {
            for (char c5 : references[i10].toCharArray()) {
                if (c5 == 'L') {
                    this.cpSignatureInts[i10] = -1;
                    i7++;
                }
            }
        }
        String[] references2 = parseReferences("cp_Signature_classes", inputStream, Codec.UDELTA5, i7, this.cpClass);
        int i11 = 0;
        for (int i12 = 0; i12 < cpSignatureCount; i12++) {
            String str = references[i12];
            int length = str.length();
            StringBuilder sb = new StringBuilder(64);
            ArrayList arrayList = new ArrayList();
            for (int i13 = 0; i13 < length; i13++) {
                char cCharAt = str.charAt(i13);
                sb.append(cCharAt);
                if (cCharAt == 'L') {
                    String str2 = references2[i11];
                    arrayList.add(str2);
                    sb.append(str2);
                    i11++;
                }
            }
            this.cpSignature[i12] = sb.toString();
            this.mapSignature.put(sb.toString(), Integer.valueOf(i12));
        }
    }

    private void parseCpString(InputStream inputStream) {
        int cpStringCount = this.header.getCpStringCount();
        this.cpStringInts = decodeBandInt("cp_String", inputStream, Codec.UDELTA5, cpStringCount);
        String[] strArr = new String[cpStringCount];
        this.cpString = strArr;
        Arrays.setAll(strArr, new c(0, this));
    }

    private void parseCpUtf8(InputStream inputStream) throws IOException {
        int cpUTF8Count = this.header.getCpUTF8Count();
        if (cpUTF8Count <= 0) {
            throw new IOException("cpUTF8Count value must be greater than 0");
        }
        int[] iArrDecodeBandInt = decodeBandInt("cpUTF8Prefix", inputStream, Codec.DELTA5, cpUTF8Count - 2);
        int[] iArrDecodeBandInt2 = decodeBandInt("cpUTF8Suffix", inputStream, Codec.UNSIGNED5, cpUTF8Count - 1);
        int i7 = 0;
        int i10 = 0;
        for (int i11 : iArrDecodeBandInt2) {
            if (i11 == 0) {
                i10++;
            } else {
                i7 += i11;
            }
        }
        int[] iArrDecodeBandInt3 = decodeBandInt("cp_Utf8_chars", inputStream, Codec.CHAR3, i7);
        char[] cArr = new char[i7];
        for (int i12 = 0; i12 < i7; i12++) {
            cArr[i12] = (char) iArrDecodeBandInt3[i12];
        }
        int[] iArrDecodeBandInt4 = decodeBandInt("cp_Utf8_big_suffix", inputStream, Codec.DELTA5, i10);
        int[][] iArr = new int[i10][];
        for (int i13 = 0; i13 < i10; i13++) {
            iArr[i13] = decodeBandInt(okio.a.f(i13, "cp_Utf8_big_chars "), inputStream, Codec.DELTA5, iArrDecodeBandInt4[i13]);
        }
        char[][] cArr2 = new char[i10][];
        for (int i14 = 0; i14 < i10; i14++) {
            cArr2[i14] = new char[iArr[i14].length];
            int i15 = 0;
            while (true) {
                int[] iArr2 = iArr[i14];
                if (i15 < iArr2.length) {
                    cArr2[i14][i15] = (char) iArr2[i15];
                    i15++;
                }
            }
        }
        HashMap map = new HashMap(cpUTF8Count + 1);
        this.mapUTF8 = map;
        String[] strArr = new String[cpUTF8Count];
        this.cpUTF8 = strArr;
        strArr[0] = "";
        map.put("", 0);
        int i16 = 1;
        int i17 = 0;
        int i18 = 0;
        while (i16 < cpUTF8Count) {
            String[] strArr2 = this.cpUTF8;
            int i19 = i16 - 1;
            String str = strArr2[i19];
            if (iArrDecodeBandInt2[i19] == 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(str.substring(0, i16 > 1 ? iArrDecodeBandInt[i16 - 2] : 0));
                sb.append(new String(cArr2[i18]));
                strArr2[i16] = sb.toString();
                this.mapUTF8.put(this.cpUTF8[i16], Integer.valueOf(i16));
                i18++;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str.substring(0, i16 > 1 ? iArrDecodeBandInt[i16 - 2] : 0));
                sb2.append(new String(cArr, i17, iArrDecodeBandInt2[i19]));
                strArr2[i16] = sb2.toString();
                i17 += iArrDecodeBandInt2[i19];
                this.mapUTF8.put(this.cpUTF8[i16], Integer.valueOf(i16));
            }
            i16++;
        }
    }

    public CPClass cpClassValue(int i7) {
        String str = this.cpClass[i7];
        final int i10 = this.cpClassInts[i7];
        final int i11 = this.classOffset + i7;
        return this.stringsToCPClass.computeIfAbsent(str, new Function() { // from class: org.apache.commons.compress.harmony.unpack200.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f7679a.lambda$cpClassValue$0(i10, i11, (String) obj);
            }
        });
    }

    public CPDouble cpDoubleValue(int i7) {
        Double dValueOf = Double.valueOf(this.cpDouble[i7]);
        CPDouble cPDouble = this.doublesToCPDoubles.get(dValueOf);
        if (cPDouble != null) {
            return cPDouble;
        }
        CPDouble cPDouble2 = new CPDouble(dValueOf, i7 + this.doubleOffset);
        this.doublesToCPDoubles.put(dValueOf, cPDouble2);
        return cPDouble2;
    }

    public CPFieldRef cpFieldValue(int i7) {
        return new CPFieldRef(cpClassValue(this.cpFieldClassInts[i7]), cpNameAndTypeValue(this.cpFieldDescriptorInts[i7]), i7 + this.fieldOffset);
    }

    public CPFloat cpFloatValue(int i7) {
        Float fValueOf = Float.valueOf(this.cpFloat[i7]);
        CPFloat cPFloat = this.floatsToCPFloats.get(fValueOf);
        if (cPFloat != null) {
            return cPFloat;
        }
        CPFloat cPFloat2 = new CPFloat(fValueOf, i7 + this.floatOffset);
        this.floatsToCPFloats.put(fValueOf, cPFloat2);
        return cPFloat2;
    }

    public CPInterfaceMethodRef cpIMethodValue(int i7) {
        return new CPInterfaceMethodRef(cpClassValue(this.cpIMethodClassInts[i7]), cpNameAndTypeValue(this.cpIMethodDescriptorInts[i7]), i7 + this.imethodOffset);
    }

    public CPInteger cpIntegerValue(int i7) {
        Integer numValueOf = Integer.valueOf(this.cpInt[i7]);
        CPInteger cPInteger = this.integersToCPIntegers.get(numValueOf);
        if (cPInteger != null) {
            return cPInteger;
        }
        CPInteger cPInteger2 = new CPInteger(numValueOf, i7 + this.intOffset);
        this.integersToCPIntegers.put(numValueOf, cPInteger2);
        return cPInteger2;
    }

    public CPLong cpLongValue(int i7) {
        Long lValueOf = Long.valueOf(this.cpLong[i7]);
        CPLong cPLong = this.longsToCPLongs.get(lValueOf);
        if (cPLong != null) {
            return cPLong;
        }
        CPLong cPLong2 = new CPLong(lValueOf, i7 + this.longOffset);
        this.longsToCPLongs.put(lValueOf, cPLong2);
        return cPLong2;
    }

    public CPMethodRef cpMethodValue(int i7) {
        return new CPMethodRef(cpClassValue(this.cpMethodClassInts[i7]), cpNameAndTypeValue(this.cpMethodDescriptorInts[i7]), i7 + this.methodOffset);
    }

    public CPNameAndType cpNameAndTypeValue(int i7) {
        String str = this.cpDescriptor[i7];
        CPNameAndType cPNameAndType = this.descriptorsToCPNameAndTypes.get(str);
        if (cPNameAndType != null) {
            return cPNameAndType;
        }
        CPNameAndType cPNameAndType2 = new CPNameAndType(cpUTF8Value(this.cpDescriptorNameInts[i7]), cpSignatureValue(this.cpDescriptorTypeInts[i7]), i7 + this.descrOffset);
        this.descriptorsToCPNameAndTypes.put(str, cPNameAndType2);
        return cPNameAndType2;
    }

    public CPUTF8 cpSignatureValue(int i7) {
        int i10 = this.cpSignatureInts[i7];
        if (i10 == -1) {
            i10 = this.signatureOffset + i7;
        }
        String str = this.cpSignature[i7];
        CPUTF8 cputf8 = this.stringsToCPUTF8.get(str);
        if (cputf8 != null) {
            return cputf8;
        }
        CPUTF8 cputf9 = new CPUTF8(str, i10);
        this.stringsToCPUTF8.put(str, cputf9);
        return cputf9;
    }

    public CPString cpStringValue(int i7) {
        String str = this.cpString[i7];
        int i10 = this.cpStringInts[i7];
        int i11 = this.stringOffset + i7;
        CPString cPString = this.stringsToCPStrings.get(str);
        if (cPString != null) {
            return cPString;
        }
        CPString cPString2 = new CPString(cpUTF8Value(i10), i11);
        this.stringsToCPStrings.put(str, cPString2);
        return cPString2;
    }

    public CPUTF8 cpUTF8Value(int i7) {
        String str = this.cpUTF8[i7];
        CPUTF8 cputf8 = this.stringsToCPUTF8.get(str);
        if (cputf8 == null) {
            CPUTF8 cputf9 = new CPUTF8(str, i7);
            this.stringsToCPUTF8.put(str, cputf9);
            return cputf9;
        }
        if (cputf8.getGlobalIndex() > i7) {
            cputf8.setGlobalIndex(i7);
        }
        return cputf8;
    }

    public SegmentConstantPool getConstantPool() {
        return this.pool;
    }

    public String[] getCpClass() {
        return this.cpClass;
    }

    public String[] getCpDescriptor() {
        return this.cpDescriptor;
    }

    public int[] getCpDescriptorNameInts() {
        return this.cpDescriptorNameInts;
    }

    public int[] getCpDescriptorTypeInts() {
        return this.cpDescriptorTypeInts;
    }

    public String[] getCpFieldClass() {
        return this.cpFieldClass;
    }

    public String[] getCpIMethodClass() {
        return this.cpIMethodClass;
    }

    public int[] getCpInt() {
        return this.cpInt;
    }

    public long[] getCpLong() {
        return this.cpLong;
    }

    public String[] getCpMethodClass() {
        return this.cpMethodClass;
    }

    public String[] getCpMethodDescriptor() {
        return this.cpMethodDescriptor;
    }

    public String[] getCpSignature() {
        return this.cpSignature;
    }

    public String[] getCpUTF8() {
        return this.cpUTF8;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void read(InputStream inputStream) throws IOException {
        parseCpUtf8(inputStream);
        parseCpInt(inputStream);
        parseCpFloat(inputStream);
        parseCpLong(inputStream);
        parseCpDouble(inputStream);
        parseCpString(inputStream);
        parseCpClass(inputStream);
        parseCpSignature(inputStream);
        parseCpDescriptor(inputStream);
        parseCpField(inputStream);
        parseCpMethod(inputStream);
        parseCpIMethod(inputStream);
        int length = this.cpUTF8.length;
        this.intOffset = length;
        int length2 = length + this.cpInt.length;
        this.floatOffset = length2;
        int length3 = length2 + this.cpFloat.length;
        this.longOffset = length3;
        int length4 = length3 + this.cpLong.length;
        this.doubleOffset = length4;
        int length5 = length4 + this.cpDouble.length;
        this.stringOffset = length5;
        int length6 = length5 + this.cpString.length;
        this.classOffset = length6;
        int length7 = length6 + this.cpClass.length;
        this.signatureOffset = length7;
        int length8 = length7 + this.cpSignature.length;
        this.descrOffset = length8;
        int length9 = length8 + this.cpDescriptor.length;
        this.fieldOffset = length9;
        int length10 = length9 + this.cpFieldClass.length;
        this.methodOffset = length10;
        this.imethodOffset = length10 + this.cpMethodClass.length;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void unpack() {
    }

    public CPClass cpClassValue(String str) {
        CPClass cPClass = this.stringsToCPClass.get(str);
        if (cPClass != null) {
            return cPClass;
        }
        Integer num = this.mapClass.get(str);
        if (num != null) {
            return cpClassValue(num.intValue());
        }
        CPClass cPClass2 = new CPClass(cpUTF8Value(str, false), -1);
        this.stringsToCPClass.put(str, cPClass2);
        return cPClass2;
    }

    public CPUTF8 cpUTF8Value(String str) {
        return cpUTF8Value(str, true);
    }

    public CPUTF8 cpUTF8Value(String str, boolean z10) {
        CPUTF8 cputf8 = this.stringsToCPUTF8.get(str);
        if (cputf8 != null) {
            return cputf8;
        }
        Integer num = z10 ? this.mapUTF8.get(str) : null;
        if (num != null) {
            return cpUTF8Value(num.intValue());
        }
        if (z10) {
            num = this.mapSignature.get(str);
        }
        if (num != null) {
            return cpSignatureValue(num.intValue());
        }
        CPUTF8 cputf9 = new CPUTF8(str, -1);
        this.stringsToCPUTF8.put(str, cputf9);
        return cputf9;
    }

    public CPNameAndType cpNameAndTypeValue(String str) {
        CPNameAndType cPNameAndType = this.descriptorsToCPNameAndTypes.get(str);
        if (cPNameAndType != null) {
            return cPNameAndType;
        }
        Integer num = this.mapDescriptor.get(str);
        if (num != null) {
            return cpNameAndTypeValue(num.intValue());
        }
        int iIndexOf = str.indexOf(58);
        CPNameAndType cPNameAndType2 = new CPNameAndType(cpUTF8Value(str.substring(0, iIndexOf), true), cpUTF8Value(str.substring(iIndexOf + 1), true), this.descrOffset - 1);
        this.descriptorsToCPNameAndTypes.put(str, cPNameAndType2);
        return cPNameAndType2;
    }
}
