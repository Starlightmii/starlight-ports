package w3;

import b4.j;
import q0.h;
import y3.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends z3.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f10016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f10017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y3.h f10018g;

    @Override // z3.b, b4.f
    public final void cancel() {
        y3.h hVar = this.f10018g;
        if (hVar != null && hVar.f10770h) {
            hVar.c();
        }
        this.f11049c = false;
    }

    @Override // z3.b, b4.f
    public void e(boolean z10) {
        h hVar;
        super.e(z10);
        if (z10 || (hVar = this.f10016e) == null) {
            return;
        }
        hVar.f8379a = 0.0f;
    }

    public final boolean j() {
        y3.h hVar = this.f10018g;
        return hVar != null && hVar.l();
    }

    public final void k() {
        if (this.f10018g != null) {
            return;
        }
        this.f10016e = new h(0.0f);
        this.f10017f = new i(0.0f);
        y3.h hVar = new y3.h(this.f10016e);
        this.f10018g = hVar;
        hVar.f10778y = this.f10017f;
        hVar.b(new com.coui.appcompat.panel.a(3, this));
        this.f10018g.a(new j(1, this));
    }

    public final float l() {
        h hVar = this.f10016e;
        if (hVar != null) {
            return hVar.f8379a;
        }
        return 0.0f;
    }

    public abstract void m(float f2);

    public final void n() {
        y3.h hVar = this.f10018g;
        if (hVar == null || !hVar.l()) {
            return;
        }
        this.f10018g.o();
    }

    public final void o(float f2) {
        k();
        this.f10017f.a(0.0f);
        this.f10017f.b(0.35f);
        this.f11049c = true;
        i(this.f10018g);
        this.f10018g.k(f2);
    }
}
