package androidx.appcompat.app;

import android.view.MenuItem;
import androidx.appcompat.view.menu.MenuBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements MenuBuilder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0 f492a;

    public p0(q0 q0Var) {
        this.f492a = q0Var;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public final void onMenuModeChange(MenuBuilder menuBuilder) {
        q0 q0Var = this.f492a;
        boolean zIsOverflowMenuShowing = q0Var.f498n.f899a.isOverflowMenuShowing();
        x xVar = q0Var.f499o;
        if (zIsOverflowMenuShowing) {
            xVar.onPanelClosed(108, menuBuilder);
        } else if (xVar.onPreparePanel(0, null, menuBuilder)) {
            xVar.onMenuOpened(108, menuBuilder);
        }
    }
}
