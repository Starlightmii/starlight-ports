package a2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.coui.appcompat.searchview.COUIHintAnimationLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class y extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f136b;

    public /* synthetic */ y(Object obj, int i9) {
        this.f135a = i9;
        this.f136b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f135a) {
            case 0:
                ((COUIInputView) this.f136b).f3590s.setVisibility(8);
                break;
            case 1:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f136b;
                actionBarOverlayLayout.C = null;
                actionBarOverlayLayout.f576p = false;
                break;
            case 10:
                ((z5.a) this.f136b).d();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f135a) {
            case 0:
                ((COUIInputView) this.f136b).f3590s.setVisibility(8);
                break;
            case 1:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f136b;
                actionBarOverlayLayout.C = null;
                actionBarOverlayLayout.f576p = false;
                break;
            case 2:
                ((androidx.transition.p) this.f136b).end();
                animator.removeListener(this);
                break;
            case 3:
            case 6:
            default:
                super.onAnimationEnd(animator);
                break;
            case 4:
                super.onAnimationEnd(animator);
                com.google.android.material.slider.b bVar = (com.google.android.material.slider.b) this.f136b;
                Iterator it = bVar.f5705p.iterator();
                while (it.hasNext()) {
                    ViewUtils.getContentViewOverlay(bVar).remove((n6.a) it.next());
                }
                break;
            case 5:
                com.google.android.material.textfield.m mVar = (com.google.android.material.textfield.m) this.f136b;
                mVar.c.setChecked(mVar.f5838k);
                mVar.f5844q.start();
                break;
            case 7:
                super.onAnimationEnd(animator);
                COUIHintAnimationLayout cOUIHintAnimationLayout = (COUIHintAnimationLayout) this.f136b;
                cOUIHintAnimationLayout.f4578f = cOUIHintAnimationLayout.getNextHintTextView();
                if (cOUIHintAnimationLayout.x) {
                    cOUIHintAnimationLayout.c();
                    cOUIHintAnimationLayout.x = false;
                }
                break;
            case 8:
                ((ExpandableTransformationBehavior) this.f136b).f5919b = null;
                break;
            case 9:
                ((HideBottomViewOnScrollBehavior) this.f136b).d = null;
                break;
            case 10:
                ((z5.a) this.f136b).e();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f135a) {
            case 6:
                super.onAnimationRepeat(animator);
                e6.o oVar = (e6.o) this.f136b;
                oVar.f8686g = (oVar.f8686g + 1) % oVar.f8685f.c.length;
                oVar.f8687h = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Object obj = this.f136b;
        switch (this.f135a) {
            case 3:
                int[] iArr = COUIInstallLoadProgress.I0;
                ((COUIInstallLoadProgress) obj).performClick();
                break;
            case 7:
                super.onAnimationStart(animator);
                COUIHintAnimationLayout cOUIHintAnimationLayout = (COUIHintAnimationLayout) obj;
                cOUIHintAnimationLayout.getNextHintTextView().setText(cOUIHintAnimationLayout.f4579g);
                cOUIHintAnimationLayout.getNextHintTextView().setVisibility(0);
                break;
            case 10:
                ((z5.a) obj).f(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
