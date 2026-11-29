package org.apache.commons.compress.harmony.pack200;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.objectweb.asm.Label;

/* JADX INFO: loaded from: classes.dex */
public class BcBands extends BandSet {
    private static final int ALOAD_0 = 42;
    private static final int IINC = 132;
    private static final int INVOKEINTERFACE = 185;
    private static final int LOOKUPSWITCH = 171;
    private static final int MULTIANEWARRAY = 197;
    private static final int TABLESWITCH = 170;
    private static final int WIDE = 196;
    private static final int endMarker = 255;
    private final IntList bcByte;
    private final IntList bcCaseCount;
    private final IntList bcCaseValue;
    private final List<CPClass> bcClassRef;
    private final IntList bcCodes;
    private final List<CPDouble> bcDoubleRef;
    private final List<CPMethodOrField> bcFieldRef;
    private final List<CPFloat> bcFloatRef;
    private final List<CPMethodOrField> bcIMethodRef;
    private List bcInitRef;
    private final List<CPInt> bcIntref;
    private final List bcLabel;
    private final IntList bcLabelRelativeOffsets;
    private final IntList bcLocal;
    private final List<CPLong> bcLongRef;
    private final List<CPMethodOrField> bcMethodRef;
    private final IntList bcShort;
    private final List<CPString> bcStringRef;
    private final List bcSuperField;
    private List bcSuperMethod;
    private List bcThisField;
    private List bcThisMethod;
    private final IntList bciRenumbering;
    private int byteCodeOffset;
    private final CpBands cpBands;
    private String currentClass;
    private String currentNewClass;
    private final Map<Label, Integer> labelsToOffsets;
    private int renumberedOffset;
    private final Segment segment;
    private String superClass;

    public BcBands(CpBands cpBands, Segment segment, int i7) {
        super(i7, segment.getSegmentHeader());
        this.bcCodes = new IntList();
        this.bcCaseCount = new IntList();
        this.bcCaseValue = new IntList();
        this.bcByte = new IntList();
        this.bcShort = new IntList();
        this.bcLocal = new IntList();
        this.bcLabel = new ArrayList();
        this.bcIntref = new ArrayList();
        this.bcFloatRef = new ArrayList();
        this.bcLongRef = new ArrayList();
        this.bcDoubleRef = new ArrayList();
        this.bcStringRef = new ArrayList();
        this.bcClassRef = new ArrayList();
        this.bcFieldRef = new ArrayList();
        this.bcMethodRef = new ArrayList();
        this.bcIMethodRef = new ArrayList();
        this.bcThisField = new ArrayList();
        this.bcSuperField = new ArrayList();
        this.bcThisMethod = new ArrayList();
        this.bcSuperMethod = new ArrayList();
        this.bcInitRef = new ArrayList();
        this.bciRenumbering = new IntList();
        this.labelsToOffsets = new HashMap();
        this.bcLabelRelativeOffsets = new IntList();
        this.cpBands = cpBands;
        this.segment = segment;
    }

    private List<Integer> getIndexInClass(List<CPMethodOrField> list) {
        return (List) list.stream().collect(Collectors.mapping(new i(0), Collectors.toList()));
    }

    private List<Integer> getIndexInClassForConstructor(List<CPMethodOrField> list) {
        return (List) list.stream().collect(Collectors.mapping(new i(1), Collectors.toList()));
    }

    private void updateRenumbering() {
        if (this.bciRenumbering.isEmpty()) {
            this.bciRenumbering.add(0);
        }
        this.renumberedOffset++;
        for (int size = this.bciRenumbering.size(); size < this.byteCodeOffset; size++) {
            this.bciRenumbering.add(-1);
        }
        this.bciRenumbering.add(this.renumberedOffset);
    }

    public void finaliseBands() {
        this.bcThisField = getIndexInClass(this.bcThisField);
        this.bcThisMethod = getIndexInClass(this.bcThisMethod);
        this.bcSuperMethod = getIndexInClass(this.bcSuperMethod);
        this.bcInitRef = getIndexInClassForConstructor(this.bcInitRef);
    }

