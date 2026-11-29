package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.appcompat.widget.g3;
import androidx.core.view.t0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2312b;
    public final View c;

    public h(View view, boolean z10) {
        this.f2311a = 1;
        this.f2312b = z10;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        View view = this.c;
        switch (this.f2311a) {
            case 0:
                g3 g3Var = y.f2333a;
                view.setTransitionAlpha(1.0f);
                if (this.f2312b) {
                    view.setLayerType(0, null);
                }
                break;
            default:
                if (!this.f2312b) {
                    view.setVisibility(4);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.c;
        switch (this.f2311a) {
            case 0:
                WeakHashMap weakHashMap = t0.f1408a;
                if (androidx.core.view.e0.h(view) && view.getLayerType() == 0) {
                    this.f2312b = true;
                    view.setLayerType(2, null);
                    break;
                }
                break;
            default:
                if (this.f2312b) {
                    view.setVisibility(0);
                }
                break;
        }
    }

    public h(View view) {
        this.f2311a = 0;
        this.f2312b = false;
        this.c = view;
    }
}
