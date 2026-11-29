package z3;

import b4.j;
import b4.o;
import q0.h;
import y3.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f11044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i f11045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y3.h f11046i;

    public /* synthetic */ a(int i7) {
        this.f11042e = i7;
    }

    @Override // b4.f
    public final String b() {
        switch (this.f11042e) {
            case 0:
                return "COUIAlphaUnit";
            default:
                return "COUIScaleUnit";
        }
    }

    @Override // b4.f
    public final void c(o oVar) {
        switch (this.f11042e) {
            case 0:
                oVar.c(this.f11043f, 6);
                break;
            default:
                oVar.c(this.f11043f, 4);
                oVar.c(this.f11043f, 5);
                break;
        }
    }

    public void j() {
        if (this.f11046i != null) {
            return;
        }
        this.f11044g = new h(0.0f);
        this.f11045h = new i(0.0f);
        y3.h hVar = new y3.h(this.f11044g);
        this.f11046i = hVar;
        hVar.f10778y = this.f11045h;
        hVar.b(new com.coui.appcompat.panel.a(6, this));
        this.f11046i.a(new j(3, this));
    }

    public void k() {
        if (this.f11046i != null) {
            return;
        }
        this.f11044g = new h(0.0f);
        this.f11045h = new i(0.0f);
        y3.h hVar = new y3.h(this.f11044g);
        this.f11046i = hVar;
        hVar.f10778y = this.f11045h;
        hVar.b(new com.coui.appcompat.panel.a(7, this));
        this.f11046i.a(new j(4, this));
    }
}
