package b2;

import java.lang.reflect.Array;
import java.math.BigInteger;
import okhttp3.internal.connection.RealConnection;
import org.apache.commons.compress.harmony.pack200.PackingOptions;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[][] f2494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[][] f2495b;

    static {
        Class cls = Integer.TYPE;
        f2494a = (int[][]) Array.newInstance((Class<?>) cls, 326, 4);
        f2495b = (int[][]) Array.newInstance((Class<?>) cls, 291, 4);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigInteger.shiftLeft(31).subtract(bigInteger);
        BigInteger bigIntegerSubtract2 = bigInteger.shiftLeft(31).subtract(bigInteger);
        int i7 = 0;
        while (i7 < 326) {
            BigInteger bigIntegerPow = BigInteger.valueOf(5L).pow(i7);
            int iBitLength = bigIntegerPow.bitLength();
            int i10 = i7 == 0 ? 1 : (int) (((((long) i7) * 23219280) + 9999999) / 10000000);
            if (i10 != iBitLength) {
                throw new IllegalStateException(iBitLength + " != " + i10);
            }
            if (i7 < f2494a.length) {
                for (int i11 = 0; i11 < 4; i11++) {
                    f2494a[i7][i11] = bigIntegerPow.shiftRight(((3 - i11) * 31) + (iBitLength - 121)).and(bigIntegerSubtract).intValue();
                }
            }
            if (i7 < f2495b.length) {
                BigInteger bigInteger2 = BigInteger.ONE;
                BigInteger bigIntegerAdd = bigInteger2.shiftLeft(iBitLength + 121).divide(bigIntegerPow).add(bigInteger2);
                for (int i12 = 0; i12 < 4; i12++) {
                    if (i12 == 0) {
                        f2495b[i7][i12] = bigIntegerAdd.shiftRight((3 - i12) * 31).intValue();
                    } else {
                        f2495b[i7][i12] = bigIntegerAdd.shiftRight((3 - i12) * 31).and(bigIntegerSubtract2).intValue();
                    }
                }
            }
            i7++;
        }
    }

    public static int a(double d, char[] cArr, int i7) {
        int i10;
        char c5;
        char c10;
        boolean z10;
        long j;
        int i11;
        boolean z11;
        long j3;
        long j4;
        long j6;
        int i12;
        boolean z12;
        boolean z13;
        long j7;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z14;
        int i17;
        int i18;
        int i19;
        int i20;
        if (Double.isNaN(d)) {
            cArr[i7] = 'N';
            cArr[i7 + 1] = 'a';
            i20 = i7 + 3;
            cArr[i7 + 2] = 'N';
        } else {
            if (d == Double.POSITIVE_INFINITY) {
                cArr[i7] = 'I';
                cArr[i7 + 1] = 'n';
                cArr[i7 + 2] = 'f';
                cArr[i7 + 3] = 'i';
                cArr[i7 + 4] = 'n';
                cArr[i7 + 5] = 'i';
                cArr[i7 + 6] = 't';
                cArr[i7 + 7] = 'y';
                return (i7 + 8) - i7;
            }
            if (d == Double.NEGATIVE_INFINITY) {
                cArr[i7] = '-';
                cArr[i7 + 1] = 'I';
                cArr[i7 + 2] = 'n';
                cArr[i7 + 3] = 'f';
                cArr[i7 + 4] = 'i';
                cArr[i7 + 5] = 'n';
                cArr[i7 + 6] = 'i';
                cArr[i7 + 7] = 't';
                i20 = i7 + 9;
                cArr[i7 + 8] = 'y';
            } else {
                long jDoubleToLongBits = Double.doubleToLongBits(d);
                if (jDoubleToLongBits != 0) {
                    if (jDoubleToLongBits == Long.MIN_VALUE) {
                        cArr[i7] = '-';
                        cArr[i7 + 1] = '0';
                        cArr[i7 + 2] = '.';
                        i16 = i7 + 4;
                        cArr[i7 + 3] = '0';
                    } else {
                        int i21 = (int) ((jDoubleToLongBits >>> 52) & 2047);
                        long j10 = jDoubleToLongBits & 4503599627370495L;
                        if (i21 == 0) {
                            i10 = -1074;
                        } else {
                            i10 = i21 - 1075;
                            j10 |= 4503599627370496L;
                        }
                        boolean z15 = jDoubleToLongBits < 0;
                        boolean z16 = (j10 & 1) == 0;
                        long j11 = 4 * j10;
                        long j12 = j11 + 2;
                        int i22 = (j10 != 4503599627370496L || i21 <= 1) ? 1 : 0;
                        long j13 = (j11 - 1) - ((long) i22);
                        int i23 = i10 - 2;
                        int i24 = 3;
                        if (i23 >= 0) {
                            j = 10000000;
                            int iMax = Math.max(0, ((int) ((((long) i23) * 3010299) / 10000000)) - 1);
                            int i25 = (((-i23) + iMax) + ((iMax == 0 ? 1 : (int) (((((long) iMax) * 23219280) + 9999999) / 10000000)) + 121)) - 114;
                            if (i25 < 0) {
                                throw new IllegalArgumentException(okio.a.f(i25, ""));
                            }
                            int[] iArr = f2495b[iMax];
                            long j14 = j11 >>> 31;
                            long j15 = j11 & 2147483647L;
                            int i26 = iArr[0];
                            c5 = '.';
                            c10 = '0';
                            int i27 = iArr[1];
                            int i28 = iArr[2];
                            z10 = z16;
                            i11 = 10;
                            int i29 = iArr[3];
                            long j16 = ((((((((((((j15 * ((long) i29)) >>> 31) + (((long) i28) * j15)) + (j14 * ((long) i29))) >>> 31) + (((long) i27) * j15)) + (((long) i28) * j14)) >>> 31) + (((long) i26) * j15)) + (((long) i27) * j14)) >>> 21) + ((((long) i26) * j14) << 10)) >>> i25;
                            long j17 = j12 >>> 31;
                            long j18 = j12 & 2147483647L;
                            z11 = z15;
                            long j19 = ((((((((((((j18 * ((long) i29)) >>> 31) + (((long) i28) * j18)) + (j17 * ((long) i29))) >>> 31) + (((long) i27) * j18)) + (((long) i28) * j17)) >>> 31) + (((long) i26) * j18)) + (((long) i27) * j17)) >>> 21) + ((((long) i26) * j17) << 10)) >>> i25;
                            long j20 = j13 >>> 31;
                            long j21 = j13 & 2147483647L;
                            j4 = j19;
                            j6 = ((((((((((((j21 * ((long) i29)) >>> 31) + (((long) i28) * j21)) + (j20 * ((long) i29))) >>> 31) + (((long) i27) * j21)) + (((long) i28) * j20)) >>> 31) + (((long) i26) * j21)) + (((long) i27) * j20)) >>> 21) + ((((long) i26) * j20) << 10)) >>> i25;
                            if (iMax <= 21) {
                                long j22 = j11 % 5;
                                if (j22 == 0) {
                                    if (j22 != 0) {
                                        i19 = 0;
                                    } else if (j11 % 25 != 0) {
                                        i19 = 1;
                                    } else if (j11 % 125 != 0) {
                                        i19 = 2;
                                    } else if (j11 % 625 != 0) {
                                        i19 = 3;
                                    } else {
                                        long j23 = j11 / 625;
                                        i19 = 4;
                                        while (j23 > 0 && j23 % 5 == 0) {
                                            j23 /= 5;
                                            i19++;
                                        }
                                    }
                                    z14 = i19 >= iMax;
                                    z13 = false;
                                } else if (z10) {
                                    if (j13 % 5 != 0) {
                                        i18 = 0;
                                    } else if (j13 % 25 != 0) {
                                        i18 = 1;
                                    } else if (j13 % 125 != 0) {
                                        i18 = 2;
                                    } else if (j13 % 625 != 0) {
                                        i18 = 3;
                                    } else {
                                        long j24 = j13 / 625;
                                        i18 = 4;
                                        while (j24 > 0 && j24 % 5 == 0) {
                                            j24 /= 5;
                                            i18++;
                                        }
                                    }
                                    z13 = i18 >= iMax;
                                    z14 = false;
                                } else {
                                    if (j12 % 5 != 0) {
                                        i17 = 0;
                                    } else if (j12 % 25 != 0) {
                                        i17 = 1;
                                    } else if (j12 % 125 != 0) {
                                        i17 = 2;
                                    } else if (j12 % 625 != 0) {
                                        i17 = 3;
                                    } else {
                                        long j25 = j12 / 625;
                                        i17 = 4;
                                        while (j25 > 0 && j25 % 5 == 0) {
                                            j25 /= 5;
                                            i17++;
                                        }
                                    }
                                    if (i17 >= iMax) {
                                        j4--;
                                    }
                                }
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            z12 = z14;
                            i12 = iMax;
                            j3 = j16;
                        } else {
                            c5 = '.';
                            c10 = '0';
                            z10 = z16;
                            j = 10000000;
                            i11 = 10;
                            z11 = z15;
                            int i30 = -i23;
                            int iMax2 = Math.max(0, ((int) ((((long) i30) * 6989700) / 10000000)) - 1);
                            int i31 = i30 - iMax2;
                            int i32 = (iMax2 - ((i31 == 0 ? 1 : (int) (((((long) i31) * 23219280) + 9999999) / 10000000)) - 121)) - 114;
                            if (i32 < 0) {
                                throw new IllegalArgumentException(okio.a.f(i32, ""));
                            }
                            int[] iArr2 = f2494a[i31];
                            long j26 = j11 >>> 31;
                            long j27 = j11 & 2147483647L;
                            int i33 = iArr2[0];
                            int i34 = iArr2[1];
                            int i35 = iArr2[2];
                            int i36 = iArr2[3];
                            long j28 = ((((((((((((j27 * ((long) i36)) >>> 31) + (((long) i35) * j27)) + (((long) i36) * j26)) >>> 31) + (((long) i34) * j27)) + (((long) i35) * j26)) >>> 31) + (((long) i33) * j27)) + (((long) i34) * j26)) >>> 21) + ((((long) i33) * j26) << 10)) >>> i32;
                            long j29 = j12 >>> 31;
                            long j30 = j12 & 2147483647L;
                            j3 = j28;
                            j4 = ((((((((((((j30 * ((long) i36)) >>> 31) + (((long) i35) * j30)) + (j29 * ((long) i36))) >>> 31) + (((long) i34) * j30)) + (((long) i35) * j29)) >>> 31) + (((long) i33) * j30)) + (((long) i34) * j29)) >>> 21) + ((((long) i33) * j29) << 10)) >>> i32;
                            long j31 = j13 >>> 31;
                            long j32 = j13 & 2147483647L;
                            j6 = ((((((((((((j32 * ((long) i36)) >>> 31) + (((long) i35) * j32)) + (((long) i36) * j31)) >>> 31) + (((long) i34) * j32)) + (((long) i35) * j31)) >>> 31) + (((long) i33) * j32)) + (((long) i34) * j31)) >>> 21) + ((((long) i33) * j31) << 10)) >>> i32;
                            i12 = iMax2 + i23;
                            z12 = true;
                            if (iMax2 > 1) {
                                if (iMax2 < 63) {
                                    z12 = (((1 << (iMax2 - 1)) - 1) & j11) == 0;
                                } else {
                                    i12 = i12;
                                    z12 = false;
                                }
                                z13 = false;
                            } else if (z10) {
                                boolean z17 = i22 == 1;
                                i12 = i12;
                                j6 = j6;
                                z13 = z17;
                            } else {
                                j4--;
                            }
                            z13 = false;
                        }
                        if (j4 >= 1000000000000000000L) {
                            i24 = 19;
                        } else if (j4 >= 100000000000000000L) {
                            i24 = 18;
                        } else if (j4 >= 10000000000000000L) {
                            i24 = 17;
                        } else if (j4 >= 1000000000000000L) {
                            i24 = 16;
                        } else if (j4 >= 100000000000000L) {
                            i24 = 15;
                        } else if (j4 >= 10000000000000L) {
                            i24 = 14;
                        } else if (j4 >= 1000000000000L) {
                            i24 = 13;
                        } else if (j4 >= 100000000000L) {
                            i24 = 12;
                        } else if (j4 >= RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                            i24 = 11;
                        } else if (j4 >= 1000000000) {
                            i24 = i11;
                        } else if (j4 >= 100000000) {
                            i24 = 9;
                        } else if (j4 >= j) {
                            i24 = 8;
                        } else if (j4 >= PackingOptions.SEGMENT_LIMIT) {
                            i24 = 7;
                        } else if (j4 >= 100000) {
                            i24 = 6;
                        } else if (j4 >= com.heytap.mcssdk.constant.a.f5014q) {
                            i24 = 5;
                        } else if (j4 >= 1000) {
                            i24 = 4;
                        } else if (j4 < 100) {
                            i24 = j4 >= 10 ? 2 : 1;
                        }
                        int i37 = i12 + i24;
                        int i38 = i37 - 1;
                        boolean z18 = i38 < -3 || i38 >= 7;
                        if (z13 || z12) {
                            int i39 = 0;
                            int i40 = 0;
                            while (true) {
                                long j33 = j4 / 10;
                                long j34 = j6 / 10;
                                if (j33 <= j34 || (j4 < 100 && z18)) {
                                    break;
                                }
                                z13 &= j6 % 10 == 0;
                                z12 &= i39 == 0;
                                i39 = (int) (j3 % 10);
                                j3 /= 10;
                                i40++;
                                j4 = j33;
                                j6 = j34;
                            }
                            if (z13 && z10) {
                                while (j6 % 10 == 0 && (j4 >= 100 || !z18)) {
                                    z12 &= i39 == 0;
                                    i39 = (int) (j3 % 10);
                                    j4 /= 10;
                                    j3 /= 10;
                                    j6 /= 10;
                                    i40++;
                                }
                            }
                            if (z12 && i39 == 5 && j3 % 2 == 0) {
                                i39 = 4;
                            }
                            j7 = j3 + ((long) (((j3 != j6 || (z13 && z10)) && i39 < 5) ? 0 : 1));
                            i13 = i40;
                        } else {
                            i13 = 0;
                            int i41 = 0;
                            while (true) {
                                long j35 = j4 / 10;
                                long j36 = j6 / 10;
                                if (j35 <= j36 || (j4 < 100 && z18)) {
                                    break;
                                }
                                i41 = (int) (j3 % 10);
                                j3 /= 10;
                                i13++;
                                j4 = j35;
                                j6 = j36;
                            }
                            j7 = j3 + ((long) ((j3 == j6 || i41 >= 5) ? 1 : 0));
                        }
                        int i42 = i24 - i13;
                        if (z11) {
                            i14 = i7 + 1;
                            cArr[i7] = '-';
                        } else {
                            i14 = i7;
                        }
                        if (!z18) {
                            if (i38 < 0) {
                                int i43 = i14 + 1;
                                cArr[i14] = c10;
                                int i44 = i14 + 2;
                                cArr[i43] = c5;
                                int i45 = -1;
                                while (i45 > i38) {
                                    cArr[i44] = c10;
                                    i45--;
                                    i44++;
                                }
                                i15 = i44;
                                for (int i46 = 0; i46 < i42; i46++) {
                                    cArr[a0.c.A(i44, i42, i46, 1)] = (char) ((j7 % 10) + 48);
                                    j7 /= 10;
                                    i15++;
                                }
                            } else if (i37 >= i42) {
                                for (int i47 = 0; i47 < i42; i47++) {
                                    cArr[a0.c.A(i14, i42, i47, 1)] = (char) ((j7 % 10) + 48);
                                    j7 /= 10;
                                }
                                int i48 = i14 + i42;
                                while (i42 < i37) {
                                    cArr[i48] = c10;
                                    i42++;
                                    i48++;
                                }
                                cArr[i48] = c5;
                                i15 = i48 + 2;
                                cArr[i48 + 1] = c10;
                            } else {
                                int i49 = i14 + 1;
                                for (int i50 = 0; i50 < i42; i50++) {
                                    if ((i42 - i50) - 1 == i38) {
                                        cArr[a0.c.A(i49, i42, i50, 1)] = c5;
                                        i49--;
                                    }
                                    cArr[a0.c.A(i49, i42, i50, 1)] = (char) ((j7 % 10) + 48);
                                    j7 /= 10;
                                }
                                i15 = i42 + 1 + i14;
                            }
                            return i15 - i7;
                        }
                        for (int i51 = 0; i51 < i42 - 1; i51++) {
                            int i52 = (int) (j7 % 10);
                            j7 /= 10;
                            cArr[(i14 + i42) - i51] = (char) (i52 + 48);
                        }
                        cArr[i14] = (char) ((j7 % 10) + 48);
                        cArr[i14 + 1] = c5;
                        int i53 = i42 + 1 + i14;
                        if (i42 == 1) {
                            cArr[i53] = c10;
                            i53++;
                        }
                        int i54 = i53 + 1;
                        cArr[i53] = 'E';
                        if (i38 < 0) {
                            cArr[i54] = '-';
                            i38 = -i38;
                            i54 = i53 + 2;
                        }
                        if (i38 >= 100) {
                            int i55 = i54 + 1;
                            cArr[i54] = (char) ((i38 / 100) + 48);
                            i38 %= 100;
                            i54 += 2;
                            cArr[i55] = (char) ((i38 / 10) + 48);
                        } else if (i38 >= i11) {
                            cArr[i54] = (char) ((i38 / 10) + 48);
                            i54++;
                        }
                        i16 = i54 + 1;
                        cArr[i54] = (char) ((i38 % 10) + 48);
                    }
                    return i16 - i7;
                }
                cArr[i7] = '0';
                cArr[i7 + 1] = '.';
                i20 = i7 + 3;
                cArr[i7 + 2] = '0';
            }
        }
        return i20 - i7;
    }
}
