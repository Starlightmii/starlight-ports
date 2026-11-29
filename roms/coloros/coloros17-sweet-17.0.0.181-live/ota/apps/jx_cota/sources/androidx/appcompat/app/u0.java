package androidx.appcompat.app;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends x1.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w0 f422b;

    public /* synthetic */ u0(w0 w0Var, int i7) {
        this.f421a = i7;
        this.f422b = w0Var;
    }

    @Override // i0.v0
    public final void onAnimationEnd() {
        View view;
        w0 w0Var = this.f422b;
        switch (this.f421a) {
            case 0:
                if (w0Var.f446o && (view = w0Var.f439g) != null) {
                    view.setTranslationY(0.0f);
                    w0Var.d.setTranslationY(0.0f);
                }
                w0Var.d.setVisibility(8);
                w0Var.d.setTransitioning(false);
                w0Var.f451t = null;
                r8.y yVar = w0Var.f442k;
                if (yVar != null) {
                    yVar.l(w0Var.j);
                    w0Var.j = null;
                    w0Var.f442k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = w0Var.f436c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = i0.o0.f6329a;
                    i0.d0.c(actionBarOverlayLayout);
                }
                break;
            default:
                w0Var.f451t = null;
                w0Var.d.requestLayout();
                break;
        }
    }
}
