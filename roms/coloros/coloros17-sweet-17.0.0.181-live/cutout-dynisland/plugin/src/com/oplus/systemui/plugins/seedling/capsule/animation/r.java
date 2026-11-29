package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final CapsuleContainer d;
    public final CapsuleView e;
    public final View f;
    public final boolean g;
    public final boolean h;
    public final com.heytap.log.collect.auto.d i;
    public final C0805n j;
    public final com.heytap.log.collect.auto.d k;
    public final C0793b l;
    public final C0793b m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(CapsuleContainer capsuleContainer, CapsuleView capsuleView, View capsuleContentView, boolean z, int i) {
        super("CloseAnimatorFragment");
        boolean z2 = (i & 32) != 0;
        Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
        Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
        Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
        this.d = capsuleContainer;
        this.e = capsuleView;
        this.f = capsuleContentView;
        this.g = z;
        this.h = z2;
        AbstractC0594uc.D(capsuleView);
        this.i = new com.heytap.log.collect.auto.d(capsuleContainer, capsuleView);
        this.j = new C0805n(capsuleContentView);
        this.k = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
        LinearInterpolator linearInterpolator = com.oplus.systemui.plugins.seedling.util.g.a;
        this.l = new C0793b(linearInterpolator, 200L, 0L);
        this.m = new C0793b(linearInterpolator, 200L, 0L);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        q qVarG;
        v vVarH;
        v vVarH2;
        Intrinsics.checkNotNullParameter(context, "context");
        CapsuleContainer capsuleContainer = this.d;
        int measuredWidth = capsuleContainer.getMeasuredWidth();
        int measuredHeight = capsuleContainer.getMeasuredHeight();
        CapsuleView capsuleView = this.e;
        int measuredWidth2 = capsuleView.getMeasuredWidth();
        int measuredHeight2 = capsuleView.getMeasuredHeight();
        boolean z = measuredWidth <= 0 || measuredHeight <= 0;
        boolean z2 = measuredWidth2 <= 0 || measuredHeight2 <= 0;
        if (z || z2 || capsuleView.getChildCount() <= 0) {
            com.oplus.systemui.plugins.common.util.o.B("Capsule", "CloseAnimatorFragment", AbstractC0517rj.k(com.heytap.log.a.n("getPlayAnimator failed!: containerWidth=", measuredWidth, measuredHeight, " containerHeight=", " capsuleWidth="), measuredWidth2, measuredHeight2, " capsuleHeight="), 8);
            return new ValueAnimator();
        }
        int dimensionPixelOffset = capsuleContainer.getResources().getDimensionPixelOffset(R.dimen.capsule_middle_state_width);
        boolean z3 = this.g;
        if (z3) {
            Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
            qVarG = new q(capsuleView.getAlpha(), capsuleView.getScaleX(), capsuleView.getTranslationX(), capsuleView.getTranslationY(), capsuleView.getLeft(), capsuleView.getTop(), capsuleView.getRight(), capsuleView.getBottom());
        } else {
            qVarG = com.heytap.log.core.bean.c.g((measuredWidth - measuredWidth2) / 2, (measuredHeight - measuredHeight2) / 2, (measuredWidth + measuredWidth2) / 2, (measuredHeight + measuredHeight2) / 2);
        }
        q qVar = qVarG;
        q qVarB = q.b(qVar, (measuredWidth - dimensionPixelOffset) / 2, 0, (measuredWidth + dimensionPixelOffset) / 2, 0, 175);
        C0793b c0793b = this.l;
        ValueAnimator valueAnimatorC = this.i.C(qVar, qVarB, c0793b);
        C0806o c0806oF = com.heytap.log.core.bean.c.f(0.0f, 0.0f, 0.0f, 0.0f, 31);
        c0806oF.c(this.f);
        float fD = (qVarB.d() * 1.0f) / measuredWidth2;
        float fD2 = (qVarB.d() - measuredWidth2) / 2.0f;
        float fC = (qVarB.c() - measuredHeight2) / 2.0f;
        Context context2 = capsuleView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ValueAnimator valueAnimatorC2 = this.j.c(c0806oF, new C0806o(0.0f, fD, fD2, fC, com.oplus.systemui.plugins.seedling.util.c.a(context2, 9.0f)), c0793b);
        if (z3) {
            vVarH = com.heytap.log.core.bean.c.h(7, 0.0f, 0.0f, 0.0f);
            vVarH.c(capsuleContainer.getLeftMoon());
        } else {
            vVarH = com.heytap.log.core.bean.c.h(4, capsuleContainer.getLeftMoon().getAlpha(), 0.0f, 0.0f);
        }
        v vVar = vVarH;
        v vVarH3 = com.heytap.log.core.bean.c.h(4, capsuleContainer.getLeftMoon().getAlpha(), (qVar.d() - qVarB.d()) / 2.0f, 0.0f);
        if (z3) {
            vVarH2 = com.heytap.log.core.bean.c.h(7, 0.0f, 0.0f, 0.0f);
            vVarH2.c(capsuleContainer.getRightMoon());
        } else {
            vVarH2 = com.heytap.log.core.bean.c.h(4, capsuleContainer.getRightMoon().getAlpha(), 0.0f, 0.0f);
        }
        ValueAnimator valueAnimatorB = this.k.B(vVar, vVarH3, vVarH2, com.heytap.log.core.bean.c.h(4, capsuleContainer.getRightMoon().getAlpha(), (qVarB.d() - qVar.d()) / 2.0f, 0.0f), this.m);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorC, valueAnimatorC2, valueAnimatorB);
        if (this.h) {
            animatorSet.addListener(new X(4, this));
        }
        return animatorSet;
    }
}
