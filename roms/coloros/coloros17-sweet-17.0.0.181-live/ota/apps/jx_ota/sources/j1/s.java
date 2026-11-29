package j1;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10339b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10342g;

    public static s b(int i9) {
        t.n nVar = t.n.f13109k;
        float fD = t.a.d(Color.red(i9));
        float fD2 = t.a.d(Color.green(i9));
        float fD3 = t.a.d(Color.blue(i9));
        float[][] fArr = t.a.d;
        float[] fArr2 = fArr[0];
        float f3 = (fArr2[2] * fD3) + (fArr2[1] * fD2) + (fArr2[0] * fD);
        float[] fArr3 = fArr[1];
        float f10 = (fArr3[2] * fD3) + (fArr3[1] * fD2) + (fArr3[0] * fD);
        float[] fArr4 = fArr[2];
        float[] fArr5 = {f3, f10, (fD3 * fArr4[2]) + (fD2 * fArr4[1]) + (fD * fArr4[0])};
        float[][] fArr6 = t.a.f13094a;
        float f11 = fArr5[0];
        float[] fArr7 = fArr6[0];
        float f12 = fArr7[0] * f11;
        float f13 = fArr5[1];
        float f14 = (fArr7[1] * f13) + f12;
        float f15 = fArr5[2];
        float f16 = (fArr7[2] * f15) + f14;
        float[] fArr8 = fArr6[1];
        float f17 = (fArr8[2] * f15) + (fArr8[1] * f13) + (fArr8[0] * f11);
        float[] fArr9 = fArr6[2];
        float f18 = (f15 * fArr9[2]) + (f13 * fArr9[1]) + (f11 * fArr9[0]);
        float[] fArr10 = nVar.f13114g;
        float f19 = fArr10[0] * f16;
        float f20 = fArr10[1] * f17;
        float f21 = fArr10[2] * f18;
        float fAbs = Math.abs(f19);
        float f22 = nVar.f13115h;
        float fPow = (float) Math.pow(((double) (fAbs * f22)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f20) * f22)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f21) * f22)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f19) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f20) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f21) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f23 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d)) / 11.0f;
        float f24 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f25 = fSignum2 * 20.0f;
        float f26 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f25)) / 20.0f;
        float f27 = (((fSignum * 40.0f) + f25) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f24, f23)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f28 = fAtan2;
        float f29 = (3.1415927f * f28) / 180.0f;
        float f30 = f27 * nVar.f13111b;
        float f31 = nVar.f13110a;
        float f32 = nVar.d;
        float fPow4 = ((float) Math.pow(f30 / f31, nVar.f13117j * f32)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f33 = f31 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, nVar.f13113f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) f28) < 20.14d ? 360.0f + f28 : f28)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * nVar.f13112e) * nVar.c) * ((float) Math.sqrt((f24 * f24) + (f23 * f23)))) / (f26 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float f34 = nVar.f13116i * fSqrt;
        Math.sqrt((fPow5 * f32) / f33);
        float f35 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f34 * 0.0228f) + 1.0f)) * 43.85965f;
        double d10 = f29;
        return new s(f28, fSqrt, fPow4, f35, fLog * ((float) Math.cos(d10)), fLog * ((float) Math.sin(d10)));
    }

    public static s c(float f3, float f10, float f11) {
        t.n nVar = t.n.f13109k;
        float f12 = nVar.d;
        double d = ((double) f3) / 100.0d;
        Math.sqrt(d);
        float f13 = nVar.f13110a + 4.0f;
        float f14 = nVar.f13116i * f10;
        Math.sqrt(((f10 / ((float) Math.sqrt(d))) * nVar.d) / f13);
        float f15 = (1.7f * f3) / ((0.007f * f3) + 1.0f);
        float fLog = ((float) Math.log((((double) f14) * 0.0228d) + 1.0d)) * 43.85965f;
        double d10 = (3.1415927f * f11) / 180.0f;
        return new s(f11, f10, f3, f15, fLog * ((float) Math.cos(d10)), fLog * ((float) Math.sin(d10)));
    }

    public void a(float f3, float f10, int i9, int i10, float[] fArr) {
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = (f3 - 0.5f) * 2.0f;
        float f14 = (f10 - 0.5f) * 2.0f;
        float f15 = f11 + this.d;
        float f16 = f12 + this.f10340e;
        float f17 = (this.f10339b * f13) + f15;
        float f18 = (this.c * f14) + f16;
        float radians = (float) Math.toRadians(this.f10342g);
        float radians2 = (float) Math.toRadians(this.f10341f);
        double d = radians;
        double d10 = i10 * f14;
        float fSin = (((float) ((Math.sin(d) * ((double) ((-i9) * f13))) - (Math.cos(d) * d10))) * radians2) + f17;
        float fCos = (radians2 * ((float) ((Math.cos(d) * ((double) (i9 * f13))) - (Math.sin(d) * d10)))) + f18;
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public int d(t.n nVar) {
        float fSqrt;
        float f3 = this.c;
        double d = f3;
        float f10 = this.d;
        if (d != 0.0d) {
            double d10 = f10;
            if (d10 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f3 / ((float) Math.sqrt(d10 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, nVar.f13113f), 0.73d), 1.1111111111111112d);
        double d11 = (this.f10339b * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d11) + 3.8d)) * 0.25f;
        float fPow2 = nVar.f13110a * ((float) Math.pow(((double) f10) / 100.0d, (1.0d / ((double) nVar.d)) / ((double) nVar.f13117j)));
        float f11 = fCos * 3846.1538f * nVar.f13112e * nVar.c;
        float f12 = fPow2 / nVar.f13111b;
        float fSin = (float) Math.sin(d11);
        float fCos2 = (float) Math.cos(d11);
        float f13 = (((0.305f + f12) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f11 * 23.0f)));
        float f14 = fCos2 * f13;
        float f15 = f13 * fSin;
        float f16 = f12 * 460.0f;
        float f17 = ((288.0f * f15) + ((451.0f * f14) + f16)) / 1403.0f;
        float f18 = ((f16 - (891.0f * f14)) - (261.0f * f15)) / 1403.0f;
        float f19 = ((f16 - (f14 * 220.0f)) - (f15 * 6300.0f)) / 1403.0f;
        float fMax = (float) Math.max(0.0d, (((double) Math.abs(f17)) * 27.13d) / (400.0d - ((double) Math.abs(f17))));
        float fSignum = Math.signum(f17);
        float f20 = 100.0f / nVar.f13115h;
        float fPow3 = fSignum * f20 * ((float) Math.pow(fMax, 2.380952380952381d));
        float fSignum2 = Math.signum(f18) * f20 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f18)) * 27.13d) / (400.0d - ((double) Math.abs(f18)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f19) * f20 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f19)) * 27.13d) / (400.0d - ((double) Math.abs(f19)))), 2.380952380952381d));
        float[] fArr = nVar.f13114g;
        float f21 = fPow3 / fArr[0];
        float f22 = fSignum2 / fArr[1];
        float f23 = fSignum3 / fArr[2];
        float[][] fArr2 = t.a.f13095b;
        float[] fArr3 = fArr2[0];
        float f24 = (fArr3[2] * f23) + (fArr3[1] * f22) + (fArr3[0] * f21);
        float[] fArr4 = fArr2[1];
        float f25 = (fArr4[2] * f23) + (fArr4[1] * f22) + (fArr4[0] * f21);
        float[] fArr5 = fArr2[2];
        return u.a.a(f24, f25, (f23 * fArr5[2]) + (f22 * fArr5[1]) + (f21 * fArr5[0]));
    }

    public String toString() {
        switch (this.f10338a) {
            case 0:
                return "PressEngineConfig{\n" + String.format("  scaleRange=[%.2f, %.2f]\n", Arrays.copyOf(new Object[]{Float.valueOf(this.f10339b), Float.valueOf(this.c)}, 2)) + String.format("  press={response=%.3f, bounce=%.2f}\n", Arrays.copyOf(new Object[]{Float.valueOf(this.d), Float.valueOf(this.f10340e)}, 2)) + String.format("  release={response=%.3f, bounce=%.2f}\n", Arrays.copyOf(new Object[]{Float.valueOf(this.f10341f), Float.valueOf(this.f10342g)}, 2)) + String.format("  global={impact=%.2f}\n", Arrays.copyOf(new Object[]{Float.valueOf(0.0f)}, 1)) + '}';
            default:
                return super.toString();
        }
    }

    public s(float f3, float f10, float f11, float f12, float f13, float f14) {
        this.f10338a = 2;
        this.f10339b = f3;
        this.c = f10;
        this.d = f11;
        this.f10340e = f12;
        this.f10341f = f13;
        this.f10342g = f14;
    }
}
