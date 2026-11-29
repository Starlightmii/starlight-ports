package androidx.appcompat.app;

import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements MenuPresenter.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q0 f491b;

    public o0(q0 q0Var) {
        this.f491b = q0Var;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public final void onCloseMenu(MenuBuilder menuBuilder, boolean z10) {
        if (this.f490a) {
            return;
        }
        this.f490a = true;
        q0 q0Var = this.f491b;
        q0Var.f498n.f899a.dismissPopupMenus();
        q0Var.f499o.onPanelClosed(108, menuBuilder);
        this.f490a = false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public final boolean onOpenSubMenu(MenuBuilder menuBuilder) {
        this.f491b.f499o.onMenuOpened(108, menuBuilder);
        return true;
    }
}
