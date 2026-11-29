package z3;

import b4.j;
import b4.o;
import q0.h;
import y3.i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f11053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i f11054i;
    public y3.h j;

    public /* synthetic */ c(int i7) {
        this.f11050e = i7;
    }

    @Override // b4.f
    public final String b() {
        switch (this.f11050e) {
            case 0:
                return "COUITransXUnit";
            default:
                return "COUITransYUnit";
        }
    }

    @Override // b4.f
    public final void c(o oVar) {
        switch (this.f11050e) {
            case 0:
                oVar.c(this.f11051f, 1);
                break;
            default:
                oVar.c(this.f11051f, 2);
                break;
        }
    }

    public void j() {
        if (this.j != null) {
            return;
        }
        this.f11053h = new h(0.0f);
        this.f11054i = new i(0.0f);
        y3.h hVar = new y3.h(this.f11053h);
        this.j = hVar;
        hVar.f10778y = this.f11054i;
        hVar.b(new com.coui.appcompat.panel.a(8, this));
        this.j.a(new j(5, this));
    }

    public void k() {
        if (this.j != null) {
            return;
        }
        this.f11053h = new h(0.0f);
        this.f11054i = new i(0.0f);
        y3.h hVar = new y3.h(this.f11053h);
        this.j = hVar;
        hVar.f10778y = this.f11054i;
        hVar.b(new com.coui.appcompat.panel.a(9, this));
        this.j.a(new j(6, this));
    }
}
