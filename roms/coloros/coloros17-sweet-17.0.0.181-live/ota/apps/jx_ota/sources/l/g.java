package l;

import androidx.constraintlayout.motion.widget.q;

/* JADX INFO: loaded from: classes.dex */
public final class g extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11298b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f11303i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11304j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11305k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f11306l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11307m;

    @Override // androidx.constraintlayout.motion.widget.q
    public final float a() {
        return this.f11305k ? -b(this.f11307m) : b(this.f11307m);
    }

    public final float b(float f3) {
        float f10 = this.d;
        if (f3 <= f10) {
            float f11 = this.f11297a;
            return (((this.f11298b - f11) * f3) / f10) + f11;
        }
        int i9 = this.f11304j;
        if (i9 == 1) {
            return 0.0f;
        }
        float f12 = f3 - f10;
        float f13 = this.f11299e;
        if (f12 < f13) {
            float f14 = this.f11298b;
            return (((this.c - f14) * f12) / f13) + f14;
        }
        if (i9 == 2) {
            return this.f11302h;
        }
        float f15 = f12 - f13;
        float f16 = this.f11300f;
        if (f15 >= f16) {
            return this.f11303i;
        }
        float f17 = this.c;
        return f17 - ((f15 * f17) / f16);
    }

    public final void c(float f3, float f10, float f11, float f12, float f13) {
        if (f3 == 0.0f) {
            f3 = 1.0E-4f;
        }
        this.f11297a = f3;
        float f14 = f3 / f11;
        float f15 = (f14 * f3) / 2.0f;
        if (f3 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f10 - ((((-f3) / f11) * f3) / 2.0f)) * f11);
            if (fSqrt < f12) {
                this.f11304j = 2;
                this.f11297a = f3;
                this.f11298b = fSqrt;
                this.c = 0.0f;
                float f16 = (fSqrt - f3) / f11;
                this.d = f16;
                this.f11299e = fSqrt / f11;
                this.f11301g = ((f3 + fSqrt) * f16) / 2.0f;
                this.f11302h = f10;
                this.f11303i = f10;
                return;
            }
            this.f11304j = 3;
            this.f11297a = f3;
            this.f11298b = f12;
            this.c = f12;
            float f17 = (f12 - f3) / f11;
            this.d = f17;
            float f18 = f12 / f11;
            this.f11300f = f18;
            float f19 = ((f3 + f12) * f17) / 2.0f;
            float f20 = (f18 * f12) / 2.0f;
            this.f11299e = ((f10 - f19) - f20) / f12;
            this.f11301g = f19;
            this.f11302h = f10 - f20;
            this.f11303i = f10;
            return;
        }
        if (f15 >= f10) {
            this.f11304j = 1;
            this.f11297a = f3;
            this.f11298b = 0.0f;
            this.f11301g = f10;
            this.d = (2.0f * f10) / f3;
            return;
        }
        float f21 = f10 - f15;
        float f22 = f21 / f3;
        if (f22 + f14 < f13) {
            this.f11304j = 2;
            this.f11297a = f3;
            this.f11298b = f3;
            this.c = 0.0f;
            this.f11301g = f21;
            this.f11302h = f10;
            this.d = f22;
            this.f11299e = f14;
            return;
        }
        float fSqrt2 = (float) Math.sqrt(((f3 * f3) / 2.0f) + (f11 * f10));
        float f23 = (fSqrt2 - f3) / f11;
        this.d = f23;
        float f24 = fSqrt2 / f11;
        this.f11299e = f24;
        if (fSqrt2 < f12) {
            this.f11304j = 2;
            this.f11297a = f3;
            this.f11298b = fSqrt2;
            this.c = 0.0f;
            this.d = f23;
            this.f11299e = f24;
            this.f11301g = ((f3 + fSqrt2) * f23) / 2.0f;
            this.f11302h = f10;
            return;
        }
        this.f11304j = 3;
        this.f11297a = f3;
        this.f11298b = f12;
        this.c = f12;
        float f25 = (f12 - f3) / f11;
        this.d = f25;
        float f26 = f12 / f11;
        this.f11300f = f26;
        float f27 = ((f3 + f12) * f25) / 2.0f;
        float f28 = (f26 * f12) / 2.0f;
        this.f11299e = ((f10 - f27) - f28) / f12;
        this.f11301g = f27;
        this.f11302h = f10 - f28;
        this.f11303i = f10;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f3) {
        float f10;
        float f11 = this.d;
        if (f3 <= f11) {
            float f12 = this.f11297a;
            f10 = ((((this.f11298b - f12) * f3) * f3) / (f11 * 2.0f)) + (f12 * f3);
        } else {
            int i9 = this.f11304j;
            if (i9 == 1) {
                f10 = this.f11301g;
            } else {
                float f13 = f3 - f11;
                float f14 = this.f11299e;
                if (f13 < f14) {
                    float f15 = this.f11301g;
                    float f16 = this.f11298b;
                    f10 = ((((this.c - f16) * f13) * f13) / (f14 * 2.0f)) + (f16 * f13) + f15;
                } else if (i9 == 2) {
                    f10 = this.f11302h;
                } else {
                    float f17 = f13 - f14;
                    float f18 = this.f11300f;
                    if (f17 < f18) {
                        float f19 = this.f11302h;
                        float f20 = this.c * f17;
                        f10 = (f19 + f20) - ((f20 * f17) / (f18 * 2.0f));
                    } else {
                        f10 = this.f11303i;
                    }
                }
            }
        }
        this.f11307m = f3;
        boolean z10 = this.f11305k;
        float f21 = this.f11306l;
        return z10 ? f21 - f10 : f21 + f10;
    }
}
