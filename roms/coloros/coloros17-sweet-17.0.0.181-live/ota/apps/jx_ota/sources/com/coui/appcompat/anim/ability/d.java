package com.coui.appcompat.anim.ability;

import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;

/* JADX INFO: loaded from: classes.dex */
public final class d extends h1.a {
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3196h;

    @Override // j1.d
    public final void cancel() {
    }

    @Override // j1.d
    public final void d(j1.m mVar) {
        mVar.c(COUIIComposeMotionUnit$Property.TRANSLATE_X, this.d);
        mVar.c(COUIIComposeMotionUnit$Property.TRANSLATE_Y, this.f3193e);
        mVar.c(COUIIComposeMotionUnit$Property.SCALE_X, this.f3194f);
        mVar.c(COUIIComposeMotionUnit$Property.SCALE_Y, this.f3195g);
        mVar.c(COUIIComposeMotionUnit$Property.ALPHA, this.f3196h);
    }

    public final void e(float f3, float f10, float f11, float f12, float f13) {
        g1.d dVar;
        boolean z10 = (this.d == f3 && this.f3193e == f10 && this.f3194f == f11 && this.f3195g == f12 && this.f3196h == f13) ? false : true;
        this.d = f3;
        this.f3193e = f10;
        this.f3194f = f11;
        this.f3195g = f12;
        this.f3196h = f13;
        if (!z10 || (dVar = this.f9366a) == null) {
            return;
        }
        dVar.d(null);
    }

    @Override // h1.a, j1.d
    public final void f(boolean z10) {
        super.f(z10);
        if (z10) {
            return;
        }
        this.d = 0.0f;
        this.f3193e = 0.0f;
        this.f3194f = 1.0f;
        this.f3195g = 1.0f;
        this.f3196h = 1.0f;
    }
}
