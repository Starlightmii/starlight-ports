package k5;

import android.content.Context;
import android.graphics.BlendMode;
import y3.h;
import y3.i;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final a A;
    public static final a B;
    public static final a C;
    public static final a D;
    public static final a E;
    public static final a F;
    public static final a G;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f6549p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f6550q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f6551r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f6552s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f6553t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f6554u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f6555v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f6556w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f6557x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f6558y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a f6559z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a9.a f6560a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f6562c;
    public h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f6563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a9.a f6564f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f6567i;
    public float j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public BlendMode f6571n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f6561b = new f();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6565g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f6568k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f6569l = 100.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f6570m = 400.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f6572o = f6549p;

    static {
        BlendMode blendMode = BlendMode.OVERLAY;
        f6549p = new a(blendMode, 1.0f, 100.0f, 400.0f, 80.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        f6550q = new a(blendMode, 1.0f, 100.0f, 400.0f, 80.0f, 0.4f, 0.4f, 1.0f, 0.3f);
        BlendMode blendMode2 = BlendMode.PLUS;
        f6551r = new a(blendMode2, 0.2f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        f6552s = new a(blendMode2, 1.3f, 100.0f, 600.0f, 120.0f, 0.2f, 0.2f, 1.0f, 0.08f);
        f6553t = new a(blendMode2, 1.0f, 100.0f, 200.0f, 100.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        f6554u = new a(blendMode2, 0.2f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        f6555v = new a(blendMode, 1.0f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.08f);
        BlendMode blendMode3 = BlendMode.SRC_ATOP;
        f6556w = new a(blendMode3, 0.8f, 100.0f, 320.0f, 120.0f, 0.2f, 0.2f, 0.0f, 0.0f);
        f6557x = new a(blendMode, 0.8f, 100.0f, 400.0f, 80.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        f6558y = new a(blendMode, 1.0f, 100.0f, 400.0f, 80.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        f6559z = new a(blendMode2, 0.6f, 100.0f, 400.0f, 80.0f, 0.1f, 0.5f, 0.0f, 0.1f);
        A = new a(blendMode2, 0.2f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        B = new a(blendMode2, 0.4f, 0.0f, 600.0f, 100.0f, 0.1f, 0.5f, 1.0f, 0.02f);
        C = new a(blendMode2, 0.8f, 100.0f, 200.0f, 100.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        D = new a(BlendMode.SRC_OVER, 0.3f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        E = new a(blendMode, 1.0f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.08f);
        F = new a(blendMode3, 0.8f, 100.0f, 320.0f, 120.0f, 0.2f, 0.2f, 0.0f, 0.0f);
        G = new a(blendMode, 0.6f, 100.0f, 400.0f, 80.0f, 0.1f, 0.5f, 0.0f, 0.0f);
    }

    public c(a9.a aVar) {
        this.f6560a = aVar;
    }

    public static boolean b(Context context) {
        return 32 == (context.getResources().getConfiguration().uiMode & 48);
    }

    public final void a(boolean z10) {
        if (this.f6562c == null) {
            androidx.recyclerview.widget.f fVar = new androidx.recyclerview.widget.f(4);
            i iVar = new i();
            iVar.a(0.0f);
            iVar.b(0.3f);
            h hVar = new h(this, fVar);
            hVar.f10778y = iVar;
            this.f6562c = hVar;
        }
        h hVar2 = this.f6562c;
        if (hVar2 != null) {
            if (z10) {
                hVar2.f10778y.b(0.3f);
                hVar2.k(10000.0f);
            } else {
                hVar2.f10778y.b(0.4f);
                hVar2.k(0.0f);
            }
        }
    }
}