    @Override // org.apache.commons.compress.harmony.pack200.BandSet
    public void pack(OutputStream outputStream) throws IOException {
        PackingUtils.log("Writing byte code bands...");
        int[] array = this.bcCodes.toArray();
        BHSDCodec bHSDCodec = Codec.BYTE1;
        byte[] bArrEncodeBandInt = encodeBandInt("bcCodes", array, bHSDCodec);
        StringBuilder sbN = okio.a.n(outputStream, bArrEncodeBandInt, "Wrote ");
        sbN.append(bArrEncodeBandInt.length);
        sbN.append(" bytes from bcCodes[");
        sbN.append(this.bcCodes.size());
        sbN.append("]");
        PackingUtils.log(sbN.toString());
        int[] array2 = this.bcCaseCount.toArray();
        BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
        byte[] bArrEncodeBandInt2 = encodeBandInt("bcCaseCount", array2, bHSDCodec2);
        StringBuilder sbN2 = okio.a.n(outputStream, bArrEncodeBandInt2, "Wrote ");
        sbN2.append(bArrEncodeBandInt2.length);
        sbN2.append(" bytes from bcCaseCount[");
        sbN2.append(this.bcCaseCount.size());
        sbN2.append("]");
        PackingUtils.log(sbN2.toString());
        int[] array3 = this.bcCaseValue.toArray();
        BHSDCodec bHSDCodec3 = Codec.DELTA5;
        byte[] bArrEncodeBandInt3 = encodeBandInt("bcCaseValue", array3, bHSDCodec3);
        StringBuilder sbN3 = okio.a.n(outputStream, bArrEncodeBandInt3, "Wrote ");
        sbN3.append(bArrEncodeBandInt3.length);
        sbN3.append(" bytes from bcCaseValue[");
        sbN3.append(this.bcCaseValue.size());
        sbN3.append("]");
        PackingUtils.log(sbN3.toString());
        byte[] bArrEncodeBandInt4 = encodeBandInt("bcByte", this.bcByte.toArray(), bHSDCodec);
        outputStream.write(bArrEncodeBandInt4);
        PackingUtils.log("Wrote " + bArrEncodeBandInt4.length + " bytes from bcByte[" + this.bcByte.size() + "]");
        byte[] bArrEncodeBandInt5 = encodeBandInt("bcShort", this.bcShort.toArray(), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt5);
        PackingUtils.log("Wrote " + bArrEncodeBandInt5.length + " bytes from bcShort[" + this.bcShort.size() + "]");
        byte[] bArrEncodeBandInt6 = encodeBandInt("bcLocal", this.bcLocal.toArray(), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt6);
        PackingUtils.log("Wrote " + bArrEncodeBandInt6.length + " bytes from bcLocal[" + this.bcLocal.size() + "]");
        byte[] bArrEncodeBandInt7 = encodeBandInt("bcLabel", integerListToArray(this.bcLabel), Codec.BRANCH5);
        StringBuilder sbN4 = okio.a.n(outputStream, bArrEncodeBandInt7, "Wrote ");
        sbN4.append(bArrEncodeBandInt7.length);
        sbN4.append(" bytes from bcLabel[");
        okio.a.s(this.bcLabel, sbN4, "]");
        byte[] bArrEncodeBandInt8 = encodeBandInt("bcIntref", cpEntryListToArray(this.bcIntref), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt8);
        StringBuilder sb = new StringBuilder("Wrote ");
        sb.append(bArrEncodeBandInt8.length);
        sb.append(" bytes from bcIntref[");
        okio.a.s(this.bcIntref, sb, "]");
        byte[] bArrEncodeBandInt9 = encodeBandInt("bcFloatRef", cpEntryListToArray(this.bcFloatRef), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt9);
        StringBuilder sb2 = new StringBuilder("Wrote ");
        sb2.append(bArrEncodeBandInt9.length);
        sb2.append(" bytes from bcFloatRef[");
        okio.a.s(this.bcFloatRef, sb2, "]");
        byte[] bArrEncodeBandInt10 = encodeBandInt("bcLongRef", cpEntryListToArray(this.bcLongRef), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt10);
        StringBuilder sb3 = new StringBuilder("Wrote ");
        sb3.append(bArrEncodeBandInt10.length);
        sb3.append(" bytes from bcLongRef[");
        okio.a.s(this.bcLongRef, sb3, "]");
        byte[] bArrEncodeBandInt11 = encodeBandInt("bcDoubleRef", cpEntryListToArray(this.bcDoubleRef), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt11);
        StringBuilder sb4 = new StringBuilder("Wrote ");
        sb4.append(bArrEncodeBandInt11.length);
        sb4.append(" bytes from bcDoubleRef[");
        okio.a.s(this.bcDoubleRef, sb4, "]");
        byte[] bArrEncodeBandInt12 = encodeBandInt("bcStringRef", cpEntryListToArray(this.bcStringRef), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt12);
        StringBuilder sb5 = new StringBuilder("Wrote ");
        sb5.append(bArrEncodeBandInt12.length);
        sb5.append(" bytes from bcStringRef[");
        okio.a.s(this.bcStringRef, sb5, "]");
        byte[] bArrEncodeBandInt13 = encodeBandInt("bcClassRef", cpEntryOrNullListToArray(this.bcClassRef), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt13);
        StringBuilder sb6 = new StringBuilder("Wrote ");
        sb6.append(bArrEncodeBandInt13.length);
        sb6.append(" bytes from bcClassRef[");
        okio.a.s(this.bcClassRef, sb6, "]");
        byte[] bArrEncodeBandInt14 = encodeBandInt("bcFieldRef", cpEntryListToArray(this.bcFieldRef), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt14);
        StringBuilder sb7 = new StringBuilder("Wrote ");
        sb7.append(bArrEncodeBandInt14.length);
        sb7.append(" bytes from bcFieldRef[");
        okio.a.s(this.bcFieldRef, sb7, "]");
        byte[] bArrEncodeBandInt15 = encodeBandInt("bcMethodRef", cpEntryListToArray(this.bcMethodRef), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt15);
        StringBuilder sb8 = new StringBuilder("Wrote ");
        sb8.append(bArrEncodeBandInt15.length);
        sb8.append(" bytes from bcMethodRef[");
        okio.a.s(this.bcMethodRef, sb8, "]");
        byte[] bArrEncodeBandInt16 = encodeBandInt("bcIMethodRef", cpEntryListToArray(this.bcIMethodRef), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt16);
        StringBuilder sb9 = new StringBuilder("Wrote ");
        sb9.append(bArrEncodeBandInt16.length);
        sb9.append(" bytes from bcIMethodRef[");
        okio.a.s(this.bcIMethodRef, sb9, "]");
        byte[] bArrEncodeBandInt17 = encodeBandInt("bcThisField", integerListToArray(this.bcThisField), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt17);
        StringBuilder sb10 = new StringBuilder("Wrote ");
        sb10.append(bArrEncodeBandInt17.length);
        sb10.append(" bytes from bcThisField[");
        okio.a.s(this.bcThisField, sb10, "]");
        byte[] bArrEncodeBandInt18 = encodeBandInt("bcSuperField", integerListToArray(this.bcSuperField), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt18);
        StringBuilder sb11 = new StringBuilder("Wrote ");
        sb11.append(bArrEncodeBandInt18.length);
        sb11.append(" bytes from bcSuperField[");
        okio.a.s(this.bcSuperField, sb11, "]");
        byte[] bArrEncodeBandInt19 = encodeBandInt("bcThisMethod", integerListToArray(this.bcThisMethod), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt19);
        StringBuilder sb12 = new StringBuilder("Wrote ");
        sb12.append(bArrEncodeBandInt19.length);
        sb12.append(" bytes from bcThisMethod[");
        okio.a.s(this.bcThisMethod, sb12, "]");
        byte[] bArrEncodeBandInt20 = encodeBandInt("bcSuperMethod", integerListToArray(this.bcSuperMethod), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt20);
        StringBuilder sb13 = new StringBuilder("Wrote ");
        sb13.append(bArrEncodeBandInt20.length);
        sb13.append(" bytes from bcSuperMethod[");
        okio.a.s(this.bcSuperMethod, sb13, "]");
        byte[] bArrEncodeBandInt21 = encodeBandInt("bcInitRef", integerListToArray(this.bcInitRef), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt21);
        StringBuilder sb14 = new StringBuilder("Wrote ");
        sb14.append(bArrEncodeBandInt21.length);
        sb14.append(" bytes from bcInitRef[");
        okio.a.s(this.bcInitRef, sb14, "]");
    }

