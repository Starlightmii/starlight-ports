package androidx.recyclerview.widget;

import android.graphics.Color;
import com.support.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public COUIRecyclerView f2113b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g1.i f2117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f2118i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2119j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2120k;

    public final void a() {
        this.f2119j = -1;
        int i9 = 0;
        while (true) {
            COUIRecyclerView cOUIRecyclerView = this.f2113b;
            if (i9 >= cOUIRecyclerView.getItemDecorationCount()) {
                return;
            }
            b1 itemDecorationAt = cOUIRecyclerView.getItemDecorationAt(i9);
            if (itemDecorationAt instanceof com.coui.appcompat.preference.t) {
                com.coui.appcompat.preference.t tVar = (com.coui.appcompat.preference.t) itemDecorationAt;
                tVar.d = -1;
                tVar.f4332e = this.f2115f;
                cOUIRecyclerView.invalidate();
            }
            i9++;
        }
    }

    public final void b() {
        if (this.f2117h != null) {
            return;
        }
        this.f2117h = new g1.i(this, this.f2118i);
        g1.j jVar = new g1.j();
        jVar.a(0.0f);
        jVar.b(0.15f);
        g1.i iVar = this.f2117h;
        iVar.x = jVar;
        iVar.a(new f(this, 0));
    }

    public final void c() {
        this.f2116g = false;
        if (this.f2119j == -1) {
            a();
            return;
        }
        b();
        this.f2120k = true;
        this.f2117h.j(this.f2114e);
        this.f2117h.k(this.f2115f);
    }

    public final void d(boolean z10) {
        this.f2112a = z10;
        if (z10) {
            int iAlpha = Color.alpha(a8.e.v(R$attr.couiColorDivider, this.f2113b.getContext()));
            this.f2115f = iAlpha;
            this.f2114e = iAlpha;
            if (this.f2118i == null) {
                this.f2118i = new g("dividerAlpha", 0);
            }
            b();
        }
    }
}
