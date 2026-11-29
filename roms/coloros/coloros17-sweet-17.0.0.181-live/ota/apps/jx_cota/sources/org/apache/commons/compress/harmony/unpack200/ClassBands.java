package org.apache.commons.compress.harmony.unpack200;

import java.io.InputStream;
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

    private int getCallCount(int[][] iArr, long[][] jArr, int i7) {
        int iNumBackwardsCallables = 0;
        for (int[] iArr2 : iArr) {
            for (int i10 : iArr2) {
                iNumBackwardsCallables += this.attrMap.getAttributeLayout(i10, i7).numBackwardsCallables();
            }
        }
        int i11 = 0;
        for (long[] jArr2 : jArr) {
            for (long j : jArr2) {
                i11 = (int) (j | ((long) i11));
            }
        }
        for (int i12 = 0; i12 < 26; i12++) {
            if (((1 << i12) & i11) != 0) {
                iNumBackwardsCallables = this.attrMap.getAttributeLayout(i12, i7).numBackwardsCallables() + iNumBackwardsCallables;
            }
        }
        return iNumBackwardsCallables;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ArrayList lambda$parseClassAttrBands$0(int i7) {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$parseCodeBands$1(int i7) {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$parseMethodMetadataBands$2(AttributeLayout[] attributeLayoutArr, int i7) {
        return SegmentUtils.countMatches(this.methodFlags, attributeLayoutArr[i7]);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x01a8  */
    private void parseClassAttrBands(InputStream inputStream) {
        int i7;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String c5;
        String n2;
        int i15;
        int i16;
        ClassBands classBands = this;
        String[] cpUTF8 = classBands.cpBands.getCpUTF8();
        String[] cpClass = classBands.cpBands.getCpClass();
        ArrayList<Attribute>[] arrayListArr = new ArrayList[classBands.classCount];
        classBands.classAttributes = arrayListArr;
        Arrays.setAll(arrayListArr, new org.apache.commons.compress.archivers.sevenz.d(2));
        int i17 = classBands.classCount;
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        InputStream inputStream2 = inputStream;
        long[] flags = classBands.parseFlags("class_flags", inputStream2, i17, bHSDCodec, classBands.options.hasClassFlagsHi());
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
        int[] iArrDecodeBandInt5 = classBands.decodeBandInt("class_Signature_RS", inputStream2, bHSDCodec, SegmentUtils.countMatches(classBands.classFlags, attributeLayout4));
        int classMetadataBands = classBands.parseClassMetadataBands(inputStream2, iArrDecodeBandInt);
        AttributeLayout attributeLayout5 = classBands.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_INNER_CLASSES, 0);
        int[] iArrDecodeBandInt6 = classBands.decodeBandInt("class_InnerClasses_N", inputStream2, bHSDCodec, SegmentUtils.countMatches(classBands.classFlags, attributeLayout5));
        int[][] iArrDecodeBandInt7 = classBands.decodeBandInt("class_InnerClasses_RC", inputStream2, bHSDCodec, iArrDecodeBandInt6);
        int[][] iArrDecodeBandInt8 = classBands.decodeBandInt("class_InnerClasses_F", inputStream2, bHSDCodec, iArrDecodeBandInt6);
        int length = iArrDecodeBandInt8.length;
        int i18 = 0;
        int i19 = 0;
        while (i18 < length) {
            int i20 = i18;
            int[] iArr = iArrDecodeBandInt8[i20];
            int i21 = length;
            for (int i22 : iArr) {
                if (i22 != 0) {
                    i19++;
                }
            }
            i18 = i20 + 1;
            length = i21;
        }
        BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
        int[] iArrDecodeBandInt9 = classBands.decodeBandInt("class_InnerClasses_outer_RCN", inputStream2, bHSDCodec2, i19);
        int[] iArrDecodeBandInt10 = classBands.decodeBandInt("class_InnerClasses_name_RUN", inputStream2, bHSDCodec2, i19);
        AttributeLayout attributeLayout6 = classBands.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_CLASS_FILE_VERSION, 0);
        int iCountMatches2 = SegmentUtils.countMatches(classBands.classFlags, attributeLayout6);
        int[] iArrDecodeBandInt11 = classBands.decodeBandInt("class_file_version_minor_H", inputStream2, bHSDCodec2, iCountMatches2);
        int[] iArrDecodeBandInt12 = classBands.decodeBandInt("class_file_version_major_H", inputStream2, bHSDCodec2, iCountMatches2);
        if (iCountMatches2 > 0) {
            int i23 = classBands.classCount;
            classBands.classVersionMajor = new int[i23];
            classBands.classVersionMinor = new int[i23];
        }
        int defaultClassMajorVersion = classBands.header.getDefaultClassMajorVersion();
        int defaultClassMinorVersion = classBands.header.getDefaultClassMinorVersion();
        int i24 = classBands.options.hasClassFlagsHi() ? 62 : 31;
        int i25 = i24 + 1;
        AttributeLayout[] attributeLayoutArr = new AttributeLayout[i25];
        int[] iArr2 = new int[i25];
        List[] listArr = new List[i25];
        int i26 = 0;
        while (i26 < i24) {
            int i27 = i24;
            int[] iArr3 = iArrDecodeBandInt4;
            AttributeLayout attributeLayout7 = classBands.attrMap.getAttributeLayout(i26, 0);
            if (attributeLayout7 != null && !attributeLayout7.isDefaultLayout()) {
                attributeLayoutArr[i26] = attributeLayout7;
                iArr2[i26] = SegmentUtils.countMatches(classBands.classFlags, attributeLayout7);
            }
            i26++;
            i24 = i27;
            iArrDecodeBandInt4 = iArr3;
        }
        int[] iArr4 = iArrDecodeBandInt4;
        int i28 = 0;
        while (i28 < i25) {
            if (iArr2[i28] > 0) {
                NewAttributeBands attributeBands = classBands.attrMap.getAttributeBands(attributeLayoutArr[i28]);
                listArr[i28] = attributeBands.parseAttributes(inputStream2, iArr2[i28]);
                int iNumBackwardsCallables = attributeLayoutArr[i28].numBackwardsCallables();
                if (iNumBackwardsCallables > 0) {
                    int[] iArr5 = new int[iNumBackwardsCallables];
                    System.arraycopy(iArrDecodeBandInt, classMetadataBands, iArr5, 0, iNumBackwardsCallables);
                    attributeBands.setBackwardsCalls(iArr5);
                    classMetadataBands += iNumBackwardsCallables;
                }
            }
            i28++;
            inputStream2 = inputStream;
        }
        classBands.icLocal = new IcTuple[classBands.classCount][];
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = 0;
        int i34 = 0;
        int i35 = 0;
        while (i32 < classBands.classCount) {
            int i36 = i30;
            long j = classBands.classFlags[i32];
            if (attributeLayout.matches(j)) {
                classBands.classAttributes[i32].add(new DeprecatedAttribute());
            }
            if (attributeLayout2.matches(j)) {
                ClassFileEntry value = attributeLayout2.getValue(iArrDecodeBandInt2[i29], classBands.cpBands.getConstantPool());
                if (value == null) {
                    String str = classBands.classThis[i32];
                    String strSubstring = str.substring(str.lastIndexOf(47) + 1);
                    String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(46) + 1);
                    char[] charArray = strSubstring2.toCharArray();
                    int i37 = 0;
                    while (true) {
                        if (i37 >= charArray.length) {
                            i37 = -1;
                            break;
                        }
                        char[] cArr = charArray;
                        if (charArray[i37] <= '-') {
                            break;
                        }
                        i37++;
                        charArray = cArr;
                    }
                    if (i37 > -1) {
                        strSubstring2 = strSubstring2.substring(0, i37);
                    }
                    value = classBands.cpBands.cpUTF8Value(strSubstring2 + ".java", true);
                }
                classBands.classAttributes[i32].add(new SourceFileAttribute((CPUTF8) value));
                i7 = i29 + 1;
            } else {
                attributeLayout2 = attributeLayout2;
                i7 = i29;
            }
            if (attributeLayout3.matches(j)) {
                CPClass cPClassCpClassValue = classBands.cpBands.cpClassValue(iArrDecodeBandInt3[i36]);
                int i38 = iArr4[i36];
                classBands.classAttributes[i32].add(new EnclosingMethodAttribute(cPClassCpClassValue, i38 != 0 ? classBands.cpBands.cpNameAndTypeValue(i38 - 1) : null));
                i36++;
            }
            if (attributeLayout4.matches(j)) {
                classBands.classAttributes[i32].add(new SignatureAttribute((CPUTF8) attributeLayout4.getValue(iArrDecodeBandInt5[i31], classBands.cpBands.getConstantPool())));
                i10 = i31 + 1;
            } else {
                i10 = i31;
            }
            if (attributeLayout5.matches(j)) {
                classBands.icLocal[i32] = new IcTuple[iArrDecodeBandInt6[i33]];
                int i39 = 0;
                while (i39 < classBands.icLocal[i32].length) {
                    int i40 = iArrDecodeBandInt7[i33][i39];
                    String str2 = cpClass[i40];
                    int f2 = iArrDecodeBandInt8[i33][i39];
                    if (f2 != 0) {
                        int i41 = iArrDecodeBandInt9[i35];
                        int i42 = iArrDecodeBandInt10[i35];
                        i35++;
                        i12 = i39;
                        i15 = i41;
                        i16 = i42;
                        c5 = cpClass[i41];
                        n2 = cpUTF8[i42];
                        i13 = i10;
                    } else {
                        i12 = i39;
                        IcTuple[] icTuples = classBands.segment.getIcBands().getIcTuples();
                        i13 = i10;
                        int length2 = icTuples.length;
                        int i43 = 0;
                        while (true) {
                            if (i43 >= length2) {
                                i14 = f2;
                                c5 = null;
                                n2 = null;
                                i15 = -1;
                                i16 = -1;
                                break;
                            }
                            IcTuple icTuple = icTuples[i43];
                            int i44 = i43;
                            if (icTuple.getC().equals(str2)) {
                                f2 = icTuple.getF();
                                c5 = icTuple.getC2();
                                n2 = icTuple.getN();
                                i15 = -1;
                                i16 = -1;
                            } else {
                                i43 = i44 + 1;
                            }
                        }
                        classBands.icLocal[i32][i12] = new IcTuple(str2, i14, c5, n2, i40, i15, i16, i12);
                        i39 = i12 + 1;
                        i10 = i13;
                    }
                    i14 = f2;
                    classBands.icLocal[i32][i12] = new IcTuple(str2, i14, c5, n2, i40, i15, i16, i12);
                    i39 = i12 + 1;
                    i10 = i13;
                }
                i11 = i10;
                i33++;
            } else {
                i11 = i10;
            }
            AttributeLayout attributeLayout8 = attributeLayout6;
            if (attributeLayout8.matches(j)) {
                classBands.classVersionMajor[i32] = iArrDecodeBandInt12[i34];
                classBands.classVersionMinor[i32] = iArrDecodeBandInt11[i34];
                i34++;
            } else {
                int[] iArr6 = classBands.classVersionMajor;
                if (iArr6 != null) {
                    iArr6[i32] = defaultClassMajorVersion;
                    classBands.classVersionMinor[i32] = defaultClassMinorVersion;
                }
            }
            int i45 = 0;
            while (i45 < i25) {
                AttributeLayout attributeLayout9 = attributeLayoutArr[i45];
                if (attributeLayout9 != null && attributeLayout9.matches(j)) {
                    classBands.classAttributes[i32].add((Attribute) listArr[i45].get(0));
                    listArr[i45].remove(0);
                }
                i45++;
                classBands = this;
            }
            i32++;
            classBands = this;
            attributeLayout6 = attributeLayout8;
            i30 = i36;
            attributeLayout = attributeLayout;
            i31 = i11;
            i29 = i7;
            attributeLayout2 = attributeLayout2;
        }
    }

    private int parseClassMetadataBands(InputStream inputStream, int[] iArr) {
        int i7;
        String[] strArr = {"RVA", "RIA"};
        int i10 = 0;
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
                i7 = 2;
            } else {
                i7 = 1;
            }
        } else if (iCountMatches2 > 0) {
            iArr3[1] = iArr[0];
            i7 = 1;
        } else {
            i7 = 0;
        }
        MetadataBandGroup[] metadata = parseMetadata(inputStream, strArr, iArr2, iArr3, "class");
        List<Attribute> attributes = metadata[0].getAttributes();
        List<Attribute> attributes2 = metadata[1].getAttributes();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            long[] jArr = this.classFlags;
            if (i10 >= jArr.length) {
                return i7;
            }
            if (attributeLayout.matches(jArr[i10])) {
                this.classAttributes[i10].add(attributes.get(i11));
                i11++;
            }
            if (attributeLayout2.matches(this.classFlags[i10])) {
                this.classAttributes[i10].add(attributes2.get(i12));
                i12++;
            }
            i10++;
        }
    }

    private void parseCodeAttrBands(InputStream inputStream, int i7) {
        int i10;
        long[] jArr;
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        InputStream inputStream2 = inputStream;
        long[] flags = parseFlags("code_flags", inputStream2, i7, bHSDCodec, this.segment.getSegmentHeader().getOptions().hasCodeFlagsHi());
        int iNumBackwardsCallables = 0;
        for (int[] iArr : decodeBandInt("code_attr_indexes", inputStream2, bHSDCodec, decodeBandInt("code_attr_count", inputStream2, bHSDCodec, SegmentUtils.countBit16(flags)))) {
            for (int i11 : iArr) {
                iNumBackwardsCallables += this.attrMap.getAttributeLayout(i11, 3).numBackwardsCallables();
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
        int i12 = this.options.hasCodeFlagsHi() ? 62 : 31;
        int i13 = i12 + 1;
        AttributeLayout[] attributeLayoutArr = new AttributeLayout[i13];
        int[] iArr2 = new int[i13];
        List[] listArr = new List[i13];
        int i14 = 0;
        while (i14 < i12) {
            int i15 = i12;
            int[][] iArr3 = iArrDecodeBandInt10;
            AttributeLayout attributeLayout4 = this.attrMap.getAttributeLayout(i14, 3);
            if (attributeLayout4 != null && !attributeLayout4.isDefaultLayout()) {
                attributeLayoutArr[i14] = attributeLayout4;
                iArr2[i14] = SegmentUtils.countMatches(flags, attributeLayout4);
            }
            i14++;
            i12 = i15;
            iArrDecodeBandInt10 = iArr3;
        }
        int[][] iArr4 = iArrDecodeBandInt10;
        int i16 = 0;
        int i17 = 0;
        while (i16 < i13) {
            if (iArr2[i16] > 0) {
                jArr = flags;
                NewAttributeBands attributeBands = this.attrMap.getAttributeBands(attributeLayoutArr[i16]);
                listArr[i16] = attributeBands.parseAttributes(inputStream2, iArr2[i16]);
                int iNumBackwardsCallables2 = attributeLayoutArr[i16].numBackwardsCallables();
                if (iNumBackwardsCallables2 > 0) {
                    int[] iArr5 = new int[iNumBackwardsCallables2];
                    System.arraycopy(iArrDecodeBandInt, i17, iArr5, 0, iNumBackwardsCallables2);
                    attributeBands.setBackwardsCalls(iArr5);
                    i17 += iNumBackwardsCallables2;
                }
                i16++;
                inputStream2 = inputStream;
                flags = jArr;
            } else {
                jArr = flags;
            }
            i16++;
            inputStream2 = inputStream;
            flags = jArr;
        }
        long[] jArr2 = flags;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        for (int i21 = 0; i21 < i7; i21 = i10 + 1) {
            int i22 = i18;
            int i23 = i19;
            if (attributeLayout.matches(jArr2[i21])) {
                i10 = i21;
                this.codeAttributes[i10].add(new LineNumberTableAttribute(iArrDecodeBandInt2[i22], iArrDecodeBandInt3[i22], iArrDecodeBandInt4[i22]));
                i18 = i22 + 1;
            } else {
                i10 = i21;
                i18 = i22;
            }
            if (attributeLayout2.matches(jArr2[i10])) {
                this.codeAttributes[i10].add(new LocalVariableTableAttribute(iArrDecodeBandInt5[i23], iArrDecodeBandInt6[i23], iArrDecodeBandInt7[i23], cPUTF8References[i23], cPSignatureReferences[i23], iArrDecodeBandInt8[i23]));
                i19 = i23 + 1;
            } else {
                i19 = i23;
            }
            if (attributeLayout3.matches(jArr2[i10])) {
                this.codeAttributes[i10].add(new LocalVariableTypeTableAttribute(iArrDecodeBandInt9[i20], iArr4[i20], iArrDecodeBandInt11[i20], cPUTF8References2[i20], cPSignatureReferences2[i20], iArrDecodeBandInt12[i20]));
                i20++;
            } else {
                i20 = i20;
            }
            int i24 = 0;
            while (i24 < i13) {
                AttributeLayout attributeLayout5 = attributeLayoutArr[i24];
                int i25 = i18;
                int i26 = i19;
                if (attributeLayout5 != null && attributeLayout5.matches(jArr2[i10])) {
                    this.codeAttributes[i10].add((Attribute) listArr[i24].get(0));
                    listArr[i24].remove(0);
                }
                i24++;
                i18 = i25;
                i19 = i26;
            }
        }
    }

    private void parseCodeBands(InputStream inputStream) {
        int i7;
        int i10 = 2;
        int iCountMatches = SegmentUtils.countMatches(this.methodFlags, this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_CODE, 2));
        int[] iArrDecodeBandInt = decodeBandInt("code_headers", inputStream, Codec.BYTE1, iCountMatches);
        boolean zHasAllCodeFlags = this.segment.getSegmentHeader().getOptions().hasAllCodeFlags();
        if (!zHasAllCodeFlags) {
            this.codeHasAttributes = new boolean[iCountMatches];
        }
        int i11 = 0;
        for (int i12 = 0; i12 < iCountMatches; i12++) {
            if (iArrDecodeBandInt[i12] == 0) {
                i11++;
                if (!zHasAllCodeFlags) {
                    this.codeHasAttributes[i12] = true;
                }
            }
        }
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        int[] iArrDecodeBandInt2 = decodeBandInt("code_max_stack", inputStream, bHSDCodec, i11);
        int[] iArrDecodeBandInt3 = decodeBandInt("code_max_na_locals", inputStream, bHSDCodec, i11);
        int[] iArrDecodeBandInt4 = decodeBandInt("code_handler_count", inputStream, bHSDCodec, i11);
        this.codeMaxStack = new int[iCountMatches];
        this.codeMaxNALocals = new int[iCountMatches];
        this.codeHandlerCount = new int[iCountMatches];
        int i13 = 0;
        int i14 = 0;
        while (i13 < iCountMatches) {
            int i15 = iArrDecodeBandInt[i13] & 255;
            if (i15 < 0) {
                throw new IllegalStateException("Shouldn't get here");
            }
            if (i15 == 0) {
                this.codeMaxStack[i13] = iArrDecodeBandInt2[i14];
                this.codeMaxNALocals[i13] = iArrDecodeBandInt3[i14];
                this.codeHandlerCount[i13] = iArrDecodeBandInt4[i14];
                i14++;
                i7 = i10;
            } else {
                i7 = i10;
                if (i15 <= 144) {
                    int i16 = i15 - 1;
                    this.codeMaxStack[i13] = i16 % 12;
                    this.codeMaxNALocals[i13] = i16 / 12;
                    this.codeHandlerCount[i13] = 0;
                } else if (i15 <= 208) {
                    int i17 = i15 - 145;
                    this.codeMaxStack[i13] = i17 % 8;
                    this.codeMaxNALocals[i13] = i17 / 8;
                    this.codeHandlerCount[i13] = 1;
                } else {
                    if (i15 > 255) {
                        throw new IllegalStateException("Shouldn't get here either");
                    }
                    int i18 = i15 - 209;
                    this.codeMaxStack[i13] = i18 % 7;
                    this.codeMaxNALocals[i13] = i18 / 7;
                    this.codeHandlerCount[i13] = i7;
                }
            }
            i13++;
            i10 = i7;
        }
        this.codeHandlerStartP = decodeBandInt("code_handler_start_P", inputStream, Codec.BCI5, this.codeHandlerCount);
        BHSDCodec bHSDCodec2 = Codec.BRANCH5;
        this.codeHandlerEndPO = decodeBandInt("code_handler_end_PO", inputStream, bHSDCodec2, this.codeHandlerCount);
        this.codeHandlerCatchPO = decodeBandInt("code_handler_catch_PO", inputStream, bHSDCodec2, this.codeHandlerCount);
        this.codeHandlerClassRCN = decodeBandInt("code_handler_class_RCN", inputStream, Codec.UNSIGNED5, this.codeHandlerCount);
        if (!zHasAllCodeFlags) {
            iCountMatches = i11;
        }
        List<Attribute>[] listArr = new List[iCountMatches];
        this.codeAttributes = listArr;
        Arrays.setAll(listArr, new org.apache.commons.compress.archivers.sevenz.d(1));
        parseCodeAttrBands(inputStream, iCountMatches);
    }

    private void parseFieldAttrBands(InputStream inputStream) {
        int i7;
        int[] iArr = this.classFieldCount;
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        long[][] flags = parseFlags("field_flags", inputStream, iArr, bHSDCodec, this.options.hasFieldFlagsHi());
        this.fieldFlags = flags;
        int i10 = 1;
        int[] iArrDecodeBandInt = decodeBandInt("field_attr_calls", inputStream, bHSDCodec, getCallCount(decodeBandInt("field_attr_indexes", inputStream, bHSDCodec, decodeBandInt("field_attr_count", inputStream, bHSDCodec, SegmentUtils.countBit16(flags))), this.fieldFlags, 1));
        this.fieldAttributes = new ArrayList[this.classCount][];
        for (int i11 = 0; i11 < this.classCount; i11++) {
            this.fieldAttributes[i11] = new ArrayList[this.fieldFlags[i11].length];
            for (int i12 = 0; i12 < this.fieldFlags[i11].length; i12++) {
                this.fieldAttributes[i11][i12] = new ArrayList<>();
            }
        }
        AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_CONSTANT_VALUE, 1);
        int iCountMatches = SegmentUtils.countMatches(this.fieldFlags, attributeLayout);
        BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
        int[] iArrDecodeBandInt2 = decodeBandInt("field_ConstantValue_KQ", inputStream, bHSDCodec2, iCountMatches);
        AttributeLayout attributeLayout2 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_SIGNATURE, 1);
        int[] iArrDecodeBandInt3 = decodeBandInt("field_Signature_RS", inputStream, bHSDCodec2, SegmentUtils.countMatches(this.fieldFlags, attributeLayout2));
        AttributeLayout attributeLayout3 = this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_DEPRECATED, 1);
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < this.classCount; i15++) {
            int i16 = 0;
            while (true) {
                long[] jArr = this.fieldFlags[i15];
                if (i16 < jArr.length) {
                    long j = jArr[i16];
                    if (attributeLayout3.matches(j)) {
                        this.fieldAttributes[i15][i16].add(new DeprecatedAttribute());
                    }
                    if (attributeLayout.matches(j)) {
                        long j3 = iArrDecodeBandInt2[i13];
                        String str = this.fieldDescr[i15][i16];
                        String strSubstring = str.substring(str.indexOf(58) + 1);
                        if (strSubstring.equals("B") || strSubstring.equals("S") || strSubstring.equals("C") || strSubstring.equals("Z")) {
                            strSubstring = "I";
                        }
                        this.fieldAttributes[i15][i16].add(new ConstantValueAttribute(attributeLayout.getValue(j3, strSubstring, this.cpBands.getConstantPool())));
                        i13++;
                    }
                    if (attributeLayout2.matches(j)) {
                        long j4 = iArrDecodeBandInt3[i14];
                        String str2 = this.fieldDescr[i15][i16];
                        this.fieldAttributes[i15][i16].add(new SignatureAttribute((CPUTF8) attributeLayout2.getValue(j4, str2.substring(str2.indexOf(58) + 1), this.cpBands.getConstantPool())));
                        i14++;
                    }
                    i16++;
                    i10 = i10;
                    iArrDecodeBandInt2 = iArrDecodeBandInt2;
                    iArrDecodeBandInt3 = iArrDecodeBandInt3;
                }
            }
        }
        int i17 = i10;
        int fieldMetadataBands = parseFieldMetadataBands(inputStream, iArrDecodeBandInt);
        int i18 = this.options.hasFieldFlagsHi() ? 62 : 31;
        int i19 = i18 + 1;
        AttributeLayout[] attributeLayoutArr = new AttributeLayout[i19];
        int[] iArr2 = new int[i19];
        List[] listArr = new List[i19];
        int i20 = 0;
        while (i20 < i18) {
            int i21 = i17;
            AttributeLayout attributeLayout4 = this.attrMap.getAttributeLayout(i20, i21);
            if (attributeLayout4 != null && !attributeLayout4.isDefaultLayout()) {
                attributeLayoutArr[i20] = attributeLayout4;
                iArr2[i20] = SegmentUtils.countMatches(this.fieldFlags, attributeLayout4);
            }
            i20++;
            i17 = i21;
        }
        for (int i22 = 0; i22 < i19; i22++) {
            if (iArr2[i22] > 0) {
                NewAttributeBands attributeBands = this.attrMap.getAttributeBands(attributeLayoutArr[i22]);
                listArr[i22] = attributeBands.parseAttributes(inputStream, iArr2[i22]);
                int iNumBackwardsCallables = attributeLayoutArr[i22].numBackwardsCallables();
                if (iNumBackwardsCallables > 0) {
                    int[] iArr3 = new int[iNumBackwardsCallables];
                    System.arraycopy(iArrDecodeBandInt, fieldMetadataBands, iArr3, 0, iNumBackwardsCallables);
                    attributeBands.setBackwardsCalls(iArr3);
                    fieldMetadataBands += iNumBackwardsCallables;
                }
            }
        }
        for (int i23 = 0; i23 < this.classCount; i23++) {
            int i24 = 0;
            while (true) {
                long[] jArr2 = this.fieldFlags[i23];
                if (i24 < jArr2.length) {
                    long j6 = jArr2[i24];
                    int i25 = 0;
                    for (int i26 = 0; i26 < i19; i26++) {
                        AttributeLayout attributeLayout5 = attributeLayoutArr[i26];
                        if (attributeLayout5 != null && attributeLayout5.matches(j6)) {
                            if (attributeLayoutArr[i26].getIndex() < 15) {
                                i7 = 0;
                                this.fieldAttributes[i23][i24].add(i25, (Attribute) listArr[i26].get(0));
                                i25++;
                            } else {
                                i7 = 0;
                                this.fieldAttributes[i23][i24].add((Attribute) listArr[i26].get(0));
                            }
                            listArr[i26].remove(i7);
                        }
                    }
                    i24++;
                }
            }
        }
    }

    private void parseFieldBands(InputStream inputStream) {
        int[][] iArrDecodeBandInt = decodeBandInt("field_descr", inputStream, Codec.DELTA5, this.classFieldCount);
        this.fieldDescrInts = iArrDecodeBandInt;
        this.fieldDescr = getReferences(iArrDecodeBandInt, this.cpBands.getCpDescriptor());
        parseFieldAttrBands(inputStream);
    }

    private int parseFieldMetadataBands(InputStream inputStream, int[] iArr) {
        int i7;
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
                i7 = 2;
            } else {
                i7 = 1;
            }
        } else if (iCountMatches2 > 0) {
            iArr3[1] = iArr[0];
            i7 = 1;
        } else {
            i7 = 0;
        }
        MetadataBandGroup[] metadata = parseMetadata(inputStream, strArr, iArr2, iArr3, "field");
        List<Attribute> attributes = metadata[0].getAttributes();
        List<Attribute> attributes2 = metadata[1].getAttributes();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < this.fieldFlags.length; i12++) {
            int i13 = 0;
            while (true) {
                long[] jArr = this.fieldFlags[i12];
                if (i13 < jArr.length) {
                    if (attributeLayout.matches(jArr[i13])) {
                        this.fieldAttributes[i12][i13].add(attributes.get(i10));
                        i10++;
                    }
                    if (attributeLayout2.matches(this.fieldFlags[i12][i13])) {
                        this.fieldAttributes[i12][i13].add(attributes2.get(i11));
                        i11++;
                    }
                    i13++;
                }
            }
        }
        return i7;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0110  */
    private MetadataBandGroup[] parseMetadata(InputStream inputStream, String[] strArr, int[] iArr, int[] iArr2, String str) {
        int i7;
        InputStream inputStream2 = inputStream;
        String[] strArr2 = strArr;
        MetadataBandGroup[] metadataBandGroupArr = new MetadataBandGroup[strArr2.length];
        int i10 = 0;
        while (i10 < strArr2.length) {
            metadataBandGroupArr[i10] = new MetadataBandGroup(strArr2[i10], this.cpBands);
            String str2 = strArr2[i10];
            if (str2.indexOf(80) >= 0) {
                metadataBandGroupArr[i10].param_NB = decodeBandInt(a0.c.p(str, "_", str2, "_param_NB"), inputStream2, Codec.BYTE1, iArr[i10]);
            }
            if (str2.equals("AD")) {
                i7 = iArr[i10];
            } else {
                MetadataBandGroup metadataBandGroup = metadataBandGroupArr[i10];
                String strP = a0.c.p(str, "_", str2, "_anno_N");
                BHSDCodec bHSDCodec = Codec.UNSIGNED5;
                metadataBandGroup.anno_N = decodeBandInt(strP, inputStream2, bHSDCodec, iArr[i10]);
                metadataBandGroupArr[i10].type_RS = parseCPSignatureReferences(a0.c.p(str, "_", str2, "_type_RS"), inputStream2, bHSDCodec, metadataBandGroupArr[i10].anno_N);
                metadataBandGroupArr[i10].pair_N = decodeBandInt(a0.c.p(str, "_", str2, "_pair_N"), inputStream2, bHSDCodec, metadataBandGroupArr[i10].anno_N);
                i7 = 0;
                for (int[] iArr3 : metadataBandGroupArr[i10].pair_N) {
                    for (int i11 : iArr3) {
                        i7 += i11;
                    }
                }
                metadataBandGroupArr[i10].name_RU = parseCPUTF8References(a0.c.p(str, "_", str2, "_name_RU"), inputStream2, Codec.UNSIGNED5, i7);
            }
            metadataBandGroupArr[i10].T = decodeBandInt(a0.c.p(str, "_", str2, "_T"), inputStream2, Codec.BYTE1, i7 + iArr2[i10]);
            int[] iArr4 = metadataBandGroupArr[i10].T;
            int length = iArr4.length;
            MetadataBandGroup[] metadataBandGroupArr2 = metadataBandGroupArr;
            int i12 = i10;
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
            while (i13 < length) {
                int[] iArr5 = iArr4;
                char c5 = (char) iArr5[i13];
                int i23 = length;
                if (c5 == '@') {
                    i18++;
                } else if (c5 == 'F') {
                    i20++;
                } else if (c5 == 'S') {
                    i14++;
                } else if (c5 == 'c') {
                    i17++;
                } else if (c5 == 'e') {
                    i22++;
                } else if (c5 == 's') {
                    i15++;
                } else if (c5 == 'I') {
                    i14++;
                } else if (c5 == 'J') {
                    i21++;
                } else if (c5 == 'Z') {
                    i14++;
                } else if (c5 != '[') {
                    switch (c5) {
                        case 'B':
                        case 'C':
                            i14++;
                            break;
                        case 'D':
                            i19++;
                            break;
                    }
                } else {
                    i16++;
                }
                i13++;
                iArr4 = iArr5;
                length = i23;
            }
            MetadataBandGroup metadataBandGroup2 = metadataBandGroupArr2[i12];
            String strP2 = a0.c.p(str, "_", str2, "_caseI_KI");
            BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
            metadataBandGroup2.caseI_KI = parseCPIntReferences(strP2, inputStream2, bHSDCodec2, i14);
            metadataBandGroupArr2[i12].caseD_KD = parseCPDoubleReferences(a0.c.p(str, "_", str2, "_caseD_KD"), inputStream2, bHSDCodec2, i19);
            metadataBandGroupArr2[i12].caseF_KF = parseCPFloatReferences(a0.c.p(str, "_", str2, "_caseF_KF"), inputStream2, bHSDCodec2, i20);
            metadataBandGroupArr2[i12].caseJ_KJ = parseCPLongReferences(a0.c.p(str, "_", str2, "_caseJ_KJ"), inputStream2, bHSDCodec2, i21);
            metadataBandGroupArr2[i12].casec_RS = parseCPSignatureReferences(a0.c.p(str, "_", str2, "_casec_RS"), inputStream2, bHSDCodec2, i17);
            int i24 = i22;
            metadataBandGroupArr2[i12].caseet_RS = parseReferences(a0.c.p(str, "_", str2, "_caseet_RS"), inputStream2, bHSDCodec2, i24, this.cpBands.getCpSignature());
            inputStream2 = inputStream;
            metadataBandGroupArr2[i12].caseec_RU = parseReferences(a0.c.p(str, "_", str2, "_caseec_RU"), inputStream2, bHSDCodec2, i24, this.cpBands.getCpUTF8());
            metadataBandGroupArr2[i12].cases_RU = parseCPUTF8References(a0.c.p(str, "_", str2, "_cases_RU"), inputStream2, bHSDCodec2, i15);
            metadataBandGroupArr2[i12].casearray_N = decodeBandInt(a0.c.p(str, "_", str2, "_casearray_N"), inputStream2, bHSDCodec2, i16);
            metadataBandGroupArr2[i12].nesttype_RS = parseCPUTF8References(a0.c.p(str, "_", str2, "_nesttype_RS"), inputStream2, bHSDCodec2, i18);
            metadataBandGroupArr2[i12].nestpair_N = decodeBandInt(a0.c.p(str, "_", str2, "_nestpair_N"), inputStream2, bHSDCodec2, i18);
            int i25 = 0;
            for (int i26 : metadataBandGroupArr2[i12].nestpair_N) {
                i25 += i26;
            }
            metadataBandGroupArr2[i12].nestname_RU = parseCPUTF8References(a0.c.p(str, "_", str2, "_nestname_RU"), inputStream2, Codec.UNSIGNED5, i25);
            i10 = i12 + 1;
            strArr2 = strArr;
            metadataBandGroupArr = metadataBandGroupArr2;
        }
        return metadataBandGroupArr;
    }

    private void parseMethodAttrBands(InputStream inputStream) {
        int i7;
        int[] iArr;
        int[] iArr2 = this.classMethodCount;
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        long[][] flags = parseFlags("method_flags", inputStream, iArr2, bHSDCodec, this.options.hasMethodFlagsHi());
        this.methodFlags = flags;
        this.methodAttrCalls = decodeBandInt("method_attr_calls", inputStream, bHSDCodec, getCallCount(decodeBandInt("method_attr_indexes", inputStream, bHSDCodec, decodeBandInt("method_attr_count", inputStream, bHSDCodec, SegmentUtils.countBit16(flags))), this.methodFlags, 2));
        this.methodAttributes = new ArrayList[this.classCount][];
        for (int i10 = 0; i10 < this.classCount; i10++) {
            this.methodAttributes[i10] = new ArrayList[this.methodFlags[i10].length];
            for (int i11 = 0; i11 < this.methodFlags[i10].length; i11++) {
                this.methodAttributes[i10][i11] = new ArrayList<>();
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
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < this.methodAttributes.length; i14++) {
            int i15 = 0;
            while (i15 < this.methodAttributes[i14].length) {
                long j = this.methodFlags[i14][i15];
                if (attributeLayout.matches(j)) {
                    int i16 = iArrDecodeBandInt[i12];
                    int[] iArr3 = iArrDecodeBandInt2[i12];
                    CPClass[] cPClassArr = new CPClass[i16];
                    int i17 = 0;
                    while (i17 < i16) {
                        int i18 = i17;
                        cPClassArr[i18] = this.cpBands.cpClassValue(iArr3[i18]);
                        i17 = i18 + 1;
                        i16 = i16;
                    }
                    this.methodAttributes[i14][i15].add(new ExceptionsAttribute(cPClassArr));
                    i12++;
                }
                if (attributeLayout2.matches(j)) {
                    long j3 = iArrDecodeBandInt3[i13];
                    String str = this.methodDescr[i14][i15];
                    iArr = iArrDecodeBandInt;
                    String strSubstring = str.substring(str.indexOf(58) + 1);
                    if (strSubstring.equals("B") || strSubstring.equals("H")) {
                        strSubstring = "I";
                    }
                    this.methodAttributes[i14][i15].add(new SignatureAttribute((CPUTF8) attributeLayout2.getValue(j3, strSubstring, this.cpBands.getConstantPool())));
                    i13++;
                } else {
                    iArr = iArrDecodeBandInt;
                }
                if (attributeLayout3.matches(j)) {
                    this.methodAttributes[i14][i15].add(new DeprecatedAttribute());
                }
                i15++;
                iArrDecodeBandInt = iArr;
                attributeLayout = attributeLayout;
            }
        }
        int methodMetadataBands = parseMethodMetadataBands(inputStream, this.methodAttrCalls);
        int i19 = this.options.hasMethodFlagsHi() ? 62 : 31;
        int i20 = i19 + 1;
        AttributeLayout[] attributeLayoutArr = new AttributeLayout[i20];
        int[] iArr4 = new int[i20];
        for (int i21 = 0; i21 < i19; i21++) {
            AttributeLayout attributeLayout4 = this.attrMap.getAttributeLayout(i21, 2);
            if (attributeLayout4 != null && !attributeLayout4.isDefaultLayout()) {
                attributeLayoutArr[i21] = attributeLayout4;
                iArr4[i21] = SegmentUtils.countMatches(this.methodFlags, attributeLayout4);
            }
        }
        List[] listArr = new List[i20];
        for (int i22 = 0; i22 < i20; i22++) {
            if (iArr4[i22] > 0) {
                NewAttributeBands attributeBands = this.attrMap.getAttributeBands(attributeLayoutArr[i22]);
                listArr[i22] = attributeBands.parseAttributes(inputStream, iArr4[i22]);
                int iNumBackwardsCallables = attributeLayoutArr[i22].numBackwardsCallables();
                if (iNumBackwardsCallables > 0) {
                    int[] iArr5 = new int[iNumBackwardsCallables];
                    System.arraycopy(this.methodAttrCalls, methodMetadataBands, iArr5, 0, iNumBackwardsCallables);
                    attributeBands.setBackwardsCalls(iArr5);
                    methodMetadataBands += iNumBackwardsCallables;
                }
            }
        }
        for (int i23 = 0; i23 < this.methodAttributes.length; i23++) {
            for (int i24 = 0; i24 < this.methodAttributes[i23].length; i24++) {
                long j4 = this.methodFlags[i23][i24];
                int i25 = 0;
                for (int i26 = 0; i26 < i20; i26++) {
                    AttributeLayout attributeLayout5 = attributeLayoutArr[i26];
                    if (attributeLayout5 != null && attributeLayout5.matches(j4)) {
                        if (attributeLayoutArr[i26].getIndex() < 15) {
                            i7 = 0;
                            this.methodAttributes[i23][i24].add(i25, (Attribute) listArr[i26].get(0));
                            i25++;
                        } else {
                            i7 = 0;
                            this.methodAttributes[i23][i24].add((Attribute) listArr[i26].get(0));
                        }
                        listArr[i26].remove(i7);
                    }
                }
            }
        }
    }

    private void parseMethodBands(InputStream inputStream) {
        int[][] iArrDecodeBandInt = decodeBandInt("method_descr", inputStream, Codec.MDELTA5, this.classMethodCount);
        this.methodDescrInts = iArrDecodeBandInt;
        this.methodDescr = getReferences(iArrDecodeBandInt, this.cpBands.getCpDescriptor());
        parseMethodAttrBands(inputStream);
    }

    private int parseMethodMetadataBands(InputStream inputStream, int[] iArr) {
        String[] strArr = {"RVA", "RIA", "RVPA", "RIPA", "AD"};
        int[] iArr2 = {0, 0, 0, 0, 0};
        AttributeLayout[] attributeLayoutArr = {this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_VISIBLE_ANNOTATIONS, 2), this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_INVISIBLE_ANNOTATIONS, 2), this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_VISIBLE_PARAMETER_ANNOTATIONS, 2), this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_RUNTIME_INVISIBLE_PARAMETER_ANNOTATIONS, 2), this.attrMap.getAttributeLayout(AttributeLayout.ATTRIBUTE_ANNOTATION_DEFAULT, 2)};
        Arrays.setAll(iArr2, new a(0, this, attributeLayoutArr));
        int[] iArr3 = new int[5];
        int i7 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            if (iArr2[i11] > 0) {
                i7++;
                iArr3[i11] = iArr[i10];
                i10++;
            } else {
                iArr3[i11] = 0;
            }
        }
        MetadataBandGroup[] metadata = parseMetadata(inputStream, strArr, iArr2, iArr3, "method");
        List[] listArr = new List[5];
        int[] iArr4 = new int[5];
        for (int i12 = 0; i12 < metadata.length; i12++) {
            listArr[i12] = metadata[i12].getAttributes();
            iArr4[i12] = 0;
        }
        for (int i13 = 0; i13 < this.methodFlags.length; i13++) {
            for (int i14 = 0; i14 < this.methodFlags[i13].length; i14++) {
                for (int i15 = 0; i15 < 5; i15++) {
                    if (attributeLayoutArr[i15].matches(this.methodFlags[i13][i14])) {
                        ArrayList<Attribute> arrayList = this.methodAttributes[i13][i14];
                        List list = listArr[i15];
                        int i16 = iArr4[i15];
                        iArr4[i15] = i16 + 1;
                        arrayList.add((Attribute) list.get(i16));
                    }
                }
            }
        }
        return i7;
    }

    public ArrayList<Attribute>[] getClassAttributes() {
        return this.classAttributes;
    }

    public int[] getClassFieldCount() {
        return this.classFieldCount;
    }

    public long[] getClassFlags() {
        if (this.classAccessFlags == null) {
            int i7 = 0;
            long j = 32767;
            for (int i10 = 0; i10 < 16; i10++) {
                AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(i10, 0);
                if (attributeLayout != null && !attributeLayout.isDefaultLayout()) {
                    j &= (long) (~(1 << i10));
                }
            }
            this.classAccessFlags = new long[this.classFlags.length];
            while (true) {
                long[] jArr = this.classFlags;
                if (i7 >= jArr.length) {
                    break;
                }
                this.classAccessFlags[i7] = jArr[i7] & j;
                i7++;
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
            for (int i7 = 0; i7 < 16; i7++) {
                AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(i7, 1);
                if (attributeLayout != null && !attributeLayout.isDefaultLayout()) {
                    j &= (long) (~(1 << i7));
                }
            }
            this.fieldAccessFlags = new long[this.fieldFlags.length][];
            int i10 = 0;
            while (true) {
                long[][] jArr = this.fieldFlags;
                if (i10 >= jArr.length) {
                    break;
                }
                this.fieldAccessFlags[i10] = new long[jArr[i10].length];
                int i11 = 0;
                while (true) {
                    long[] jArr2 = this.fieldFlags[i10];
                    if (i11 < jArr2.length) {
                        this.fieldAccessFlags[i10][i11] = jArr2[i11] & j;
                        i11++;
                    }
                }
                i10++;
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
            for (int i7 = 0; i7 < 16; i7++) {
                AttributeLayout attributeLayout = this.attrMap.getAttributeLayout(i7, 2);
                if (attributeLayout != null && !attributeLayout.isDefaultLayout()) {
                    j &= (long) (~(1 << i7));
                }
            }
            this.methodAccessFlags = new long[this.methodFlags.length][];
            int i10 = 0;
            while (true) {
                long[][] jArr = this.methodFlags;
                if (i10 >= jArr.length) {
                    break;
                }
                this.methodAccessFlags[i10] = new long[jArr[i10].length];
                int i11 = 0;
                while (true) {
                    long[] jArr2 = this.methodFlags[i10];
                    if (i11 < jArr2.length) {
                        this.methodAccessFlags[i10][i11] = jArr2[i11] & j;
                        i11++;
                    }
                }
                i10++;
            }
        }
        return this.methodAccessFlags;
    }

    public ArrayList<List<Attribute>> getOrderedCodeAttributes() {
        return (ArrayList) Stream.of((Object[]) this.codeAttributes).map(new org.apache.commons.compress.archivers.sevenz.e(2)).collect(Collectors.toCollection(new org.apache.commons.compress.archivers.zip.a(14)));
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
