package o;

import android.graphics.Color;
import z.o;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7434c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7436f;

    public n(float f2, float f10, float f11, float f12, float f13, float f14) {
        this.f7432a = f2;
        this.f7433b = f10;
        this.f7434c = f11;
        this.d = f12;
        this.f7435e = f13;
        this.f7436f = f14;
    }

    public static n b(int i7) {
        o oVar = o.f10872k;
        float fD = z.a.d(Color.red(i7));
        float fD2 = z.a.d(Color.green(i7));
        float fD3 = z.a.d(Color.blue(i7));
        float[][] fArr = z.a.d;
        float[] fArr2 = fArr[0];
        float f2 = (fArr2[2] * fD3) + (fArr2[1] * fD2) + (fArr2[0] * fD);
        float[] fArr3 = fArr[1];
        float f10 = (fArr3[2] * fD3) + (fArr3[1] * fD2) + (fArr3[0] * fD);
        float[] fArr4 = fArr[2];
        float f11 = (fD3 * fArr4[2]) + (fD2 * fArr4[1]) + (fD * fArr4[0]);
        float[][] fArr5 = z.a.f10850a;
        float[] fArr6 = fArr5[0];
        float f12 = (fArr6[2] * f11) + (fArr6[1] * f10) + (fArr6[0] * f2);
        float[] fArr7 = fArr5[1];
        float f13 = (fArr7[2] * f11) + (fArr7[1] * f10) + (fArr7[0] * f2);
        float[] fArr8 = fArr5[2];
        float f14 = (f11 * fArr8[2]) + (f10 * fArr8[1]) + (f2 * fArr8[0]);
        float[] fArr9 = oVar.f10878g;
        float f15 = fArr9[0] * f12;
        float f16 = fArr9[1] * f13;
        float f17 = fArr9[2] * f14;
        float fAbs = Math.abs(f15);
        float f18 = oVar.f10879h;
        float fPow = (float) Math.pow(((double) (fAbs * f18)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f16) * f18)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f17) * f18)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f15) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f16) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f17) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f19 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d)) / 11.0f;
        float f20 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f21 = fSignum2 * 20.0f;
        float f22 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f21)) / 20.0f;
        float f23 = (((fSignum * 40.0f) + f21) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f20, f19)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f24 = fAtan2;
        float f25 = (3.1415927f * f24) / 180.0f;
        float f26 = f23 * oVar.f10874b;
        float f27 = oVar.f10873a;
        float f28 = oVar.d;
        float fPow4 = ((float) Math.pow(f26 / f27, oVar.j * f28)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f29 = f27 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, oVar.f10877f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) f24) < 20.14d ? f24 + 360.0f : f24)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * oVar.f10876e) * oVar.f10875c) * ((float) Math.sqrt((f20 * f20) + (f19 * f19)))) / (f22 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float f30 = oVar.f10880i * fSqrt;
        Math.sqrt((fPow5 * f28) / f29);
        float f31 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f30 * 0.0228f) + 1.0f)) * 43.85965f;
        double d2 = f25;
        return new n(f24, fSqrt, fPow4, f31, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static n c(float f2, float f10, float f11) {
        o oVar = o.f10872k;
        float f12 = oVar.d;
        double d = ((double) f2) / 100.0d;
        Math.sqrt(d);
        float f13 = oVar.f10873a + 4.0f;
        float f14 = oVar.f10880i * f10;
        Math.sqrt(((f10 / ((float) Math.sqrt(d))) * oVar.d) / f13);
        float f15 = (1.7f * f2) / ((0.007f * f2) + 1.0f);
        float fLog = ((float) Math.log((((double) f14) * 0.0228d) + 1.0d)) * 43.85965f;
        double d2 = (3.1415927f * f11) / 180.0f;
        return new n(f11, f10, f2, f15, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public void a(float f2, float f10, int i7, int i10, float[] fArr) {
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = (f2 - 0.5f) * 2.0f;
        float f14 = (f10 - 0.5f) * 2.0f;
        float f15 = f11 + this.f7434c;
        float f16 = f12 + this.d;
        float f17 = (this.f7432a * f13) + f15;
        float f18 = (this.f7433b * f14) + f16;
        float radians = (float) Math.toRadians(this.f7436f);
        float radians2 = (float) Math.toRadians(this.f7435e);
        double d = radians;
        double d2 = i10 * f14;
        float fSin = (((float) ((Math.sin(d) * ((double) ((-i7) * f13))) - (Math.cos(d) * d2))) * radians2) + f17;
        float fCos = (radians2 * ((float) ((Math.cos(d) * ((double) (i7 * f13))) - (Math.sin(d) * d2)))) + f18;
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public int d(o oVar) {
        float fSqrt;
        float f2 = this.f7433b;
        double d = f2;
        float f10 = this.f7434c;
        if (d != 0.0d) {
            double d2 = f10;
            if (d2 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f2 / ((float) Math.sqrt(d2 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, oVar.f10877f), 0.73d), 1.1111111111111112d);
        double d9 = (this.f7432a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d9) + 3.8d)) * 0.25f;
        float fPow2 = oVar.f10873a * ((float) Math.pow(((double) f10) / 100.0d, (1.0d / ((double) oVar.d)) / ((double) oVar.j)));
        float f11 = fCos * 3846.1538f * oVar.f10876e * oVar.f10875c;
        float f12 = fPow2 / oVar.f10874b;
        float fSin = (float) Math.sin(d9);
        float fCos2 = (float) Math.cos(d9);
        float f13 = (((0.305f + f12) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f11 * 23.0f)));
        float f14 = fCos2 * f13;
        float f15 = f13 * fSin;
        float f16 = f12 * 460.0f;
        float f17 = ((288.0f * f15) + ((451.0f * f14) + f16)) / 1403.0f;
        float f18 = ((f16 - (891.0f * f14)) - (261.0f * f15)) / 1403.0f;
        float f19 = ((f16 - (f14 * 220.0f)) - (f15 * 6300.0f)) / 1403.0f;
        float fMax = (float) Math.max(0.0d, (((double) Math.abs(f17)) * 27.13d) / (400.0d - ((double) Math.abs(f17))));
        float fSignum = Math.signum(f17);
        float f20 = 100.0f / oVar.f10879h;
        float fPow3 = fSignum * f20 * ((float) Math.pow(fMax, 2.380952380952381d));
        float fSignum2 = Math.signum(f18) * f20 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f18)) * 27.13d) / (400.0d - ((double) Math.abs(f18)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f19) * f20 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f19)) * 27.13d) / (400.0d - ((double) Math.abs(f19)))), 2.380952380952381d));
        float[] fArr = oVar.f10878g;
        float f21 = fPow3 / fArr[0];
        float f22 = fSignum2 / fArr[1];
        float f23 = fSignum3 / fArr[2];
        float[][] fArr2 = z.a.f10851b;
        float[] fArr3 = fArr2[0];
        float f24 = (fArr3[2] * f23) + (fArr3[1] * f22) + (fArr3[0] * f21);
        float[] fArr4 = fArr2[1];
        float f25 = (fArr4[2] * f23) + (fArr4[1] * f22) + (fArr4[0] * f21);
        float[] fArr5 = fArr2[2];
        return a0.d.a(f24, f25, (f23 * fArr5[2]) + (f22 * fArr5[1]) + (f21 * fArr5[0]));
    }
}
