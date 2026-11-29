package org.apache.commons.compress.harmony.unpack200;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.compress.harmony.pack200.BHSDCodec;
import org.apache.commons.compress.harmony.pack200.Codec;
import org.apache.commons.compress.harmony.unpack200.bytecode.Attribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.BCIRenumberedAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.ByteCode;
import org.apache.commons.compress.harmony.unpack200.bytecode.CodeAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.ExceptionTableEntry;
import org.apache.commons.compress.harmony.unpack200.bytecode.NewAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.OperandManager;

/* JADX INFO: loaded from: classes.dex */
public class BcBands extends BandSet {
    private int[] bcByte;
    private int[] bcCaseCount;
    private int[] bcCaseValue;
    private int[] bcClassRef;
    private int[] bcDoubleRef;
    private int[][] bcEscByte;
    private int[] bcEscRef;
    private int[] bcEscRefSize;
    private int[] bcEscSize;
    private int[] bcFieldRef;
    private int[] bcFloatRef;
    private int[] bcIMethodRef;
    private int[] bcInitRef;
    private int[] bcIntRef;
    private int[] bcLabel;
    private int[] bcLocal;
    private int[] bcLongRef;
    private int[] bcMethodRef;
    private int[] bcShort;
    private int[] bcStringRef;
    private int[] bcSuperField;
    private int[] bcSuperMethod;
    private int[] bcThisField;
    private int[] bcThisMethod;
    private byte[][][] methodByteCodePacked;
    private List<Integer> wideByteCodes;

    public BcBands(Segment segment) {
        super(segment);
    }

    private boolean endsWithLoad(int i7) {
        return i7 >= 21 && i7 <= 25;
    }

    private boolean endsWithStore(int i7) {
        return i7 >= 54 && i7 <= 58;
    }

    private boolean startsWithIf(int i7) {
        return (i7 >= 153 && i7 <= 166) || i7 == 198 || i7 == 199;
    }

    public int[] getBcByte() {
        return this.bcByte;
    }

    public int[] getBcCaseCount() {
        return this.bcCaseCount;
    }

    public int[] getBcCaseValue() {
        return this.bcCaseValue;
    }

    public int[] getBcClassRef() {
        return this.bcClassRef;
    }

    public int[] getBcDoubleRef() {
        return this.bcDoubleRef;
    }

    public int[] getBcFieldRef() {
        return this.bcFieldRef;
    }

    public int[] getBcFloatRef() {
        return this.bcFloatRef;
    }

    public int[] getBcIMethodRef() {
        return this.bcIMethodRef;
    }

    public int[] getBcInitRef() {
        return this.bcInitRef;
    }

    public int[] getBcIntRef() {
        return this.bcIntRef;
    }

    public int[] getBcLabel() {
        return this.bcLabel;
    }

    public int[] getBcLocal() {
        return this.bcLocal;
    }

    public int[] getBcLongRef() {
        return this.bcLongRef;
    }

    public int[] getBcMethodRef() {
        return this.bcMethodRef;
    }

    public int[] getBcShort() {
        return this.bcShort;
    }

    public int[] getBcStringRef() {
        return this.bcStringRef;
    }

    public int[] getBcSuperField() {
        return this.bcSuperField;
    }

    public int[] getBcSuperMethod() {
        return this.bcSuperMethod;
    }

    public int[] getBcThisField() {
        return this.bcThisField;
    }

    public int[] getBcThisMethod() {
        return this.bcThisMethod;
    }

