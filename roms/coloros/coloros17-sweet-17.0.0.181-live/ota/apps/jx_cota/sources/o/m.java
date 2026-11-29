package o;

/* JADX INFO: loaded from: classes.dex */
public final class m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7423c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f7426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7428i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7429k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f7430l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7431m;

    @Override // o.l
    public final boolean a() {
        return b() < 1.0E-5f && Math.abs(this.f7428i - this.f7431m) < 1.0E-5f;
    }

    @Override // o.l
    public final float b() {
        return this.f7429k ? -c(this.f7431m) : c(this.f7431m);
    }

    public final float c(float f2) {
        float f10 = this.d;
        if (f2 <= f10) {
            float f11 = this.f7421a;
            return (((this.f7422b - f11) * f2) / f10) + f11;
        }
        int i7 = this.j;
        if (i7 == 1) {
            return 0.0f;
        }
        float f12 = f2 - f10;
        float f13 = this.f7424e;
        if (f12 < f13) {
            float f14 = this.f7422b;
            return (((this.f7423c - f14) * f12) / f13) + f14;
        }
        if (i7 == 2) {
            return this.f7427h;
        }
        float f15 = f12 - f13;
        float f16 = this.f7425f;
        if (f15 >= f16) {
            return this.f7428i;
        }
        float f17 = this.f7423c;
        return f17 - ((f15 * f17) / f16);
    }

    public final void d(float f2, float f10, float f11, float f12, float f13) {
        if (f2 == 0.0f) {
            f2 = 1.0E-4f;
        }
        this.f7421a = f2;
        float f14 = f2 / f11;
        float f15 = (f14 * f2) / 2.0f;
        if (f2 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f10 - ((((-f2) / f11) * f2) / 2.0f)) * f11);
            if (fSqrt < f12) {
                this.j = 2;
                this.f7421a = f2;
                this.f7422b = fSqrt;
                this.f7423c = 0.0f;
                float f16 = (fSqrt - f2) / f11;
                this.d = f16;
                this.f7424e = fSqrt / f11;
                this.f7426g = ((f2 + fSqrt) * f16) / 2.0f;
                this.f7427h = f10;
                this.f7428i = f10;
                return;
            }
            this.j = 3;
            this.f7421a = f2;
            this.f7422b = f12;
            this.f7423c = f12;
            float f17 = (f12 - f2) / f11;
            this.d = f17;
            float f18 = f12 / f11;
            this.f7425f = f18;
            float f19 = ((f2 + f12) * f17) / 2.0f;
            float f20 = (f18 * f12) / 2.0f;
            this.f7424e = ((f10 - f19) - f20) / f12;
            this.f7426g = f19;
            this.f7427h = f10 - f20;
            this.f7428i = f10;
            return;
        }
        if (f15 >= f10) {
            this.j = 1;
            this.f7421a = f2;
            this.f7422b = 0.0f;
            this.f7426g = f10;
            this.d = (2.0f * f10) / f2;
            return;
        }
        float f21 = f10 - f15;
        float f22 = f21 / f2;
        if (f22 + f14 < f13) {
            this.j = 2;
            this.f7421a = f2;
            this.f7422b = f2;
            this.f7423c = 0.0f;
            this.f7426g = f21;
            this.f7427h = f10;
            this.d = f22;
            this.f7424e = f14;
            return;
        }
        float fSqrt2 = (float) Math.sqrt(((f2 * f2) / 2.0f) + (f11 * f10));
        float f23 = (fSqrt2 - f2) / f11;
        this.d = f23;
        float f24 = fSqrt2 / f11;
        this.f7424e = f24;
        if (fSqrt2 < f12) {
            this.j = 2;
            this.f7421a = f2;
            this.f7422b = fSqrt2;
            this.f7423c = 0.0f;
            this.d = f23;
            this.f7424e = f24;
            this.f7426g = ((f2 + fSqrt2) * f23) / 2.0f;
            this.f7427h = f10;
            return;
        }
        this.j = 3;
        this.f7421a = f2;
        this.f7422b = f12;
        this.f7423c = f12;
        float f25 = (f12 - f2) / f11;
        this.d = f25;
        float f26 = f12 / f11;
        this.f7425f = f26;
        float f27 = ((f2 + f12) * f25) / 2.0f;
        float f28 = (f26 * f12) / 2.0f;
        this.f7424e = ((f10 - f27) - f28) / f12;
        this.f7426g = f27;
        this.f7427h = f10 - f28;
        this.f7428i = f10;
    }

    @Override // o.l
    public final float getInterpolation(float f2) {
        float f10;
        float f11 = this.d;
        if (f2 <= f11) {
            float f12 = this.f7421a;
            f10 = ((((this.f7422b - f12) * f2) * f2) / (f11 * 2.0f)) + (f12 * f2);
        } else {
            int i7 = this.j;
            if (i7 == 1) {
                f10 = this.f7426g;
            } else {
                float f13 = f2 - f11;
                float f14 = this.f7424e;
                if (f13 < f14) {
                    float f15 = this.f7426g;
                    float f16 = this.f7422b;
                    f10 = ((((this.f7423c - f16) * f13) * f13) / (f14 * 2.0f)) + (f16 * f13) + f15;
                } else if (i7 == 2) {
                    f10 = this.f7427h;
                } else {
                    float f17 = f13 - f14;
                    float f18 = this.f7425f;
                    if (f17 <= f18) {
                        float f19 = this.f7427h;
                        float f20 = this.f7423c * f17;
                        f10 = (f19 + f20) - ((f20 * f17) / (f18 * 2.0f));
                    } else {
                        f10 = this.f7428i;
                    }
                }
            }
        }
        this.f7431m = f2;
        boolean z10 = this.f7429k;
        float f21 = this.f7430l;
        return z10 ? f21 - f10 : f21 + f10;
    }
}
