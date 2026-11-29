package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes.dex */
public final class j extends u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f784b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(View view, View view2, int i9) {
        super(view2);
        this.f783a = i9;
        this.f784b = view;
    }

    @Override // androidx.appcompat.widget.u1
    public final ShowableListMenu getPopup() {
        switch (this.f783a) {
            case 0:
                l lVar = ((k) this.f784b).d.f829p;
                if (lVar == null) {
                    return null;
                }
                return lVar.getPopup();
            default:
                return ((ActivityChooserView) this.f784b).getListPopupWindow();
        }
    }

    @Override // androidx.appcompat.widget.u1
    public final boolean onForwardingStarted() {
        switch (this.f783a) {
            case 0:
                ((k) this.f784b).d.m();
                return true;
            default:
                ActivityChooserView activityChooserView = (ActivityChooserView) this.f784b;
                if (activityChooserView.b() || !activityChooserView.f594p) {
                    return true;
                }
                activityChooserView.f586a.getClass();
                throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
    }

    @Override // androidx.appcompat.widget.u1
    public final boolean onForwardingStopped() {
        switch (this.f783a) {
            case 0:
                o oVar = ((k) this.f784b).d;
                if (oVar.f831s != null) {
                    return false;
                }
                oVar.h();
                return true;
            default:
                ((ActivityChooserView) this.f784b).a();
                return true;
        }
    }
}
