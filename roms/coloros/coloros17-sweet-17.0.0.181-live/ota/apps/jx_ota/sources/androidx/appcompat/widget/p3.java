package androidx.appcompat.widget;

import android.view.MenuItem;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p3 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Toolbar f846a;

    public p3(Toolbar toolbar) {
        this.f846a = toolbar;
    }

    @Override // androidx.appcompat.widget.t
    public final boolean onMenuItemClick(MenuItem menuItem) {
        Toolbar toolbar = this.f846a;
        Iterator it = toolbar.mMenuHostHelper.f1403b.iterator();
        if (it.hasNext()) {
            throw androidx.view.e.e(it);
        }
        u3 u3Var = toolbar.mOnMenuItemClickListener;
        if (u3Var != null) {
            return ((androidx.appcompat.app.q0) ((nd.b) u3Var).f11912a).f499o.f534a.onMenuItemSelected(0, menuItem);
        }
        return false;
    }
}
