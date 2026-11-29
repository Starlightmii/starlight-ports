package org.apache.commons.compress.compressors.bzip2;

import a0.c;
import java.util.Arrays;
import java.util.BitSet;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes.dex */
final class BlockSort {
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

    public BlockSort(BZip2CompressorOutputStream.Data data) {
        int i7 = STACK_SIZE;
        this.stack_ll = new int[i7];
        this.stack_hh = new int[i7];
        this.stack_dd = new int[1000];
        this.mainSort_runningOrder = new int[CpioConstants.C_IRUSR];
        this.mainSort_copy = new int[CpioConstants.C_IRUSR];
        this.mainSort_bigDone = new boolean[CpioConstants.C_IRUSR];
        this.ftab = new int[FTAB_LENGTH];
        this.quadrant = data.sfmap;
    }

    private void fallbackQSort3(int[] iArr, int[] iArr2, int i7, int i10) {
        int i11;
        int i12;
        int i13;
        int[] iArr3 = iArr2;
        char c5 = 0;
        fpush(0, i7, i10);
        long j = 0;
        int i14 = 1;
        long j3 = 0;
        int i15 = 1;
        while (i15 > 0) {
            int i16 = i15 - 1;
            int[] iArrFpop = fpop(i16);
            int i17 = iArrFpop[c5];
            int i18 = iArrFpop[i14];
            if (i18 - i17 < 10) {
                fallbackSimpleSort(iArr, iArr3, i17, i18);
                i15 = i16;
            } else {
                j3 = ((j3 * 7621) + 1) % 32768;
                long j4 = j3 % 3;
                if (j4 == j) {
                    i11 = iArr3[iArr[i17]];
                } else {
                    i11 = j4 == 1 ? iArr3[iArr[(i17 + i18) >>> i14]] : iArr3[iArr[i18]];
                }
                long j6 = i11;
                int i19 = i18;
                int i20 = i19;
                int i21 = i17;
                int i22 = i21;
                while (true) {
                    if (i22 > i19) {
                        i12 = i14;
                    } else {
                        i12 = i14;
                        int i23 = iArr3[iArr[i22]] - ((int) j6);
                        if (i23 == 0) {
                            fswap(iArr, i22, i21);
                            i21++;
                            i22++;
                            i14 = i12;
                        } else {
                            if (i23 <= 0) {
                                i13 = i12;
                                i22++;
                            }
                            i14 = i13;
                            iArr3 = iArr2;
                        }
                    }
                    while (i22 <= i19) {
                        int i24 = iArr3[iArr[i19]] - ((int) j6);
                        if (i24 == 0) {
                            fswap(iArr, i19, i20);
                            i20--;
                        } else if (i24 < 0) {
                            break;
                        }
                        i19--;
                        iArr3 = iArr2;
                    }
                    if (i22 > i19) {
                        break;
                    }
                    i13 = i12;
                    fswap(iArr, i22, i19);
                    i22++;
                    i19--;
                    i14 = i13;
                    iArr3 = iArr2;
                }
                if (i20 < i21) {
                    iArr3 = iArr2;
                    i15 = i16;
                    i14 = i12;
                    c5 = 0;
                    j = 0;
                } else {
                    int iMin = Math.min(i21 - i17, i22 - i21);
                    fvswap(iArr, i17, i22 - iMin, iMin);
                    int i25 = i18 - i20;
                    int i26 = i20 - i19;
                    int iMin2 = Math.min(i25, i26);
                    fvswap(iArr, i19 + 1, (i18 - iMin2) + 1, iMin2);
                    int i27 = i12;
                    int iA = c.A(i17, i22, i21, i27);
                    int i28 = (i18 - i26) + i27;
                    if (iA - i17 > i18 - i28) {
                        fpush(i16, i17, iA);
                        fpush(i15, i28, i18);
                        i15++;
                    } else {
                        fpush(i16, i28, i18);
                        fpush(i15, i17, iA);
                        i15++;
                    }
                    i14 = i27;
                    c5 = 0;
                    j = 0;
                    iArr3 = iArr2;
                }
            }
        }
    }

