package androidx.appcompat.widget;

import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes.dex */
public final class j extends ActionMenuItemView.PopupCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f763a;

    public j(q qVar) {
        this.f763a = qVar;
    }

    @Override // androidx.appcompat.view.menu.ActionMenuItemView.PopupCallback
    public final ShowableListMenu getPopup() {
        i iVar = this.f763a.f831l;
        if (iVar != null) {
            return iVar.getPopup();
        }
        return null;
    }
}
