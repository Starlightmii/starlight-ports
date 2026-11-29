package org.apache.commons.compress.harmony.unpack200;

import com.heytap.msp.push.mode.ErrorCode;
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

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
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

    private boolean endsWithLoad(int i) {
        return i >= 21 && i <= 25;
    }

    private boolean endsWithStore(int i) {
        return i >= 54 && i <= 58;
    }

    private boolean startsWithIf(int i) {
        return (i >= 153 && i <= 166) || i == 198 || i == 199;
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
        int i;
        AttributeLayoutMap attributeDefinitionMap = this.segment.getAttrDefinitionBands().getAttributeDefinitionMap();
        int classCount = this.header.getClassCount();
        long[][] methodFlags = this.segment.getClassBands().getMethodFlags();
        AttributeLayout attributeLayout2 = attributeDefinitionMap.getAttributeLayout(AttributeLayout.ACC_ABSTRACT, 2);
        AttributeLayout attributeLayout3 = attributeDefinitionMap.getAttributeLayout(AttributeLayout.ACC_NATIVE, 2);
        this.methodByteCodePacked = new byte[classCount][][];
        ArrayList arrayList = new ArrayList();
        this.wideByteCodes = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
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
        while (i3 < classCount) {
            int length = methodFlags[i3].length;
            int i24 = classCount;
            this.methodByteCodePacked[i3] = new byte[length][];
            int i25 = 0;
            while (i25 < length) {
                int i26 = i25;
                long[][] jArr = methodFlags;
                long j = methodFlags[i3][i26];
                if (attributeLayout2.matches(j) || attributeLayout3.matches(j)) {
                    attributeLayout = attributeLayout3;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        byte b = (byte) (inputStream.read() & 255);
                        attributeLayout = attributeLayout3;
                        if (b != -1) {
                            byteArrayOutputStream.write(b);
                            attributeLayout3 = attributeLayout;
                        } else {
                            this.methodByteCodePacked[i3][i26] = byteArrayOutputStream.toByteArray();
                            byte[] bArr = this.methodByteCodePacked[i3][i26];
                            int length2 = bArr.length;
                            int length3 = bArr.length;
                            int[] iArr = new int[length3];
                            int i27 = 0;
                            while (i27 < length3) {
                                iArr[i27] = this.methodByteCodePacked[i3][i26][i27] & 255;
                                i27++;
                                length3 = length3;
                            }
                            int i28 = 0;
                            while (true) {
                                byte[] bArr2 = this.methodByteCodePacked[i3][i26];
                                if (i28 < bArr2.length) {
                                    int i29 = bArr2[i28] & 255;
                                    int i30 = i28;
                                    if (i29 != 132) {
                                        if (i29 == 192 || i29 == 193) {
                                            i13++;
                                        } else if (i29 != 196) {
                                            if (i29 != 197) {
                                                if (i29 == 253) {
                                                    i23++;
                                                } else if (i29 != 254) {
                                                    switch (i29) {
                                                        case 16:
                                                            i5++;
                                                            break;
                                                        case ErrorCode.MISSING_SIGNATURE /* 17 */:
                                                            i6++;
                                                            break;
                                                        case ErrorCode.MISSING_TIMESTAMP /* 18 */:
                                                        case ErrorCode.INVALID_TIMESTAMP /* 19 */:
                                                            i12++;
                                                            break;
                                                        case ErrorCode.INVALID_METHOD /* 20 */:
                                                            i10++;
                                                            break;
                                                        default:
                                                            switch (i29) {
                                                                case 167:
                                                                case 168:
                                                                    i8++;
                                                                    break;
                                                                case 169:
                                                                    i7++;
                                                                    break;
                                                                case 170:
                                                                    arrayList.add(Boolean.TRUE);
                                                                    i4++;
                                                                    i8++;
                                                                    break;
                                                                case 171:
                                                                    arrayList.add(Boolean.FALSE);
                                                                    i4++;
                                                                    i8++;
                                                                    break;
                                                                default:
                                                                    switch (i29) {
                                                                        case 178:
                                                                        case 179:
                                                                        case 180:
                                                                        case 181:
                                                                            i14++;
                                                                            break;
                                                                        case 182:
                                                                        case 183:
                                                                        case 184:
                                                                            i15++;
                                                                            break;
                                                                        case 185:
                                                                            i16++;
                                                                            break;
                                                                        default:
                                                                            switch (i29) {
                                                                                case 187:
                                                                                case 189:
                                                                                    break;
                                                                                case 188:
                                                                                    i5++;
                                                                                    break;
                                                                                default:
                                                                                    switch (i29) {
                                                                                        case 200:
                                                                                        case 201:
                                                                                            i8++;
                                                                                            break;
                                                                                        case 202:
                                                                                        case 203:
                                                                                        case 204:
                                                                                        case 205:
                                                                                        case 209:
                                                                                        case 210:
                                                                                        case 211:
                                                                                        case 212:
                                                                                            i17++;
                                                                                            break;
                                                                                        case 206:
                                                                                        case 207:
                                                                                        case 208:
                                                                                        case 213:
                                                                                        case 214:
                                                                                        case 215:
                                                                                            i19++;
                                                                                            break;
                                                                                        case 216:
                                                                                        case 217:
                                                                                        case 218:
                                                                                        case 219:
                                                                                        case 223:
                                                                                        case 224:
                                                                                        case 225:
                                                                                        case 226:
                                                                                            i18++;
                                                                                            break;
                                                                                        case 220:
                                                                                        case 221:
                                                                                        case 222:
                                                                                        case 227:
                                                                                        case 228:
                                                                                        case 229:
                                                                                            i20++;
                                                                                            break;
                                                                                        case 230:
                                                                                        case 231:
                                                                                        case 232:
                                                                                            i21++;
                                                                                            break;
                                                                                        case 233:
                                                                                        case 236:
                                                                                            break;
                                                                                        case 234:
                                                                                        case 237:
                                                                                            i9++;
                                                                                            break;
                                                                                        case 235:
                                                                                        case 238:
                                                                                            i2++;
                                                                                            break;
                                                                                        case 239:
                                                                                            i11++;
                                                                                            break;
                                                                                        default:
                                                                                            if (endsWithLoad(i29) || endsWithStore(i29)) {
                                                                                                i7++;
                                                                                            } else if (startsWithIf(i29)) {
                                                                                                i8++;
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
                                                    i22++;
                                                }
                                                i = i30;
                                            } else {
                                                i5++;
                                            }
                                            i13++;
                                        } else {
                                            int i31 = i30 + 1;
                                            int i32 = bArr2[i31] & 255;
                                            i30 = i31;
                                            this.wideByteCodes.add(Integer.valueOf(i32));
                                            if (i32 == 132) {
                                                i7++;
                                                i6++;
                                            } else if (endsWithLoad(i32) || endsWithStore(i32) || i32 == 169) {
                                                i7++;
                                            } else {
                                                this.segment.log(2, "Found unhandled " + ByteCode.getByteCode(i32));
                                            }
                                        }
                                        i28 = i + 1;
                                    } else {
                                        i7++;
                                        i5++;
                                    }
                                    i = i30;
                                    i28 = i + 1;
                                }
                            }
                        }
                    }
                }
                i25 = i26 + 1;
                attributeLayout3 = attributeLayout;
                methodFlags = jArr;
            }
            i3++;
            classCount = i24;
            methodFlags = methodFlags;
        }
        this.bcCaseCount = decodeBandInt("bc_case_count", inputStream, Codec.UNSIGNED5, i4);
        int i33 = 0;
        for (int i34 = 0; i34 < this.bcCaseCount.length; i34++) {
            i33 = ((Boolean) arrayList.get(i34)).booleanValue() ? i33 + 1 : i33 + this.bcCaseCount[i34];
        }
        this.bcCaseValue = decodeBandInt("bc_case_value", inputStream, Codec.DELTA5, i33);
        for (int i35 = 0; i35 < i4; i35++) {
            i8 += this.bcCaseCount[i35];
        }
        BHSDCodec bHSDCodec = Codec.BYTE1;
        this.bcByte = decodeBandInt("bc_byte", inputStream, bHSDCodec, i5);
        BHSDCodec bHSDCodec2 = Codec.DELTA5;
        this.bcShort = decodeBandInt("bc_short", inputStream, bHSDCodec2, i6);
        BHSDCodec bHSDCodec3 = Codec.UNSIGNED5;
        this.bcLocal = decodeBandInt("bc_local", inputStream, bHSDCodec3, i7);
        this.bcLabel = decodeBandInt("bc_label", inputStream, Codec.BRANCH5, i8);
        this.bcIntRef = decodeBandInt("bc_intref", inputStream, bHSDCodec2, i9);
        this.bcFloatRef = decodeBandInt("bc_floatref", inputStream, bHSDCodec2, i2);
        this.bcLongRef = decodeBandInt("bc_longref", inputStream, bHSDCodec2, i10);
        this.bcDoubleRef = decodeBandInt("bc_doubleref", inputStream, bHSDCodec2, i11);
        this.bcStringRef = decodeBandInt("bc_stringref", inputStream, bHSDCodec2, i12);
        this.bcClassRef = decodeBandInt("bc_classref", inputStream, bHSDCodec3, i13);
        this.bcFieldRef = decodeBandInt("bc_fieldref", inputStream, bHSDCodec2, i14);
        this.bcMethodRef = decodeBandInt("bc_methodref", inputStream, bHSDCodec3, i15);
        this.bcIMethodRef = decodeBandInt("bc_imethodref", inputStream, bHSDCodec2, i16);
        this.bcThisField = decodeBandInt("bc_thisfield", inputStream, bHSDCodec3, i17);
        this.bcSuperField = decodeBandInt("bc_superfield", inputStream, bHSDCodec3, i18);
        this.bcThisMethod = decodeBandInt("bc_thismethod", inputStream, bHSDCodec3, i19);
        this.bcSuperMethod = decodeBandInt("bc_supermethod", inputStream, bHSDCodec3, i20);
        this.bcInitRef = decodeBandInt("bc_initref", inputStream, bHSDCodec3, i21);
        int i36 = i23;
        this.bcEscRef = decodeBandInt("bc_escref", inputStream, bHSDCodec3, i36);
        this.bcEscRefSize = decodeBandInt("bc_escrefsize", inputStream, bHSDCodec3, i36);
        int[] iArrDecodeBandInt = decodeBandInt("bc_escsize", inputStream, bHSDCodec3, i22);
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
        int i;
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
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = bcBands.wideByteCodes.get(i2).intValue();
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
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < classCount) {
            int i6 = classCount;
            int length = methodFlags[i3].length;
            int[] iArr2 = codeMaxNALocals;
            int i7 = 0;
            while (i7 < length) {
                int i8 = i7;
                int[] iArr3 = codeMaxStack;
                long j = methodFlags[i3][i8];
                if (attributeLayout2.matches(j) || attributeLayout3.matches(j)) {
                    arrayListArr = methodAttributes;
                    strArr = methodDescr;
                    attributeLayout = attributeLayout4;
                    i = i3;
                    i4 = i4;
                    i5 = i5;
                } else {
                    int i9 = i4;
                    int i10 = iArr3[i9];
                    int i11 = iArr2[i9];
                    if (!attributeLayout4.matches(j)) {
                        i11++;
                    }
                    int iCountInvokeInterfaceArgs = SegmentUtils.countInvokeInterfaceArgs(methodDescr[i3][i8]) + i11;
                    String[] cpClass = bcBands.segment.getCpBands().getCpClass();
                    operandManager.setCurrentClass(cpClass[bcBands.segment.getClassBands().getClassThisInts()[i3]]);
                    operandManager.setSuperClass(cpClass[bcBands.segment.getClassBands().getClassSuperInts()[i3]]);
                    ArrayList arrayList = new ArrayList();
                    if (codeHandlerCount != null) {
                        int i12 = 0;
                        while (i12 < codeHandlerCount[i9]) {
                            int i13 = codeHandlerClassRCN[i9][i12] - 1;
                            int i14 = i12;
                            arrayList.add(new ExceptionTableEntry(codeHandlerStartP[i9][i14], codeHandlerEndPO[i9][i14], codeHandlerCatchPO[i9][i14], i13 != -1 ? bcBands.segment.getCpBands().cpClassValue(i13) : null));
                            i12 = i14 + 1;
                            methodAttributes = methodAttributes;
                            methodDescr = methodDescr;
                            attributeLayout4 = attributeLayout4;
                        }
                    }
                    arrayListArr = methodAttributes;
                    strArr = methodDescr;
                    attributeLayout = attributeLayout4;
                    int i15 = i3;
                    i = i15;
                    int i16 = i5;
                    CodeAttribute codeAttribute = new CodeAttribute(i10, iCountInvokeInterfaceArgs, bcBands.methodByteCodePacked[i15][i8], bcBands.segment, operandManager, arrayList);
                    ArrayList<Attribute> arrayList2 = arrayListArr[i][i8];
                    int size2 = arrayList2.size();
                    int i17 = 0;
                    int i18 = 0;
                    while (i18 < size2) {
                        Attribute attribute = arrayList2.get(i18);
                        i18++;
                        Attribute attribute2 = attribute;
                        if (!(attribute2 instanceof NewAttribute) || ((NewAttribute) attribute2).getLayoutIndex() >= 15) {
                            break;
                        } else {
                            i17++;
                        }
                    }
                    arrayList2.add(i17, codeAttribute);
                    codeAttribute.renumber(codeAttribute.byteCodeOffsets);
                    if (zHasAllCodeFlags) {
                        list = orderedCodeAttributes.get(i9);
                    } else {
                        if (codeHasAttributes[i9]) {
                            list = orderedCodeAttributes.get(i16);
                            i5 = i16 + 1;
                        } else {
                            list = Collections.EMPTY_LIST;
                        }
                        for (Attribute attribute3 : list) {
                            codeAttribute.addAttribute(attribute3);
                            if (attribute3.hasBCIRenumbering()) {
                                ((BCIRenumberedAttribute) attribute3).renumber(codeAttribute.byteCodeOffsets);
                            }
                        }
                        i4 = i9 + 1;
                    }
                    i5 = i16;
                    while (r0.hasNext()) {
                        codeAttribute.addAttribute(attribute3);
                        if (attribute3.hasBCIRenumbering()) {
                            ((BCIRenumberedAttribute) attribute3).renumber(codeAttribute.byteCodeOffsets);
                        }
                    }
                    i4 = i9 + 1;
                }
                i7 = i8 + 1;
                bcBands = this;
                i3 = i;
                codeMaxStack = iArr3;
                length = length;
                methodAttributes = arrayListArr;
                methodDescr = strArr;
                attributeLayout4 = attributeLayout;
            }
            i3++;
            bcBands = this;
            classCount = i6;
            codeMaxNALocals = iArr2;
            codeMaxStack = codeMaxStack;
        }
    }
}
