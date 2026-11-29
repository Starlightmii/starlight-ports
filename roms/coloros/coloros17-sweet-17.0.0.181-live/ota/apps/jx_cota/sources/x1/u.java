package x1;

import java.lang.reflect.Type;
import java.text.DecimalFormat;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes.dex */
public final class u implements f0, w1.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f10371b = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DecimalFormat f10372a;

    /* JADX WARN: Code duplicated, block: B:224:0x0451  */
    /* JADX WARN: Code duplicated, block: B:252:? A[RETURN, SYNTHETIC] */
    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        n0 n0Var = xVar.j;
        if (obj == null) {
            n0Var.P(o0.WriteNullNumberAsZero);
            return;
        }
        float fFloatValue = ((Float) obj).floatValue();
        DecimalFormat decimalFormat = this.f10372a;
        if (decimalFormat != null) {
            n0Var.write(decimalFormat.format(fFloatValue));
            return;
        }
        n0Var.getClass();
        if (fFloatValue != fFloatValue || fFloatValue == Float.POSITIVE_INFINITY || fFloatValue == Float.NEGATIVE_INFINITY) {
            n0Var.N();
            return;
        }
        int i30 = n0Var.f10317b + 15;
        if (i30 > n0Var.f10316a.length) {
            n0Var.j(i30);
        }
        char[] cArr = n0Var.f10316a;
        int i31 = n0Var.f10317b;
        if (!Float.isNaN(fFloatValue)) {
            if (fFloatValue == Float.POSITIVE_INFINITY) {
                cArr[i31] = 'I';
                cArr[i31 + 1] = 'n';
                cArr[i31 + 2] = 'f';
                cArr[i31 + 3] = 'i';
                cArr[i31 + 4] = 'n';
                cArr[i31 + 5] = 'i';
                cArr[i31 + 6] = 't';
                i28 = i31 + 8;
                cArr[i31 + 7] = 'y';
            } else {
                if (fFloatValue != Float.NEGATIVE_INFINITY) {
                    int iFloatToIntBits = Float.floatToIntBits(fFloatValue);
                    if (iFloatToIntBits == 0) {
                        cArr[i31] = '0';
                        cArr[i31 + 1] = '.';
                        i29 = i31 + 3;
                        cArr[i31 + 2] = '0';
                    } else if (iFloatToIntBits == Integer.MIN_VALUE) {
                        cArr[i31] = '-';
                        cArr[i31 + 1] = '0';
                        cArr[i31 + 2] = '.';
                        i28 = i31 + 4;
                        cArr[i31 + 3] = '0';
                    } else {
                        int i32 = (iFloatToIntBits >> 23) & 255;
                        int i33 = 8388607 & iFloatToIntBits;
                        if (i32 == 0) {
                            i10 = -149;
                        } else {
                            i10 = i32 - 150;
                            i33 |= 8388608;
                        }
                        boolean z10 = iFloatToIntBits < 0;
                        boolean z11 = (i33 & 1) == 0;
                        int i34 = i33 * 4;
                        int i35 = i34 + 2;
                        int i36 = i34 - ((((long) i33) != 8388608 || i32 <= 1) ? 2 : 1);
                        int i37 = i10 - 2;
                        if (i37 >= 0) {
                            int i38 = (int) ((((long) i37) * 3010299) / 10000000);
                            if (i38 == 0) {
                                i27 = 1;
                                i26 = 0;
                            } else {
                                i26 = 0;
                                i27 = (int) (((((long) i38) * 23219280) + 9999999) / 10000000);
                            }
                            int i39 = (-i37) + i38;
                            int[][] iArr = b2.m.f2497b;
                            int[] iArr2 = iArr[i38];
                            i12 = i26;
                            long j = iArr2[i12];
                            int i40 = iArr2[1];
                            i11 = 10;
                            long j3 = i40;
                            long j4 = i34;
                            int i41 = ((i27 + 58) + i39) - 31;
                            i19 = (int) (((j4 * j) + ((j4 * j3) >> 31)) >> i41);
                            long j6 = i35;
                            int i42 = (int) (((j6 * j) + ((j6 * j3) >> 31)) >> i41);
                            long j7 = i36;
                            int i43 = (int) (((j * j7) + ((j7 * j3) >> 31)) >> i41);
                            if (i38 == 0 || (i42 - 1) / 10 > i43 / 10) {
                                i20 = i12;
                            } else {
                                int i44 = i38 - 1;
                                int i45 = (i39 - 1) + (i44 == 0 ? 1 : (int) (((((long) i44) * 23219280) + 9999999) / 10000000)) + 58;
                                int[] iArr3 = iArr[i44];
                                i20 = (int) ((((((long) iArr3[i12]) * j4) + ((((long) iArr3[1]) * j4) >> 31)) >> (i45 - 31)) % 10);
                            }
                            int i46 = i12;
                            while (i35 > 0 && i35 % 5 == 0) {
                                i35 /= 5;
                                i46++;
                            }
                            int i47 = i12;
                            while (i34 > 0 && i34 % 5 == 0) {
                                i34 /= 5;
                                i47++;
                            }
                            int i48 = i12;
                            while (i36 > 0 && i36 % 5 == 0) {
                                i36 /= 5;
                                i48++;
                            }
                            int i49 = i46 >= i38 ? 1 : i12;
                            int i50 = i47 >= i38 ? 1 : i12;
                            i31 = i31;
                            i18 = i48 >= i38 ? 1 : i12;
                            i17 = i50;
                            i15 = i38;
                            i16 = i49;
                            i13 = i43;
                            i21 = i42;
                        } else {
                            i11 = 10;
                            i12 = 0;
                            int i51 = -i37;
                            int i52 = (int) ((((long) i51) * 6989700) / 10000000);
                            int i53 = i51 - i52;
                            int i54 = i52 - ((i53 == 0 ? 1 : (int) (((((long) i53) * 23219280) + 9999999) / 10000000)) - 61);
                            int[][] iArr4 = b2.m.f2496a;
                            int[] iArr5 = iArr4[i53];
                            long j10 = iArr5[0];
                            long j11 = iArr5[1];
                            int i55 = i54 - 31;
                            long j12 = i34;
                            int i56 = (int) (((j12 * j10) + ((j12 * j11) >> 31)) >> i55);
                            long j13 = i35;
                            int i57 = (int) (((j13 * j10) + ((j13 * j11) >> 31)) >> i55);
                            long j14 = i36;
                            i13 = (int) (((j10 * j14) + ((j14 * j11) >> 31)) >> i55);
                            if (i52 == 0 || (i57 - 1) / 10 > i13 / 10) {
                                i14 = 0;
                            } else {
                                int i58 = i53 + 1;
                                int i59 = (i52 - 1) - ((i58 == 0 ? 1 : (int) (((((long) i58) * 23219280) + 9999999) / 10000000)) - 61);
                                int[] iArr6 = iArr4[i58];
                                i14 = (int) ((((((long) iArr6[0]) * j12) + ((((long) iArr6[1]) * j12) >> 31)) >> (i59 - 31)) % 10);
                            }
                            i15 = i52 + i37;
                            i16 = 1 >= i52 ? 1 : 0;
                            i17 = (i52 >= 23 || (((1 << (i52 + (-1))) - 1) & i34) != 0) ? 0 : 1;
                            i18 = (i36 % 2 == 1 ? 0 : 1) >= i52 ? 1 : 0;
                            i19 = i56;
                            i20 = i14;
                            i21 = i57;
                        }
                        int i60 = Http2Connection.DEGRADED_PONG_TIMEOUT_NS;
                        int i61 = i11;
                        while (i61 > 0 && i21 < i60) {
                            i60 /= 10;
                            i61--;
                        }
                        int i62 = i15 + i61;
                        int i63 = i62 - 1;
                        int i64 = (i63 < -3 || i63 >= 7) ? 1 : i12;
                        if (i16 != 0 && !z11) {
                            i21--;
                        }
                        int i65 = i12;
                        while (true) {
                            int i66 = i21 / 10;
                            int i67 = i13 / 10;
                            if (i66 <= i67 || (i21 < 100 && i64 != 0)) {
                                break;
                            }
                            i18 &= i13 % 10 == 0 ? 1 : i12;
                            i20 = i19 % 10;
                            i19 /= 10;
                            i65++;
                            i21 = i66;
                            i13 = i67;
                        }
                        if (i18 != 0 && z11 != 0) {
                            while (i13 % 10 == 0 && (i21 >= 100 || i64 == 0)) {
                                i21 /= 10;
                                i20 = i19 % 10;
                                i19 /= 10;
                                i13 /= 10;
                                i65++;
                            }
                        }
                        int i68 = i19;
                        if (i17 != 0 && i20 == 5 && i68 % 2 == 0) {
                            i20 = 4;
                        }
                        int i69 = i68 + ((!(i68 == i13 && (i18 == 0 || z11 == 0)) && i20 < 5) ? i12 : 1);
                        int i70 = i61 - i65;
                        if (z10) {
                            i22 = i31 + 1;
                            cArr[i31] = '-';
                        } else {
                            i22 = i31;
                        }
                        if (i64 != 0) {
                            for (int i71 = i12; i71 < i70 - 1; i71++) {
                                int i72 = i69 % 10;
                                i69 /= 10;
                                cArr[(i22 + i70) - i71] = (char) (i72 + 48);
                            }
                            cArr[i22] = (char) ((i69 % 10) + 48);
                            cArr[i22 + 1] = '.';
                            int i73 = i70 + 1 + i22;
                            if (i70 == 1) {
                                cArr[i73] = '0';
                                i73++;
                            }
                            int i74 = i73 + 1;
                            cArr[i73] = 'E';
                            if (i63 < 0) {
                                cArr[i74] = r9;
                                i63 = -i63;
                                i74 = i73 + 2;
                            }
                            if (i63 >= i11) {
                                cArr[i74] = (char) ((i63 / 10) + 48);
                                i74++;
                            }
                            i23 = i74 + 1;
                            cArr[i74] = (char) ((i63 % 10) + 48);
                        } else {
                            if (i63 < 0) {
                                int i75 = i22 + 1;
                                cArr[i22] = '0';
                                int i76 = i22 + 2;
                                cArr[i75] = '.';
                                int i77 = -1;
                                while (i77 > i63) {
                                    cArr[i76] = '0';
                                    i77--;
                                    i76++;
                                }
                                i24 = i76;
                                for (int i78 = i12; i78 < i70; i78++) {
                                    cArr[a0.c.A(i76, i70, i78, 1)] = (char) ((i69 % 10) + 48);
                                    i69 /= 10;
                                    i24++;
                                }
                            } else if (i62 >= i70) {
                                for (int i79 = i12; i79 < i70; i79++) {
                                    cArr[a0.c.A(i22, i70, i79, 1)] = (char) ((i69 % 10) + 48);
                                    i69 /= 10;
                                }
                                int i80 = i22 + i70;
                                while (i70 < i62) {
                                    cArr[i80] = '0';
                                    i70++;
                                    i80++;
                                }
                                cArr[i80] = '.';
                                i24 = i80 + 2;
                                cArr[i80 + 1] = '0';
                            } else {
                                int i81 = i22 + 1;
                                for (int i82 = i12; i82 < i70; i82++) {
                                    if ((i70 - i82) - 1 == i63) {
                                        cArr[a0.c.A(i81, i70, i82, 1)] = '.';
                                        i81--;
                                    }
                                    cArr[a0.c.A(i81, i70, i82, 1)] = (char) ((i69 % 10) + 48);
                                    i69 /= 10;
                                }
                                i23 = i70 + 1 + i22;
                            }
                            i23 = i24;
                        }
                        i25 = i23 - i31;
                    }
                    n0Var.f10317b += i25;
                    if (n0Var.o(o0.WriteClassName)) {
                        n0Var.write(70);
                    }
                }
                cArr[i31] = '-';
                cArr[i31 + 1] = 'I';
                cArr[i31 + 2] = 'n';
                cArr[i31 + 3] = 'f';
                cArr[i31 + 4] = 'i';
                cArr[i31 + 5] = 'n';
                cArr[i31 + 6] = 'i';
                cArr[i31 + 7] = 't';
                i29 = i31 + 9;
                cArr[i31 + 8] = 'y';
            }
            i25 = i28 - i31;
            n0Var.f10317b += i25;
            if (n0Var.o(o0.WriteClassName)) {
                n0Var.write(70);
            }
        }
        cArr[i31] = 'N';
        cArr[i31 + 1] = 'a';
        i29 = i31 + 3;
        cArr[i31 + 2] = 'N';
        i25 = i29 - i31;
        n0Var.f10317b += i25;
        if (n0Var.o(o0.WriteClassName)) {
            n0Var.write(70);
        }
    }

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        try {
            v1.g gVar = bVar.f9718e;
            int i7 = gVar.f9751a;
            if (i7 == 2) {
                String strT = gVar.T();
                gVar.Q(16);
                return Float.valueOf(Float.parseFloat(strT));
            }
            if (i7 == 3) {
                float fD = gVar.D();
                gVar.Q(16);
                return Float.valueOf(fD);
            }
            Object objI = bVar.I(null);
            if (objI == null) {
                return null;
            }
            return b2.q.l(objI);
        } catch (Exception e10) {
            throw new s1.d(okio.a.g(obj, "parseLong error, field : "), e10);
        }
    }

    @Override // w1.r
    public final int d() {
        return 2;
    }
}
