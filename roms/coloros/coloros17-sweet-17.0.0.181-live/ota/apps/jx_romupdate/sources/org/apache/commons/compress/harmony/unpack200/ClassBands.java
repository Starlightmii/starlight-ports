package org.apache.commons.compress.harmony.unpack200;

import defpackage.a9;
import defpackage.g4;
import defpackage.k3;
import defpackage.t6;
import defpackage.x3;
import defpackage.y4;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.compress.harmony.pack200.BHSDCodec;
import org.apache.commons.compress.harmony.pack200.Codec;
import org.apache.commons.compress.harmony.unpack200.bytecode.Attribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPClass;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPUTF8;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantValueAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.DeprecatedAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.EnclosingMethodAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.ExceptionsAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.LineNumberTableAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.LocalVariableTableAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.LocalVariableTypeTableAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.SignatureAttribute;
import org.apache.commons.compress.harmony.unpack200.bytecode.SourceFileAttribute;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ClassBands extends BandSet {
    private final AttributeLayoutMap attrMap;
    private long[] classAccessFlags;
    private ArrayList<Attribute>[] classAttributes;
    private final int classCount;
    private int[] classFieldCount;
    private long[] classFlags;
    private int[][] classInterfacesInts;
    private int[] classMethodCount;
    private int[] classSuperInts;
    private String[] classThis;
    private int[] classThisInts;
    private int[] classVersionMajor;
    private int[] classVersionMinor;
    private List<Attribute>[] codeAttributes;
    private int[][] codeHandlerCatchPO;
    private int[][] codeHandlerClassRCN;
    private int[] codeHandlerCount;
    private int[][] codeHandlerEndPO;
    private int[][] codeHandlerStartP;
    private boolean[] codeHasAttributes;
    private int[] codeMaxNALocals;
    private int[] codeMaxStack;
    private final CpBands cpBands;
    private long[][] fieldAccessFlags;
    private ArrayList<Attribute>[][] fieldAttributes;
    private String[][] fieldDescr;
    private int[][] fieldDescrInts;
    private long[][] fieldFlags;
    private IcTuple[][] icLocal;
    private long[][] methodAccessFlags;
    private int[] methodAttrCalls;
    private ArrayList<Attribute>[][] methodAttributes;
    private String[][] methodDescr;
    private int[][] methodDescrInts;
    private long[][] methodFlags;
    private final SegmentOptions options;

    public ClassBands(Segment segment) {
        super(segment);
        this.attrMap = segment.getAttrDefinitionBands().getAttributeDefinitionMap();
        this.cpBands = segment.getCpBands();
        this.classCount = this.header.getClassCount();
        this.options = this.header.getOptions();
    }

    private int getCallCount(int[][] iArr, long[][] jArr, int i) {
        int iNumBackwardsCallables = 0;
        for (int[] iArr2 : iArr) {
            for (int i2 : iArr2) {
                iNumBackwardsCallables += this.attrMap.getAttributeLayout(i2, i).numBackwardsCallables();
            }
        }
        int i3 = 0;
        for (long[] jArr2 : jArr) {
            for (long j : jArr2) {
                i3 = (int) (j | ((long) i3));
            }
        }
        for (int i4 = 0; i4 < 26; i4++) {
            if (((1 << i4) & i3) != 0) {
                iNumBackwardsCallables = this.attrMap.getAttributeLayout(i4, i).numBackwardsCallables() + iNumBackwardsCallables;
            }
        }
        return iNumBackwardsCallables;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ArrayList lambda$parseClassAttrBands$0(int i) {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$parseCodeBands$1(int i) {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$parseMethodMetadataBands$2(AttributeLayout[] attributeLayoutArr, int i) {
        return SegmentUtils.countMatches(this.methodFlags, attributeLayoutArr[i]);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x01aa  */
    private void parseClassAttrBands(InputStream inputStream) throws IOException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String c2;
        String n;
        int i6;
        int i7;
        ClassBands classBands = this;
        String[] cpUTF8 = classBands.cpBands.getCpUTF8();
        String[] cpClass = classBands.cpBands.getCpClass();
        ArrayList<Attribute>[] arrayListArr = new ArrayList[classBands.classCount];
        classBands.classAttributes = arrayListArr;
        Arrays.setAll(arrayListArr, new y4(1));
        int i8 = classBands.classCount;
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        InputStream inputStream2 = inputStream;
        long[] flags = classBands.parseFlags("class_flags", inputStream2, i8, bHSDCodec, classBands.options.hasClassFlagsHi());
        classBands.classFlags = flags;
        int[] iArrDecodeBandInt = classBands.decodeBandInt("class_attr_calls", inputStream2, bHSDCodec, classBands.getCallCount(classBands.decodeBandInt("class_attr_indexes", inputStream2, bHSDCodec, classBands.decodeBandInt("class_attr_count", inputStream2, bHSDCodec, SegmentUtils.countBit16(flags))), new long[][]{classBands.classFlags}, 0));
        AttributeLayout attributeLayout = classBands.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_DEPRECATED, 0);
        AttributeLayout attributeLayout2 = classBands.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_SOURCE_FILE, 0);
        int[] iArrDecodeBandInt2 = classBands.decodeBandInt("class_SourceFile_RUN", inputStream2, bHSDCodec, SegmentUtils.countMatches(classBands.classFlags, attributeLayout2));
        AttributeLayout attributeLayout3 = classBands.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_ENCLOSING_METHOD, 0);
        int iCountMatches = SegmentUtils.countMatches(classBands.classFlags, attributeLayout3);
        int[] iArrDecodeBandInt3 = classBands.decodeBandInt("class_EnclosingMethod_RC", inputStream2, bHSDCodec, iCountMatches);
        int[] iArrDecodeBandInt4 = classBands.decodeBandInt("class_EnclosingMethod_RDN", inputStream2, bHSDCodec, iCountMatches);
        AttributeLayout attributeLayout4 = classBands.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_SIGNATURE, 0);
        boolean z = true;
        int[] iArrDecodeBandInt5 = classBands.decodeBandInt("class_Signature_RS", inputStream2, bHSDCodec, SegmentUtils.countMatches(classBands.classFlags, attributeLayout4));
        int classMetadataBands = classBands.parseClassMetadataBands(inputStream2, iArrDecodeBandInt);
        AttributeLayout attributeLayout5 = classBands.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_INNER_CLASSES, 0);
        int[] iArrDecodeBandInt6 = classBands.decodeBandInt("class_InnerClasses_N", inputStream2, bHSDCodec, SegmentUtils.countMatches(classBands.classFlags, attributeLayout5));
        int[][] iArrDecodeBandInt7 = classBands.decodeBandInt("class_InnerClasses_RC", inputStream2, bHSDCodec, iArrDecodeBandInt6);
        int[][] iArrDecodeBandInt8 = classBands.decodeBandInt("class_InnerClasses_F", inputStream2, bHSDCodec, iArrDecodeBandInt6);
        int length = iArrDecodeBandInt8.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            int i11 = i9;
            int[] iArr = iArrDecodeBandInt8[i11];
            int i12 = length;
            for (int i13 : iArr) {
                if (i13 != 0) {
                    i10++;
                }
            }
            i9 = i11 + 1;
            length = i12;
        }
        BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
        int[] iArrDecodeBandInt9 = classBands.decodeBandInt("class_InnerClasses_outer_RCN", inputStream2, bHSDCodec2, i10);
        int[] iArrDecodeBandInt10 = classBands.decodeBandInt("class_InnerClasses_name_RUN", inputStream2, bHSDCodec2, i10);
        AttributeLayout attributeLayout6 = classBands.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_CLASS_FILE_VERSION, 0);
        int iCountMatches2 = SegmentUtils.countMatches(classBands.classFlags, attributeLayout6);
        int[] iArrDecodeBandInt11 = classBands.decodeBandInt("class_file_version_minor_H", inputStream2, bHSDCodec2, iCountMatches2);
        int[] iArrDecodeBandInt12 = classBands.decodeBandInt("class_file_version_major_H", inputStream2, bHSDCodec2, iCountMatches2);
        if (iCountMatches2 > 0) {
            int i14 = classBands.classCount;
            classBands.classVersionMajor = new int[i14];
            classBands.classVersionMinor = new int[i14];
        }
        int defaultClassMajorVersion = classBands.header.getDefaultClassMajorVersion();
        int defaultClassMinorVersion = classBands.header.getDefaultClassMinorVersion();
        int i15 = classBands.options.hasClassFlagsHi() ? 62 : 31;
        int i16 = i15 + 1;
        AttributeLayout[] attributeLayoutArr = new AttributeLayout[i16];
        int[] iArr2 = new int[i16];
        List[] listArr = new List[i16];
        int i17 = 0;
        while (i17 < i15) {
            int i18 = i15;
            int[] iArr3 = iArrDecodeBandInt2;
            AttributeLayout attributeLayout7 = classBands.attrMap.getAttributeLayout(i17, 0);
            if (attributeLayout7 != null && !attributeLayout7.isDefaultLayout()) {
                attributeLayoutArr[i17] = attributeLayout7;
                iArr2[i17] = SegmentUtils.countMatches(classBands.classFlags, attributeLayout7);
            }
            i17++;
            i15 = i18;
            iArrDecodeBandInt2 = iArr3;
        }
        int[] iArr4 = iArrDecodeBandInt2;
        int i19 = 0;
        while (i19 < i16) {
            if (iArr2[i19] > 0) {
                NewAttributeBands attributeBands = classBands.attrMap.getAttributeBands(attributeLayoutArr[i19]);
                listArr[i19] = attributeBands.parseAttributes(inputStream2, iArr2[i19]);
                int iNumBackwardsCallables = attributeLayoutArr[i19].numBackwardsCallables();
                if (iNumBackwardsCallables > 0) {
                    int[] iArr5 = new int[iNumBackwardsCallables];
                    System.arraycopy(iArrDecodeBandInt, classMetadataBands, iArr5, 0, iNumBackwardsCallables);
                    attributeBands.setBackwardsCalls(iArr5);
                    classMetadataBands += iNumBackwardsCallables;
                }
            }
            i19++;
            inputStream2 = inputStream;
        }
        classBands.icLocal = new IcTuple[classBands.classCount][];
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        while (i23 < classBands.classCount) {
            int i27 = i21;
            long j = classBands.classFlags[i23];
            if (attributeLayout.matches(j)) {
                classBands.classAttributes[i23].add(new DeprecatedAttribute());
            }
            if (attributeLayout2.matches(j)) {
                ClassFileEntry value = attributeLayout2.getValue(iArr4[i20], classBands.cpBands.getConstantPool());
                if (value == null) {
                    String str = classBands.classThis[i23];
                    String strSubstring = str.substring(str.lastIndexOf(47) + 1);
                    String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(46) + 1);
                    char[] charArray = strSubstring2.toCharArray();
                    int i28 = 0;
                    while (true) {
                        if (i28 >= charArray.length) {
                            i28 = -1;
                            break;
                        }
                        char[] cArr = charArray;
                        if (charArray[i28] <= '-') {
                            break;
                        }
                        i28++;
                        charArray = cArr;
                    }
                    if (i28 > -1) {
                        strSubstring2 = strSubstring2.substring(0, i28);
                    }
                    value = classBands.cpBands.cpUTF8Value(strSubstring2.concat(".java"), z);
                }
                classBands.classAttributes[i23].add(new SourceFileAttribute((CPUTF8) value));
                i = i20 + 1;
            } else {
                i23 = i23;
                i = i20;
            }
            if (attributeLayout3.matches(j)) {
                CPClass cPClassCpClassValue = classBands.cpBands.cpClassValue(iArrDecodeBandInt3[i27]);
                int i29 = iArrDecodeBandInt4[i27];
                classBands.classAttributes[i23].add(new EnclosingMethodAttribute(cPClassCpClassValue, i29 != 0 ? classBands.cpBands.cpNameAndTypeValue(i29 - 1) : null));
                i27++;
            }
            if (attributeLayout4.matches(j)) {
                classBands.classAttributes[i23].add(new SignatureAttribute((CPUTF8) attributeLayout4.getValue(iArrDecodeBandInt5[i22], classBands.cpBands.getConstantPool())));
                i2 = i22 + 1;
            } else {
                i2 = i22;
            }
            if (attributeLayout5.matches(j)) {
                classBands.icLocal[i23] = new IcTuple[iArrDecodeBandInt6[i24]];
                int i30 = 0;
                while (i30 < classBands.icLocal[i23].length) {
                    int i31 = iArrDecodeBandInt7[i24][i30];
                    String str2 = cpClass[i31];
                    int f = iArrDecodeBandInt8[i24][i30];
                    if (f != 0) {
                        int i32 = iArrDecodeBandInt9[i26];
                        int i33 = iArrDecodeBandInt10[i26];
                        i26++;
                        i6 = i32;
                        i7 = i33;
                        c2 = cpClass[i32];
                        n = cpUTF8[i33];
                        i4 = i2;
                    } else {
                        i4 = i2;
                        IcTuple[] icTuples = classBands.segment.getIcBands().getIcTuples();
                        int length2 = icTuples.length;
                        int i34 = 0;
                        while (true) {
                            if (i34 >= length2) {
                                i5 = f;
                                c2 = null;
                                n = null;
                                i6 = -1;
                                i7 = -1;
                                break;
                            }
                            IcTuple icTuple = icTuples[i34];
                            int i35 = i34;
                            if (icTuple.getC().equals(str2)) {
                                f = icTuple.getF();
                                c2 = icTuple.getC2();
                                n = icTuple.getN();
                                i6 = -1;
                                i7 = -1;
                            } else {
                                i34 = i35 + 1;
                            }
                        }
                        int i36 = i30;
                        classBands.icLocal[i23][i36] = new IcTuple(str2, i5, c2, n, i31, i6, i7, i36);
                        i30 = i36 + 1;
                        i2 = i4;
                    }
                    i5 = f;
                    int i37 = i30;
                    classBands.icLocal[i23][i37] = new IcTuple(str2, i5, c2, n, i31, i6, i7, i37);
                    i30 = i37 + 1;
                    i2 = i4;
                }
                i3 = i2;
                i24++;
            } else {
                i3 = i2;
            }
            AttributeLayout attributeLayout8 = attributeLayout6;
            boolean zMatches = attributeLayout8.matches(j);
            int[] iArr6 = classBands.classVersionMajor;
            if (zMatches) {
                iArr6[i23] = iArrDecodeBandInt12[i25];
                classBands.classVersionMinor[i23] = iArrDecodeBandInt11[i25];
                i25++;
            } else if (iArr6 != null) {
                iArr6[i23] = defaultClassMajorVersion;
                classBands.classVersionMinor[i23] = defaultClassMinorVersion;
            }
            int i38 = 0;
            while (i38 < i16) {
                AttributeLayout attributeLayout9 = attributeLayoutArr[i38];
                if (attributeLayout9 != null && attributeLayout9.matches(j)) {
                    classBands.classAttributes[i23].add((Attribute) listArr[i38].get(0));
                    listArr[i38].remove(0);
                }
                i38++;
                classBands = this;
            }
            i23++;
            z = true;
            classBands = this;
            attributeLayout6 = attributeLayout8;
            i21 = i27;
            attributeLayout = attributeLayout;
            i22 = i3;
            i20 = i;
        }
    }

    private int parseClassMetadataBands(InputStream inputStream, int[] iArr) {
        int i;
        String[] strArr = {"RVA", "RIA"};
        int i2 = 0;
        AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_VISIBLE_ANNOTATIONS, 0);
        AttributeLayout attributeLayout2 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_INVISIBLE_ANNOTATIONS, 0);
        int iCountMatches = SegmentUtils.countMatches(this.classFlags, attributeLayout);
        int iCountMatches2 = SegmentUtils.countMatches(this.classFlags, attributeLayout2);
        int[] iArr2 = {iCountMatches, iCountMatches2};
        int[] iArr3 = {0, 0};
        if (iCountMatches > 0) {
            iArr3[0] = iArr[0];
            if (iCountMatches2 > 0) {
                iArr3[1] = iArr[1];
                i = 2;
            } else {
                i = 1;
            }
        } else if (iCountMatches2 > 0) {
            iArr3[1] = iArr[0];
            i = 1;
        } else {
            i = 0;
        }
        MetadataBandGroup[] metadata = parseMetadata(inputStream, strArr, iArr2, iArr3, "class");
        List<Attribute> attributes = metadata[0].getAttributes();
        List<Attribute> attributes2 = metadata[1].getAttributes();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            long[] jArr = this.classFlags;
            if (i2 >= jArr.length) {
                return i;
            }
            if (attributeLayout.matches(jArr[i2])) {
                this.classAttributes[i2].add(attributes.get(i3));
                i3++;
            }
            if (attributeLayout2.matches(this.classFlags[i2])) {
                this.classAttributes[i2].add(attributes2.get(i4));
                i4++;
            }
            i2++;
        }
    }

    private void parseCodeAttrBands(InputStream inputStream, int i) throws IOException {
        int i2;
        long[] jArr;
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        InputStream inputStream2 = inputStream;
        long[] flags = parseFlags("code_flags", inputStream2, i, bHSDCodec, this.segment.getSegmentHeader().getOptions().hasCodeFlagsHi());
        int iNumBackwardsCallables = 0;
        for (int[] iArr : decodeBandInt("code_attr_indexes", inputStream2, bHSDCodec, decodeBandInt("code_attr_count", inputStream2, bHSDCodec, SegmentUtils.countBit16(flags)))) {
            for (int i3 : iArr) {
                iNumBackwardsCallables += this.attrMap.getAttributeLayout(i3, 3).numBackwardsCallables();
            }
        }
        BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
        int[] iArrDecodeBandInt = decodeBandInt("code_attr_calls", inputStream2, bHSDCodec2, iNumBackwardsCallables);
        AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_LINE_NUMBER_TABLE, 3);
        int[] iArrDecodeBandInt2 = decodeBandInt("code_LineNumberTable_N", inputStream2, bHSDCodec2, SegmentUtils.countMatches(flags, attributeLayout));
        BHSDCodec bHSDCodec3 = Codec.BCI5;
        int[][] iArrDecodeBandInt3 = decodeBandInt("code_LineNumberTable_bci_P", inputStream2, bHSDCodec3, iArrDecodeBandInt2);
        int[][] iArrDecodeBandInt4 = decodeBandInt("code_LineNumberTable_line", inputStream2, bHSDCodec2, iArrDecodeBandInt2);
        AttributeLayout attributeLayout2 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_LOCAL_VARIABLE_TABLE, 3);
        AttributeLayout attributeLayout3 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_LOCAL_VARIABLE_TYPE_TABLE, 3);
        int[] iArrDecodeBandInt5 = decodeBandInt("code_LocalVariableTable_N", inputStream2, bHSDCodec2, SegmentUtils.countMatches(flags, attributeLayout2));
        int[][] iArrDecodeBandInt6 = decodeBandInt("code_LocalVariableTable_bci_P", inputStream2, bHSDCodec3, iArrDecodeBandInt5);
        BHSDCodec bHSDCodec4 = Codec.BRANCH5;
        int[][] iArrDecodeBandInt7 = decodeBandInt("code_LocalVariableTable_span_O", inputStream2, bHSDCodec4, iArrDecodeBandInt5);
        CPUTF8[][] cPUTF8References = parseCPUTF8References("code_LocalVariableTable_name_RU", inputStream2, bHSDCodec2, iArrDecodeBandInt5);
        CPUTF8[][] cPSignatureReferences = parseCPSignatureReferences("code_LocalVariableTable_type_RS", inputStream2, bHSDCodec2, iArrDecodeBandInt5);
        int[][] iArrDecodeBandInt8 = decodeBandInt("code_LocalVariableTable_slot", inputStream2, bHSDCodec2, iArrDecodeBandInt5);
        int[] iArrDecodeBandInt9 = decodeBandInt("code_LocalVariableTypeTable_N", inputStream2, bHSDCodec2, SegmentUtils.countMatches(flags, attributeLayout3));
        int[][] iArrDecodeBandInt10 = decodeBandInt("code_LocalVariableTypeTable_bci_P", inputStream2, bHSDCodec3, iArrDecodeBandInt9);
        int[][] iArrDecodeBandInt11 = decodeBandInt("code_LocalVariableTypeTable_span_O", inputStream2, bHSDCodec4, iArrDecodeBandInt9);
        CPUTF8[][] cPUTF8References2 = parseCPUTF8References("code_LocalVariableTypeTable_name_RU", inputStream2, bHSDCodec2, iArrDecodeBandInt9);
        CPUTF8[][] cPSignatureReferences2 = parseCPSignatureReferences("code_LocalVariableTypeTable_type_RS", inputStream2, bHSDCodec2, iArrDecodeBandInt9);
        int[][] iArrDecodeBandInt12 = decodeBandInt("code_LocalVariableTypeTable_slot", inputStream2, bHSDCodec2, iArrDecodeBandInt9);
        int i4 = this.options.hasCodeFlagsHi() ? 62 : 31;
        int i5 = i4 + 1;
        AttributeLayout[] attributeLayoutArr = new AttributeLayout[i5];
        int[] iArr2 = new int[i5];
        List[] listArr = new List[i5];
        int i6 = 0;
        while (i6 < i4) {
            int i7 = i4;
            int[][] iArr3 = iArrDecodeBandInt10;
            AttributeLayout attributeLayout4 = this.attrMap.getAttributeLayout(i6, 3);
            if (attributeLayout4 != null && !attributeLayout4.isDefaultLayout()) {
                attributeLayoutArr[i6] = attributeLayout4;
                iArr2[i6] = SegmentUtils.countMatches(flags, attributeLayout4);
            }
            i6++;
            i4 = i7;
            iArrDecodeBandInt10 = iArr3;
        }
        int[][] iArr4 = iArrDecodeBandInt10;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i5) {
            if (iArr2[i8] > 0) {
                jArr = flags;
                NewAttributeBands attributeBands = this.attrMap.getAttributeBands(attributeLayoutArr[i8]);
                listArr[i8] = attributeBands.parseAttributes(inputStream2, iArr2[i8]);
                int iNumBackwardsCallables2 = attributeLayoutArr[i8].numBackwardsCallables();
                if (iNumBackwardsCallables2 > 0) {
                    int[] iArr5 = new int[iNumBackwardsCallables2];
                    System.arraycopy(iArrDecodeBandInt, i9, iArr5, 0, iNumBackwardsCallables2);
                    attributeBands.setBackwardsCalls(iArr5);
                    i9 += iNumBackwardsCallables2;
                }
                i8++;
                inputStream2 = inputStream;
                flags = jArr;
            } else {
                jArr = flags;
            }
            i8++;
            inputStream2 = inputStream;
            flags = jArr;
        }
        long[] jArr2 = flags;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < i; i13 = i2 + 1) {
            int i14 = i10;
            int i15 = i11;
            if (attributeLayout.matches(jArr2[i13])) {
                i2 = i13;
                this.codeAttributes[i2].add(new LineNumberTableAttribute(iArrDecodeBandInt2[i14], iArrDecodeBandInt3[i14], iArrDecodeBandInt4[i14]));
                i10 = i14 + 1;
            } else {
                i2 = i13;
                i10 = i14;
            }
            if (attributeLayout2.matches(jArr2[i2])) {
                this.codeAttributes[i2].add(new LocalVariableTableAttribute(iArrDecodeBandInt5[i15], iArrDecodeBandInt6[i15], iArrDecodeBandInt7[i15], cPUTF8References[i15], cPSignatureReferences[i15], iArrDecodeBandInt8[i15]));
                i11 = i15 + 1;
            } else {
                i11 = i15;
            }
            if (attributeLayout3.matches(jArr2[i2])) {
                this.codeAttributes[i2].add(new LocalVariableTypeTableAttribute(iArrDecodeBandInt9[i12], iArr4[i12], iArrDecodeBandInt11[i12], cPUTF8References2[i12], cPSignatureReferences2[i12], iArrDecodeBandInt12[i12]));
                i12++;
            } else {
                i12 = i12;
            }
            int i16 = 0;
            while (i16 < i5) {
                AttributeLayout attributeLayout5 = attributeLayoutArr[i16];
                int i17 = i10;
                int i18 = i11;
                if (attributeLayout5 != null && attributeLayout5.matches(jArr2[i2])) {
                    this.codeAttributes[i2].add((Attribute) listArr[i16].get(0));
                    listArr[i16].remove(0);
                }
                i16++;
                i10 = i17;
                i11 = i18;
            }
        }
    }

    private void parseCodeBands(InputStream inputStream) throws IOException {
        int i;
        int i2 = 2;
        int iCountMatches = SegmentUtils.countMatches(this.methodFlags, this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_CODE, 2));
        int[] iArrDecodeBandInt = decodeBandInt("code_headers", inputStream, Codec.BYTE1, iCountMatches);
        boolean zHasAllCodeFlags = this.segment.getSegmentHeader().getOptions().hasAllCodeFlags();
        if (!zHasAllCodeFlags) {
            this.codeHasAttributes = new boolean[iCountMatches];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < iCountMatches; i4++) {
            if (iArrDecodeBandInt[i4] == 0) {
                i3++;
                if (!zHasAllCodeFlags) {
                    this.codeHasAttributes[i4] = true;
                }
            }
        }
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        int[] iArrDecodeBandInt2 = decodeBandInt("code_max_stack", inputStream, bHSDCodec, i3);
        int[] iArrDecodeBandInt3 = decodeBandInt("code_max_na_locals", inputStream, bHSDCodec, i3);
        int[] iArrDecodeBandInt4 = decodeBandInt("code_handler_count", inputStream, bHSDCodec, i3);
        this.codeMaxStack = new int[iCountMatches];
        this.codeMaxNALocals = new int[iCountMatches];
        this.codeHandlerCount = new int[iCountMatches];
        int i5 = 0;
        int i6 = 0;
        while (i5 < iCountMatches) {
            int i7 = iArrDecodeBandInt[i5] & 255;
            if (i7 < 0) {
                k3.k("Shouldn't get here");
                return;
            }
            if (i7 == 0) {
                this.codeMaxStack[i5] = iArrDecodeBandInt2[i6];
                this.codeMaxNALocals[i5] = iArrDecodeBandInt3[i6];
                this.codeHandlerCount[i5] = iArrDecodeBandInt4[i6];
                i6++;
                i = i2;
            } else {
                i = i2;
                if (i7 <= 144) {
                    int i8 = i7 - 1;
                    this.codeMaxStack[i5] = i8 % 12;
                    this.codeMaxNALocals[i5] = i8 / 12;
                    this.codeHandlerCount[i5] = 0;
                } else if (i7 <= 208) {
                    int i9 = i7 - 145;
                    this.codeMaxStack[i5] = i9 % 8;
                    this.codeMaxNALocals[i5] = i9 / 8;
                    this.codeHandlerCount[i5] = 1;
                } else {
                    if (i7 > 255) {
                        k3.k("Shouldn't get here either");
                        return;
                    }
                    int i10 = i7 - 209;
                    this.codeMaxStack[i5] = i10 % 7;
                    this.codeMaxNALocals[i5] = i10 / 7;
                    this.codeHandlerCount[i5] = i;
                }
            }
            i5++;
            i2 = i;
        }
        this.codeHandlerStartP = decodeBandInt("code_handler_start_P", inputStream, Codec.BCI5, this.codeHandlerCount);
        BHSDCodec bHSDCodec2 = Codec.BRANCH5;
        this.codeHandlerEndPO = decodeBandInt("code_handler_end_PO", inputStream, bHSDCodec2, this.codeHandlerCount);
        this.codeHandlerCatchPO = decodeBandInt("code_handler_catch_PO", inputStream, bHSDCodec2, this.codeHandlerCount);
        this.codeHandlerClassRCN = decodeBandInt("code_handler_class_RCN", inputStream, Codec.UNSIGNED5, this.codeHandlerCount);
        if (!zHasAllCodeFlags) {
            iCountMatches = i3;
        }
        List<Attribute>[] listArr = new List[iCountMatches];
        this.codeAttributes = listArr;
        Arrays.setAll(listArr, new y4(0));
        parseCodeAttrBands(inputStream, iCountMatches);
    }

    private void parseFieldAttrBands(InputStream inputStream) {
        int i;
        int[] iArr = this.classFieldCount;
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        long[][] flags = parseFlags("field_flags", inputStream, iArr, bHSDCodec, this.options.hasFieldFlagsHi());
        this.fieldFlags = flags;
        int i2 = 1;
        int[] iArrDecodeBandInt = decodeBandInt("field_attr_calls", inputStream, bHSDCodec, getCallCount(decodeBandInt("field_attr_indexes", inputStream, bHSDCodec, decodeBandInt("field_attr_count", inputStream, bHSDCodec, SegmentUtils.countBit16(flags))), this.fieldFlags, 1));
        this.fieldAttributes = new ArrayList[this.classCount][];
        for (int i3 = 0; i3 < this.classCount; i3++) {
            this.fieldAttributes[i3] = new ArrayList[this.fieldFlags[i3].length];
            for (int i4 = 0; i4 < this.fieldFlags[i3].length; i4++) {
                this.fieldAttributes[i3][i4] = new ArrayList<>();
            }
        }
        AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_CONSTANT_VALUE, 1);
        int iCountMatches = SegmentUtils.countMatches(this.fieldFlags, attributeLayout);
        BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
        int[] iArrDecodeBandInt2 = decodeBandInt("field_ConstantValue_KQ", inputStream, bHSDCodec2, iCountMatches);
        AttributeLayout attributeLayout2 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_SIGNATURE, 1);
        int[] iArrDecodeBandInt3 = decodeBandInt("field_Signature_RS", inputStream, bHSDCodec2, SegmentUtils.countMatches(this.fieldFlags, attributeLayout2));
        AttributeLayout attributeLayout3 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_DEPRECATED, 1);
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < this.classCount; i7++) {
            int i8 = 0;
            while (true) {
                long[] jArr = this.fieldFlags[i7];
                if (i8 < jArr.length) {
                    long j = jArr[i8];
                    if (attributeLayout3.matches(j)) {
                        this.fieldAttributes[i7][i8].add(new DeprecatedAttribute());
                    }
                    if (attributeLayout.matches(j)) {
                        long j2 = iArrDecodeBandInt2[i5];
                        String str = this.fieldDescr[i7][i8];
                        String strSubstring = str.substring(str.indexOf(58) + 1);
                        if (strSubstring.equals("B") || strSubstring.equals("S") || strSubstring.equals("C") || strSubstring.equals("Z")) {
                            strSubstring = "I";
                        }
                        this.fieldAttributes[i7][i8].add(new ConstantValueAttribute(attributeLayout.getValue(j2, strSubstring, this.cpBands.getConstantPool())));
                        i5++;
                    }
                    if (attributeLayout2.matches(j)) {
                        long j3 = iArrDecodeBandInt3[i6];
                        String str2 = this.fieldDescr[i7][i8];
                        this.fieldAttributes[i7][i8].add(new SignatureAttribute((CPUTF8) attributeLayout2.getValue(j3, str2.substring(str2.indexOf(58) + 1), this.cpBands.getConstantPool())));
                        i6++;
                    }
                    i8++;
                    i2 = i2;
                    iArrDecodeBandInt2 = iArrDecodeBandInt2;
                    iArrDecodeBandInt3 = iArrDecodeBandInt3;
                }
            }
        }
        int i9 = i2;
        int fieldMetadataBands = parseFieldMetadataBands(inputStream, iArrDecodeBandInt);
        int i10 = this.options.hasFieldFlagsHi() ? 62 : 31;
        int i11 = i10 + 1;
        AttributeLayout[] attributeLayoutArr = new AttributeLayout[i11];
        int[] iArr2 = new int[i11];
        List[] listArr = new List[i11];
        int i12 = 0;
        while (i12 < i10) {
            int i13 = i9;
            AttributeLayout attributeLayout4 = this.attrMap.getAttributeLayout(i12, i13);
            if (attributeLayout4 != null && !attributeLayout4.isDefaultLayout()) {
                attributeLayoutArr[i12] = attributeLayout4;
                iArr2[i12] = SegmentUtils.countMatches(this.fieldFlags, attributeLayout4);
            }
            i12++;
            i9 = i13;
        }
        for (int i14 = 0; i14 < i11; i14++) {
            if (iArr2[i14] > 0) {
                NewAttributeBands attributeBands = this.attrMap.getAttributeBands(attributeLayoutArr[i14]);
                listArr[i14] = attributeBands.parseAttributes(inputStream, iArr2[i14]);
                int iNumBackwardsCallables = attributeLayoutArr[i14].numBackwardsCallables();
                if (iNumBackwardsCallables > 0) {
                    int[] iArr3 = new int[iNumBackwardsCallables];
                    System.arraycopy(iArrDecodeBandInt, fieldMetadataBands, iArr3, 0, iNumBackwardsCallables);
                    attributeBands.setBackwardsCalls(iArr3);
                    fieldMetadataBands += iNumBackwardsCallables;
                }
            }
        }
        for (int i15 = 0; i15 < this.classCount; i15++) {
            int i16 = 0;
            while (true) {
                long[] jArr2 = this.fieldFlags[i15];
                if (i16 < jArr2.length) {
                    long j4 = jArr2[i16];
                    int i17 = 0;
                    for (int i18 = 0; i18 < i11; i18++) {
                        AttributeLayout attributeLayout5 = attributeLayoutArr[i18];
                        if (attributeLayout5 != null && attributeLayout5.matches(j4)) {
                            int index = attributeLayoutArr[i18].getIndex();
                            ArrayList<Attribute>[][] arrayListArr = this.fieldAttributes;
                            if (index < 15) {
                                i = 0;
                                arrayListArr[i15][i16].add(i17, (Attribute) listArr[i18].get(0));
                                i17++;
                            } else {
                                i = 0;
                                arrayListArr[i15][i16].add((Attribute) listArr[i18].get(0));
                            }
                            listArr[i18].remove(i);
                        }
                    }
                    i16++;
                }
            }
        }
    }

    private void parseFieldBands(InputStream inputStream) throws IOException {
        int[][] iArrDecodeBandInt = decodeBandInt("field_descr", inputStream, Codec.DELTA5, this.classFieldCount);
        this.fieldDescrInts = iArrDecodeBandInt;
        this.fieldDescr = getReferences(iArrDecodeBandInt, this.cpBands.getCpDescriptor());
        parseFieldAttrBands(inputStream);
    }

    private int parseFieldMetadataBands(InputStream inputStream, int[] iArr) {
        int i;
        String[] strArr = {"RVA", "RIA"};
        AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_VISIBLE_ANNOTATIONS, 1);
        AttributeLayout attributeLayout2 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_INVISIBLE_ANNOTATIONS, 1);
        int iCountMatches = SegmentUtils.countMatches(this.fieldFlags, attributeLayout);
        int iCountMatches2 = SegmentUtils.countMatches(this.fieldFlags, attributeLayout2);
        int[] iArr2 = {iCountMatches, iCountMatches2};
        int[] iArr3 = {0, 0};
        if (iCountMatches > 0) {
            iArr3[0] = iArr[0];
            if (iCountMatches2 > 0) {
                iArr3[1] = iArr[1];
                i = 2;
            } else {
                i = 1;
            }
        } else if (iCountMatches2 > 0) {
            iArr3[1] = iArr[0];
            i = 1;
        } else {
            i = 0;
        }
        MetadataBandGroup[] metadata = parseMetadata(inputStream, strArr, iArr2, iArr3, "field");
        List<Attribute> attributes = metadata[0].getAttributes();
        List<Attribute> attributes2 = metadata[1].getAttributes();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.fieldFlags.length; i4++) {
            int i5 = 0;
            while (true) {
                long[] jArr = this.fieldFlags[i4];
                if (i5 < jArr.length) {
                    if (attributeLayout.matches(jArr[i5])) {
                        this.fieldAttributes[i4][i5].add(attributes.get(i2));
                        i2++;
                    }
                    if (attributeLayout2.matches(this.fieldFlags[i4][i5])) {
                        this.fieldAttributes[i4][i5].add(attributes2.get(i3));
                        i3++;
                    }
                    i5++;
                }
            }
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0110  */
    private MetadataBandGroup[] parseMetadata(InputStream inputStream, String[] strArr, int[] iArr, int[] iArr2, String str) {
        int i;
        InputStream inputStream2 = inputStream;
        String[] strArr2 = strArr;
        MetadataBandGroup[] metadataBandGroupArr = new MetadataBandGroup[strArr2.length];
        int i2 = 0;
        while (i2 < strArr2.length) {
            metadataBandGroupArr[i2] = new MetadataBandGroup(strArr2[i2], this.cpBands);
            String str2 = strArr2[i2];
            if (str2.indexOf(80) >= 0) {
                metadataBandGroupArr[i2].param_NB = decodeBandInt(a9.e(str, "_", str2, "_param_NB"), inputStream2, Codec.BYTE1, iArr[i2]);
            }
            if (str2.equals("AD")) {
                i = iArr[i2];
            } else {
                MetadataBandGroup metadataBandGroup = metadataBandGroupArr[i2];
                String strE = a9.e(str, "_", str2, "_anno_N");
                BHSDCodec bHSDCodec = Codec.UNSIGNED5;
                metadataBandGroup.anno_N = decodeBandInt(strE, inputStream2, bHSDCodec, iArr[i2]);
                metadataBandGroupArr[i2].type_RS = parseCPSignatureReferences(a9.e(str, "_", str2, "_type_RS"), inputStream2, bHSDCodec, metadataBandGroupArr[i2].anno_N);
                metadataBandGroupArr[i2].pair_N = decodeBandInt(a9.e(str, "_", str2, "_pair_N"), inputStream2, bHSDCodec, metadataBandGroupArr[i2].anno_N);
                i = 0;
                for (int[] iArr3 : metadataBandGroupArr[i2].pair_N) {
                    for (int i3 : iArr3) {
                        i += i3;
                    }
                }
                metadataBandGroupArr[i2].name_RU = parseCPUTF8References(a9.e(str, "_", str2, "_name_RU"), inputStream2, Codec.UNSIGNED5, i);
            }
            metadataBandGroupArr[i2].T = decodeBandInt(a9.e(str, "_", str2, "_T"), inputStream2, Codec.BYTE1, i + iArr2[i2]);
            int[] iArr4 = metadataBandGroupArr[i2].T;
            int length = iArr4.length;
            MetadataBandGroup[] metadataBandGroupArr2 = metadataBandGroupArr;
            int i4 = i2;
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
            while (i5 < length) {
                int[] iArr5 = iArr4;
                char c = (char) iArr5[i5];
                int i15 = length;
                if (c == '@') {
                    i10++;
                } else if (c == 'F') {
                    i12++;
                } else if (c == 'S') {
                    i6++;
                } else if (c == 'c') {
                    i9++;
                } else if (c == 'e') {
                    i14++;
                } else if (c == 's') {
                    i7++;
                } else if (c == 'I') {
                    i6++;
                } else if (c == 'J') {
                    i13++;
                } else if (c == 'Z') {
                    i6++;
                } else if (c != '[') {
                    switch (c) {
                        case 'B':
                        case 'C':
                            i6++;
                            break;
                        case 'D':
                            i11++;
                            break;
                    }
                } else {
                    i8++;
                }
                i5++;
                iArr4 = iArr5;
                length = i15;
            }
            MetadataBandGroup metadataBandGroup2 = metadataBandGroupArr2[i4];
            String strE2 = a9.e(str, "_", str2, "_caseI_KI");
            BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
            metadataBandGroup2.caseI_KI = parseCPIntReferences(strE2, inputStream2, bHSDCodec2, i6);
            metadataBandGroupArr2[i4].caseD_KD = parseCPDoubleReferences(a9.e(str, "_", str2, "_caseD_KD"), inputStream2, bHSDCodec2, i11);
            metadataBandGroupArr2[i4].caseF_KF = parseCPFloatReferences(a9.e(str, "_", str2, "_caseF_KF"), inputStream2, bHSDCodec2, i12);
            metadataBandGroupArr2[i4].caseJ_KJ = parseCPLongReferences(a9.e(str, "_", str2, "_caseJ_KJ"), inputStream2, bHSDCodec2, i13);
            metadataBandGroupArr2[i4].casec_RS = parseCPSignatureReferences(a9.e(str, "_", str2, "_casec_RS"), inputStream2, bHSDCodec2, i9);
            int i16 = i14;
            metadataBandGroupArr2[i4].caseet_RS = parseReferences(a9.e(str, "_", str2, "_caseet_RS"), inputStream2, bHSDCodec2, i16, this.cpBands.getCpSignature());
            inputStream2 = inputStream;
            metadataBandGroupArr2[i4].caseec_RU = parseReferences(a9.e(str, "_", str2, "_caseec_RU"), inputStream2, bHSDCodec2, i16, this.cpBands.getCpUTF8());
            metadataBandGroupArr2[i4].cases_RU = parseCPUTF8References(a9.e(str, "_", str2, "_cases_RU"), inputStream2, bHSDCodec2, i7);
            metadataBandGroupArr2[i4].casearray_N = decodeBandInt(a9.e(str, "_", str2, "_casearray_N"), inputStream2, bHSDCodec2, i8);
            metadataBandGroupArr2[i4].nesttype_RS = parseCPUTF8References(a9.e(str, "_", str2, "_nesttype_RS"), inputStream2, bHSDCodec2, i10);
            metadataBandGroupArr2[i4].nestpair_N = decodeBandInt(a9.e(str, "_", str2, "_nestpair_N"), inputStream2, bHSDCodec2, i10);
            int i17 = 0;
            for (int i18 : metadataBandGroupArr2[i4].nestpair_N) {
                i17 += i18;
            }
            metadataBandGroupArr2[i4].nestname_RU = parseCPUTF8References(a9.e(str, "_", str2, "_nestname_RU"), inputStream2, Codec.UNSIGNED5, i17);
            i2 = i4 + 1;
            strArr2 = strArr;
            metadataBandGroupArr = metadataBandGroupArr2;
        }
        return metadataBandGroupArr;
    }

    private void parseMethodAttrBands(InputStream inputStream) throws IOException {
        int i;
        int[] iArr;
        int[] iArr2 = this.classMethodCount;
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        long[][] flags = parseFlags("method_flags", inputStream, iArr2, bHSDCodec, this.options.hasMethodFlagsHi());
        this.methodFlags = flags;
        this.methodAttrCalls = decodeBandInt("method_attr_calls", inputStream, bHSDCodec, getCallCount(decodeBandInt("method_attr_indexes", inputStream, bHSDCodec, decodeBandInt("method_attr_count", inputStream, bHSDCodec, SegmentUtils.countBit16(flags))), this.methodFlags, 2));
        this.methodAttributes = new ArrayList[this.classCount][];
        for (int i2 = 0; i2 < this.classCount; i2++) {
            this.methodAttributes[i2] = new ArrayList[this.methodFlags[i2].length];
            for (int i3 = 0; i3 < this.methodFlags[i2].length; i3++) {
                this.methodAttributes[i2][i3] = new ArrayList<>();
            }
        }
        AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_EXCEPTIONS, 2);
        int iCountMatches = SegmentUtils.countMatches(this.methodFlags, attributeLayout);
        BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
        int[] iArrDecodeBandInt = decodeBandInt("method_Exceptions_n", inputStream, bHSDCodec2, iCountMatches);
        int[][] iArrDecodeBandInt2 = decodeBandInt("method_Exceptions_RC", inputStream, bHSDCodec2, iArrDecodeBandInt);
        AttributeLayout attributeLayout2 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_SIGNATURE, 2);
        int[] iArrDecodeBandInt3 = decodeBandInt("method_signature_RS", inputStream, bHSDCodec2, SegmentUtils.countMatches(this.methodFlags, attributeLayout2));
        AttributeLayout attributeLayout3 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_DEPRECATED, 2);
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.methodAttributes.length; i6++) {
            int i7 = 0;
            while (i7 < this.methodAttributes[i6].length) {
                long j = this.methodFlags[i6][i7];
                if (attributeLayout.matches(j)) {
                    int i8 = iArrDecodeBandInt[i4];
                    int[] iArr3 = iArrDecodeBandInt2[i4];
                    CPClass[] cPClassArr = new CPClass[i8];
                    int i9 = 0;
                    while (i9 < i8) {
                        int i10 = i9;
                        cPClassArr[i10] = this.cpBands.cpClassValue(iArr3[i10]);
                        i9 = i10 + 1;
                        i8 = i8;
                    }
                    this.methodAttributes[i6][i7].add(new ExceptionsAttribute(cPClassArr));
                    i4++;
                }
                if (attributeLayout2.matches(j)) {
                    long j2 = iArrDecodeBandInt3[i5];
                    String str = this.methodDescr[i6][i7];
                    iArr = iArrDecodeBandInt;
                    String strSubstring = str.substring(str.indexOf(58) + 1);
                    if (strSubstring.equals("B") || strSubstring.equals("H")) {
                        strSubstring = "I";
                    }
                    this.methodAttributes[i6][i7].add(new SignatureAttribute((CPUTF8) attributeLayout2.getValue(j2, strSubstring, this.cpBands.getConstantPool())));
                    i5++;
                } else {
                    iArr = iArrDecodeBandInt;
                }
                if (attributeLayout3.matches(j)) {
                    this.methodAttributes[i6][i7].add(new DeprecatedAttribute());
                }
                i7++;
                iArrDecodeBandInt = iArr;
                attributeLayout = attributeLayout;
            }
        }
        int methodMetadataBands = parseMethodMetadataBands(inputStream, this.methodAttrCalls);
        int i11 = this.options.hasMethodFlagsHi() ? 62 : 31;
        int i12 = i11 + 1;
        AttributeLayout[] attributeLayoutArr = new AttributeLayout[i12];
        int[] iArr4 = new int[i12];
        for (int i13 = 0; i13 < i11; i13++) {
            AttributeLayout attributeLayout4 = this.attrMap.getAttributeLayout(i13, 2);
            if (attributeLayout4 != null && !attributeLayout4.isDefaultLayout()) {
                attributeLayoutArr[i13] = attributeLayout4;
                iArr4[i13] = SegmentUtils.countMatches(this.methodFlags, attributeLayout4);
            }
        }
        List[] listArr = new List[i12];
        for (int i14 = 0; i14 < i12; i14++) {
            if (iArr4[i14] > 0) {
                NewAttributeBands attributeBands = this.attrMap.getAttributeBands(attributeLayoutArr[i14]);
                listArr[i14] = attributeBands.parseAttributes(inputStream, iArr4[i14]);
                int iNumBackwardsCallables = attributeLayoutArr[i14].numBackwardsCallables();
                if (iNumBackwardsCallables > 0) {
                    int[] iArr5 = new int[iNumBackwardsCallables];
                    System.arraycopy(this.methodAttrCalls, methodMetadataBands, iArr5, 0, iNumBackwardsCallables);
                    attributeBands.setBackwardsCalls(iArr5);
                    methodMetadataBands += iNumBackwardsCallables;
                }
            }
        }
        for (int i15 = 0; i15 < this.methodAttributes.length; i15++) {
            for (int i16 = 0; i16 < this.methodAttributes[i15].length; i16++) {
                long j3 = this.methodFlags[i15][i16];
                int i17 = 0;
                for (int i18 = 0; i18 < i12; i18++) {
                    AttributeLayout attributeLayout5 = attributeLayoutArr[i18];
                    if (attributeLayout5 != null && attributeLayout5.matches(j3)) {
                        int index = attributeLayoutArr[i18].getIndex();
                        ArrayList<Attribute>[][] arrayListArr = this.methodAttributes;
                        if (index < 15) {
                            i = 0;
                            arrayListArr[i15][i16].add(i17, (Attribute) listArr[i18].get(0));
                            i17++;
                        } else {
                            i = 0;
                            arrayListArr[i15][i16].add((Attribute) listArr[i18].get(0));
                        }
                        listArr[i18].remove(i);
                    }
                }
            }
        }
    }

    private void parseMethodBands(InputStream inputStream) throws IOException {
        int[][] iArrDecodeBandInt = decodeBandInt("method_descr", inputStream, Codec.MDELTA5, this.classMethodCount);
        this.methodDescrInts = iArrDecodeBandInt;
        this.methodDescr = getReferences(iArrDecodeBandInt, this.cpBands.getCpDescriptor());
        parseMethodAttrBands(inputStream);
    }

    private int parseMethodMetadataBands(InputStream inputStream, int[] iArr) {
        String[] strArr = {"RVA", "RIA", "RVPA", "RIPA", "AD"};
        int[] iArr2 = {0, 0, 0, 0, 0};
        AttributeLayout[] attributeLayoutArr = {this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_VISIBLE_ANNOTATIONS, 2), this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_INVISIBLE_ANNOTATIONS, 2), this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_VISIBLE_PARAMETER_ANNOTATIONS, 2), this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_INVISIBLE_PARAMETER_ANNOTATIONS, 2), this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_ANNOTATION_DEFAULT, 2)};
        x3 x3Var = new x3(1);
        x3Var.b = this;
        x3Var.c = attributeLayoutArr;
        VarHandle.storeStoreFence();
        Arrays.setAll(iArr2, x3Var);
        int[] iArr3 = new int[5];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 5; i3++) {
            if (iArr2[i3] > 0) {
                i++;
                iArr3[i3] = iArr[i2];
                i2++;
            } else {
                iArr3[i3] = 0;
            }
        }
        MetadataBandGroup[] metadata = parseMetadata(inputStream, strArr, iArr2, iArr3, "method");
        List[] listArr = new List[5];
        int[] iArr4 = new int[5];
        for (int i4 = 0; i4 < metadata.length; i4++) {
            listArr[i4] = metadata[i4].getAttributes();
            iArr4[i4] = 0;
        }
        for (int i5 = 0; i5 < this.methodFlags.length; i5++) {
            for (int i6 = 0; i6 < this.methodFlags[i5].length; i6++) {
                for (int i7 = 0; i7 < 5; i7++) {
                    if (attributeLayoutArr[i7].matches(this.methodFlags[i5][i6])) {
                        ArrayList<Attribute> arrayList = this.methodAttributes[i5][i6];
                        List list = listArr[i7];
                        int i8 = iArr4[i7];
                        iArr4[i7] = i8 + 1;
                        arrayList.add((Attribute) list.get(i8));
                    }
                }
            }
        }
        return i;
    }

    public ArrayList<Attribute>[] getClassAttributes() {
        return this.classAttributes;
    }

    public int[] getClassFieldCount() {
        return this.classFieldCount;
    }

    public long[] getClassFlags() {
        if (this.classAccessFlags == null) {
            int i = 0;
            long j = 32767;
            for (int i2 = 0; i2 < 16; i2++) {
                AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(i2, 0);
                if (attributeLayout != null && !attributeLayout.isDefaultLayout()) {
                    j &= (long) (~(1 << i2));
                }
            }
            this.classAccessFlags = new long[this.classFlags.length];
            while (true) {
                long[] jArr = this.classFlags;
                if (i >= jArr.length) {
                    break;
                }
                this.classAccessFlags[i] = jArr[i] & j;
                i++;
            }
        }
        return this.classAccessFlags;
    }

    public int[][] getClassInterfacesInts() {
        return this.classInterfacesInts;
    }

    public int[] getClassMethodCount() {
        return this.classMethodCount;
    }

    public int[] getClassSuperInts() {
        return this.classSuperInts;
    }

    public int[] getClassThisInts() {
        return this.classThisInts;
    }

    public int[] getClassVersionMajor() {
        return this.classVersionMajor;
    }

    public int[] getClassVersionMinor() {
        return this.classVersionMinor;
    }

    public int[][] getCodeHandlerCatchPO() {
        return this.codeHandlerCatchPO;
    }

    public int[][] getCodeHandlerClassRCN() {
        return this.codeHandlerClassRCN;
    }

    public int[] getCodeHandlerCount() {
        return this.codeHandlerCount;
    }

    public int[][] getCodeHandlerEndPO() {
        return this.codeHandlerEndPO;
    }

    public int[][] getCodeHandlerStartP() {
        return this.codeHandlerStartP;
    }

    public boolean[] getCodeHasAttributes() {
        return this.codeHasAttributes;
    }

    public int[] getCodeMaxNALocals() {
        return this.codeMaxNALocals;
    }

    public int[] getCodeMaxStack() {
        return this.codeMaxStack;
    }

    public ArrayList<Attribute>[][] getFieldAttributes() {
        return this.fieldAttributes;
    }

    public int[][] getFieldDescrInts() {
        return this.fieldDescrInts;
    }

    public long[][] getFieldFlags() {
        if (this.fieldAccessFlags == null) {
            long j = 32767;
            for (int i = 0; i < 16; i++) {
                AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(i, 1);
                if (attributeLayout != null && !attributeLayout.isDefaultLayout()) {
                    j &= (long) (~(1 << i));
                }
            }
            this.fieldAccessFlags = new long[this.fieldFlags.length][];
            int i2 = 0;
            while (true) {
                long[][] jArr = this.fieldFlags;
                if (i2 >= jArr.length) {
                    break;
                }
                this.fieldAccessFlags[i2] = new long[jArr[i2].length];
                int i3 = 0;
                while (true) {
                    long[] jArr2 = this.fieldFlags[i2];
                    if (i3 < jArr2.length) {
                        this.fieldAccessFlags[i2][i3] = jArr2[i3] & j;
                        i3++;
                    }
                }
                i2++;
            }
        }
        return this.fieldAccessFlags;
    }

    public IcTuple[][] getIcLocal() {
        return this.icLocal;
    }

    public ArrayList<Attribute>[][] getMethodAttributes() {
        return this.methodAttributes;
    }

    public String[][] getMethodDescr() {
        return this.methodDescr;
    }

    public int[][] getMethodDescrInts() {
        return this.methodDescrInts;
    }

    public long[][] getMethodFlags() {
        if (this.methodAccessFlags == null) {
            long j = 32767;
            for (int i = 0; i < 16; i++) {
                AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(i, 2);
                if (attributeLayout != null && !attributeLayout.isDefaultLayout()) {
                    j &= (long) (~(1 << i));
                }
            }
            this.methodAccessFlags = new long[this.methodFlags.length][];
            int i2 = 0;
            while (true) {
                long[][] jArr = this.methodFlags;
                if (i2 >= jArr.length) {
                    break;
                }
                this.methodAccessFlags[i2] = new long[jArr[i2].length];
                int i3 = 0;
                while (true) {
                    long[] jArr2 = this.methodFlags[i2];
                    if (i3 < jArr2.length) {
                        this.methodAccessFlags[i2][i3] = jArr2[i3] & j;
                        i3++;
                    }
                }
                i2++;
            }
        }
        return this.methodAccessFlags;
    }

    public ArrayList<List<Attribute>> getOrderedCodeAttributes() {
        return (ArrayList) Stream.of((Object[]) this.codeAttributes).map(new g4(2)).collect(Collectors.toCollection(new t6(17)));
    }

    public long[] getRawClassFlags() {
        return this.classFlags;
    }

    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void read(InputStream inputStream) {
        int classCount = this.header.getClassCount();
        BHSDCodec bHSDCodec = Codec.DELTA5;
        int[] iArrDecodeBandInt = decodeBandInt("class_this", inputStream, bHSDCodec, classCount);
        this.classThisInts = iArrDecodeBandInt;
        this.classThis = getReferences(iArrDecodeBandInt, this.cpBands.getCpClass());
        this.classSuperInts = decodeBandInt("class_super", inputStream, bHSDCodec, classCount);
        this.classInterfacesInts = decodeBandInt("class_interface", inputStream, bHSDCodec, decodeBandInt("class_interface_count", inputStream, bHSDCodec, classCount));
        this.classFieldCount = decodeBandInt("class_field_count", inputStream, bHSDCodec, classCount);
        this.classMethodCount = decodeBandInt("class_method_count", inputStream, bHSDCodec, classCount);
        parseFieldBands(inputStream);
        parseMethodBands(inputStream);
        parseClassAttrBands(inputStream);
        parseCodeBands(inputStream);
    }

    @Override // org.apache.commons.compress.harmony.unpack200.BandSet
    public void unpack() {
    }
}