    private void fallbackSimpleSort(int[] iArr, int[] iArr2, int i7, int i10) {
        if (i7 == i10) {
            return;
        }
        if (i10 - i7 > 3) {
            for (int i11 = i10 - 4; i11 >= i7; i11--) {
                int i12 = iArr[i11];
                int i13 = iArr2[i12];
                int i14 = i11 + 4;
                while (i14 <= i10) {
                    int i15 = iArr[i14];
                    if (i13 <= iArr2[i15]) {
                        break;
                    }
                    iArr[i14 - 4] = i15;
                    i14 += 4;
                }
                iArr[i14 - 4] = i12;
            }
        }
        for (int i16 = i10 - 1; i16 >= i7; i16--) {
            int i17 = iArr[i16];
            int i18 = iArr2[i17];
            int i19 = i16 + 1;
            while (i19 <= i10) {
                int i20 = iArr[i19];
                if (i18 <= iArr2[i20]) {
                    break;
                }
                iArr[i19 - 1] = i20;
                i19++;
            }
            iArr[i19 - 1] = i17;
        }
    }

    private int[] fpop(int i7) {
        return new int[]{this.stack_ll[i7], this.stack_hh[i7]};
    }

    private void fpush(int i7, int i10, int i11) {
        this.stack_ll[i7] = i10;
        this.stack_hh[i7] = i11;
    }

    private void fswap(int[] iArr, int i7, int i10) {
        int i11 = iArr[i7];
        iArr[i7] = iArr[i10];
        iArr[i10] = i11;
    }