    public void setCurrentClass(String str, String str2) {
        this.currentClass = str;
        this.superClass = str2;
    }

    public void visitEnd() {
        for (int i7 = 0; i7 < this.bciRenumbering.size(); i7++) {
            if (this.bciRenumbering.get(i7) == -1) {
                this.bciRenumbering.remove(i7);
                IntList intList = this.bciRenumbering;
                int i10 = this.renumberedOffset + 1;
                this.renumberedOffset = i10;
                intList.add(i7, i10);
            }
        }
        int i11 = this.renumberedOffset;
        if (i11 != 0) {
            if (i11 + 1 != this.bciRenumbering.size()) {
                throw new IllegalStateException("Mistake made with renumbering");
            }
            for (int size = this.bcLabel.size() - 1; size >= 0; size--) {
                Object obj = this.bcLabel.get(size);
                if (obj instanceof Integer) {
                    break;
                }
                if (obj instanceof Label) {
                    this.bcLabel.remove(size);
                    this.bcLabel.add(size, Integer.valueOf(this.bciRenumbering.get(this.labelsToOffsets.get(obj).intValue()) - this.bciRenumbering.get(this.bcLabelRelativeOffsets.get(size))));
                }
            }
            this.bcCodes.add(endMarker);
            this.segment.getClassBands().doBciRenumbering(this.bciRenumbering, this.labelsToOffsets);
            this.bciRenumbering.clear();
            this.labelsToOffsets.clear();
            this.byteCodeOffset = 0;
            this.renumberedOffset = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002c  */
    public void visitFieldInsn(int i7, String str, String str2, String str3) {
        boolean z10;
        this.byteCodeOffset += 3;
        updateRenumbering();
        if (this.bcCodes.size() > 0) {
            IntList intList = this.bcCodes;
            z10 = true;
            if (intList.get(intList.size() - 1) == 42) {
                IntList intList2 = this.bcCodes;
                intList2.remove(intList2.size() - 1);
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        CPMethodOrField cPField = this.cpBands.getCPField(str, str2, str3);
        if (z10) {
            i7 += 7;
        }
        if (str.equals(this.currentClass)) {
            i7 += 24;
            this.bcThisField.add(cPField);
        } else {
            if (z10) {
                i7 -= 7;
                this.bcCodes.add(42);
            }
            this.bcFieldRef.add(cPField);
        }
        this.bcCodes.add(i7);
    }

    public void visitIincInsn(int i7, int i10) {
        if (i7 > endMarker || i10 > endMarker) {
            this.byteCodeOffset += 6;
            this.bcCodes.add(WIDE);
            this.bcCodes.add(IINC);
            this.bcLocal.add(i7);
            this.bcShort.add(i10);
        } else {
            this.byteCodeOffset += 3;
            this.bcCodes.add(IINC);
            this.bcLocal.add(i7);
            this.bcByte.add(i10 & endMarker);
        }
        updateRenumbering();
    }

    public void visitInsn(int i7) {
        if (i7 >= 202) {
            throw new IllegalArgumentException("Non-standard bytecode instructions not supported");
        }
        this.bcCodes.add(i7);
        this.byteCodeOffset++;
        updateRenumbering();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    public void visitIntInsn(int i7, int i10) {
        if (i7 == 16) {
            this.bcCodes.add(i7);
            this.bcByte.add(i10 & endMarker);
            this.byteCodeOffset += 2;
        } else if (i7 == 17) {
            this.bcCodes.add(i7);
            this.bcShort.add(i10);
            this.byteCodeOffset += 3;
        } else if (i7 == 188) {
            this.bcCodes.add(i7);
            this.bcByte.add(i10 & endMarker);
            this.byteCodeOffset += 2;
        }
        updateRenumbering();
    }

    public void visitJumpInsn(int i7, Label label) {
        this.bcCodes.add(i7);
        this.bcLabel.add(label);
        this.bcLabelRelativeOffsets.add(this.byteCodeOffset);
        this.byteCodeOffset += 3;
        updateRenumbering();
    }

    public void visitLabel(Label label) {
        this.labelsToOffsets.put(label, Integer.valueOf(this.byteCodeOffset));
    }

    public void visitLdcInsn(Object obj) {
        CPConstant<?> constant = this.cpBands.getConstant(obj);
        if (this.segment.lastConstantHadWideIndex() || (constant instanceof CPLong) || (constant instanceof CPDouble)) {
            this.byteCodeOffset += 3;
            if (constant instanceof CPInt) {
                this.bcCodes.add(237);
                this.bcIntref.add((CPInt) constant);
            } else if (constant instanceof CPFloat) {
                this.bcCodes.add(238);
                this.bcFloatRef.add((CPFloat) constant);
            } else if (constant instanceof CPLong) {
                this.bcCodes.add(20);
                this.bcLongRef.add((CPLong) constant);
            } else if (constant instanceof CPDouble) {
                this.bcCodes.add(239);
                this.bcDoubleRef.add((CPDouble) constant);
            } else if (constant instanceof CPString) {
                this.bcCodes.add(19);
                this.bcStringRef.add((CPString) constant);
            } else {
                if (!(constant instanceof CPClass)) {
                    throw new IllegalArgumentException("Constant should not be null");
                }
                this.bcCodes.add(236);
                this.bcClassRef.add((CPClass) constant);
            }
        } else {
            this.byteCodeOffset += 2;
            if (constant instanceof CPInt) {
                this.bcCodes.add(234);
                this.bcIntref.add((CPInt) constant);
            } else if (constant instanceof CPFloat) {
                this.bcCodes.add(235);
                this.bcFloatRef.add((CPFloat) constant);
            } else if (constant instanceof CPString) {
                this.bcCodes.add(18);
                this.bcStringRef.add((CPString) constant);
            } else if (constant instanceof CPClass) {
                this.bcCodes.add(233);
                this.bcClassRef.add((CPClass) constant);
            }
        }
        updateRenumbering();
    }

    public void visitLookupSwitchInsn(Label label, int[] iArr, Label[] labelArr) {
        this.bcCodes.add(LOOKUPSWITCH);
        this.bcLabel.add(label);
        this.bcLabelRelativeOffsets.add(this.byteCodeOffset);
        this.bcCaseCount.add(iArr.length);
        for (int i7 = 0; i7 < labelArr.length; i7++) {
            this.bcCaseValue.add(iArr[i7]);
            this.bcLabel.add(labelArr[i7]);
            this.bcLabelRelativeOffsets.add(this.byteCodeOffset);
        }
        int i10 = this.byteCodeOffset;
        this.byteCodeOffset = (iArr.length * 8) + ((i10 + 1) % 4 != 0 ? 4 - ((i10 + 1) % 4) : 0) + 9 + i10;
        updateRenumbering();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0048  */
    public void visitMethodInsn(int i7, String str, String str2, String str3) {
        boolean z10;
        int i10 = this.byteCodeOffset;
        this.byteCodeOffset = i10 + 3;
        switch (i7) {
            case 182:
            case 183:
            case 184:
                if (this.bcCodes.size() > 0) {
                    IntList intList = this.bcCodes;
                    z10 = true;
                    if (intList.get(intList.size() - 1) == 42) {
                        IntList intList2 = this.bcCodes;
                        intList2.remove(intList2.size() - 1);
                        i7 += 7;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                if (str.equals(this.currentClass)) {
                    i7 += 24;
                    if (str2.equals("<init>") && i7 == 207) {
                        this.bcInitRef.add(this.cpBands.getCPMethod(str, str2, str3));
                        i7 = 230;
                    } else {
                        this.bcThisMethod.add(this.cpBands.getCPMethod(str, str2, str3));
                    }
                } else if (str.equals(this.superClass)) {
                    i7 += 38;
                    if (str2.equals("<init>") && i7 == 221) {
                        this.bcInitRef.add(this.cpBands.getCPMethod(str, str2, str3));
                        i7 = 231;
                    } else {
                        this.bcSuperMethod.add(this.cpBands.getCPMethod(str, str2, str3));
                    }
                } else {
                    if (z10) {
                        i7 -= 7;
                        this.bcCodes.add(42);
                    }
                    if (str2.equals("<init>") && i7 == 183 && str.equals(this.currentNewClass)) {
                        this.bcInitRef.add(this.cpBands.getCPMethod(str, str2, str3));
                        i7 = 232;
                    } else {
                        this.bcMethodRef.add(this.cpBands.getCPMethod(str, str2, str3));
                    }
                }
                this.bcCodes.add(i7);
                break;
            case INVOKEINTERFACE /* 185 */:
                this.byteCodeOffset = i10 + 5;
                this.bcIMethodRef.add(this.cpBands.getCPIMethod(str, str2, str3));
                this.bcCodes.add(INVOKEINTERFACE);
                break;
        }
        updateRenumbering();
    }

    public void visitMultiANewArrayInsn(String str, int i7) {
        this.byteCodeOffset += 4;
        updateRenumbering();
        this.bcCodes.add(MULTIANEWARRAY);
        this.bcClassRef.add(this.cpBands.getCPClass(str));
        this.bcByte.add(i7 & endMarker);
    }

    public void visitTableSwitchInsn(int i7, int i10, Label label, Label... labelArr) {
        this.bcCodes.add(TABLESWITCH);
        this.bcLabel.add(label);
        this.bcLabelRelativeOffsets.add(this.byteCodeOffset);
        this.bcCaseValue.add(i7);
        this.bcCaseCount.add(labelArr.length);
        for (Label label2 : labelArr) {
            this.bcLabel.add(label2);
            this.bcLabelRelativeOffsets.add(this.byteCodeOffset);
        }
        int i11 = this.byteCodeOffset;
        this.byteCodeOffset = (labelArr.length * 4) + (i11 % 4 != 0 ? 4 - (i11 % 4) : 0) + 12 + i11;
        updateRenumbering();
    }

    public void visitTypeInsn(int i7, String str) {
        this.byteCodeOffset += 3;
        updateRenumbering();
        this.bcCodes.add(i7);
        this.bcClassRef.add(this.cpBands.getCPClass(str));
        if (i7 == 187) {
            this.currentNewClass = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    public void visitVarInsn(int i7, int i10) {
        if (i10 <= endMarker) {
            if (i10 <= 3 && i7 != 169) {
                this.byteCodeOffset++;
                switch (i7) {
                    case 21:
                        this.bcCodes.add(i7 + 5 + i10);
                        break;
                    case 22:
                        this.bcCodes.add(i7 + 8 + i10);
                        break;
                    case 23:
                        this.bcCodes.add(i7 + 11 + i10);
                        break;
                    case 24:
                        this.bcCodes.add(i7 + 14 + i10);
                        break;
                    case 25:
                        this.bcCodes.add(i7 + 17 + i10);
                        break;
                    default:
                        switch (i7) {
                            case 54:
                                this.bcCodes.add(i7 + 5 + i10);
                                break;
                            case 55:
                                this.bcCodes.add(i7 + 8 + i10);
                                break;
                            case 56:
                                this.bcCodes.add(i7 + 11 + i10);
                                break;
                            case 57:
                                this.bcCodes.add(i7 + 14 + i10);
                                break;
                            case 58:
                                this.bcCodes.add(i7 + 17 + i10);
                                break;
                        }
                        break;
                }
            } else {
                this.byteCodeOffset += 2;
                this.bcCodes.add(i7);
                this.bcLocal.add(i10);
            }
        } else {
            this.byteCodeOffset += 4;
            this.bcCodes.add(WIDE);
            this.bcCodes.add(i7);
            this.bcLocal.add(i10);
        }
        updateRenumbering();
    }
}
