package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1415b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x0(int i9, Object obj, Object obj2) {
        this.f1414a = i9;
        this.f1415b = obj;
        this.c = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f1414a) {
            case 0:
                ((a1) this.f1415b).b((View) this.c);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f1414a) {
            case 0:
                ((a1) this.f1415b).a();
                break;
            default:
                ((u5.e) this.f1415b).setCircularRevealOverlayDrawable(null);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f1414a) {
            case 0:
                ((a1) this.f1415b).c();
                break;
            default:
                ((u5.e) this.f1415b).setCircularRevealOverlayDrawable((Drawable) this.c);
                break;
        }
    }
}
