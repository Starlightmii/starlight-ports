package com.oplus.systemui.plugins.shared.template.component.module.animator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.shared.template.component.view.r;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends AnimatorListenerAdapter {
    public final /* synthetic */ r a;
    public final /* synthetic */ r b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ float e;

    public f(r rVar, r rVar2, int i, int i2, float f) {
        this.a = rVar;
        this.b = rVar2;
        this.c = i;
        this.d = i2;
        this.e = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        PathInterpolator pathInterpolator = g.a;
        g.b(this.a);
        g.b(this.b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        r rVar = this.a;
        rVar.setVisibility(8);
        g.b(rVar);
        g.b(this.b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        PathInterpolator pathInterpolator = g.a;
        r rVar = this.a;
        rVar.setVisibility(0);
        r rVar2 = this.b;
        rVar2.setVisibility(0);
        g.b(rVar);
        g.b(rVar2);
        int width = rVar.getWidth();
        int height = rVar.getHeight();
        if (width > 0 && height > 0) {
            rVar.setPivotX(width / 2.0f);
            rVar.setPivotY(height / 2.0f);
        }
        int width2 = rVar2.getWidth();
        int height2 = rVar2.getHeight();
        if (width2 > 0 && height2 > 0) {
            rVar2.setPivotX(width2 / 2.0f);
            rVar2.setPivotY(height2 / 2.0f);
        }
        int i = this.d;
        float f = this.e;
        if (i == 0) {
            Pair pairD = g.d(rVar, rVar2, f);
            e eVarC = g.c(((Number) pairD.a()).intValue(), ((Number) pairD.b()).intValue(), this.c);
            rVar.setTranslationX(0.0f);
            rVar.setTranslationY(0.0f);
            rVar.setAlpha(1.0f);
            rVar2.setTranslationX(eVarC.c);
            rVar2.setTranslationY(eVarC.d);
            rVar2.setAlpha(0.0f);
            return;
        }
        if (i == 1) {
            rVar.setTranslationX(0.0f);
            rVar.setTranslationY(0.0f);
            rVar.setAlpha(1.0f);
            rVar.setScaleX(1.0f);
            rVar.setScaleY(1.0f);
            rVar2.setTranslationX(0.0f);
            rVar2.setTranslationY(0.0f);
            rVar2.setAlpha(0.0f);
            rVar2.setScaleX(1.22f);
            rVar2.setScaleY(1.22f);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            rVar.setTranslationX(0.0f);
            rVar.setTranslationY(0.0f);
            rVar.setAlpha(1.0f);
            rVar2.setTranslationX(0.0f);
            rVar2.setTranslationY(0.0f);
            rVar2.setAlpha(0.0f);
            return;
        }
        int height3 = rVar.getHeight();
        int height4 = rVar2.getHeight();
        if (height3 < height4) {
            height3 = height4;
        }
        int i2 = (height3 > 0 || (height3 = (int) f) >= 1) ? height3 : 1;
        rVar.setTranslationX(0.0f);
        rVar.setTranslationY(0.0f);
        rVar.setAlpha(1.0f);
        rVar2.setTranslationX(0.0f);
        rVar2.setTranslationY(i2);
        rVar2.setAlpha(1.0f);
    }
}
