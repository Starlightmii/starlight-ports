package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.appcompat.widget.f3;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f2179c;

    public h(View view, boolean z10) {
        this.f2177a = 1;
        this.f2178b = z10;
        this.f2179c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        View view = this.f2179c;
        switch (this.f2177a) {
            case 0:
                f3 f3Var = d0.f2160a;
                view.setTransitionAlpha(1.0f);
                if (this.f2178b) {
                    view.setLayerType(0, null);
                }
                break;
            default:
                if (!this.f2178b) {
                    view.setVisibility(4);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f2179c;
        switch (this.f2177a) {
            case 0:
                WeakHashMap weakHashMap = o0.f6329a;
                if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
                    this.f2178b = true;
                    view.setLayerType(2, null);
                    break;
                }
                break;
            default:
                if (this.f2178b) {
                    view.setVisibility(0);
                }
                break;
        }
    }

    public h(View view) {
        this.f2177a = 0;
        this.f2178b = false;
        this.f2179c = view;
    }
}
