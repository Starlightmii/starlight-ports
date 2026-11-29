package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.R$attr;
import androidx.appcompat.view.menu.BaseMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;

/* JADX INFO: loaded from: classes.dex */
public final class l extends MenuPopupHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f805a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar, Context context, MenuBuilder menuBuilder, View view) {
        super(context, menuBuilder, view, true, R$attr.actionOverflowMenuStyle);
        this.f805a = oVar;
        setGravity(8388613);
        setPresenterCallback(oVar.f833u);
    }

    @Override // androidx.appcompat.view.menu.MenuPopupHelper
    public final void onDismiss() {
        o oVar = this.f805a;
        if (((BaseMenuPresenter) oVar).mMenu != null) {
            ((BaseMenuPresenter) oVar).mMenu.close();
        }
        oVar.f829p = null;
        super.onDismiss();
    }
}
