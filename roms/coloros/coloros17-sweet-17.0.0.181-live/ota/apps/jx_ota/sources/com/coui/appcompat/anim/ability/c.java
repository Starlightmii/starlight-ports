package com.coui.appcompat.anim.ability;

import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;

/* JADX INFO: loaded from: classes.dex */
public final class c extends s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3185g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3186h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3187i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3188j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3189k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f3190l = 1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3191m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f3192n = 1.0f;

    @Override // j1.d
    public final void d(j1.m mVar) {
        mVar.c(COUIIComposeMotionUnit$Property.SCALE_X, this.f3185g);
        mVar.c(COUIIComposeMotionUnit$Property.SCALE_Y, this.f3186h);
        mVar.c(COUIIComposeMotionUnit$Property.TRANSLATE_Y, this.f3187i);
        mVar.c(COUIIComposeMotionUnit$Property.ALPHA, this.f3188j);
    }

    @Override // h1.a, j1.d
    public final void f(boolean z10) {
        androidx.dynamicanimation.animation.h hVar;
        this.f9367b = false;
        if (!z10 && (hVar = this.d) != null) {
            hVar.f1519a = 0.0f;
        }
        if (z10) {
            return;
        }
        this.f3185g = 1.0f;
        this.f3186h = 1.0f;
        this.f3187i = 0.0f;
        this.f3188j = 1.0f;
        this.f3189k = 1.0f;
        this.f3190l = 1.0f;
        this.f3191m = 0.0f;
        this.f3192n = 1.0f;
    }

    @Override // com.coui.appcompat.anim.ability.s
    public final void k(float f3) {
        this.f3185g = b3.d.e(1.0f, this.f3189k, f3);
        this.f3186h = b3.d.e(1.0f, this.f3190l, f3);
        this.f3187i = b3.d.e(0.0f, this.f3191m, f3);
        this.f3188j = b3.d.e(1.0f, this.f3192n, f3);
        g1.i iVar = this.f3245f;
        g1.d dVar = this.f9366a;
        if (dVar != null) {
            dVar.d(iVar);
        }
    }
}
