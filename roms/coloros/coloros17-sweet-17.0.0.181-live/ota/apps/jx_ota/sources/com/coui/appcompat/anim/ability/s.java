package com.coui.appcompat.anim.ability;

/* JADX INFO: loaded from: classes.dex */
public abstract class s extends h1.a {
    public androidx.dynamicanimation.animation.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g1.j f3244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g1.i f3245f;

    @Override // j1.d
    public final void cancel() {
        g1.i iVar = this.f3245f;
        if (iVar != null && iVar.f9042i) {
            iVar.c();
        }
        this.f9367b = false;
    }

    public final boolean e() {
        g1.i iVar = this.f3245f;
        return iVar != null && iVar.l();
    }

    public final void i() {
        if (this.f3245f != null) {
            return;
        }
        this.d = new androidx.dynamicanimation.animation.h(0.0f);
        this.f3244e = new g1.j(0.0f);
        g1.i iVar = new g1.i(this.d);
        this.f3245f = iVar;
        iVar.x = this.f3244e;
        iVar.b(new r(this, 0));
        this.f3245f.a(new androidx.recyclerview.widget.f(this, 1));
    }

    public final float j() {
        androidx.dynamicanimation.animation.h hVar = this.d;
        if (hVar != null) {
            return hVar.f1519a;
        }
        return 0.0f;
    }

    public abstract void k(float f3);

    public final void l() {
        g1.i iVar = this.f3245f;
        if (iVar == null || !iVar.l()) {
            return;
        }
        this.f3245f.o();
    }

    public final void m(float f3) {
        i();
        this.f3244e.a(0.0f);
        this.f3244e.b(0.35f);
        this.f9367b = true;
        g1.i iVar = this.f3245f;
        g1.d dVar = this.f9366a;
        if (dVar != null) {
            dVar.f(iVar);
        }
        this.f3245f.k(f3);
    }
}
