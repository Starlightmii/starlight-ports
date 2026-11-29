package u;

import android.graphics.Path;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char f13211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f13212b;

    public static void a(Path path, float f3, float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, boolean z11) {
        double d;
        double d10;
        double radians = Math.toRadians(f15);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d11 = f3;
        double d12 = f10;
        double d13 = (d12 * dSin) + (d11 * dCos);
        double d14 = d11;
        double d15 = f13;
        double d16 = d13 / d15;
        double d17 = f14;
        double d18 = ((d12 * dCos) + (((double) (-f3)) * dSin)) / d17;
        double d19 = d12;
        double d20 = f12;
        double d21 = ((d20 * dSin) + (((double) f11) * dCos)) / d15;
        double d22 = ((d20 * dCos) + (((double) (-f11)) * dSin)) / d17;
        double d23 = d16 - d21;
        double d24 = d18 - d22;
        double d25 = (d16 + d21) / 2.0d;
        double d26 = (d18 + d22) / 2.0d;
        double d27 = (d24 * d24) + (d23 * d23);
        if (d27 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d28 = (1.0d / d27) - 0.25d;
        if (d28 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d27);
            float fSqrt = (float) (Math.sqrt(d27) / 1.99999d);
            a(path, f3, f10, f11, f12, f13 * fSqrt, f14 * fSqrt, f15, z10, z11);
            return;
        }
        double dSqrt = Math.sqrt(d28);
        double d29 = d23 * dSqrt;
        double d30 = dSqrt * d24;
        if (z10 == z11) {
            d = d25 - d30;
            d10 = d26 + d29;
        } else {
            d = d25 + d30;
            d10 = d26 - d29;
        }
        double dAtan2 = Math.atan2(d18 - d10, d16 - d);
        double dAtan3 = Math.atan2(d22 - d10, d21 - d) - dAtan2;
        if (z11 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d31 = d * d15;
        double d32 = d10 * d17;
        double d33 = (d31 * dCos) - (d32 * dSin);
        double d34 = (d32 * dCos) + (d31 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(radians);
        double dSin2 = Math.sin(radians);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d35 = -d15;
        double d36 = d35 * dCos2;
        double d37 = d17 * dSin2;
        double d38 = (d36 * dSin3) - (d37 * dCos3);
        double d39 = d35 * dSin2;
        double d40 = d17 * dCos2;
        double d41 = (dCos3 * d40) + (dSin3 * d39);
        double d42 = d40;
        double d43 = dAtan3 / ((double) iCeil);
        int i9 = 0;
        while (i9 < iCeil) {
            double d44 = dAtan2 + d43;
            double dSin4 = Math.sin(d44);
            double dCos4 = Math.cos(d44);
            double d45 = d43;
            double d46 = (((d15 * dCos2) * dCos4) + d33) - (d37 * dSin4);
            double d47 = d42;
            double d48 = d33;
            double d49 = (d47 * dSin4) + (d15 * dSin2 * dCos4) + d34;
            double d50 = (d36 * dSin4) - (d37 * dCos4);
            double d51 = (dCos4 * d47) + (dSin4 * d39);
            double d52 = d44 - dAtan2;
            double dTan = Math.tan(d52 / 2.0d);
            double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d52)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d38 * dSqrt2) + d14), (float) ((d41 * dSqrt2) + d19), (float) (d46 - (dSqrt2 * d50)), (float) (d49 - (dSqrt2 * d51)), (float) d46, (float) d49);
            i9++;
            dAtan2 = d44;
            d39 = d39;
            dCos2 = dCos2;
            iCeil = iCeil;
            d41 = d51;
            d15 = d15;
            d38 = d50;
            d14 = d46;
            d19 = d49;
            d33 = d48;
            d43 = d45;
            d42 = d47;
        }
    }

    public static void b(f[] fVarArr, Path path) {
        int i9;
        int i10;
        float[] fArr;
        float f3;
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
        float f21;
        float f22;
        int i11 = 6;
        float[] fArr2 = new float[6];
        char c = 'm';
        int i12 = 0;
        char c4 = 'm';
        int i13 = 0;
        while (i13 < fVarArr.length) {
            f fVar = fVarArr[i13];
            char c6 = fVar.f13211a;
            float[] fArr3 = fVar.f13212b;
            float f23 = fArr2[i12];
            float f24 = fArr2[1];
            float f25 = fArr2[2];
            float f26 = fArr2[3];
            float f27 = fArr2[4];
            float f28 = fArr2[5];
            switch (c6) {
                case 'A':
                case 'a':
                    i9 = 7;
                    break;
                case 'C':
                case 'c':
                    i9 = i11;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i9 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i9 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f27, f28);
                    f23 = f27;
                    f25 = f23;
                    f24 = f28;
                    f26 = f24;
                default:
                    i9 = 2;
                    break;
            }
            float f29 = f27;
            float f30 = f28;
            float f31 = f23;
            float f32 = f24;
            int i14 = i12;
            while (i14 < fArr3.length) {
                if (c6 != 'A') {
                    if (c6 != 'C') {
                        if (c6 == 'H') {
                            i10 = i14;
                            fArr = fArr3;
                            c6 = c6;
                            i13 = i13;
                            path.lineTo(fArr[i10], f32);
                            f31 = fArr[i10];
                        } else if (c6 == 'Q') {
                            i10 = i14;
                            fArr = fArr3;
                            int i15 = i10 + 1;
                            int i16 = i10 + 2;
                            int i17 = i10 + 3;
                            path.quadTo(fArr[i10], fArr[i15], fArr[i16], fArr[i17]);
                            f3 = fArr[i10];
                            f10 = fArr[i15];
                            f31 = fArr[i16];
                            f32 = fArr[i17];
                        } else if (c6 == 'V') {
                            i10 = i14;
                            fArr = fArr3;
                            c6 = c6;
                            i13 = i13;
                            path.lineTo(f31, fArr[i10]);
                            f32 = fArr[i10];
                        } else if (c6 != 'a') {
                            if (c6 != 'c') {
                                if (c6 == 'h') {
                                    i10 = i14;
                                    path.rLineTo(fArr3[i10], 0.0f);
                                    f31 += fArr3[i10];
                                } else if (c6 == 'q') {
                                    i10 = i14;
                                    float f33 = f32;
                                    float f34 = f31;
                                    int i18 = i10 + 1;
                                    int i19 = i10 + 2;
                                    int i20 = i10 + 3;
                                    path.rQuadTo(fArr3[i10], fArr3[i18], fArr3[i19], fArr3[i20]);
                                    float f35 = f34 + fArr3[i10];
                                    float f36 = fArr3[i18] + f33;
                                    float f37 = f34 + fArr3[i19];
                                    f32 = f33 + fArr3[i20];
                                    f26 = f36;
                                    f25 = f35;
                                    fArr = fArr3;
                                    c6 = c6;
                                    i13 = i13;
                                    f31 = f37;
                                } else if (c6 == 'v') {
                                    i10 = i14;
                                    path.rLineTo(0.0f, fArr3[i10]);
                                    f32 += fArr3[i10];
                                } else if (c6 == 'L') {
                                    i10 = i14;
                                    int i21 = i10 + 1;
                                    path.lineTo(fArr3[i10], fArr3[i21]);
                                    f31 = fArr3[i10];
                                    f32 = fArr3[i21];
                                } else if (c6 == 'M') {
                                    i10 = i14;
                                    f31 = fArr3[i10];
                                    f32 = fArr3[i10 + 1];
                                    if (i10 > 0) {
                                        path.lineTo(f31, f32);
                                    } else {
                                        path.moveTo(f31, f32);
                                        f30 = f32;
                                        f29 = f31;
                                    }
                                } else if (c6 == 'S') {
                                    i10 = i14;
                                    float f38 = f32;
                                    float f39 = f31;
                                    if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                        f17 = (f38 * 2.0f) - f26;
                                        f18 = (f39 * 2.0f) - f25;
                                    } else {
                                        f18 = f39;
                                        f17 = f38;
                                    }
                                    int i22 = i10 + 1;
                                    int i23 = i10 + 2;
                                    int i24 = i10 + 3;
                                    path.cubicTo(f18, f17, fArr3[i10], fArr3[i22], fArr3[i23], fArr3[i24]);
                                    float f40 = fArr3[i10];
                                    float f41 = fArr3[i22];
                                    f31 = fArr3[i23];
                                    f32 = fArr3[i24];
                                    f26 = f41;
                                    f25 = f40;
                                } else if (c6 == 'T') {
                                    i10 = i14;
                                    float f42 = f32;
                                    float f43 = f31;
                                    if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                        f12 = (f43 * 2.0f) - f25;
                                        f13 = (f42 * 2.0f) - f26;
                                    } else {
                                        f12 = f43;
                                        f13 = f42;
                                    }
                                    int i25 = i10 + 1;
                                    path.quadTo(f12, f13, fArr3[i10], fArr3[i25]);
                                    f14 = fArr3[i10];
                                    f16 = fArr3[i25];
                                    f26 = f13;
                                    f25 = f12;
                                    fArr = fArr3;
                                    c6 = c6;
                                    i13 = i13;
                                    f31 = f14;
                                    f32 = f16;
                                } else if (c6 == 'l') {
                                    i10 = i14;
                                    int i26 = i10 + 1;
                                    path.rLineTo(fArr3[i10], fArr3[i26]);
                                    f31 += fArr3[i10];
                                    f32 += fArr3[i26];
                                } else if (c6 == c) {
                                    i10 = i14;
                                    float f44 = fArr3[i10];
                                    f31 += f44;
                                    float f45 = fArr3[i10 + 1];
                                    f32 += f45;
                                    if (i10 > 0) {
                                        path.rLineTo(f44, f45);
                                    } else {
                                        path.rMoveTo(f44, f45);
                                        f30 = f32;
                                        f29 = f31;
                                    }
                                } else if (c6 == 's') {
                                    if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                        f19 = f32 - f26;
                                        f20 = f31 - f25;
                                    } else {
                                        f20 = 0.0f;
                                        f19 = 0.0f;
                                    }
                                    int i27 = i14 + 1;
                                    int i28 = i14 + 2;
                                    int i29 = i14 + 3;
                                    i10 = i14;
                                    f11 = f32;
                                    float f46 = f31;
                                    path.rCubicTo(f20, f19, fArr3[i14], fArr3[i27], fArr3[i28], fArr3[i29]);
                                    f12 = f46 + fArr3[i10];
                                    f13 = f11 + fArr3[i27];
                                    f14 = f46 + fArr3[i28];
                                    f15 = fArr3[i29];
                                } else if (c6 != 't') {
                                    i10 = i14;
                                } else {
                                    if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                        f21 = f31 - f25;
                                        f22 = f32 - f26;
                                    } else {
                                        f22 = 0.0f;
                                        f21 = 0.0f;
                                    }
                                    int i30 = i14 + 1;
                                    path.rQuadTo(f21, f22, fArr3[i14], fArr3[i30]);
                                    float f47 = f21 + f31;
                                    float f48 = f22 + f32;
                                    f31 += fArr3[i14];
                                    f32 += fArr3[i30];
                                    f26 = f48;
                                    i10 = i14;
                                    fArr = fArr3;
                                    c6 = c6;
                                    i13 = i13;
                                    f25 = f47;
                                }
                                fArr = fArr3;
                                c6 = c6;
                                i13 = i13;
                            } else {
                                i10 = i14;
                                f11 = f32;
                                float f49 = f31;
                                int i31 = i10 + 2;
                                int i32 = i10 + 3;
                                int i33 = i10 + 4;
                                int i34 = i10 + 5;
                                path.rCubicTo(fArr3[i10], fArr3[i10 + 1], fArr3[i31], fArr3[i32], fArr3[i33], fArr3[i34]);
                                f12 = f49 + fArr3[i31];
                                f13 = f11 + fArr3[i32];
                                f14 = f49 + fArr3[i33];
                                f15 = fArr3[i34];
                            }
                            f16 = f15 + f11;
                            f26 = f13;
                            f25 = f12;
                            fArr = fArr3;
                            c6 = c6;
                            i13 = i13;
                            f31 = f14;
                            f32 = f16;
                        } else {
                            i10 = i14;
                            float f50 = f32;
                            float f51 = f31;
                            int i35 = i10 + 5;
                            int i36 = i10 + 6;
                            fArr = fArr3;
                            a(path, f51, f50, fArr3[i35] + f51, fArr3[i36] + f50, fArr3[i10], fArr3[i10 + 1], fArr3[i10 + 2], fArr3[i10 + 3] != 0.0f, fArr3[i10 + 4] != 0.0f);
                            f31 = f51 + fArr[i35];
                            f32 = f50 + fArr[i36];
                        }
                        i14 = i10 + i9;
                        c4 = c6;
                        c6 = c4;
                        fArr3 = fArr;
                        i13 = i13;
                        c = 'm';
                        i12 = 0;
                    } else {
                        i10 = i14;
                        fArr = fArr3;
                        int i37 = i10 + 2;
                        int i38 = i10 + 3;
                        int i39 = i10 + 4;
                        int i40 = i10 + 5;
                        path.cubicTo(fArr[i10], fArr[i10 + 1], fArr[i37], fArr[i38], fArr[i39], fArr[i40]);
                        f31 = fArr[i39];
                        f32 = fArr[i40];
                        f3 = fArr[i37];
                        f10 = fArr[i38];
                    }
                    f25 = f3;
                    f26 = f10;
                    i14 = i10 + i9;
                    c4 = c6;
                    c6 = c4;
                    fArr3 = fArr;
                    i13 = i13;
                    c = 'm';
                    i12 = 0;
                } else {
                    i10 = i14;
                    fArr = fArr3;
                    int i41 = i10 + 5;
                    int i42 = i10 + 6;
                    a(path, f31, f32, fArr[i41], fArr[i42], fArr[i10], fArr[i10 + 1], fArr[i10 + 2], fArr[i10 + 3] != 0.0f, fArr[i10 + 4] != 0.0f);
                    f31 = fArr[i41];
                    f32 = fArr[i42];
                }
                f26 = f32;
                f25 = f31;
                i14 = i10 + i9;
                c4 = c6;
                c6 = c4;
                fArr3 = fArr;
                i13 = i13;
                c = 'm';
                i12 = 0;
            }
            int i43 = i13;
            int i44 = i12;
            fArr2[i44] = f31;
            fArr2[1] = f32;
            fArr2[2] = f25;
            fArr2[3] = f26;
            fArr2[4] = f29;
            fArr2[5] = f30;
            i13 = i43 + 1;
            i11 = 6;
            c = 'm';
            i12 = i44;
            c4 = fVarArr[i43].f13211a;
        }
    }
}
