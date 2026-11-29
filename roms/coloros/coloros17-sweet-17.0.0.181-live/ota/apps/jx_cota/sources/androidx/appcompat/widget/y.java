package androidx.appcompat.widget;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class y implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f898b;

    public /* synthetic */ y(int i7, Object obj) {
        this.f897a = i7;
        this.f898b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f897a) {
            case 0:
                ActivityChooserView activityChooserView = (ActivityChooserView) this.f898b;
                if (activityChooserView.b()) {
                    if (!activityChooserView.isShown()) {
                        activityChooserView.getListPopupWindow().dismiss();
                    } else {
                        activityChooserView.getListPopupWindow().show();
                        i0.e eVar = activityChooserView.f518g;
                        if (eVar != null) {
                            eVar.subUiVisibilityChanged(true);
                        }
                    }
                }
                break;
            case 1:
                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) this.f898b;
                if (!appCompatSpinner.getInternalPopup().isShowing()) {
                    appCompatSpinner.f554f.h(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            default:
                s0 s0Var = (s0) this.f898b;
                AppCompatSpinner appCompatSpinner2 = s0Var.D;
                s0Var.getClass();
                if (appCompatSpinner2.isAttachedToWindow() && appCompatSpinner2.getGlobalVisibleRect(s0Var.B)) {
                    s0Var.n();
                    s0Var.show();
                } else {
                    s0Var.dismiss();
                }
                break;
        }
    }
}
