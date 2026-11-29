package androidx.appcompat.app;

import android.view.Window;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements MenuPresenter.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f422a;

    public e0(f0 f0Var) {
        this.f422a = f0Var;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public final void onCloseMenu(MenuBuilder menuBuilder, boolean z10) {
        d0 d0Var;
        MenuBuilder rootMenu = menuBuilder.getRootMenu();
        int i9 = 0;
        boolean z11 = rootMenu != menuBuilder;
        if (z11) {
            menuBuilder = rootMenu;
        }
        f0 f0Var = this.f422a;
        d0[] d0VarArr = f0Var.P;
        int length = d0VarArr != null ? d0VarArr.length : 0;
        while (true) {
            if (i9 < length) {
                d0Var = d0VarArr[i9];
                if (d0Var != null && d0Var.f390h == menuBuilder) {
                    break;
                } else {
                    i9++;
                }
            } else {
                d0Var = null;
                break;
            }
        }
        if (d0Var != null) {
            if (!z11) {
                f0Var.p(d0Var, z10);
            } else {
                f0Var.n(d0Var.f385a, d0Var, rootMenu);
                f0Var.p(d0Var, true);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public final boolean onOpenSubMenu(MenuBuilder menuBuilder) {
        Window.Callback callback;
        if (menuBuilder != menuBuilder.getRootMenu()) {
            return true;
        }
        f0 f0Var = this.f422a;
        if (!f0Var.J || (callback = f0Var.f438j.getCallback()) == null || f0Var.U) {
            return true;
        }
        callback.onMenuOpened(108, menuBuilder);
        return true;
    }
}
