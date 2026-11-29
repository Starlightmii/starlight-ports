package com.oplus.systemui.plugins.shared.template.component.light;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.shared.template.section.media.l1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AnimatorListenerAdapter {
    public final /* synthetic */ f a;

    public e(f fVar) {
        this.a = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        o.d("Template", "MultiLightDrawable", "circleAnimator#cancel", null, 8);
        f fVar = this.a;
        a aVar = fVar.p;
        if (aVar != null) {
            ((l1) aVar).a(false);
        }
        fVar.n = MultiLightDrawable$CircleAnimState.f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        o.d("Template", "MultiLightDrawable", "circleAnimator#end", null, 8);
        f fVar = this.a;
        fVar.q = 0L;
        a aVar = fVar.p;
        if (aVar != null) {
            ((l1) aVar).a(false);
        }
        if (fVar.n == MultiLightDrawable$CircleAnimState.f) {
            fVar.n = MultiLightDrawable$CircleAnimState.b;
        } else {
            fVar.n = MultiLightDrawable$CircleAnimState.e;
            fVar.invalidateSelf();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        o.d("Template", "MultiLightDrawable", "circleAnimator#pause", null, 8);
        a aVar = this.a.p;
        if (aVar != null) {
            ((l1) aVar).a(false);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        o.d("Template", "MultiLightDrawable", "circleAnimator#resume", null, 8);
        a aVar = this.a.p;
        if (aVar != null) {
            ((l1) aVar).a(true);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        o.d("Template", "MultiLightDrawable", "circleAnimator#start", null, 8);
        a aVar = this.a.p;
        if (aVar != null) {
            ((l1) aVar).a(true);
        }
    }
}
