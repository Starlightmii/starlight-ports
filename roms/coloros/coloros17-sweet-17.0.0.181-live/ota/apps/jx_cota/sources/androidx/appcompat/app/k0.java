package androidx.appcompat.app;

import android.view.Window;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements MenuPresenter.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f374a;

    public k0(l0 l0Var) {
        this.f374a = l0Var;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public final void onCloseMenu(MenuBuilder menuBuilder, boolean z10) {
        j0 j0Var;
        MenuBuilder rootMenu = menuBuilder.getRootMenu();
        int i7 = 0;
        boolean z11 = rootMenu != menuBuilder;
        if (z11) {
            menuBuilder = rootMenu;
        }
        l0 l0Var = this.f374a;
        j0[] j0VarArr = l0Var.J;
        int length = j0VarArr != null ? j0VarArr.length : 0;
        while (true) {
            if (i7 < length) {
                j0Var = j0VarArr[i7];
                if (j0Var != null && j0Var.f342h == menuBuilder) {
                    break;
                } else {
                    i7++;
                }
            } else {
                j0Var = null;
                break;
            }
        }
        if (j0Var != null) {
            if (!z11) {
                l0Var.o(j0Var, z10);
            } else {
                l0Var.m(j0Var.f336a, j0Var, rootMenu);
                l0Var.o(j0Var, true);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
    public final boolean onOpenSubMenu(MenuBuilder menuBuilder) {
        Window.Callback callback;
        if (menuBuilder != menuBuilder.getRootMenu()) {
            return true;
        }
        l0 l0Var = this.f374a;
        if (!l0Var.D || (callback = l0Var.j.getCallback()) == null || l0Var.O) {
            return true;
        }
        callback.onMenuOpened(108, menuBuilder);
        return true;
    }
}
