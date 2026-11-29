package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class Kq extends AbstractC0387n0 implements Zf {
    public final Context d;
    public final MenuC0069bg e;
    public C0667x1 f;
    public WeakReference g;
    public final /* synthetic */ Lq h;

    public Kq(Lq lq, Context context, C0667x1 c0667x1) {
        this.h = lq;
        this.d = context;
        this.f = c0667x1;
        MenuC0069bg menuC0069bg = new MenuC0069bg(context);
        menuC0069bg.l = 1;
        this.e = menuC0069bg;
        menuC0069bg.e = this;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void a() {
        Lq lq = this.h;
        if (lq.i1 != this) {
            return;
        }
        if (lq.p1) {
            lq.j1 = this;
            lq.k1 = this.f;
        } else {
            this.f.u(this);
        }
        this.f = null;
        lq.O(false);
        ActionBarContextView actionBarContextView = lq.f1;
        if (actionBarContextView.l == null) {
            actionBarContextView.e();
        }
        lq.c1.setHideOnContentScrollEnabled(lq.t1);
        lq.i1 = null;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final View b() {
        WeakReference weakReference = this.g;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final MenuC0069bg c() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.r8.Zf
    public final void d(MenuC0069bg menuC0069bg) {
        if (this.f == null) {
            return;
        }
        i();
        C0275j0 c0275j0 = this.h.f1.e;
        if (c0275j0 != null) {
            c0275j0.l();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final Ym e() {
        return new Ym(this.d);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final CharSequence f() {
        return this.h.f1.getSubtitle();
    }

    @Override // com.oplus.systemui.plugins.r8.Zf
    public final boolean g(MenuC0069bg menuC0069bg, MenuItem menuItem) {
        C0667x1 c0667x1 = this.f;
        if (c0667x1 != null) {
            return ((R7) c0667x1.c).k(this, menuItem);
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final CharSequence h() {
        return this.h.f1.getTitle();
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void i() {
        if (this.h.i1 != this) {
            return;
        }
        MenuC0069bg menuC0069bg = this.e;
        menuC0069bg.w();
        try {
            this.f.w(this, menuC0069bg);
        } finally {
            menuC0069bg.v();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final boolean j() {
        return this.h.f1.t;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void k(View view) {
        this.h.f1.setCustomView(view);
        this.g = new WeakReference(view);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void l(int i) {
        m(this.h.a1.getResources().getString(i));
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void m(CharSequence charSequence) {
        this.h.f1.setSubtitle(charSequence);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void n(int i) {
        o(this.h.a1.getResources().getString(i));
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void o(CharSequence charSequence) {
        this.h.f1.setTitle(charSequence);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void p(boolean z) {
        this.c = z;
        this.h.f1.setTitleOptional(z);
    }
}
