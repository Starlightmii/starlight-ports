package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.R$attr;
import androidx.appcompat.view.menu.BaseMenuPresenter;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.SubMenuBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class g extends MenuPopupHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f766a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(o oVar, Context context, SubMenuBuilder subMenuBuilder, View view) {
        super(context, subMenuBuilder, view, false, R$attr.actionOverflowMenuStyle);
        this.f766a = oVar;
        if (!((MenuItemImpl) subMenuBuilder.getItem()).isActionButton()) {
            View view2 = oVar.f821a;
            setAnchorView(view2 == null ? (View) ((BaseMenuPresenter) oVar).mMenuView : view2);
        }
        setPresenterCallback(oVar.f833u);
    }

    @Override // androidx.appcompat.view.menu.MenuPopupHelper
    public final void onDismiss() {
        o oVar = this.f766a;
        oVar.f830r = null;
        oVar.f834v = 0;
        super.onDismiss();
    }
}
