package a0;

import android.graphics.Path;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f14a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f15b;

    public j(float[] fArr, char c5) {
        this.f14a = c5;
        this.f15b = fArr;
    }

    public static void a(Path path, float f2, float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, boolean z11) {
        double d;
        double d2;
        double radians = Math.toRadians(f15);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d9 = f2;
        double d10 = f10;
        double d11 = f13;
        double d12 = ((d10 * dSin) + (d9 * dCos)) / d11;
        double d13 = f14;
        double d14 = ((d10 * dCos) + (((double) (-f2)) * dSin)) / d13;
        double d15 = f12;
        double d16 = ((d15 * dSin) + (((double) f11) * dCos)) / d11;
        double d17 = ((d15 * dCos) + (((double) (-f11)) * dSin)) / d13;
        double d18 = d12 - d16;
        double d19 = d14 - d17;
        double d20 = (d12 + d16) / 2.0d;
        double d21 = (d14 + d17) / 2.0d;
        double d22 = (d19 * d19) + (d18 * d18);
        if (d22 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d23 = (1.0d / d22) - 0.25d;
        if (d23 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d22);
            float fSqrt = (float) (Math.sqrt(d22) / 1.99999d);
            a(path, f2, f10, f11, f12, f13 * fSqrt, fSqrt * f14, f15, z10, z11);
            return;
        }
        double dSqrt = Math.sqrt(d23);
        double d24 = dSqrt * d18;
        double d25 = dSqrt * d19;
        if (z10 == z11) {
            d = d20 - d25;
            d2 = d21 + d24;
        } else {
            d = d20 + d25;
            d2 = d21 - d24;
        }
        double dAtan2 = Math.atan2(d14 - d2, d12 - d);
        double dAtan3 = Math.atan2(d17 - d2, d16 - d) - dAtan2;
        if (z11 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d26 = d * d11;
        double d27 = d2 * d13;
        double d28 = (d26 * dCos) - (d27 * dSin);
        double d29 = (d27 * dCos) + (d26 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(radians);
        double dSin2 = Math.sin(radians);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d30 = -d11;
        double d31 = d30 * dCos2;
        double d32 = d13 * dSin2;
        double d33 = (d31 * dSin3) - (d32 * dCos3);
        double d34 = d30 * dSin2;
        double d35 = d13 * dCos2;
        double d36 = dAtan3 / ((double) iCeil);
        double d37 = (dCos3 * d35) + (dSin3 * d34);
        double d38 = d9;
        double d39 = d10;
        int i7 = 0;
        double d40 = dAtan2;
        while (i7 < iCeil) {
            double d41 = d40 + d36;
            double dSin4 = Math.sin(d41);
            double dCos4 = Math.cos(d41);
            int i10 = iCeil;
            double d42 = (((d11 * dCos2) * dCos4) + d28) - (d32 * dSin4);
            double d43 = (d35 * dSin4) + (d11 * dSin2 * dCos4) + d29;
            double d44 = (d31 * dSin4) - (d32 * dCos4);
            double d45 = (dCos4 * d35) + (dSin4 * d34);
            double d46 = d41 - d40;
            double dTan = Math.tan(d46 / 2.0d);
            double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d46)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d33 * dSqrt2) + d38), (float) ((d37 * dSqrt2) + d39), (float) (d42 - (dSqrt2 * d44)), (float) (d43 - (dSqrt2 * d45)), (float) d42, (float) d43);
            i7++;
            d39 = d43;
            dCos2 = dCos2;
            d34 = d34;
            d40 = d41;
            d37 = d45;
            d38 = d42;
            iCeil = i10;
            d33 = d44;
            d36 = d36;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(j[] jVarArr, Path path) {
        int i7;
        int i10;
        float f2;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float[] fArr = new float[6];
        int length = jVarArr.length;
        char c5 = 'm';
        int i11 = 0;
        char c10 = 'm';
        int i12 = 0;
        while (i12 < length) {
            j jVar = jVarArr[i12];
            char c11 = jVar.f14a;
            float f21 = fArr[i11];
            float f22 = fArr[1];
            float f23 = fArr[2];
            float f24 = fArr[3];
            float f25 = fArr[4];
            float f26 = fArr[5];
            switch (c11) {
                case 'A':
                case 'a':
                    i7 = 7;
                    break;
                case 'C':
                case 'c':
                    i7 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i7 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i7 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f25, f26);
                    f21 = f25;
                    f23 = f21;
                    f22 = f26;
                    f24 = f22;
                default:
                    i7 = 2;
                    break;
            }
            float f27 = f22;
            float f28 = f25;
            float f29 = f26;
            float f30 = f21;
            int i13 = i11;
            while (true) {
                float[] fArr2 = jVar.f15b;
                if (i13 < fArr2.length) {
                    int i14 = i11;
                    if (c11 == 'A') {
                        i10 = i13;
                        jVar = jVar;
                        float f31 = f30;
                        float f32 = f27;
                        i12 = i12;
                        c11 = c11;
                        int i15 = i10 + 5;
                        int i16 = i10 + 6;
                        a(path, f31, f32, fArr2[i15], fArr2[i16], fArr2[i10], fArr2[i10 + 1], fArr2[i10 + 2], fArr2[i10 + 3] != 0.0f ? 1 : i14, fArr2[i10 + 4] != 0.0f ? 1 : i14);
                        f23 = fArr2[i15];
                        f2 = fArr2[i16];
                        f24 = f2;
                        f10 = f23;
                    } else if (c11 == 'C') {
                        i10 = i13;
                        i12 = i12;
                        jVar = jVar;
                        c11 = c11;
                        int i17 = i10 + 2;
                        int i18 = i10 + 3;
                        int i19 = i10 + 4;
                        int i20 = i10 + 5;
                        path.cubicTo(fArr2[i10], fArr2[i10 + 1], fArr2[i17], fArr2[i18], fArr2[i19], fArr2[i20]);
                        float f33 = fArr2[i19];
                        float f34 = fArr2[i20];
                        f23 = fArr2[i17];
                        f24 = fArr2[i18];
                        f2 = f34;
                        f10 = f33;
                    } else if (c11 != 'H') {
                        if (c11 == 'Q') {
                            i10 = i13;
                            int i21 = i10 + 1;
                            int i22 = i10 + 2;
                            int i23 = i10 + 3;
                            path.quadTo(fArr2[i10], fArr2[i21], fArr2[i22], fArr2[i23]);
                            f11 = fArr2[i10];
                            float f35 = fArr2[i21];
                            f12 = fArr2[i22];
                            f24 = f35;
                            f2 = fArr2[i23];
                        } else if (c11 == 'V') {
                            i10 = i13;
                            i12 = i12;
                            jVar = jVar;
                            f10 = f30;
                            c11 = c11;
                            path.lineTo(f10, fArr2[i10]);
                            f2 = fArr2[i10];
                        } else if (c11 != 'a') {
                            if (c11 == 'c') {
                                i10 = i13;
                                int i24 = i10 + 2;
                                int i25 = i10 + 3;
                                int i26 = i10 + 4;
                                int i27 = i10 + 5;
                                path.rCubicTo(fArr2[i10], fArr2[i10 + 1], fArr2[i24], fArr2[i25], fArr2[i26], fArr2[i27]);
                                float f36 = fArr2[i24] + f30;
                                float f37 = f27 + fArr2[i25];
                                f30 += fArr2[i26];
                                f27 += fArr2[i27];
                                f23 = f36;
                                f24 = f37;
                            } else if (c11 != 'h') {
                                if (c11 != 'q') {
                                    if (c11 != 'v') {
                                        if (c11 != 'L') {
                                            if (c11 == 'M') {
                                                i10 = i13;
                                                f10 = fArr2[i10];
                                                f2 = fArr2[i10 + 1];
                                                if (i10 > 0) {
                                                    path.lineTo(f10, f2);
                                                } else {
                                                    path.moveTo(f10, f2);
                                                    f28 = f10;
                                                    f29 = f2;
                                                }
                                            } else if (c11 == 'S') {
                                                i10 = i13;
                                                if (c10 == 'c' || c10 == 's' || c10 == 'C' || c10 == 'S') {
                                                    f30 = (f30 * 2.0f) - f23;
                                                    f27 = (f27 * 2.0f) - f24;
                                                }
                                                float f38 = f30;
                                                float f39 = f27;
                                                int i28 = i10 + 1;
                                                int i29 = i10 + 2;
                                                int i30 = i10 + 3;
                                                path.cubicTo(f38, f39, fArr2[i10], fArr2[i28], fArr2[i29], fArr2[i30]);
                                                f11 = fArr2[i10];
                                                float f40 = fArr2[i28];
                                                f12 = fArr2[i29];
                                                f24 = f40;
                                                f2 = fArr2[i30];
                                            } else if (c11 == 'T') {
                                                i10 = i13;
                                                if (c10 == 'q' || c10 == 't' || c10 == 'Q' || c10 == 'T') {
                                                    f30 = (f30 * 2.0f) - f23;
                                                    f27 = (f27 * 2.0f) - f24;
                                                }
                                                float f41 = f27;
                                                float f42 = fArr2[i10];
                                                int i31 = i10 + 1;
                                                path.quadTo(f30, f41, f42, fArr2[i31]);
                                                f24 = f41;
                                                f10 = fArr2[i10];
                                                f2 = fArr2[i31];
                                                jVar = jVar;
                                                f23 = f30;
                                            } else if (c11 == 'l') {
                                                i10 = i13;
                                                int i32 = i10 + 1;
                                                path.rLineTo(fArr2[i10], fArr2[i32]);
                                                f30 += fArr2[i10];
                                                f16 = fArr2[i32];
                                            } else if (c11 != c5) {
                                                if (c11 == 's') {
                                                    if (c10 == 'c' || c10 == 's' || c10 == 'C' || c10 == 'S') {
                                                        f17 = f27 - f24;
                                                        f18 = f30 - f23;
                                                    } else {
                                                        f18 = 0.0f;
                                                        f17 = 0.0f;
                                                    }
                                                    int i33 = i13 + 1;
                                                    int i34 = i13 + 2;
                                                    int i35 = i13 + 3;
                                                    i10 = i13;
                                                    path.rCubicTo(f18, f17, fArr2[i13], fArr2[i33], fArr2[i34], fArr2[i35]);
                                                    f13 = fArr2[i10] + f30;
                                                    f14 = f27 + fArr2[i33];
                                                    f30 += fArr2[i34];
                                                    f15 = fArr2[i35];
                                                } else if (c11 != 't') {
                                                    i10 = i13;
                                                } else {
                                                    if (c10 == 'q' || c10 == 't' || c10 == 'Q' || c10 == 'T') {
                                                        f19 = f30 - f23;
                                                        f20 = f27 - f24;
                                                    } else {
                                                        f20 = 0.0f;
                                                        f19 = 0.0f;
                                                    }
                                                    int i36 = i13 + 1;
                                                    path.rQuadTo(f19, f20, fArr2[i13], fArr2[i36]);
                                                    float f43 = f19 + f30;
                                                    float f44 = f27 + f20;
                                                    float f45 = f30 + fArr2[i13];
                                                    f27 += fArr2[i36];
                                                    f24 = f44;
                                                    i10 = i13;
                                                    f10 = f45;
                                                    f23 = f43;
                                                }
                                                f2 = f27;
                                            } else {
                                                i10 = i13;
                                                float f46 = fArr2[i10];
                                                f30 += f46;
                                                float f47 = fArr2[i10 + 1];
                                                f27 += f47;
                                                if (i10 > 0) {
                                                    path.rLineTo(f46, f47);
                                                } else {
                                                    path.rMoveTo(f46, f47);
                                                    jVar = jVar;
                                                    f10 = f30;
                                                    f28 = f10;
                                                    f2 = f27;
                                                    f29 = f2;
                                                }
                                            }
                                            c11 = c11;
                                        } else {
                                            i10 = i13;
                                            int i37 = i10 + 1;
                                            path.lineTo(fArr2[i10], fArr2[i37]);
                                            f10 = fArr2[i10];
                                            f2 = fArr2[i37];
                                        }
                                        jVar = jVar;
                                        c11 = c11;
                                    } else {
                                        i10 = i13;
                                        path.rLineTo(0.0f, fArr2[i10]);
                                        f16 = fArr2[i10];
                                    }
                                    f27 += f16;
                                } else {
                                    i10 = i13;
                                    int i38 = i10 + 1;
                                    int i39 = i10 + 2;
                                    int i40 = i10 + 3;
                                    path.rQuadTo(fArr2[i10], fArr2[i38], fArr2[i39], fArr2[i40]);
                                    f13 = fArr2[i10] + f30;
                                    f14 = f27 + fArr2[i38];
                                    f30 += fArr2[i39];
                                    f15 = fArr2[i40];
                                }
                                f27 += f15;
                                f23 = f13;
                                f24 = f14;
                            } else {
                                i10 = i13;
                                path.rLineTo(fArr2[i10], 0.0f);
                                f30 += fArr2[i10];
                            }
                            f10 = f30;
                            f2 = f27;
                            c11 = c11;
                        } else {
                            i10 = i13;
                            int i41 = i10 + 5;
                            float f48 = fArr2[i41] + f30;
                            int i42 = i10 + 6;
                            float f49 = fArr2[i42] + f27;
                            jVar = jVar;
                            float f50 = f30;
                            c11 = c11;
                            float f51 = f27;
                            i12 = i12;
                            a(path, f50, f51, f48, f49, fArr2[i10], fArr2[i10 + 1], fArr2[i10 + 2], fArr2[i10 + 3] != 0.0f ? 1 : i14, fArr2[i10 + 4] != 0.0f ? 1 : i14);
                            f10 = f50 + fArr2[i41];
                            f2 = f51 + fArr2[i42];
                            f23 = f10;
                            f24 = f2;
                        }
                        f23 = f11;
                        f10 = f12;
                    } else {
                        i10 = i13;
                        jVar = jVar;
                        c11 = c11;
                        f2 = f27;
                        i12 = i12;
                        path.lineTo(fArr2[i10], f2);
                        f10 = fArr2[i10];
                    }
                    c11 = c11;
                    jVar = jVar;
                    i12 = i12;
                    i11 = i14;
                    c5 = 'm';
                    f30 = f10;
                    f27 = f2;
                    c10 = c11;
                    i13 = i10 + i7;
                    path = path;
                }
            }
            int i43 = i11;
            fArr[i43] = f30;
            fArr[1] = f27;
            fArr[2] = f23;
            fArr[3] = f24;
            fArr[4] = f28;
            fArr[5] = f29;
            c10 = jVar.f14a;
            i12++;
            i11 = i43;
            c5 = 'm';
        }
    }
}
