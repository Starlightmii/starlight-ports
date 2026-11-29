package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes.dex */
public final class l extends u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f781b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(View view, View view2, int i7) {
        super(view2);
        this.f780a = i7;
        this.f781b = view;
    }

    @Override // androidx.appcompat.widget.u1
    public final ShowableListMenu getPopup() {
        switch (this.f780a) {
            case 0:
                n nVar = ((m) this.f781b).d.f830k;
                if (nVar == null) {
                    return null;
                }
                return nVar.getPopup();
            default:
                return ((ActivityChooserView) this.f781b).getListPopupWindow();
        }
    }

    @Override // androidx.appcompat.widget.u1
    public final boolean onForwardingStarted() {
        switch (this.f780a) {
            case 0:
                ((m) this.f781b).d.m();
                return true;
            default:
                ActivityChooserView activityChooserView = (ActivityChooserView) this.f781b;
                if (activityChooserView.b() || !activityChooserView.f521k) {
                    return true;
                }
                activityChooserView.f513a.getClass();
                throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
    }

    @Override // androidx.appcompat.widget.u1
    public final boolean onForwardingStopped() {
        switch (this.f780a) {
            case 0:
                q qVar = ((m) this.f781b).d;
                if (qVar.f832m != null) {
                    return false;
                }
                qVar.h();
                return true;
            default:
                ((ActivityChooserView) this.f781b).a();
                return true;
        }
    }
}