    private void fvswap(int[] iArr, int i7, int i10, int i11) {
        while (i11 > 0) {
            fswap(iArr, i7, i10);
            i7++;
            i10++;
            i11--;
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
    private void mainQSort3(BZip2CompressorOutputStream.Data data, int i7, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        BlockSort blockSort = this;
        BZip2CompressorOutputStream.Data data2 = data;
        int[] iArr = blockSort.stack_ll;
        int[] iArr2 = blockSort.stack_hh;
        int[] iArr3 = blockSort.stack_dd;
        int[] iArr4 = data2.fmap;
        byte[] bArr = data2.block;
        iArr[0] = i7;
        iArr2[0] = i10;
        iArr3[0] = i11;
        boolean z10 = true;
        int i17 = 1;
        while (true) {
            int i18 = i17 - 1;
            if (i18 < 0) {
                return;
            }
            int i19 = i17;
            int i20 = iArr[i18];
            int i21 = iArr2[i18];
            int i22 = iArr3[i18];
            if (i21 - i20 >= 20) {
                if (i22 <= 10) {
                    int i23 = i22 + 1;
                    z10 = z10;
                    int iMed3 = med3(bArr[iArr4[i20] + i23] & 255, bArr[iArr4[i21] + i23] & 255, bArr[iArr4[(i20 + i21) >>> 1] + i23] & 255);
                    int i24 = i20;
                    int i25 = i24;
                    int i26 = i21;
                    int i27 = i26;
                    while (true) {
                        if (i25 <= i26) {
                            int i28 = iArr4[i25];
                            int i29 = (bArr[i28 + i23] & 255) - iMed3;
                            if (i29 == 0) {
                                iArr4[i25] = iArr4[i24];
                                iArr4[i24] = i28;
                                i24++;
                                i25++;
                            } else if (i29 < 0) {
                                i25++;
                            } else {
                                i13 = i27;
                                while (true) {
                                    if (i25 <= i26) {
                                        i14 = i21;
                                        break;
                                    }
                                    i15 = iArr4[i26];
                                    i14 = i21;
                                    i16 = (bArr[i15 + i23] & 255) - iMed3;
                                    if (i16 == 0) {
                                        if (i16 > 0) {
                                            break;
                                        } else {
                                            i26--;
                                        }
                                    } else {
                                        iArr4[i26] = iArr4[i13];
                                        iArr4[i13] = i15;
                                        i13--;
                                        i26--;
                                    }
                                    i21 = i14;
                                }
                                if (i25 > i26) {
                                    break;
                                }
                                int i30 = iArr4[i25];
                                iArr4[i25] = iArr4[i26];
                                iArr4[i26] = i30;
                                i21 = i14;
                                i26--;
                                i25++;
                                i27 = i13;
                            }
                        } else {
                            i13 = i27;
                            while (true) {
                                if (i25 <= i26) {
                                    i14 = i21;
                                    break;
                                }
                                i15 = iArr4[i26];
                                i14 = i21;
                                i16 = (bArr[i15 + i23] & 255) - iMed3;
                                if (i16 == 0) {
                                    if (i16 > 0) {
                                        break;
                                        break;
                                    }
                                    i26--;
                                } else {
                                    iArr4[i26] = iArr4[i13];
                                    iArr4[i13] = i15;
                                    i13--;
                                    i26--;
                                }
                                i21 = i14;
                            }
                            if (i25 > i26) {
                                break;
                                break;
                            }
                            int i31 = iArr4[i25];
                            iArr4[i25] = iArr4[i26];
                            iArr4[i26] = i31;
                            i21 = i14;
                            i26--;
                            i25++;
                            i27 = i13;
                        }
                    }
                    if (i13 < i24) {
                        iArr[i18] = i20;
                        iArr2[i18] = i14;
                        iArr3[i18] = i23;
                    } else {
                        int iMin = Math.min(i24 - i20, i25 - i24);
                        vswap(iArr4, i20, i25 - iMin, iMin);
                        int i32 = i14 - i13;
                        int i33 = i13 - i26;
                        int iMin2 = Math.min(i32, i33);
                        vswap(iArr4, i25, (i14 - iMin2) + 1, iMin2);
                        int i34 = (i25 + i20) - i24;
                        int i35 = i14 - i33;
                        iArr[i18] = i20;
                        iArr2[i18] = i34 - 1;
                        iArr3[i18] = i22;
                        iArr[i19] = i34;
                        iArr2[i19] = i35;
                        iArr3[i19] = i23;
                        i18 = i19 + 1;
                        iArr[i18] = i35 + 1;
                        iArr2[i18] = i14;
                        iArr3[i18] = i22;
                    }
                    i18++;
                }
                i17 = i18;
                blockSort = this;
                data2 = data;
                z10 = z10;
            } else {
                blockSort = this;
                data2 = data;
            }
            if (blockSort.mainSimpleSort(data2, i20, i21, i22, i12)) {
                return;
            }
            i17 = i18;
            blockSort = this;
            data2 = data;
            z10 = z10;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4541. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private boolean mainSimpleSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.Data r30, int r31, int r32, int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.compressors.bzip2.BlockSort.mainSimpleSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data, int, int, int, int):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x000d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x000e A[RETURN] */
    private static int med3(int i7, int i10, int i11) {
        if (i7 < i10) {
            if (i10 >= i11) {
                if (i7 < i11) {
                    return i11;
                }
                return i7;
            }
            return i10;
        }
        if (i10 <= i11) {
            if (i7 > i11) {
                return i11;
            }
            return i7;
        }
        return i10;
    }

    private static void vswap(int[] iArr, int i7, int i10, int i11) {
        int i12 = i11 + i7;
        while (i7 < i12) {
            int i13 = iArr[i7];
            iArr[i7] = iArr[i10];
            iArr[i10] = i13;
            i10++;
            i7++;
        }
    }

    public void blockSort(BZip2CompressorOutputStream.Data data, int i7) {
        this.workLimit = i7 * 30;
        this.workDone = 0;
        this.firstAttempt = true;
        if (i7 + 1 < 10000) {
            fallbackSort(data, i7);
        } else {
            mainSort(data, i7);
            if (this.firstAttempt && this.workDone > this.workLimit) {
                fallbackSort(data, i7);
            }
        }
        int[] iArr = data.fmap;
        data.origPtr = -1;
        for (int i10 = 0; i10 <= i7; i10++) {
            if (iArr[i10] == 0) {
                data.origPtr = i10;
                return;
            }
        }
    }

    public void fallbackSort(BZip2CompressorOutputStream.Data data, int i7) {
        byte[] bArr = data.block;
        int i10 = i7 + 1;
        bArr[0] = bArr[i10];
        fallbackSort(data.fmap, bArr, i10);
        for (int i11 = 0; i11 < i10; i11++) {
            int[] iArr = data.fmap;
            iArr[i11] = iArr[i11] - 1;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int[] iArr2 = data.fmap;
            if (iArr2[i12] == -1) {
                iArr2[i12] = i7;
                return;
            }
        }
    }

    public void mainSort(BZip2CompressorOutputStream.Data data, int i7) {
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        BZip2CompressorOutputStream.Data data2 = data;
        int i14 = i7;
        int[] iArr2 = this.mainSort_runningOrder;
        int[] iArr3 = this.mainSort_copy;
        boolean[] zArr = this.mainSort_bigDone;
        int[] iArr4 = this.ftab;
        byte[] bArr = data2.block;
        int[] iArr5 = data2.fmap;
        char[] cArr = this.quadrant;
        int i15 = this.workLimit;
        boolean z10 = this.firstAttempt;
        Arrays.fill(iArr4, 0);
        for (int i16 = 0; i16 < 20; i16++) {
            bArr[i14 + i16 + 2] = bArr[(i16 % (i14 + 1)) + 1];
        }
        int i17 = i14 + 21;
        while (true) {
            i17--;
            if (i17 < 0) {
                break;
            } else {
                cArr[i17] = 0;
            }
        }
        int i18 = i14 + 1;
        byte b10 = bArr[i18];
        bArr[0] = b10;
        int i19 = 255;
        int i20 = b10 & 255;
        int i21 = 0;
        while (i21 <= i14) {
            i21++;
            int i22 = bArr[i21] & 255;
            int i23 = (i20 << 8) + i22;
            iArr4[i23] = iArr4[i23] + 1;
            i20 = i22;
        }
        for (int i24 = 1; i24 <= 65536; i24++) {
            iArr4[i24] = iArr4[i24] + iArr4[i24 - 1];
        }
        int i25 = bArr[1] & 255;
        int i26 = 0;
        while (i26 < i14) {
            int i27 = bArr[i26 + 2] & 255;
            int i28 = (i25 << 8) + i27;
            int i29 = iArr4[i28] - 1;
            iArr4[i28] = i29;
            iArr5[i29] = i26;
            i26++;
            i25 = i27;
        }
        int i30 = ((bArr[i18] & 255) << 8) + (bArr[1] & 255);
        int i31 = iArr4[i30] - 1;
        iArr4[i30] = i31;
        iArr5[i31] = i14;
        int i32 = 256;
        while (true) {
            i32--;
            if (i32 < 0) {
                break;
            }
            zArr[i32] = false;
            iArr2[i32] = i32;
        }
        int i33 = 364;
        for (int i34 = 1; i33 != i34; i34 = 1) {
            i33 /= 3;
            int i35 = i33;
            while (i35 <= i19) {
                int i36 = iArr2[i35];
                int i37 = iArr4[(i36 + 1) << 8] - iArr4[i36 << 8];
                int i38 = i33 - 1;
                int i39 = iArr2[i35 - i33];
                int i40 = i35;
                while (true) {
                    i13 = i33;
                    if (iArr4[(i39 + 1) << 8] - iArr4[i39 << 8] <= i37) {
                        break;
                    }
                    iArr2[i40] = i39;
                    int i41 = i40 - i13;
                    if (i41 <= i38) {
                        i40 = i41;
                        break;
                    } else {
                        i39 = iArr2[i41 - i13];
                        i40 = i41;
                        i33 = i13;
                    }
                }
                iArr2[i40] = i36;
                i35++;
                i33 = i13;
                i19 = 255;
            }
        }
        int i42 = i19;
        int i43 = 0;
        while (i43 <= i42) {
            int i44 = iArr2[i43];
            int i45 = 0;
            while (true) {
                i10 = CLEARMASK;
                if (i45 <= i42) {
                    int i46 = (i44 << 8) + i45;
                    int i47 = iArr4[i46];
                    if ((i47 & SETMASK) != SETMASK) {
                        int i48 = i45;
                        int i49 = i47 & CLEARMASK;
                        int i50 = (iArr4[i46 + 1] & CLEARMASK) - 1;
                        if (i50 > i49) {
                            i12 = SETMASK;
                            i11 = i48;
                            iArr = iArr2;
                            mainQSort3(data2, i49, i50, 2, i14);
                            if (z10 && this.workDone > i15) {
                                return;
                            }
                        } else {
                            i11 = i48;
                            i12 = SETMASK;
                            iArr = iArr2;
                        }
                        iArr4[i46] = i47 | i12;
                    } else {
                        i11 = i45;
                        iArr = iArr2;
                    }
                    i45 = i11 + 1;
                    data2 = data;
                    i14 = i7;
                    iArr2 = iArr;
                    i42 = 255;
                }
            }
            int[] iArr6 = iArr2;
            for (int i51 = 0; i51 <= 255; i51++) {
                iArr3[i51] = iArr4[(i51 << 8) + i44] & CLEARMASK;
            }
            int i52 = i44 << 8;
            int i53 = iArr4[i52] & CLEARMASK;
            int i54 = (i44 + 1) << 8;
            int i55 = iArr4[i54] & CLEARMASK;
            while (i53 < i55) {
                int i56 = iArr5[i53];
                int i57 = i10;
                int i58 = bArr[i56] & 255;
                if (!zArr[i58]) {
                    iArr5[iArr3[i58]] = i56 == 0 ? i7 : i56 - 1;
                    iArr3[i58] = iArr3[i58] + 1;
                }
                i53++;
                i10 = i57;
            }
            int i59 = i10;
            int i60 = 256;
            while (true) {
                i60--;
                if (i60 < 0) {
                    break;
                }
                int i61 = (i60 << 8) + i44;
                iArr4[i61] = iArr4[i61] | SETMASK;
            }
            zArr[i44] = true;
            if (i43 < 255) {
                int i62 = iArr4[i52] & i59;
                int i63 = (iArr4[i54] & i59) - i62;
                int i64 = 0;
                while ((i63 >> i64) > 65534) {
                    i64++;
                }
                for (int i65 = 0; i65 < i63; i65++) {
                    int i66 = iArr5[i62 + i65];
                    char c5 = (char) (i65 >> i64);
                    cArr[i66] = c5;
                    if (i66 < 20) {
                        cArr[i66 + i7 + 1] = c5;
                    }
                }
            }
            i43++;
            data2 = data;
            i14 = i7;
            iArr2 = iArr6;
            i42 = 255;
        }
    }

    public void fallbackSort(int[] iArr, byte[] bArr, int i7) {
        int i10;
        int[] iArr2 = new int[TarConstants.MAGIC_OFFSET];
        int[] eclass = getEclass();
        for (int i11 = 0; i11 < i7; i11++) {
            eclass[i11] = 0;
        }
        for (int i12 = 0; i12 < i7; i12++) {
            int i13 = bArr[i12] & 255;
            iArr2[i13] = iArr2[i13] + 1;
        }
        for (int i14 = 1; i14 < 257; i14++) {
            iArr2[i14] = iArr2[i14] + iArr2[i14 - 1];
        }
        for (int i15 = 0; i15 < i7; i15++) {
            int i16 = bArr[i15] & 255;
            int i17 = iArr2[i16] - 1;
            iArr2[i16] = i17;
            iArr[i17] = i15;
        }
        BitSet bitSet = new BitSet(i7 + 64);
        for (int i18 = 0; i18 < 256; i18++) {
            bitSet.set(iArr2[i18]);
        }
        for (int i19 = 0; i19 < 32; i19++) {
            int i20 = (i19 * 2) + i7;
            bitSet.set(i20);
            bitSet.clear(i20 + 1);
        }
        int i21 = 1;
        do {
            int i22 = 0;
            for (int i23 = 0; i23 < i7; i23++) {
                if (bitSet.get(i23)) {
                    i22 = i23;
                }
                int i24 = iArr[i23] - i21;
                if (i24 < 0) {
                    i24 += i7;
                }
                eclass[i24] = i22;
            }
            int iNextSetBit = -1;
            i10 = 0;
            while (true) {
                int iNextClearBit = bitSet.nextClearBit(iNextSetBit + 1);
                int i25 = iNextClearBit - 1;
                if (i25 >= i7 || (iNextSetBit = bitSet.nextSetBit(iNextClearBit + 1) - 1) >= i7) {
                    break;
                }
                if (iNextSetBit > i25) {
                    i10 += (iNextSetBit - i25) + 1;
                    fallbackQSort3(iArr, eclass, i25, iNextSetBit);
                    int i26 = -1;
                    while (i25 <= iNextSetBit) {
                        int i27 = eclass[iArr[i25]];
                        if (i26 != i27) {
                            bitSet.set(i25);
                            i26 = i27;
                        }
                        i25++;
                    }
                }
            }
            i21 *= 2;
            if (i21 > i7) {
                return;
            }
        } while (i10 != 0);
    }
}
