package androidx.appcompat.app;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends a8.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v0 f516i;

    public /* synthetic */ t0(v0 v0Var, int i9) {
        this.f515h = i9;
        this.f516i = v0Var;
    }

    @Override // androidx.core.view.a1
    public final void a() {
        View view;
        v0 v0Var = this.f516i;
        switch (this.f515h) {
            case 0:
                if (v0Var.B && (view = v0Var.f528t) != null) {
                    view.setTranslationY(0.0f);
                    v0Var.f525q.setTranslationY(0.0f);
                }
                v0Var.f525q.setVisibility(8);
                v0Var.f525q.setTransitioning(false);
                v0Var.G = null;
                aa.g gVar = v0Var.x;
                if (gVar != null) {
                    gVar.l(v0Var.f531w);
                    v0Var.f531w = null;
                    v0Var.x = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = v0Var.f524p;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                    androidx.core.view.i0.c(actionBarOverlayLayout);
                }
                break;
            default:
                v0Var.G = null;
                v0Var.f525q.requestLayout();
                break;
        }
    }
}
