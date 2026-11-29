package com.coui.appcompat.anim.ability;

import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;

/* JADX INFO: loaded from: classes.dex */
public final class f implements j1.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f3198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f3199b;
    public volatile float c;
    public volatile float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile float f3200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile float f3201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile int f3202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f3203h;

    public f(p controller, b popupAnimator) {
        kotlin.jvm.internal.j.g(controller, "controller");
        kotlin.jvm.internal.j.g(popupAnimator, "popupAnimator");
        this.f3198a = controller;
        this.f3199b = popupAnimator;
        this.f3200e = 1.0f;
        this.f3201f = 1.0f;
    }

    @Override // j1.d
    public final boolean a() {
        return !this.f3203h;
    }

    @Override // j1.d
    public final void b() {
    }

    @Override // j1.d
    public final void c(g1.d dVar) {
    }

    @Override // j1.d
    public final void cancel() {
        this.f3198a.f();
    }

    @Override // j1.d
    public final void d(j1.m sink) {
        kotlin.jvm.internal.j.g(sink, "sink");
        int i9 = this.f3202g;
        int i10 = i9 & 2;
        float f3 = i10 != 0 ? 0.0f : this.c;
        float f10 = i10 == 0 ? this.d : 0.0f;
        float f11 = (i9 & 1) != 0 ? 1.0f : this.f3200e;
        float f12 = this.f3201f;
        sink.c(COUIIComposeMotionUnit$Property.TRANSLATE_X, f3);
        sink.c(COUIIComposeMotionUnit$Property.TRANSLATE_Y, f10);
        sink.c(COUIIComposeMotionUnit$Property.SCALE_X, f11);
        sink.c(COUIIComposeMotionUnit$Property.SCALE_Y, f11);
        sink.c(COUIIComposeMotionUnit$Property.ALPHA, f12);
    }

    public final float e() {
        return i() ? hg.c.g(this.f3200e, 0.0f) : this.f3200e;
    }

    @Override // j1.d
    public final void f(boolean z10) {
        this.f3198a.f();
        this.f3203h = false;
        this.c = 0.0f;
        this.d = 0.0f;
        this.f3202g = 0;
        this.f3200e = 1.0f;
        this.f3201f = 1.0f;
        this.f3199b.y();
    }

    @Override // j1.d
    public final void g(g1.d animator) {
        kotlin.jvm.internal.j.g(animator, "animator");
    }

    @Override // j1.d
    public final void h(int i9, int i10) {
    }

    public final boolean i() {
        return (this.f3202g & 1) != 0;
    }
}