    public byte[][][] getMethodByteCodePacked() {
        return this.methodByteCodePacked;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:46:0x0114 A[PHI: r10
      0x0114: PHI (r10v8 int) = (r10v4 int), (r10v7 int), (r10v4 int), (r10v4 int) binds: [B:35:0x00f5, B:61:0x0144, B:38:0x00fe, B:45:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x011b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0156  */
    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x00f2. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:35:0x00f5. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x00f8. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x00fb. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:38:0x00fe. Please report as an issue. */
    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void read(InputStream inputStream) {
        AttributeLayout attributeLayout;
        int i7;
        AttributeLayoutMap attributeDefinitionMap = this.segment.getAttrDefinitionBands().getAttributeDefinitionMap();
        int classCount = this.header.getClassCount();
        long[][] methodFlags = this.segment.getClassBands().getMethodFlags();
        AttributeLayout attributeLayout2 = attributeDefinitionMap.getAttributeLayout(AttributeLayout.ACC_ABSTRACT, 2);
        AttributeLayout attributeLayout3 = attributeDefinitionMap.getAttributeLayout(AttributeLayout.ACC_NATIVE, 2);
        this.methodByteCodePacked = new byte[classCount][][];
        ArrayList arrayList = new ArrayList();
        this.wideByteCodes = new ArrayList();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        while (i11 < classCount) {
            int length = methodFlags[i11].length;
            int i32 = classCount;
            this.methodByteCodePacked[i11] = new byte[length][];
            int i33 = 0;
            while (i33 < length) {
                int i34 = i33;
                long[][] jArr = methodFlags;
                long j = methodFlags[i11][i34];
                if (attributeLayout2.matches(j) || attributeLayout3.matches(j)) {
                    attributeLayout = attributeLayout3;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        byte b10 = (byte) (inputStream.read() & 255);
                        attributeLayout = attributeLayout3;
                        if (b10 != -1) {
                            byteArrayOutputStream.write(b10);
                            attributeLayout3 = attributeLayout;
                        } else {
                            this.methodByteCodePacked[i11][i34] = byteArrayOutputStream.toByteArray();
                            byte[] bArr = this.methodByteCodePacked[i11][i34];
                            int length2 = bArr.length;
                            int length3 = bArr.length;
                            int[] iArr = new int[length3];
                            int i35 = 0;
                            while (i35 < length3) {
                                iArr[i35] = this.methodByteCodePacked[i11][i34][i35] & 255;
                                i35++;
                                length3 = length3;
                            }
                            int i36 = 0;
                            while (true) {
                                byte[] bArr2 = this.methodByteCodePacked[i11][i34];
                                if (i36 < bArr2.length) {
                                    int i37 = bArr2[i36] & 255;
                                    int i38 = i36;
                                    if (i37 != 132) {
                                        if (i37 == 192 || i37 == 193) {
                                            i21++;
                                        } else if (i37 != 196) {
                                            if (i37 != 197) {
                                                if (i37 == 253) {
                                                    i31++;
                                                } else if (i37 != 254) {
                                                    switch (i37) {
                                                        case 16:
                                                            i13++;
                                                            break;
                                                        case 17:
                                                            i14++;
                                                            break;
                                                        case 18:
                                                        case 19:
                                                            i20++;
                                                            break;
                                                        case 20:
                                                            i18++;
                                                            break;
                                                        default:
                                                            switch (i37) {
                                                                case 167:
                                                                case 168:
                                                                    i16++;
                                                                    break;
                                                                case 169:
                                                                    i15++;
                                                                    break;
                                                                case 170:
                                                                    arrayList.add(Boolean.TRUE);
                                                                    i12++;
                                                                    i16++;
                                                                    break;
                                                                case 171:
                                                                    arrayList.add(Boolean.FALSE);
                                                                    i12++;
                                                                    i16++;
                                                                    break;
                                                                default:
                                                                    switch (i37) {
                                                                        case 178:
                                                                        case 179:
                                                                        case 180:
                                                                        case 181:
                                                                            i22++;
                                                                            break;
                                                                        case 182:
                                                                        case 183:
                                                                        case 184:
                                                                            i23++;
                                                                            break;
                                                                        case 185:
                                                                            i24++;
                                                                            break;
                                                                        default:
                                                                            switch (i37) {
                                                                                case 187:
                                                                                case 189:
                                                                                    break;
                                                                                case 188:
                                                                                    i13++;
                                                                                    break;
                                                                                default:
                                                                                    switch (i37) {
                                                                                        case 200:
                                                                                        case 201:
                                                                                            i16++;
                                                                                            break;
                                                                                        case 202:
                                                                                        case 203:
                                                                                        case 204:
                                                                                        case 205:
                                                                                        case 209:
                                                                                        case 210:
                                                                                        case 211:
                                                                                        case 212:
                                                                                            i25++;
                                                                                            break;
                                                                                        case 206:
                                                                                        case 207:
                                                                                        case 208:
                                                                                        case 213:
                                                                                        case 214:
                                                                                        case 215:
                                                                                            i27++;
                                                                                            break;
                                                                                        case 216:
                                                                                        case 217:
                                                                                        case 218:
                                                                                        case 219:
                                                                                        case 223:
                                                                                        case 224:
                                                                                        case 225:
                                                                                        case 226:
                                                                                            i26++;
                                                                                            break;
                                                                                        case 220:
                                                                                        case 221:
                                                                                        case 222:
                                                                                        case 227:
                                                                                        case 228:
                                                                                        case 229:
                                                                                            i28++;
                                                                                            break;
                                                                                        case 230:
                                                                                        case 231:
                                                                                        case 232:
                                                                                            i29++;
                                                                                            break;
                                                                                        case 233:
                                                                                        case 236:
                                                                                            break;
                                                                                        case 234:
                                                                                        case 237:
                                                                                            i17++;
                                                                                            break;
                                                                                        case 235:
                                                                                        case 238:
                                                                                            i10++;
                                                                                            break;
                                                                                        case 239:
                                                                                            i19++;
                                                                                            break;
                                                                                        default:
                                                                                            if (endsWithLoad(i37) || endsWithStore(i37)) {
                                                                                                i15++;
                                                                                            } else if (startsWithIf(i37)) {
                                                                                                i16++;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    i30++;
                                                }
                                                i7 = i38;
                                            } else {
                                                i13++;
                                            }
                                            i21++;
                                        } else {
                                            int i39 = i38 + 1;
                                            int i40 = bArr2[i39] & 255;
                                            i38 = i39;
                                            this.wideByteCodes.add(Integer.valueOf(i40));
                                            if (i40 == 132) {
                                                i15++;
                                                i14++;
                                            } else if (endsWithLoad(i40) || endsWithStore(i40) || i40 == 169) {
                                                i15++;
                                            } else {
                                                this.segment.log(2, "Found unhandled " + ByteCode.getByteCode(i40));
                                            }
                                        }
                                        i36 = i7 + 1;
                                    } else {
                                        i15++;
                                        i13++;
                                    }
                                    i7 = i38;
                                    i36 = i7 + 1;
                                }
                            }
                        }
                    }
                }
                i33 = i34 + 1;
                attributeLayout3 = attributeLayout;
                methodFlags = jArr;
            }
            i11++;
            classCount = i32;
            methodFlags = methodFlags;
        }
        this.bcCaseCount = decodeBandInt("bc_case_count", inputStream, Codec.UNSIGNED5, i12);
        int i41 = 0;
        for (int i42 = 0; i42 < this.bcCaseCount.length; i42++) {
            i41 = ((Boolean) arrayList.get(i42)).booleanValue() ? i41 + 1 : i41 + this.bcCaseCount[i42];
        }
        this.bcCaseValue = decodeBandInt("bc_case_value", inputStream, Codec.DELTA5, i41);
        for (int i43 = 0; i43 < i12; i43++) {
            i16 += this.bcCaseCount[i43];
        }
        BHSDCodec bHSDCodec = Codec.BYTE1;
        this.bcByte = decodeBandInt("bc_byte", inputStream, bHSDCodec, i13);
        BHSDCodec bHSDCodec2 = Codec.DELTA5;
        this.bcShort = decodeBandInt("bc_short", inputStream, bHSDCodec2, i14);
        BHSDCodec bHSDCodec3 = Codec.UNSIGNED5;
        this.bcLocal = decodeBandInt("bc_local", inputStream, bHSDCodec3, i15);
        this.bcLabel = decodeBandInt("bc_label", inputStream, Codec.BRANCH5, i16);
        this.bcIntRef = decodeBandInt("bc_intref", inputStream, bHSDCodec2, i17);
        this.bcFloatRef = decodeBandInt("bc_floatref", inputStream, bHSDCodec2, i10);
        this.bcLongRef = decodeBandInt("bc_longref", inputStream, bHSDCodec2, i18);
        this.bcDoubleRef = decodeBandInt("bc_doubleref", inputStream, bHSDCodec2, i19);
        this.bcStringRef = decodeBandInt("bc_stringref", inputStream, bHSDCodec2, i20);
        this.bcClassRef = decodeBandInt("bc_classref", inputStream, bHSDCodec3, i21);
        this.bcFieldRef = decodeBandInt("bc_fieldref", inputStream, bHSDCodec2, i22);
        this.bcMethodRef = decodeBandInt("bc_methodref", inputStream, bHSDCodec3, i23);
        this.bcIMethodRef = decodeBandInt("bc_imethodref", inputStream, bHSDCodec2, i24);
        this.bcThisField = decodeBandInt("bc_thisfield", inputStream, bHSDCodec3, i25);
        this.bcSuperField = decodeBandInt("bc_superfield", inputStream, bHSDCodec3, i26);
        this.bcThisMethod = decodeBandInt("bc_thismethod", inputStream, bHSDCodec3, i27);
        this.bcSuperMethod = decodeBandInt("bc_supermethod", inputStream, bHSDCodec3, i28);
        this.bcInitRef = decodeBandInt("bc_initref", inputStream, bHSDCodec3, i29);
        int i44 = i31;
        this.bcEscRef = decodeBandInt("bc_escref", inputStream, bHSDCodec3, i44);
        this.bcEscRefSize = decodeBandInt("bc_escrefsize", inputStream, bHSDCodec3, i44);
        int[] iArrDecodeBandInt = decodeBandInt("bc_escsize", inputStream, bHSDCodec3, i30);
        this.bcEscSize = iArrDecodeBandInt;
        this.bcEscByte = decodeBandInt("bc_escbyte", inputStream, bHSDCodec, iArrDecodeBandInt);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x024f  */
    /* JADX WARN: Code duplicated, block: B:65:0x025e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0249 A[SYNTHETIC] */
    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void unpack() {
        ArrayList<Attribute>[][] arrayListArr;
        String[][] strArr;
        AttributeLayout attributeLayout;
        int i7;
        List<Attribute> list;
        BcBands bcBands = this;
        int classCount = bcBands.header.getClassCount();
        long[][] methodFlags = bcBands.segment.getClassBands().getMethodFlags();
        int[] codeMaxNALocals = bcBands.segment.getClassBands().getCodeMaxNALocals();
        int[] codeMaxStack = bcBands.segment.getClassBands().getCodeMaxStack();
        ArrayList<Attribute>[][] methodAttributes = bcBands.segment.getClassBands().getMethodAttributes();
        String[][] methodDescr = bcBands.segment.getClassBands().getMethodDescr();
        AttributeLayoutMap attributeDefinitionMap = bcBands.segment.getAttrDefinitionBands().getAttributeDefinitionMap();
        AttributeLayout attributeLayout2 = attributeDefinitionMap.getAttributeLayout(AttributeLayout.ACC_ABSTRACT, 2);
        AttributeLayout attributeLayout3 = attributeDefinitionMap.getAttributeLayout(AttributeLayout.ACC_NATIVE, 2);
        AttributeLayout attributeLayout4 = attributeDefinitionMap.getAttributeLayout(AttributeLayout.ACC_STATIC, 2);
        int size = bcBands.wideByteCodes.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = bcBands.wideByteCodes.get(i10).intValue();
        }
        OperandManager operandManager = new OperandManager(bcBands.bcCaseCount, bcBands.bcCaseValue, bcBands.bcByte, bcBands.bcShort, bcBands.bcLocal, bcBands.bcLabel, bcBands.bcIntRef, bcBands.bcFloatRef, bcBands.bcLongRef, bcBands.bcDoubleRef, bcBands.bcStringRef, bcBands.bcClassRef, bcBands.bcFieldRef, bcBands.bcMethodRef, bcBands.bcIMethodRef, bcBands.bcThisField, bcBands.bcSuperField, bcBands.bcThisMethod, bcBands.bcSuperMethod, bcBands.bcInitRef, iArr);
        operandManager.setSegment(bcBands.segment);
        ArrayList<List<Attribute>> orderedCodeAttributes = bcBands.segment.getClassBands().getOrderedCodeAttributes();
        int[] codeHandlerCount = bcBands.segment.getClassBands().getCodeHandlerCount();
        int[][] codeHandlerStartP = bcBands.segment.getClassBands().getCodeHandlerStartP();
        int[][] codeHandlerEndPO = bcBands.segment.getClassBands().getCodeHandlerEndPO();
        int[][] codeHandlerCatchPO = bcBands.segment.getClassBands().getCodeHandlerCatchPO();
        int[][] codeHandlerClassRCN = bcBands.segment.getClassBands().getCodeHandlerClassRCN();
        boolean zHasAllCodeFlags = bcBands.segment.getSegmentHeader().getOptions().hasAllCodeFlags();
        boolean[] codeHasAttributes = bcBands.segment.getClassBands().getCodeHasAttributes();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < classCount) {
            int i14 = classCount;
            int length = methodFlags[i11].length;
            int[] iArr2 = codeMaxNALocals;
            int i15 = 0;
            while (i15 < length) {
                int i16 = i15;
                int[] iArr3 = codeMaxStack;
                long j = methodFlags[i11][i16];
                if (attributeLayout2.matches(j) || attributeLayout3.matches(j)) {
                    arrayListArr = methodAttributes;
                    strArr = methodDescr;
                    attributeLayout = attributeLayout4;
                    i7 = i11;
                    i12 = i12;
                    i13 = i13;
                } else {
                    int i17 = i12;
                    int i18 = iArr3[i17];
                    int i19 = iArr2[i17];
                    if (!attributeLayout4.matches(j)) {
                        i19++;
                    }
                    int iCountInvokeInterfaceArgs = SegmentUtils.countInvokeInterfaceArgs(methodDescr[i11][i16]) + i19;
                    String[] cpClass = bcBands.segment.getCpBands().getCpClass();
                    operandManager.setCurrentClass(cpClass[bcBands.segment.getClassBands().getClassThisInts()[i11]]);
                    operandManager.setSuperClass(cpClass[bcBands.segment.getClassBands().getClassSuperInts()[i11]]);
                    ArrayList arrayList = new ArrayList();
                    if (codeHandlerCount != null) {
                        int i20 = 0;
                        while (i20 < codeHandlerCount[i17]) {
                            int i21 = codeHandlerClassRCN[i17][i20] - 1;
                            int i22 = i20;
                            arrayList.add(new ExceptionTableEntry(codeHandlerStartP[i17][i22], codeHandlerEndPO[i17][i22], codeHandlerCatchPO[i17][i22], i21 != -1 ? bcBands.segment.getCpBands().cpClassValue(i21) : null));
                            i20 = i22 + 1;
                            methodAttributes = methodAttributes;
                            methodDescr = methodDescr;
                            attributeLayout4 = attributeLayout4;
                        }
                    }
                    arrayListArr = methodAttributes;
                    strArr = methodDescr;
                    attributeLayout = attributeLayout4;
                    int i23 = i11;
                    i7 = i23;
                    int i24 = i13;
                    CodeAttribute codeAttribute = new CodeAttribute(i18, iCountInvokeInterfaceArgs, bcBands.methodByteCodePacked[i23][i16], bcBands.segment, operandManager, arrayList);
                    ArrayList<Attribute> arrayList2 = arrayListArr[i7][i16];
                    int size2 = arrayList2.size();
                    int i25 = 0;
                    int i26 = 0;
                    while (i26 < size2) {
                        Attribute attribute = arrayList2.get(i26);
                        i26++;
                        Attribute attribute2 = attribute;
                        if (!(attribute2 instanceof NewAttribute) || ((NewAttribute) attribute2).getLayoutIndex() >= 15) {
                            break;
                        } else {
                            i25++;
                        }
                    }
                    arrayList2.add(i25, codeAttribute);
                    codeAttribute.renumber(codeAttribute.byteCodeOffsets);
                    if (zHasAllCodeFlags) {
                        list = orderedCodeAttributes.get(i17);
                    } else {
                        if (codeHasAttributes[i17]) {
                            list = orderedCodeAttributes.get(i24);
                            i13 = i24 + 1;
                        } else {
                            list = Collections.EMPTY_LIST;
                        }
                        for (Attribute attribute3 : list) {
                            codeAttribute.addAttribute(attribute3);
                            if (attribute3.hasBCIRenumbering()) {
                                ((BCIRenumberedAttribute) attribute3).renumber(codeAttribute.byteCodeOffsets);
                            }
                        }
                        i12 = i17 + 1;
                    }
                    i13 = i24;
                    while (r0.hasNext()) {
                        codeAttribute.addAttribute(attribute3);
                        if (attribute3.hasBCIRenumbering()) {
                            ((BCIRenumberedAttribute) attribute3).renumber(codeAttribute.byteCodeOffsets);
                        }
                    }
                    i12 = i17 + 1;
                }
                i15 = i16 + 1;
                bcBands = this;
                i11 = i7;
                codeMaxStack = iArr3;
                length = length;
                methodAttributes = arrayListArr;
                methodDescr = strArr;
                attributeLayout4 = attributeLayout;
            }
            i11++;
            bcBands = this;
            classCount = i14;
            codeMaxNALocals = iArr2;
            codeMaxStack = codeMaxStack;
        }
    }
}
