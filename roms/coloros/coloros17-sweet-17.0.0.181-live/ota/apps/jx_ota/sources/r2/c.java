package r2;

import android.graphics.BlendMode;
import androidx.recyclerview.widget.g;
import g1.i;
import g1.j;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final a A;
    public static final a B;
    public static final a C;
    public static final a D;
    public static final a E;
    public static final a F;
    public static final a G;
    public static final a H;
    public static final a I;
    public static final a J;
    public static final a K;
    public static final a L;
    public static final a M;
    public static final a N;
    public static final a O;
    public static final a P;
    public static final a Q;
    public static final a R;
    public static final a S;
    public static final a T;
    public static final a U;
    public static final a V;
    public static final a W;
    public static final a X;
    public static final a Y;
    public static final a Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final a f12701a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final a f12702b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final a f12703c0;
    public static final a d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final a f12704e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final a f12705f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final a f12706g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final a f12707h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final a f12708i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final a f12709j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final a f12710k0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f12711t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f12712u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f12713v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f12714w;
    public static final a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f12715y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a f12716z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.window.area.c f12717a;
    public i c;
    public i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f12719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12720f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f12725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f12726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f12727m;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public BlendMode f12732r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f12718b = new e();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f12721g = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f12728n = 1.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f12729o = 100.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f12730p = 400.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f12731q = 800.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f12733s = f12711t;

    static {
        BlendMode blendMode = BlendMode.OVERLAY;
        f12711t = new a(blendMode, 1.0f, 100.0f, 400.0f, 80.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        f12712u = new a(blendMode, 1.0f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 1.0f, 0.3f);
        BlendMode blendMode2 = BlendMode.PLUS;
        f12713v = new a(blendMode2, 0.2f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        f12714w = new a(blendMode2, 1.3f, 100.0f, 600.0f, 120.0f, 0.2f, 0.2f, 1.0f, 0.08f);
        x = new a(blendMode, 0.8f, 100.0f, 200.0f, 100.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        f12715y = new a(blendMode2, 0.2f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        f12716z = new a(blendMode, 1.0f, 100.0f, 400.0f, 80.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        A = new a(blendMode2, 0.15f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.1f);
        B = new a(blendMode2, 0.2f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        C = new a(blendMode2, 0.4f, 0.0f, 600.0f, 100.0f, 0.1f, 0.5f, 1.0f, 0.02f);
        D = new a(blendMode, 0.8f, 100.0f, 200.0f, 100.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        BlendMode blendMode3 = BlendMode.SRC_OVER;
        E = new a(blendMode3, 0.3f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        F = new a(blendMode, 1.0f, 100.0f, 400.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        G = new a(blendMode, 0.7f, 100.0f, 400.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        H = new a(blendMode, 0.5f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        I = new a(blendMode, 0.3f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        J = new a(blendMode, 0.4f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        K = new a(blendMode, 0.3f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        L = new a(blendMode, 0.3f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        M = new a(blendMode, 0.2f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        N = new a(blendMode, 0.4f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        O = new a(blendMode, 0.2f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        P = new a(blendMode, 0.4f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        Q = new a(blendMode, 0.2f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        R = new a(blendMode, 0.4f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        S = new a(blendMode, 0.3f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        T = new a(blendMode, 0.6f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        U = new a(blendMode, 0.1f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        V = new a(blendMode, 0.4f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        W = new a(blendMode, 0.1f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        X = new a(blendMode, 0.6f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        Y = new a(blendMode, 0.5f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        Z = new a(blendMode, 1.0f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        f12701a0 = new a(blendMode2, 0.15f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        f12702b0 = new a(blendMode, 0.8f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        f12703c0 = new a(blendMode, 0.8f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        d0 = new a(blendMode, 1.0f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        f12704e0 = new a(blendMode2, 0.15f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        f12705f0 = new a(blendMode, 0.6f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        f12706g0 = new a(blendMode, 0.6f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        f12707h0 = new a(blendMode, 1.0f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        f12708i0 = new a(blendMode2, 0.15f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        f12709j0 = new a(blendMode3, 0.32f, 100.0f, 400.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        f12710k0 = new a(blendMode3, 0.32f, 200.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
    }

    public c(androidx.window.area.c cVar) {
        this.f12717a = cVar;
    }

    public final void a(boolean z10) {
        if (this.c == null) {
            g gVar = new g("progress", 7);
            j jVar = new j();
            jVar.a(0.0f);
            jVar.b(0.15f);
            i iVar = new i(this, gVar);
            iVar.x = jVar;
            this.c = iVar;
        }
        i iVar2 = this.c;
        if (iVar2 != null) {
            if (z10) {
                this.f12720f = false;
                iVar2.x.a(0.0f);
                iVar2.x.b(0.15f);
                iVar2.k(10000.0f);
                return;
            }
            this.f12720f = true;
            iVar2.x.a(0.0f);
            iVar2.x.b(0.4f);
            iVar2.k(0.0f);
        }
    }

    public final void b(float f3) {
        this.f12722h = f3;
        float fH = hg.c.h(f3 / 10000.0f, 0.0f, 1.0f);
        boolean z10 = true;
        e eVar = this.f12718b;
        if (f3 == 0.0f) {
            eVar.f12742f = 0.0f;
            eVar.f12745i = 0.0f;
            eVar.f12750n = true;
            this.f12720f = false;
            i iVar = this.d;
            if (iVar != null && iVar.l()) {
                iVar.o();
            }
            i iVar2 = this.f12719e;
            if (iVar2 != null && iVar2.l()) {
                iVar2.o();
            }
        } else {
            float fA = androidx.view.e.a(this.f12728n, 0.0f, fH, 0.0f);
            float f10 = this.f12729o;
            float fA2 = androidx.view.e.a(this.f12730p, f10, fH, f10);
            if (this.f12720f && f3 > 0.0f) {
                fA2 = androidx.view.e.a(1.0f, fH, this.f12731q, fA2);
            }
            this.f12723i = fA2;
            eVar.f12742f = fA;
            eVar.f12745i = fA2;
            eVar.f12750n = true;
        }
        d this$0 = (d) this.f12717a.f2436b;
        kotlin.jvm.internal.j.g(this$0, "this$0");
        this$0.f12738g = true;
        this$0.invalidateSelf();
        i iVar3 = this.c;
        if (iVar3 != null) {
            float f11 = this.f12724j;
            float f12 = this.f12726l;
            float f13 = f11 * f12;
            float f14 = this.f12725k;
            float f15 = this.f12727m;
            float f16 = f14 * f15;
            float f17 = this.f12723i;
            boolean z11 = f13 - f17 > f12 || f13 + f17 < 0.0f;
            if (f16 - f17 <= f15 && f16 + f17 >= 0.0f) {
                z10 = false;
            }
            if ((z11 || z10) && iVar3.l() && this.f12722h != 0.0f) {
                iVar3.o();
            }
        }
    }
}
