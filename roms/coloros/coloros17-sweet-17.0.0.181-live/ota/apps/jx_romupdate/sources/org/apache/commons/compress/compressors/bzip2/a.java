package org.apache.commons.compress.compressors.bzip2;

import java.util.Arrays;
import java.util.BitSet;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final int CLEARMASK = -2097153;
    private static final int DEPTH_THRESH = 10;
    private static final int FALLBACK_QSORT_SMALL_THRESH = 10;
    private static final int FALLBACK_QSORT_STACK_SIZE = 100;
    private static final int FTAB_LENGTH = 65537;
    private static final int QSORT_STACK_SIZE = 1000;
    private static final int SETMASK = 2097152;
    private static final int SMALL_THRESH = 20;
    private static final int WORK_FACTOR = 30;
    private int[] eclass;
    private boolean firstAttempt;
    private final int[] ftab;
    private final boolean[] mainSort_bigDone;
    private final int[] mainSort_copy;
    private final int[] mainSort_runningOrder;
    private final char[] quadrant;
    private final int[] stack_dd;
    private final int[] stack_hh;
    private final int[] stack_ll;
    private int workDone;
    private int workLimit;
    private static final int STACK_SIZE = Math.max(1000, 100);
    private static final int[] INCS = {1, 4, 13, 40, 121, 364, 1093, 3280, 9841, 29524, 88573, 265720, 797161, 2391484};

    public a(BZip2CompressorOutputStream.a aVar) {
        int i = STACK_SIZE;
        this.stack_ll = new int[i];
        this.stack_hh = new int[i];
        this.stack_dd = new int[1000];
        this.mainSort_runningOrder = new int[CpioConstants.C_IRUSR];
        this.mainSort_copy = new int[CpioConstants.C_IRUSR];
        this.mainSort_bigDone = new boolean[CpioConstants.C_IRUSR];
        this.ftab = new int[FTAB_LENGTH];
        this.quadrant = aVar.sfmap;
    }

    private void fallbackQSort3(int[] iArr, int[] iArr2, int i, int i2) {
        int i3;
        int i4;
        iArr2 = iArr2;
        char c = 0;
        fpush(0, i, i2);
        long j = 0;
        int i5 = 1;
        long j2 = 0;
        int i6 = 1;
        while (i6 > 0) {
            int i7 = i6 - 1;
            int[] iArrFpop = fpop(i7);
            int i8 = iArrFpop[c];
            int i9 = iArrFpop[i5];
            if (i9 - i8 < 10) {
                fallbackSimpleSort(iArr, iArr2, i8, i9);
                i6 = i7;
            } else {
                j2 = ((j2 * 7621) + 1) % 32768;
                long j3 = j2 % 3;
                if (j3 == j) {
                    i3 = iArr2[iArr[i8]];
                } else {
                    i3 = j3 == 1 ? iArr2[iArr[(i8 + i9) >>> i5]] : iArr2[iArr[i9]];
                }
                long j4 = i3;
                int i10 = i9;
                int i11 = i10;
                int i12 = i8;
                int i13 = i12;
                while (true) {
                    if (i13 > i10) {
                        i4 = i5;
                    } else {
                        i4 = i5;
                        int i14 = iArr2[iArr[i13]] - ((int) j4);
                        if (i14 == 0) {
                            fswap(iArr, i13, i12);
                            i12++;
                            i13++;
                        } else {
                            if (i14 <= 0) {
                                i13++;
                            }
                            iArr2 = iArr2;
                        }
                        i5 = i4;
                    }
                    while (i13 <= i10) {
                        int i15 = iArr2[iArr[i10]] - ((int) j4);
                        if (i15 == 0) {
                            fswap(iArr, i10, i11);
                            i11--;
                        } else if (i15 < 0) {
                            break;
                        }
                        i10--;
                        iArr2 = iArr2;
                    }
                    if (i13 > i10) {
                        break;
                    }
                    fswap(iArr, i13, i10);
                    i13++;
                    i10--;
                    iArr2 = iArr2;
                    i5 = i4;
                }
                if (i11 < i12) {
                    i6 = i7;
                } else {
                    int iMin = Math.min(i12 - i8, i13 - i12);
                    fvswap(iArr, i8, i13 - iMin, iMin);
                    int i16 = i9 - i11;
                    int i17 = i11 - i10;
                    int iMin2 = Math.min(i16, i17);
                    fvswap(iArr, i10 + 1, (i9 - iMin2) + 1, iMin2);
                    int i18 = ((i13 + i8) - i12) - 1;
                    int i19 = (i9 - i17) + 1;
                    if (i18 - i8 > i9 - i19) {
                        fpush(i7, i8, i18);
                        fpush(i6, i19, i9);
                        i6++;
                    } else {
                        fpush(i7, i19, i9);
                        fpush(i6, i8, i18);
                        i6++;
                    }
                }
                i5 = i4;
                c = 0;
                j = 0;
            }
        }
    }

    private void fallbackSimpleSort(int[] iArr, int[] iArr2, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 - i > 3) {
            for (int i3 = i2 - 4; i3 >= i; i3--) {
                int i4 = iArr[i3];
                int i5 = iArr2[i4];
                int i6 = i3 + 4;
                while (i6 <= i2) {
                    int i7 = iArr[i6];
                    if (i5 <= iArr2[i7]) {
                        break;
                    }
                    iArr[i6 - 4] = i7;
                    i6 += 4;
                }
                iArr[i6 - 4] = i4;
            }
        }
        for (int i8 = i2 - 1; i8 >= i; i8--) {
            int i9 = iArr[i8];
            int i10 = iArr2[i9];
            int i11 = i8 + 1;
            while (i11 <= i2) {
                int i12 = iArr[i11];
                if (i10 <= iArr2[i12]) {
                    break;
                }
                iArr[i11 - 1] = i12;
                i11++;
            }
            iArr[i11 - 1] = i9;
        }
    }

    private int[] fpop(int i) {
        return new int[]{this.stack_ll[i], this.stack_hh[i]};
    }

    private void fpush(int i, int i2, int i3) {
        this.stack_ll[i] = i2;
        this.stack_hh[i] = i3;
    }

    private void fswap(int[] iArr, int i, int i2) {
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
    }

    private void fvswap(int[] iArr, int i, int i2, int i3) {
        while (i3 > 0) {
            fswap(iArr, i, i2);
            i++;
            i2++;
            i3--;
        }
    }

    private int[] getEclass() {
        if (this.eclass == null) {
            this.eclass = new int[this.quadrant.length / 2];
        }
        return this.eclass;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0080  */
    /* JADX WARN: Code duplicated, block: B:22:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5 A[EDGE_INSN: B:42:0x00a5->B:28:0x00a5 BREAK  A[LOOP:1: B:11:0x005b->B:17:0x0079], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a3 A[EDGE_INSN: B:47:0x00a3->B:27:0x00a3 BREAK  A[LOOP:2: B:19:0x007e->B:25:0x009e], SYNTHETIC] */
    private void mainQSort3(BZip2CompressorOutputStream.a aVar, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        a aVar2 = this;
        BZip2CompressorOutputStream.a aVar3 = aVar;
        int[] iArr = aVar2.stack_ll;
        int[] iArr2 = aVar2.stack_hh;
        int[] iArr3 = aVar2.stack_dd;
        int[] iArr4 = aVar3.fmap;
        byte[] bArr = aVar3.block;
        iArr[0] = i;
        iArr2[0] = i2;
        iArr3[0] = i3;
        boolean z = true;
        int i9 = 1;
        while (true) {
            int i10 = i9 - 1;
            if (i10 < 0) {
                return;
            }
            int i11 = i9;
            int i12 = iArr[i10];
            int i13 = iArr2[i10];
            int i14 = iArr3[i10];
            if (i13 - i12 >= 20) {
                if (i14 <= 10) {
                    int i15 = i14 + 1;
                    z = z;
                    int iMed3 = med3(bArr[iArr4[i12] + i15] & 255, bArr[iArr4[i13] + i15] & 255, bArr[iArr4[(i12 + i13) >>> 1] + i15] & 255);
                    int i16 = i12;
                    int i17 = i16;
                    int i18 = i13;
                    int i19 = i18;
                    while (true) {
                        if (i17 <= i18) {
                            int i20 = iArr4[i17];
                            int i21 = (bArr[i20 + i15] & 255) - iMed3;
                            if (i21 == 0) {
                                iArr4[i17] = iArr4[i16];
                                iArr4[i16] = i20;
                                i16++;
                                i17++;
                            } else if (i21 < 0) {
                                i17++;
                            } else {
                                i5 = i19;
                                while (true) {
                                    if (i17 <= i18) {
                                        i6 = i13;
                                        break;
                                    }
                                    i7 = iArr4[i18];
                                    i6 = i13;
                                    i8 = (bArr[i7 + i15] & 255) - iMed3;
                                    if (i8 == 0) {
                                        if (i8 > 0) {
                                            break;
                                        } else {
                                            i18--;
                                        }
                                    } else {
                                        iArr4[i18] = iArr4[i5];
                                        iArr4[i5] = i7;
                                        i5--;
                                        i18--;
                                    }
                                    i13 = i6;
                                }
                                if (i17 > i18) {
                                    break;
                                }
                                int i22 = iArr4[i17];
                                iArr4[i17] = iArr4[i18];
                                iArr4[i18] = i22;
                                i13 = i6;
                                i18--;
                                i17++;
                                i19 = i5;
                            }
                        } else {
                            i5 = i19;
                            while (true) {
                                if (i17 <= i18) {
                                    i6 = i13;
                                    break;
                                }
                                i7 = iArr4[i18];
                                i6 = i13;
                                i8 = (bArr[i7 + i15] & 255) - iMed3;
                                if (i8 == 0) {
                                    if (i8 > 0) {
                                        break;
                                        break;
                                    }
                                    i18--;
                                } else {
                                    iArr4[i18] = iArr4[i5];
                                    iArr4[i5] = i7;
                                    i5--;
                                    i18--;
                                }
                                i13 = i6;
                            }
                            if (i17 > i18) {
                                break;
                                break;
                            }
                            int i23 = iArr4[i17];
                            iArr4[i17] = iArr4[i18];
                            iArr4[i18] = i23;
                            i13 = i6;
                            i18--;
                            i17++;
                            i19 = i5;
                        }
                    }
                    if (i5 < i16) {
                        iArr[i10] = i12;
                        iArr2[i10] = i6;
                        iArr3[i10] = i15;
                    } else {
                        int iMin = Math.min(i16 - i12, i17 - i16);
                        vswap(iArr4, i12, i17 - iMin, iMin);
                        int i24 = i6 - i5;
                        int i25 = i5 - i18;
                        int iMin2 = Math.min(i24, i25);
                        vswap(iArr4, i17, (i6 - iMin2) + 1, iMin2);
                        int i26 = (i17 + i12) - i16;
                        int i27 = i6 - i25;
                        iArr[i10] = i12;
                        iArr2[i10] = i26 - 1;
                        iArr3[i10] = i14;
                        iArr[i11] = i26;
                        iArr2[i11] = i27;
                        iArr3[i11] = i15;
                        i10 = i11 + 1;
                        iArr[i10] = i27 + 1;
                        iArr2[i10] = i6;
                        iArr3[i10] = i14;
                    }
                    i10++;
                }
                i9 = i10;
                aVar2 = this;
                aVar3 = aVar;
                z = z;
            } else {
                aVar2 = this;
                aVar3 = aVar;
            }
            if (aVar2.mainSimpleSort(aVar3, i12, i13, i14, i4)) {
                return;
            }
            i9 = i10;
            aVar2 = this;
            aVar3 = aVar;
            z = z;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4541. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private boolean mainSimpleSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.a r30, int r31, int r32, int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.compressors.bzip2.a.mainSimpleSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$a, int, int, int, int):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x000d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x000e A[RETURN] */
    private static int med3(int i, int i2, int i3) {
        if (i < i2) {
            if (i2 >= i3) {
                if (i < i3) {
                    return i3;
                }
                return i;
            }
            return i2;
        }
        if (i2 <= i3) {
            if (i > i3) {
                return i3;
            }
            return i;
        }
        return i2;
    }

    private static void vswap(int[] iArr, int i, int i2, int i3) {
        int i4 = i3 + i;
        while (i < i4) {
            int i5 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i5;
            i2++;
            i++;
        }
    }

    public void blockSort(BZip2CompressorOutputStream.a aVar, int i) {
        this.workLimit = i * WORK_FACTOR;
        this.workDone = 0;
        this.firstAttempt = true;
        if (i + 1 < 10000) {
            fallbackSort(aVar, i);
        } else {
            mainSort(aVar, i);
            if (this.firstAttempt && this.workDone > this.workLimit) {
                fallbackSort(aVar, i);
            }
        }
        int[] iArr = aVar.fmap;
        aVar.origPtr = -1;
        for (int i2 = 0; i2 <= i; i2++) {
            if (iArr[i2] == 0) {
                aVar.origPtr = i2;
                return;
            }
        }
    }

    public void fallbackSort(int[] iArr, byte[] bArr, int i) {
        int i2;
        int[] iArr2 = new int[TarConstants.MAGIC_OFFSET];
        int[] eclass = getEclass();
        for (int i3 = 0; i3 < i; i3++) {
            eclass[i3] = 0;
        }
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = bArr[i4] & 255;
            iArr2[i5] = iArr2[i5] + 1;
        }
        for (int i6 = 1; i6 < 257; i6++) {
            iArr2[i6] = iArr2[i6] + iArr2[i6 - 1];
        }
        for (int i7 = 0; i7 < i; i7++) {
            int i8 = bArr[i7] & 255;
            int i9 = iArr2[i8] - 1;
            iArr2[i8] = i9;
            iArr[i9] = i7;
        }
        BitSet bitSet = new BitSet(i + 64);
        for (int i10 = 0; i10 < 256; i10++) {
            bitSet.set(iArr2[i10]);
        }
        for (int i11 = 0; i11 < 32; i11++) {
            int i12 = (i11 * 2) + i;
            bitSet.set(i12);
            bitSet.clear(i12 + 1);
        }
        int i13 = 1;
        do {
            int i14 = 0;
            for (int i15 = 0; i15 < i; i15++) {
                if (bitSet.get(i15)) {
                    i14 = i15;
                }
                int i16 = iArr[i15] - i13;
                if (i16 < 0) {
                    i16 += i;
                }
                eclass[i16] = i14;
            }
            int iNextSetBit = -1;
            i2 = 0;
            while (true) {
                int iNextClearBit = bitSet.nextClearBit(iNextSetBit + 1);
                int i17 = iNextClearBit - 1;
                if (i17 >= i || (iNextSetBit = bitSet.nextSetBit(iNextClearBit + 1) - 1) >= i) {
                    break;
                }
                if (iNextSetBit > i17) {
                    i2 += (iNextSetBit - i17) + 1;
                    fallbackQSort3(iArr, eclass, i17, iNextSetBit);
                    int i18 = -1;
                    while (i17 <= iNextSetBit) {
                        int i19 = eclass[iArr[i17]];
                        if (i18 != i19) {
                            bitSet.set(i17);
                            i18 = i19;
                        }
                        i17++;
                    }
                }
            }
            i13 *= 2;
            if (i13 > i) {
                return;
            }
        } while (i2 != 0);
    }

    public void mainSort(BZip2CompressorOutputStream.a aVar, int i) {
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        BZip2CompressorOutputStream.a aVar2 = aVar;
        int i6 = i;
        int[] iArr2 = this.mainSort_runningOrder;
        int[] iArr3 = this.mainSort_copy;
        boolean[] zArr = this.mainSort_bigDone;
        int[] iArr4 = this.ftab;
        byte[] bArr = aVar2.block;
        int[] iArr5 = aVar2.fmap;
        char[] cArr = this.quadrant;
        int i7 = this.workLimit;
        boolean z = this.firstAttempt;
        Arrays.fill(iArr4, 0);
        for (int i8 = 0; i8 < 20; i8++) {
            bArr[i6 + i8 + 2] = bArr[(i8 % (i6 + 1)) + 1];
        }
        int i9 = i6 + 21;
        while (true) {
            i9--;
            if (i9 < 0) {
                break;
            } else {
                cArr[i9] = 0;
            }
        }
        int i10 = i6 + 1;
        byte b = bArr[i10];
        bArr[0] = b;
        int i11 = 255;
        int i12 = b & 255;
        int i13 = 0;
        while (i13 <= i6) {
            i13++;
            int i14 = bArr[i13] & 255;
            int i15 = (i12 << 8) + i14;
            iArr4[i15] = iArr4[i15] + 1;
            i12 = i14;
        }
        for (int i16 = 1; i16 <= 65536; i16++) {
            iArr4[i16] = iArr4[i16] + iArr4[i16 - 1];
        }
        int i17 = bArr[1] & 255;
        int i18 = 0;
        while (i18 < i6) {
            int i19 = bArr[i18 + 2] & 255;
            int i20 = (i17 << 8) + i19;
            int i21 = iArr4[i20] - 1;
            iArr4[i20] = i21;
            iArr5[i21] = i18;
            i18++;
            i17 = i19;
        }
        int i22 = ((bArr[i10] & 255) << 8) + (bArr[1] & 255);
        int i23 = iArr4[i22] - 1;
        iArr4[i22] = i23;
        iArr5[i23] = i6;
        int i24 = 256;
        while (true) {
            i24--;
            if (i24 < 0) {
                break;
            }
            zArr[i24] = false;
            iArr2[i24] = i24;
        }
        int i25 = 364;
        for (int i26 = 1; i25 != i26; i26 = 1) {
            i25 /= 3;
            int i27 = i25;
            while (i27 <= i11) {
                int i28 = iArr2[i27];
                int i29 = iArr4[(i28 + 1) << 8] - iArr4[i28 << 8];
                int i30 = i25 - 1;
                int i31 = iArr2[i27 - i25];
                int i32 = i27;
                while (true) {
                    i5 = i25;
                    if (iArr4[(i31 + 1) << 8] - iArr4[i31 << 8] <= i29) {
                        break;
                    }
                    iArr2[i32] = i31;
                    int i33 = i32 - i5;
                    if (i33 <= i30) {
                        i32 = i33;
                        break;
                    } else {
                        i31 = iArr2[i33 - i5];
                        i32 = i33;
                        i25 = i5;
                    }
                }
                iArr2[i32] = i28;
                i27++;
                i25 = i5;
                i11 = 255;
            }
        }
        int i34 = i11;
        int i35 = 0;
        while (i35 <= i34) {
            int i36 = iArr2[i35];
            int i37 = 0;
            while (true) {
                i2 = CLEARMASK;
                if (i37 <= i34) {
                    int i38 = (i36 << 8) + i37;
                    int i39 = iArr4[i38];
                    if ((i39 & SETMASK) != SETMASK) {
                        int i40 = i37;
                        int i41 = i39 & CLEARMASK;
                        int i42 = (iArr4[i38 + 1] & CLEARMASK) - 1;
                        if (i42 > i41) {
                            i4 = SETMASK;
                            i3 = i40;
                            iArr = iArr2;
                            mainQSort3(aVar2, i41, i42, 2, i6);
                            if (z && this.workDone > i7) {
                                return;
                            }
                        } else {
                            i3 = i40;
                            i4 = SETMASK;
                            iArr = iArr2;
                        }
                        iArr4[i38] = i39 | i4;
                    } else {
                        i3 = i37;
                        iArr = iArr2;
                    }
                    i37 = i3 + 1;
                    aVar2 = aVar;
                    i6 = i;
                    iArr2 = iArr;
                    i34 = 255;
                }
            }
            int[] iArr6 = iArr2;
            for (int i43 = 0; i43 <= 255; i43++) {
                iArr3[i43] = iArr4[(i43 << 8) + i36] & CLEARMASK;
            }
            int i44 = i36 << 8;
            int i45 = iArr4[i44] & CLEARMASK;
            int i46 = (i36 + 1) << 8;
            int i47 = iArr4[i46] & CLEARMASK;
            while (i45 < i47) {
                int i48 = iArr5[i45];
                int i49 = i2;
                int i50 = bArr[i48] & 255;
                if (!zArr[i50]) {
                    iArr5[iArr3[i50]] = i48 == 0 ? i : i48 - 1;
                    iArr3[i50] = iArr3[i50] + 1;
                }
                i45++;
                i2 = i49;
            }
            int i51 = i2;
            int i52 = 256;
            while (true) {
                i52--;
                if (i52 < 0) {
                    break;
                }
                int i53 = (i52 << 8) + i36;
                iArr4[i53] = iArr4[i53] | SETMASK;
            }
            zArr[i36] = true;
            if (i35 < 255) {
                int i54 = iArr4[i44] & i51;
                int i55 = (iArr4[i46] & i51) - i54;
                int i56 = 0;
                while ((i55 >> i56) > 65534) {
                    i56++;
                }
                for (int i57 = 0; i57 < i55; i57++) {
                    int i58 = iArr5[i54 + i57];
                    char c = (char) (i57 >> i56);
                    cArr[i58] = c;
                    if (i58 < 20) {
                        cArr[i58 + i + 1] = c;
                    }
                }
            }
            i35++;
            aVar2 = aVar;
            i6 = i;
            iArr2 = iArr6;
            i34 = 255;
        }
    }

    public void fallbackSort(BZip2CompressorOutputStream.a aVar, int i) {
        byte[] bArr = aVar.block;
        int i2 = i + 1;
        bArr[0] = bArr[i2];
        fallbackSort(aVar.fmap, bArr, i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int[] iArr = aVar.fmap;
            iArr[i3] = iArr[i3] - 1;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            int[] iArr2 = aVar.fmap;
            if (iArr2[i4] == -1) {
                iArr2[i4] = i;
                return;
            }
        }
    }
}
