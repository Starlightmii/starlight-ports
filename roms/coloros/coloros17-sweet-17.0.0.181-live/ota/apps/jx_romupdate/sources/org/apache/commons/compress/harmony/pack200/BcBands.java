package org.apache.commons.compress.harmony.pack200;

import com.heytap.msp.push.mode.ErrorCode;
import defpackage.a9;
import defpackage.g4;
import defpackage.k3;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.objectweb.asm.Label;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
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

    public BcBands(CpBands cpBands, Segment segment, int i) {
        super(i, segment.getSegmentHeader());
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
        return (List) list.stream().collect(Collectors.mapping(new g4(0), Collectors.toList()));
    }

    private List<Integer> getIndexInClassForConstructor(List<CPMethodOrField> list) {
        return (List) list.stream().collect(Collectors.mapping(new g4(1), Collectors.toList()));
    }

    private void updateRenumbering() {
        if (this.bciRenumbering.isEmpty()) {
            this.bciRenumbering.add(0);
        }
        this.renumberedOffset++;
        int size = this.bciRenumbering.size();
        while (true) {
            int i = this.byteCodeOffset;
            IntList intList = this.bciRenumbering;
            if (size >= i) {
                intList.add(this.renumberedOffset);
                return;
            } else {
                intList.add(-1);
                size++;
            }
        }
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
        StringBuilder sbG = a9.g(outputStream, bArrEncodeBandInt, "Wrote ");
        sbG.append(bArrEncodeBandInt.length);
        sbG.append(" bytes from bcCodes[");
        sbG.append(this.bcCodes.size());
        sbG.append("]");
        PackingUtils.log(sbG.toString());
        int[] array2 = this.bcCaseCount.toArray();
        BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
        byte[] bArrEncodeBandInt2 = encodeBandInt("bcCaseCount", array2, bHSDCodec2);
        StringBuilder sbG2 = a9.g(outputStream, bArrEncodeBandInt2, "Wrote ");
        sbG2.append(bArrEncodeBandInt2.length);
        sbG2.append(" bytes from bcCaseCount[");
        sbG2.append(this.bcCaseCount.size());
        sbG2.append("]");
        PackingUtils.log(sbG2.toString());
        int[] array3 = this.bcCaseValue.toArray();
        BHSDCodec bHSDCodec3 = Codec.DELTA5;
        byte[] bArrEncodeBandInt3 = encodeBandInt("bcCaseValue", array3, bHSDCodec3);
        StringBuilder sbG3 = a9.g(outputStream, bArrEncodeBandInt3, "Wrote ");
        sbG3.append(bArrEncodeBandInt3.length);
        sbG3.append(" bytes from bcCaseValue[");
        sbG3.append(this.bcCaseValue.size());
        sbG3.append("]");
        PackingUtils.log(sbG3.toString());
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
        StringBuilder sbG4 = a9.g(outputStream, bArrEncodeBandInt7, "Wrote ");
        sbG4.append(bArrEncodeBandInt7.length);
        sbG4.append(" bytes from bcLabel[");
        a9.l(this.bcLabel, sbG4, "]");
        byte[] bArrEncodeBandInt8 = encodeBandInt("bcIntref", cpEntryListToArray(this.bcIntref), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt8);
        StringBuilder sb = new StringBuilder("Wrote ");
        sb.append(bArrEncodeBandInt8.length);
        sb.append(" bytes from bcIntref[");
        a9.l(this.bcIntref, sb, "]");
        byte[] bArrEncodeBandInt9 = encodeBandInt("bcFloatRef", cpEntryListToArray(this.bcFloatRef), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt9);
        StringBuilder sb2 = new StringBuilder("Wrote ");
        sb2.append(bArrEncodeBandInt9.length);
        sb2.append(" bytes from bcFloatRef[");
        a9.l(this.bcFloatRef, sb2, "]");
        byte[] bArrEncodeBandInt10 = encodeBandInt("bcLongRef", cpEntryListToArray(this.bcLongRef), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt10);
        StringBuilder sb3 = new StringBuilder("Wrote ");
        sb3.append(bArrEncodeBandInt10.length);
        sb3.append(" bytes from bcLongRef[");
        a9.l(this.bcLongRef, sb3, "]");
        byte[] bArrEncodeBandInt11 = encodeBandInt("bcDoubleRef", cpEntryListToArray(this.bcDoubleRef), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt11);
        StringBuilder sb4 = new StringBuilder("Wrote ");
        sb4.append(bArrEncodeBandInt11.length);
        sb4.append(" bytes from bcDoubleRef[");
        a9.l(this.bcDoubleRef, sb4, "]");
        byte[] bArrEncodeBandInt12 = encodeBandInt("bcStringRef", cpEntryListToArray(this.bcStringRef), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt12);
        StringBuilder sb5 = new StringBuilder("Wrote ");
        sb5.append(bArrEncodeBandInt12.length);
        sb5.append(" bytes from bcStringRef[");
        a9.l(this.bcStringRef, sb5, "]");
        byte[] bArrEncodeBandInt13 = encodeBandInt("bcClassRef", cpEntryOrNullListToArray(this.bcClassRef), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt13);
        StringBuilder sb6 = new StringBuilder("Wrote ");
        sb6.append(bArrEncodeBandInt13.length);
        sb6.append(" bytes from bcClassRef[");
        a9.l(this.bcClassRef, sb6, "]");
        byte[] bArrEncodeBandInt14 = encodeBandInt("bcFieldRef", cpEntryListToArray(this.bcFieldRef), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt14);
        StringBuilder sb7 = new StringBuilder("Wrote ");
        sb7.append(bArrEncodeBandInt14.length);
        sb7.append(" bytes from bcFieldRef[");
        a9.l(this.bcFieldRef, sb7, "]");
        byte[] bArrEncodeBandInt15 = encodeBandInt("bcMethodRef", cpEntryListToArray(this.bcMethodRef), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt15);
        StringBuilder sb8 = new StringBuilder("Wrote ");
        sb8.append(bArrEncodeBandInt15.length);
        sb8.append(" bytes from bcMethodRef[");
        a9.l(this.bcMethodRef, sb8, "]");
        byte[] bArrEncodeBandInt16 = encodeBandInt("bcIMethodRef", cpEntryListToArray(this.bcIMethodRef), bHSDCodec3);
        outputStream.write(bArrEncodeBandInt16);
        StringBuilder sb9 = new StringBuilder("Wrote ");
        sb9.append(bArrEncodeBandInt16.length);
        sb9.append(" bytes from bcIMethodRef[");
        a9.l(this.bcIMethodRef, sb9, "]");
        byte[] bArrEncodeBandInt17 = encodeBandInt("bcThisField", integerListToArray(this.bcThisField), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt17);
        StringBuilder sb10 = new StringBuilder("Wrote ");
        sb10.append(bArrEncodeBandInt17.length);
        sb10.append(" bytes from bcThisField[");
        a9.l(this.bcThisField, sb10, "]");
        byte[] bArrEncodeBandInt18 = encodeBandInt("bcSuperField", integerListToArray(this.bcSuperField), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt18);
        StringBuilder sb11 = new StringBuilder("Wrote ");
        sb11.append(bArrEncodeBandInt18.length);
        sb11.append(" bytes from bcSuperField[");
        a9.l(this.bcSuperField, sb11, "]");
        byte[] bArrEncodeBandInt19 = encodeBandInt("bcThisMethod", integerListToArray(this.bcThisMethod), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt19);
        StringBuilder sb12 = new StringBuilder("Wrote ");
        sb12.append(bArrEncodeBandInt19.length);
        sb12.append(" bytes from bcThisMethod[");
        a9.l(this.bcThisMethod, sb12, "]");
        byte[] bArrEncodeBandInt20 = encodeBandInt("bcSuperMethod", integerListToArray(this.bcSuperMethod), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt20);
        StringBuilder sb13 = new StringBuilder("Wrote ");
        sb13.append(bArrEncodeBandInt20.length);
        sb13.append(" bytes from bcSuperMethod[");
        a9.l(this.bcSuperMethod, sb13, "]");
        byte[] bArrEncodeBandInt21 = encodeBandInt("bcInitRef", integerListToArray(this.bcInitRef), bHSDCodec2);
        outputStream.write(bArrEncodeBandInt21);
        StringBuilder sb14 = new StringBuilder("Wrote ");
        sb14.append(bArrEncodeBandInt21.length);
        sb14.append(" bytes from bcInitRef[");
        a9.l(this.bcInitRef, sb14, "]");
    }

    public void setCurrentClass(String str, String str2) {
        this.currentClass = str;
        this.superClass = str2;
    }

    public void visitEnd() {
        for (int i = 0; i < this.bciRenumbering.size(); i++) {
            if (this.bciRenumbering.get(i) == -1) {
                this.bciRenumbering.remove(i);
                IntList intList = this.bciRenumbering;
                int i2 = this.renumberedOffset + 1;
                this.renumberedOffset = i2;
                intList.add(i, i2);
            }
        }
        int i3 = this.renumberedOffset;
        if (i3 != 0) {
            if (i3 + 1 != this.bciRenumbering.size()) {
                k3.k("Mistake made with renumbering");
                return;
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
    public void visitFieldInsn(int i, String str, String str2, String str3) {
        boolean z;
        this.byteCodeOffset += 3;
        updateRenumbering();
        if (this.bcCodes.size() > 0) {
            IntList intList = this.bcCodes;
            z = true;
            if (intList.get(intList.size() - 1) == ALOAD_0) {
                IntList intList2 = this.bcCodes;
                intList2.remove(intList2.size() - 1);
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        CPMethodOrField cPField = this.cpBands.getCPField(str, str2, str3);
        if (z) {
            i += 7;
        }
        if (str.equals(this.currentClass)) {
            i += 24;
            this.bcThisField.add(cPField);
        } else {
            if (z) {
                i -= 7;
                this.bcCodes.add(ALOAD_0);
            }
            this.bcFieldRef.add(cPField);
        }
        this.bcCodes.add(i);
    }

    public void visitIincInsn(int i, int i2) {
        if (i > endMarker || i2 > endMarker) {
            this.byteCodeOffset += 6;
            this.bcCodes.add(WIDE);
            this.bcCodes.add(IINC);
            this.bcLocal.add(i);
            this.bcShort.add(i2);
        } else {
            this.byteCodeOffset += 3;
            this.bcCodes.add(IINC);
            this.bcLocal.add(i);
            this.bcByte.add(i2 & endMarker);
        }
        updateRenumbering();
    }

    public void visitInsn(int i) {
        if (i >= 202) {
            k3.w("Non-standard bytecode instructions not supported");
            return;
        }
        this.bcCodes.add(i);
        this.byteCodeOffset++;
        updateRenumbering();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    public void visitIntInsn(int i, int i2) {
        if (i == 16) {
            this.bcCodes.add(i);
            this.bcByte.add(i2 & endMarker);
            this.byteCodeOffset += 2;
        } else if (i == 17) {
            this.bcCodes.add(i);
            this.bcShort.add(i2);
            this.byteCodeOffset += 3;
        } else if (i == 188) {
            this.bcCodes.add(i);
            this.bcByte.add(i2 & endMarker);
            this.byteCodeOffset += 2;
        }
        updateRenumbering();
    }

    public void visitJumpInsn(int i, Label label) {
        this.bcCodes.add(i);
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
            } else if (!(constant instanceof CPClass)) {
                k3.w("Constant should not be null");
                return;
            } else {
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
        for (int i = 0; i < labelArr.length; i++) {
            this.bcCaseValue.add(iArr[i]);
            this.bcLabel.add(labelArr[i]);
            this.bcLabelRelativeOffsets.add(this.byteCodeOffset);
        }
        int i2 = this.byteCodeOffset;
        this.byteCodeOffset = (iArr.length * 8) + ((i2 + 1) % 4 != 0 ? 4 - ((i2 + 1) % 4) : 0) + 9 + i2;
        updateRenumbering();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0048  */
    public void visitMethodInsn(int i, String str, String str2, String str3) {
        boolean z;
        int i2 = this.byteCodeOffset;
        this.byteCodeOffset = i2 + 3;
        switch (i) {
            case 182:
            case 183:
            case 184:
                if (this.bcCodes.size() > 0) {
                    IntList intList = this.bcCodes;
                    z = true;
                    if (intList.get(intList.size() - 1) == ALOAD_0) {
                        IntList intList2 = this.bcCodes;
                        intList2.remove(intList2.size() - 1);
                        i += 7;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (str.equals(this.currentClass)) {
                    i += 24;
                    if (str2.equals("<init>") && i == 207) {
                        this.bcInitRef.add(this.cpBands.getCPMethod(str, str2, str3));
                        i = 230;
                    } else {
                        this.bcThisMethod.add(this.cpBands.getCPMethod(str, str2, str3));
                    }
                } else if (str.equals(this.superClass)) {
                    i += 38;
                    if (str2.equals("<init>") && i == 221) {
                        this.bcInitRef.add(this.cpBands.getCPMethod(str, str2, str3));
                        i = 231;
                    } else {
                        this.bcSuperMethod.add(this.cpBands.getCPMethod(str, str2, str3));
                    }
                } else {
                    if (z) {
                        i -= 7;
                        this.bcCodes.add(ALOAD_0);
                    }
                    if (str2.equals("<init>") && i == 183 && str.equals(this.currentNewClass)) {
                        this.bcInitRef.add(this.cpBands.getCPMethod(str, str2, str3));
                        i = 232;
                    } else {
                        this.bcMethodRef.add(this.cpBands.getCPMethod(str, str2, str3));
                    }
                }
                this.bcCodes.add(i);
                break;
            case INVOKEINTERFACE /* 185 */:
                this.byteCodeOffset = i2 + 5;
                this.bcIMethodRef.add(this.cpBands.getCPIMethod(str, str2, str3));
                this.bcCodes.add(INVOKEINTERFACE);
                break;
        }
        updateRenumbering();
    }

    public void visitMultiANewArrayInsn(String str, int i) {
        this.byteCodeOffset += 4;
        updateRenumbering();
        this.bcCodes.add(MULTIANEWARRAY);
        this.bcClassRef.add(this.cpBands.getCPClass(str));
        this.bcByte.add(i & endMarker);
    }

    public void visitTableSwitchInsn(int i, int i2, Label label, Label... labelArr) {
        this.bcCodes.add(TABLESWITCH);
        this.bcLabel.add(label);
        this.bcLabelRelativeOffsets.add(this.byteCodeOffset);
        this.bcCaseValue.add(i);
        this.bcCaseCount.add(labelArr.length);
        for (Label label2 : labelArr) {
            this.bcLabel.add(label2);
            this.bcLabelRelativeOffsets.add(this.byteCodeOffset);
        }
        int i3 = this.byteCodeOffset;
        this.byteCodeOffset = (labelArr.length * 4) + (i3 % 4 != 0 ? 4 - (i3 % 4) : 0) + 12 + i3;
        updateRenumbering();
    }

    public void visitTypeInsn(int i, String str) {
        this.byteCodeOffset += 3;
        updateRenumbering();
        this.bcCodes.add(i);
        this.bcClassRef.add(this.cpBands.getCPClass(str));
        if (i == 187) {
            this.currentNewClass = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    public void visitVarInsn(int i, int i2) {
        if (i2 <= endMarker) {
            if (i2 <= 3 && i != 169) {
                this.byteCodeOffset++;
                switch (i) {
                    case 21:
                        this.bcCodes.add(i + 5 + i2);
                        break;
                    case ErrorCode.MISSING_VERSION /* 22 */:
                        this.bcCodes.add(i + 8 + i2);
                        break;
                    case ErrorCode.INVALID_VERSION /* 23 */:
                        this.bcCodes.add(i + 11 + i2);
                        break;
                    case ErrorCode.UNSUPPORTED_VERSION /* 24 */:
                        this.bcCodes.add(i + 14 + i2);
                        break;
                    case ErrorCode.INVALID_ENCODING /* 25 */:
                        this.bcCodes.add(i + 17 + i2);
                        break;
                    default:
                        switch (i) {
                            case 54:
                                this.bcCodes.add(i + 5 + i2);
                                break;
                            case 55:
                                this.bcCodes.add(i + 8 + i2);
                                break;
                            case 56:
                                this.bcCodes.add(i + 11 + i2);
                                break;
                            case 57:
                                this.bcCodes.add(i + 14 + i2);
                                break;
                            case 58:
                                this.bcCodes.add(i + 17 + i2);
                                break;
                        }
                        break;
                }
            } else {
                this.byteCodeOffset += 2;
                this.bcCodes.add(i);
                this.bcLocal.add(i2);
            }
        } else {
            this.byteCodeOffset += 4;
            this.bcCodes.add(WIDE);
            this.bcCodes.add(i);
            this.bcLocal.add(i2);
        }
        updateRenumbering();
    }
}
