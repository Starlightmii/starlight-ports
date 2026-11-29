package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class ie extends ba implements SubMenu {
    public final da A;
    public final ba z;

    public ie(Context context, ba baVar, da daVar) {
        super(context);
        this.z = baVar;
        this.A = daVar;
    }

    @Override // defpackage.ba
    public final boolean d(da daVar) {
        return this.z.d(daVar);
    }

    @Override // defpackage.ba
    public final boolean e(ba baVar, MenuItem menuItem) {
        return super.e(baVar, menuItem) || this.z.e(baVar, menuItem);
    }

    @Override // defpackage.ba
    public final boolean f(da daVar) {
        return this.z.f(daVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // defpackage.ba
    public final String j() {
        da daVar = this.A;
        int i = daVar != null ? daVar.a : 0;
        if (i == 0) {
            return null;
        }
        return a9.a(i, "android:menu:actionviewstates:");
    }

    @Override // defpackage.ba
    public final ba k() {
        return this.z.k();
    }

    @Override // defpackage.ba
    public final boolean m() {
        return this.z.m();
    }

    @Override // defpackage.ba
    public final boolean n() {
        return this.z.n();
    }

    @Override // defpackage.ba
    public final boolean o() {
        return this.z.o();
    }

    @Override // defpackage.ba, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // defpackage.ba, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
