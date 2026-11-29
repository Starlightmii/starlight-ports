package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;

/* JADX INFO: loaded from: classes.dex */
public final class p2 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f845b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p2(Object obj, int i9) {
        this.f844a = i9;
        this.c = obj;
        this.f845b = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f844a) {
            case 0:
                this.f845b = true;
                break;
            case 1:
                this.f845b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f844a) {
            case 0:
                if (!this.f845b) {
                    ScrollingTabContainerView scrollingTabContainerView = (ScrollingTabContainerView) this.c;
                    scrollingTabContainerView.getClass();
                    scrollingTabContainerView.setVisibility(0);
                    break;
                }
                break;
            case 1:
                if (!this.f845b) {
                    androidx.recyclerview.widget.x xVar = (androidx.recyclerview.widget.x) this.c;
                    if (((Float) xVar.f2262z.getAnimatedValue()).floatValue() != 0.0f) {
                        xVar.A = 2;
                        xVar.f2256s.invalidate();
                    } else {
                        xVar.A = 0;
                        xVar.i(0);
                    }
                } else {
                    this.f845b = false;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Object obj = this.c;
        switch (this.f844a) {
            case 0:
                ((ScrollingTabContainerView) obj).setVisibility(0);
                this.f845b = false;
                break;
            case 1:
            default:
                super.onAnimationStart(animator);
                break;
            case 2:
                if (this.f845b) {
                    int[] iArr = COUIInstallLoadProgress.I0;
                    ((COUIInstallLoadProgress) obj).performClick();
                }
                break;
        }
    }

    public p2(COUIInstallLoadProgress cOUIInstallLoadProgress, boolean z10) {
        this.f844a = 2;
        this.c = cOUIInstallLoadProgress;
        this.f845b = z10;
    }
}
