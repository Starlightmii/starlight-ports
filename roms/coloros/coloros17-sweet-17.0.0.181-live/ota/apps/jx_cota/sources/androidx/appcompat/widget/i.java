package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.R$attr;
import androidx.appcompat.view.menu.BaseMenuPresenter;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.SubMenuBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class i extends MenuPopupHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f758a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(q qVar, Context context, SubMenuBuilder subMenuBuilder, View view) {
        super(context, subMenuBuilder, view, false, R$attr.actionOverflowMenuStyle);
        this.f758a = qVar;
        if (!((MenuItemImpl) subMenuBuilder.getItem()).isActionButton()) {
            View view2 = qVar.f822a;
            setAnchorView(view2 == null ? (View) ((BaseMenuPresenter) qVar).mMenuView : view2);
        }
        setPresenterCallback(qVar.f834o);
    }

    @Override // androidx.appcompat.view.menu.MenuPopupHelper
    public final void onDismiss() {
        q qVar = this.f758a;
        qVar.f831l = null;
        qVar.f835p = 0;
        super.onDismiss();
    }
}
