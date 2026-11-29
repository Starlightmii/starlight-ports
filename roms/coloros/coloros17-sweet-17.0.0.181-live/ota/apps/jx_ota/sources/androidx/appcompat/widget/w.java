package androidx.appcompat.widget;

import android.view.ViewTreeObserver;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class w implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f883b;

    public /* synthetic */ w(Object obj, int i9) {
        this.f882a = i9;
        this.f883b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Object obj = this.f883b;
        switch (this.f882a) {
            case 0:
                ActivityChooserView activityChooserView = (ActivityChooserView) obj;
                if (activityChooserView.b()) {
                    if (!activityChooserView.isShown()) {
                        activityChooserView.getListPopupWindow().dismiss();
                    } else {
                        activityChooserView.getListPopupWindow().show();
                        androidx.core.view.f fVar = activityChooserView.f590g;
                        if (fVar != null) {
                            fVar.subUiVisibilityChanged(true);
                        }
                    }
                }
                break;
            case 1:
                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) obj;
                if (!appCompatSpinner.getInternalPopup().isShowing()) {
                    appCompatSpinner.f618f.h(m0.b(appCompatSpinner), m0.a(appCompatSpinner));
                }
                ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    l0.a(viewTreeObserver, this);
                }
                break;
            default:
                s0 s0Var = (s0) obj;
                AppCompatSpinner appCompatSpinner2 = s0Var.J;
                s0Var.getClass();
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                if (androidx.core.view.h0.b(appCompatSpinner2) && appCompatSpinner2.getGlobalVisibleRect(s0Var.H)) {
                    s0Var.n();
                    s0Var.show();
                } else {
                    s0Var.dismiss();
                }
                break;
        }
    }
}
