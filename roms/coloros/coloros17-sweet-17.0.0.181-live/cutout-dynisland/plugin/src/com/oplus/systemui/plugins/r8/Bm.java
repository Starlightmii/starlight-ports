package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class Bm extends AbstractC0387n0 implements Zf {
    public Context d;
    public ActionBarContextView e;
    public C0667x1 f;
    public WeakReference g;
    public boolean h;
    public MenuC0069bg i;

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.f.u(this);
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
        return this.i;
    }

    @Override // com.oplus.systemui.plugins.r8.Zf
    public final void d(MenuC0069bg menuC0069bg) {
        i();
        C0275j0 c0275j0 = this.e.e;
        if (c0275j0 != null) {
            c0275j0.l();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final Ym e() {
        return new Ym(this.e.getContext());
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final CharSequence f() {
        return this.e.getSubtitle();
    }

    @Override // com.oplus.systemui.plugins.r8.Zf
    public final boolean g(MenuC0069bg menuC0069bg, MenuItem menuItem) {
        return ((R7) this.f.c).k(this, menuItem);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final CharSequence h() {
        return this.e.getTitle();
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void i() {
        this.f.w(this, this.i);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final boolean j() {
        return this.e.t;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void k(View view) {
        this.e.setCustomView(view);
        this.g = view != null ? new WeakReference(view) : null;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void l(int i) {
        m(this.d.getString(i));
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void m(CharSequence charSequence) {
        this.e.setSubtitle(charSequence);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void n(int i) {
        o(this.d.getString(i));
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void o(CharSequence charSequence) {
        this.e.setTitle(charSequence);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0387n0
    public final void p(boolean z) {
        this.c = z;
        this.e.setTitleOptional(z);
    }
}
