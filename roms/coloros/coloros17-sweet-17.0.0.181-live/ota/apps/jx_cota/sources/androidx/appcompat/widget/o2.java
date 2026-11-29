package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;

/* JADX INFO: loaded from: classes.dex */
public final class o2 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f815c;

    public /* synthetic */ o2(int i7, Object obj) {
        this.f813a = i7;
        this.f815c = obj;
        this.f814b = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f813a) {
            case 0:
                this.f814b = true;
                break;
            case 1:
                this.f814b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f813a) {
            case 0:
                if (!this.f814b) {
                    ((ScrollingTabContainerView) this.f815c).setVisibility(0);
                    break;
                }
                break;
            case 1:
                if (!this.f814b) {
                    androidx.recyclerview.widget.t tVar = (androidx.recyclerview.widget.t) this.f815c;
                    if (((Float) tVar.f2064z.getAnimatedValue()).floatValue() != 0.0f) {
                        tVar.A = 2;
                        tVar.f2057s.invalidate();
                    } else {
                        tVar.A = 0;
                        tVar.f(0);
                    }
                } else {
                    this.f814b = false;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Object obj = this.f815c;
        switch (this.f813a) {
            case 0:
                ((ScrollingTabContainerView) obj).setVisibility(0);
                this.f814b = false;
                break;
            case 1:
            default:
                super.onAnimationStart(animator);
                break;
            case 2:
                if (this.f814b) {
                    int[] iArr = COUIInstallLoadProgress.A0;
                    ((COUIInstallLoadProgress) obj).performClick();
                }
                break;
        }
    }

    public o2(COUIInstallLoadProgress cOUIInstallLoadProgress, boolean z10) {
        this.f813a = 2;
        this.f815c = cOUIInstallLoadProgress;
        this.f814b = z10;
    }
}
