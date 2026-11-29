package androidx.appcompat.widget;

import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppCompatSpinner f797b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(AppCompatSpinner appCompatSpinner, AppCompatSpinner appCompatSpinner2, s0 s0Var) {
        super(appCompatSpinner2);
        this.f797b = appCompatSpinner;
        this.f796a = s0Var;
    }

    @Override // androidx.appcompat.widget.u1
    public final ShowableListMenu getPopup() {
        return this.f796a;
    }

    @Override // androidx.appcompat.widget.u1
    public final boolean onForwardingStarted() {
        AppCompatSpinner appCompatSpinner = this.f797b;
        if (appCompatSpinner.getInternalPopup().isShowing()) {
            return true;
        }
        appCompatSpinner.f618f.h(m0.b(appCompatSpinner), m0.a(appCompatSpinner));
        return true;
    }
}
