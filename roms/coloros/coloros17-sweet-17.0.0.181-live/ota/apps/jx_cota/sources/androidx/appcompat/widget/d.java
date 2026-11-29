package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.coui.appcompat.button.COUILoadingButton;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.coui.appcompat.searchview.COUIHintAnimationLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f678b;

    public /* synthetic */ d(int i7, Object obj) {
        this.f677a = i7;
        this.f678b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f677a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f678b;
                actionBarOverlayLayout.f508w = null;
                actionBarOverlayLayout.j = false;
                break;
            case 9:
                ((i0.v0) this.f678b).a();
                break;
            case 10:
                ((n6.a) this.f678b).d();
                break;
            case 11:
                ((COUIInputView) this.f678b).f3289m.setVisibility(8);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f677a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f678b;
                actionBarOverlayLayout.f508w = null;
                actionBarOverlayLayout.j = false;
                break;
            case 1:
                ((androidx.transition.u) this.f678b).end();
                animator.removeListener(this);
                break;
            case 2:
                ((ExpandableTransformationBehavior) this.f678b).f4936b = null;
                break;
            case 3:
            default:
                super.onAnimationEnd(animator);
                break;
            case 4:
                super.onAnimationEnd(animator);
                com.google.android.material.slider.d dVar = (com.google.android.material.slider.d) this.f678b;
                ArrayList arrayList = dVar.f4685k;
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    ViewUtils.getContentViewOverlay(dVar).remove((b7.b) obj);
                }
                break;
            case 5:
                com.google.android.material.textfield.o oVar = (com.google.android.material.textfield.o) this.f678b;
                oVar.f4859c.setChecked(oVar.f4850k);
                oVar.f4856q.start();
                break;
            case 6:
                ((HideBottomViewOnScrollBehavior) this.f678b).d = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                COUIHintAnimationLayout cOUIHintAnimationLayout = (COUIHintAnimationLayout) this.f678b;
                cOUIHintAnimationLayout.f3782f = cOUIHintAnimationLayout.getNextHintTextView();
                if (cOUIHintAnimationLayout.f3793r) {
                    cOUIHintAnimationLayout.c();
                    cOUIHintAnimationLayout.f3793r = false;
                }
                break;
            case 8:
                COUILoadingButton cOUILoadingButton = (COUILoadingButton) this.f678b;
                if (cOUILoadingButton.f3060j0 != null && cOUILoadingButton.U == 1) {
                    cOUILoadingButton.post(new a8.m(9, this));
                    break;
                }
                break;
            case 9:
                ((i0.v0) this.f678b).onAnimationEnd();
                break;
            case 10:
                ((n6.a) this.f678b).e();
                break;
            case 11:
                ((COUIInputView) this.f678b).f3289m.setVisibility(8);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f677a) {
            case 12:
                super.onAnimationRepeat(animator);
                s6.o oVar = (s6.o) this.f678b;
                oVar.f9027g = (oVar.f9027g + 1) % oVar.f9026f.f8980c.length;
                oVar.f9028h = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Object obj = this.f678b;
        switch (this.f677a) {
            case 3:
                int[] iArr = COUIInstallLoadProgress.A0;
                ((COUIInstallLoadProgress) obj).performClick();
                break;
            case 7:
                super.onAnimationStart(animator);
                COUIHintAnimationLayout cOUIHintAnimationLayout = (COUIHintAnimationLayout) obj;
                cOUIHintAnimationLayout.getNextHintTextView().setText(cOUIHintAnimationLayout.f3783g);
                cOUIHintAnimationLayout.getNextHintTextView().setVisibility(0);
                break;
            case 9:
                ((i0.v0) obj).onAnimationStart();
                break;
            case 10:
                ((n6.a) obj).f(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public d(i0.v0 v0Var, View view) {
        this.f677a = 9;
        this.f678b = v0Var;
    }
}
