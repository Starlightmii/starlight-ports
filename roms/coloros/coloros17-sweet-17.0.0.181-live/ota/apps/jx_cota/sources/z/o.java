package z;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final o f10872k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f10875c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f10877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f10878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f10879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f10880i;
    public final float j;

    static {
        float[] fArr = a.f10852c;
        float fJ = (float) ((((double) a.j()) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = a.f10850a;
        float f2 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f10 = fArr3[0] * f2;
        float f11 = fArr[1];
        float f12 = (fArr3[1] * f11) + f10;
        float f13 = fArr[2];
        float f14 = (fArr3[2] * f13) + f12;
        float[] fArr4 = fArr2[1];
        float f15 = (fArr4[2] * f13) + (fArr4[1] * f11) + (fArr4[0] * f2);
        float[] fArr5 = fArr2[2];
        float f16 = (f13 * fArr5[2]) + (f11 * fArr5[1]) + (f2 * fArr5[0]);
        float f17 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float fExp = (1.0f - (((float) Math.exp(((-fJ) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d = fExp;
        if (d > 1.0d) {
            fExp = 1.0f;
        } else if (d < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f14) * fExp) + 1.0f) - fExp, (((100.0f / f15) * fExp) + 1.0f) - fExp, (((100.0f / f16) * fExp) + 1.0f) - fExp};
        float f18 = 1.0f / ((5.0f * fJ) + 1.0f);
        float f19 = f18 * f18 * f18 * f18;
        float f20 = 1.0f - f19;
        float fCbrt = (0.1f * f20 * f20 * ((float) Math.cbrt(((double) fJ) * 5.0d))) + (f19 * fJ);
        float fJ2 = a.j() / fArr[1];
        double d2 = fJ2;
        float fSqrt = ((float) Math.sqrt(d2)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d2, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f14)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f15)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f16)) / 100.0d, 0.42d)};
        float f21 = fArr7[0];
        float f22 = (f21 * 400.0f) / (f21 + 27.13f);
        float f23 = fArr7[1];
        float f24 = (f23 * 400.0f) / (f23 + 27.13f);
        float f25 = fArr7[2];
        float[] fArr8 = {f22, f24, (400.0f * f25) / (f25 + 27.13f)};
        f10872k = new o(fJ2, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * fPow, fPow, fPow, f17, 1.0f, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public o(float f2, float f10, float f11, float f12, float f13, float f14, float[] fArr, float f15, float f16, float f17) {
        this.f10877f = f2;
        this.f10873a = f10;
        this.f10874b = f11;
        this.f10875c = f12;
        this.d = f13;
        this.f10876e = f14;
        this.f10878g = fArr;
        this.f10879h = f15;
        this.f10880i = f16;
        this.j = f17;
    }
}
