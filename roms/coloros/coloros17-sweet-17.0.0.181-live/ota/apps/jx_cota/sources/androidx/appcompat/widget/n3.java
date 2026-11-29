package androidx.appcompat.widget;

import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
public final class n3 implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Toolbar f808a;

    public n3(Toolbar toolbar) {
        this.f808a = toolbar;
    }

    @Override // androidx.appcompat.widget.v
    public final boolean onMenuItemClick(MenuItem menuItem) {
        Toolbar toolbar = this.f808a;
        if (toolbar.mMenuHostHelper.a(menuItem)) {
            return true;
        }
        toolbar.getClass();
        return false;
    }
}
