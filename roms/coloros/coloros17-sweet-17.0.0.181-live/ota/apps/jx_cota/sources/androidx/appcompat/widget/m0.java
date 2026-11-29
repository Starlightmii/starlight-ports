package androidx.appcompat.widget;

import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppCompatSpinner f799b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(AppCompatSpinner appCompatSpinner, AppCompatSpinner appCompatSpinner2, s0 s0Var) {
        super(appCompatSpinner2);
        this.f799b = appCompatSpinner;
        this.f798a = s0Var;
    }

    @Override // androidx.appcompat.widget.u1
    public final ShowableListMenu getPopup() {
        return this.f798a;
    }

    @Override // androidx.appcompat.widget.u1
    public final boolean onForwardingStarted() {
        AppCompatSpinner appCompatSpinner = this.f799b;
        if (appCompatSpinner.getInternalPopup().isShowing()) {
            return true;
        }
        appCompatSpinner.f554f.h(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
        return true;
    }
}
