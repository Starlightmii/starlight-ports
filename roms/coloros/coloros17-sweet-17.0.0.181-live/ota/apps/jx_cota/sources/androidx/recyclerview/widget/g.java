package androidx.recyclerview.widget;

import android.graphics.Color;
import android.view.View;
import com.support.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public COUIRecyclerView f1925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1926c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public y3.h f1930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f1931i;
    public View j;

    public final void a() {
        if (this.f1930h != null) {
            return;
        }
        this.f1930h = new y3.h(this, this.f1931i);
        y3.i iVar = new y3.i();
        iVar.a(0.0f);
        iVar.b(0.15f);
        this.f1930h.f10778y = iVar;
    }

    public final void b() {
        this.f1929g = false;
        if (this.j != null) {
            a();
            this.f1930h.j(this.f1927e);
            this.f1930h.k(this.f1928f);
        }
    }

    public final void c(boolean z10) {
        this.f1924a = z10;
        if (z10) {
            int iAlpha = Color.alpha(x1.j.d(this.f1925b.getContext(), R$attr.couiColorDivider));
            this.f1928f = iAlpha;
            this.f1927e = iAlpha;
            if (this.f1931i == null) {
                this.f1931i = new f(0);
            }
            a();
        }
    }
}
