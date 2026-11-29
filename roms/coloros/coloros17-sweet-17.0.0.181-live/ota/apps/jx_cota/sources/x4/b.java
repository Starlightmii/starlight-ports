package x4;

import android.view.View;
import com.coui.appcompat.poplist.RoundFrameLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w3.b f10460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w3.b f10461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y3.b f10462c;
    public w3.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w3.f f10463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w3.d f10464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y3.b f10465g;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i0 f10470m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f10471n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RoundFrameLayout f10472o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RoundFrameLayout f10473p;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10466h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10467i = 0.0f;
    public float j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f10468k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10469l = 1.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public t8.a f10474q = null;

    public abstract void a();

    public abstract void b();

    public abstract boolean c();

    public void d(RoundFrameLayout roundFrameLayout) {
        w3.b bVar;
        this.f10472o = roundFrameLayout;
        w3.b bVar2 = this.f10460a;
        if (bVar2 != null) {
            bVar2.o(false);
        }
        if (roundFrameLayout == null) {
            bVar = null;
        } else {
            bVar = new w3.b(roundFrameLayout.getContext());
            bVar.p(true);
            bVar.r(true);
            bVar.q(false);
            b4.y yVar = new b4.y();
            yVar.d = 3;
            yVar.f2618a = 128;
            bVar.i(yVar);
            roundFrameLayout.f3473p = new a(this, roundFrameLayout, bVar, 0);
        }
        this.f10460a = bVar;
        this.f10462c = null;
        this.d = null;
    }

    public void e(RoundFrameLayout roundFrameLayout) {
        w3.f fVar = this.f10463e;
        w3.b bVar = null;
        if (fVar != null) {
            fVar.cancel();
            this.f10463e = null;
        }
        w3.d dVar = this.f10464f;
        if (dVar != null) {
            dVar.e(false);
            this.f10464f = null;
        }
        this.f10465g = null;
        this.f10473p = roundFrameLayout;
        w3.b bVar2 = this.f10461b;
        if (bVar2 != null) {
            bVar2.o(false);
        }
        if (roundFrameLayout != null) {
            bVar = new w3.b(roundFrameLayout.getContext());
            bVar.p(true);
            bVar.r(true);
            bVar.q(false);
            bVar.B = true;
            roundFrameLayout.f3473p = new a(this, roundFrameLayout, bVar, 1);
        }
        this.f10461b = bVar;
        if (bVar == null || roundFrameLayout == null) {
            return;
        }
        w3.d dVar2 = new w3.d();
        dVar2.f10011e = 0.0f;
        dVar2.f10012f = 0.0f;
        dVar2.f10013g = 1.0f;
        dVar2.f10014h = 1.0f;
        dVar2.f10015i = 1.0f;
        this.f10464f = dVar2;
        bVar.b(dVar2);
        w3.f fVar2 = new w3.f();
        fVar2.f10019h = 1.0f;
        fVar2.f10020i = 1.0f;
        fVar2.j = 1.0f;
        fVar2.f10021k = 0.0f;
        fVar2.f10022l = 1.0f;
        fVar2.f10023m = 1.0f;
        fVar2.f10024n = 1.0f;
        fVar2.f10025o = 1.0f;
        fVar2.f10026p = 1.0f;
        fVar2.f10027q = 1.0f;
        fVar2.f10028r = 0.0f;
        fVar2.f10029s = 0.0f;
        this.f10463e = fVar2;
        this.f10461b.b(fVar2);
        b();
    }

    public abstract void f();

    public abstract void g();

    public abstract void h();

    public void i(boolean z10) {
        w3.b bVar = this.f10461b;
        if (bVar != null) {
            bVar.w(z10);
        }
        RoundFrameLayout roundFrameLayout = this.f10472o;
        if (roundFrameLayout == null || this.f10473p == null) {
            return;
        }
        roundFrameLayout.getTranslationX();
        this.f10473p.getScaleX();
        this.f10473p.getScaleY();
    }

    public void j() {
        w3.f fVar = this.f10463e;
        if (fVar != null) {
            fVar.cancel();
            this.f10463e.e(false);
        }
        w3.d dVar = this.f10464f;
        if (dVar != null) {
            dVar.e(false);
        }
        w3.b bVar = this.f10460a;
        if (bVar != null) {
            bVar.s();
        }
        w3.c cVar = this.d;
        if (cVar != null) {
            cVar.cancel();
            this.d.e(false);
        }
        this.f10466h = 0.0f;
        this.f10467i = 0.0f;
        this.j = 1.0f;
        this.f10468k = 1.0f;
        this.f10469l = 1.0f;
    }
}
