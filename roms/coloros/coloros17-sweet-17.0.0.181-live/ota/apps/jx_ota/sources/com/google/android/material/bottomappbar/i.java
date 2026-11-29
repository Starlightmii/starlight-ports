package com.google.android.material.bottomappbar;

import i6.v;

/* JADX INFO: loaded from: classes.dex */
public final class i extends i6.e implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f5353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f5357j;

    @Override // i6.e
    public final void q(float f3, float f10, float f11, v vVar) {
        float f12;
        float f13;
        float f14 = this.f5354g;
        if (f14 == 0.0f) {
            vVar.d(f3, 0.0f);
            return;
        }
        float f15 = ((this.f5353f * 2.0f) + f14) / 2.0f;
        float f16 = f11 * this.f5352e;
        float f17 = f10 + this.f5356i;
        float fA = androidx.view.e.a(1.0f, f11, f15, this.f5355h * f11);
        if (fA / f15 >= 1.0f) {
            vVar.d(f3, 0.0f);
            return;
        }
        float f18 = this.f5357j;
        float f19 = f18 * f11;
        boolean z10 = f18 == -1.0f || Math.abs((f18 * 2.0f) - f14) < 0.1f;
        if (z10) {
            f12 = fA;
            f13 = 0.0f;
        } else {
            f13 = 1.75f;
            f12 = 0.0f;
        }
        float f20 = f15 + f16;
        float f21 = f12 + f16;
        float fSqrt = (float) Math.sqrt((f20 * f20) - (f21 * f21));
        float f22 = f17 - fSqrt;
        float f23 = f17 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f21));
        float f24 = (90.0f - degrees) + f13;
        vVar.d(f22, 0.0f);
        float f25 = f16 * 2.0f;
        vVar.a(f22 - f16, 0.0f, f22 + f16, f25, 270.0f, degrees);
        if (z10) {
            vVar.a(f17 - f15, (-f15) - f12, f17 + f15, f15 - f12, 180.0f - f24, (f24 * 2.0f) - 180.0f);
        } else {
            float f26 = this.f5353f;
            float f27 = f19 * 2.0f;
            float f28 = f17 - f15;
            vVar.a(f28, -(f19 + f26), f28 + f26 + f27, f26 + f19, 180.0f - f24, ((f24 * 2.0f) - 180.0f) / 2.0f);
            float f29 = f17 + f15;
            float f30 = this.f5353f;
            vVar.d(f29 - ((f30 / 2.0f) + f19), f30 + f19);
            float f31 = this.f5353f;
            vVar.a(f29 - (f27 + f31), -(f19 + f31), f29, f31 + f19, 90.0f, f24 - 90.0f);
        }
        vVar.a(f23 - f16, 0.0f, f23 + f16, f25, 270.0f - degrees, degrees);
        vVar.d(f3, 0.0f);
    }

    public final void s(float f3) {
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f5355h = f3;
    }
}
