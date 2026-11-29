package com.oplus.systemui.plugins.shared.template.component.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends AnimatorListenerAdapter {
    public final /* synthetic */ ProgressBarSubView a;
    public final /* synthetic */ int b;

    public n(ProgressBarSubView progressBarSubView, int i) {
        this.a = progressBarSubView;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ProgressBarSubView progressBarSubView = this.a;
        progressBarSubView.K = true;
        progressBarSubView.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        int i = ProgressBarSubView.Q;
        ProgressBarSubView progressBarSubView = this.a;
        int i2 = this.b;
        progressBarSubView.I = i2;
        progressBarSubView.J = 1.0f;
        progressBarSubView.K = true;
        ArrayList progressPoints = progressBarSubView.l;
        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
        Integer num = (Integer) L6.i0(com.heytap.log.core.bean.b.I(progressPoints));
        progressBarSubView.L = num != null && i2 == num.intValue();
        progressBarSubView.i();
        progressBarSubView.invalidate();
    }
}
