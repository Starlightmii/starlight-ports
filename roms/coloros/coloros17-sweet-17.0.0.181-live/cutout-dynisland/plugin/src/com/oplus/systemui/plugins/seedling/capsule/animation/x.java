package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class x extends AnimatorListenerAdapter {
    public boolean a;
    public final /* synthetic */ ValueAnimator b;
    public final /* synthetic */ com.heytap.log.collect.auto.d c;
    public final /* synthetic */ v d;
    public final /* synthetic */ v e;
    public final /* synthetic */ v f;
    public final /* synthetic */ v g;

    public x(ValueAnimator valueAnimator, com.heytap.log.collect.auto.d dVar, v vVar, v vVar2, v vVar3, v vVar4) {
        this.b = valueAnimator;
        this.c = dVar;
        this.d = vVar;
        this.e = vVar2;
        this.f = vVar3;
        this.g = vVar4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (this.a) {
            return;
        }
        com.heytap.log.collect.auto.d dVar = this.c;
        this.f.a((ImageView) dVar.c);
        this.g.a((ImageView) dVar.d);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        boolean zIsStarted = this.b.isStarted();
        v vVar = this.d;
        com.heytap.log.collect.auto.d dVar = this.c;
        if (!zIsStarted || animation.isRunning()) {
            vVar.a((ImageView) dVar.c);
            this.e.a((ImageView) dVar.d);
            return;
        }
        com.oplus.systemui.plugins.common.util.o.B("Capsule", "onAnimationStart animator.isStarted leftCrescentMoon " + ((ImageView) dVar.c) + " leftFromState" + vVar, null, 12);
    }
}
