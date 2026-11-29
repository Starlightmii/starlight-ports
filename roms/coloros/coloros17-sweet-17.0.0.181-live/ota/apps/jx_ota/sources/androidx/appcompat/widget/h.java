package androidx.appcompat.widget;

import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes.dex */
public final class h extends ActionMenuItemView.PopupCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f776a;

    public h(o oVar) {
        this.f776a = oVar;
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView.PopupCallback
    public final ShowableListMenu getPopup() {
        g gVar = this.f776a.f830r;
        if (gVar != null) {
            return gVar.getPopup();
        }
        return null;
    }
}
