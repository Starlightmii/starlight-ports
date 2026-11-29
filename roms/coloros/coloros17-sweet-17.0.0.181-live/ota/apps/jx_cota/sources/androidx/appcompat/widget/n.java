package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.R$attr;
import androidx.appcompat.view.menu.BaseMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;

/* JADX INFO: loaded from: classes.dex */
public final class n extends MenuPopupHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f803a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, Context context, MenuBuilder menuBuilder, View view) {
        super(context, menuBuilder, view, true, R$attr.actionOverflowMenuStyle);
        this.f803a = qVar;
        setGravity(8388613);
        setPresenterCallback(qVar.f834o);
    }

    @Override // androidx.appcompat.view.menu.MenuPopupHelper
    public final void onDismiss() {
        q qVar = this.f803a;
        if (((BaseMenuPresenter) qVar).mMenu != null) {
            ((BaseMenuPresenter) qVar).mMenu.close();
        }
        qVar.f830k = null;
        super.onDismiss();
    }
}
