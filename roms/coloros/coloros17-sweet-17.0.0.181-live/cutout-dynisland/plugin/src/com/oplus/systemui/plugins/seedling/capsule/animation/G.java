package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class G extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ H b;

    public /* synthetic */ G(H h, int i) {
        this.a = i;
        this.b = h;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.FunctionReferenceImpl] */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                H h = this.b;
                if (((Boolean) h.h.invoke(com.oplus.systemui.plugins.seedling.statemachine.i.a.a.g)).booleanValue()) {
                    CapsuleView capsuleView = h.c;
                    Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
                    float alpha = capsuleView.getAlpha();
                    float scaleX = capsuleView.getScaleX();
                    float translationX = capsuleView.getTranslationX();
                    float translationY = capsuleView.getTranslationY();
                    int left = capsuleView.getLeft();
                    int top = capsuleView.getTop();
                    int right = capsuleView.getRight();
                    int bottom = capsuleView.getBottom();
                    CapsuleView capsuleView2 = h.d;
                    Intrinsics.checkNotNullParameter(capsuleView2, "capsuleView");
                    capsuleView2.setAlpha(alpha);
                    capsuleView2.setScaleX(scaleX);
                    capsuleView2.setScaleY(scaleX);
                    capsuleView2.setTranslationX(translationX);
                    capsuleView2.setTranslationY(translationY);
                    capsuleView2.setLeftTopRightBottom(left, top, right, bottom);
                }
                break;
            default:
                super.onAnimationCancel(animation);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                H h = this.b;
                h.c.setVisibility(4);
                h.c.setRenderEffect(null);
                h.d.setVisibility(0);
                break;
            default:
                super.onAnimationEnd(animation);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        switch (this.a) {
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0 function0 = this.b.i;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                super.onAnimationStart(animation);
                break;
        }
    }
}
