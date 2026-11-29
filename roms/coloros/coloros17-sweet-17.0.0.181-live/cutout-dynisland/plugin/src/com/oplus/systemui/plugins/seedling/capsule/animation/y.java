package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final CapsuleContainer d;
    public final CapsuleView e;
    public final View f;
    public final com.heytap.log.collect.auto.d g;
    public final C0805n h;
    public final com.heytap.log.collect.auto.d i;
    public final C0793b j;
    public final C0793b k;
    public final C0793b l;
    public final C0793b m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(CapsuleContainer capsuleContainer, CapsuleView capsuleView, View capsuleContentView, long j) {
        super("DisappearAnimatorFragment");
        Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
        Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
        Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
        this.d = capsuleContainer;
        this.e = capsuleView;
        this.f = capsuleContentView;
        AbstractC0594uc.D(capsuleView);
        this.g = new com.heytap.log.collect.auto.d(capsuleContainer, capsuleView);
        this.h = new C0805n(capsuleContentView);
        this.i = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
        LinearInterpolator linearInterpolator = com.oplus.systemui.plugins.seedling.util.g.a;
        this.j = new C0793b(linearInterpolator, j, 0L);
        this.k = new C0793b(linearInterpolator, 50L, 0L);
        this.l = new C0793b(linearInterpolator, j, 0L);
        this.m = new C0793b(linearInterpolator, (long) ((j * ((long) 2)) / 3.0f), 0L);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CapsuleContainer capsuleContainer = this.d;
        int measuredWidth = capsuleContainer.getMeasuredWidth();
        int measuredHeight = capsuleContainer.getMeasuredHeight();
        CapsuleView capsuleView = this.e;
        int measuredWidth2 = capsuleView.getMeasuredWidth();
        int measuredHeight2 = capsuleView.getMeasuredHeight();
        boolean z = measuredWidth <= 0 || measuredHeight <= 0;
        boolean z2 = measuredWidth2 <= 0 || measuredHeight2 <= 0 || capsuleView.getChildCount() <= 0;
        if (z || z2) {
            com.oplus.systemui.plugins.common.util.o.B("Capsule", "DisappearAnimatorFragment", AbstractC0517rj.k(com.heytap.log.a.n("getPlayAnimator failed!: containerWidth=", measuredWidth, measuredHeight, " containerHeight=", " capsuleWidth="), measuredWidth2, measuredHeight2, " capsuleHeight="), 8);
            return new ValueAnimator();
        }
        Pair pairG = capsuleContainer.g(measuredHeight2);
        int iIntValue = ((Number) pairG.d()).intValue() - ((Number) pairG.c()).intValue();
        q qVarE = com.heytap.log.core.bean.c.e(capsuleView);
        q qVarG = com.heytap.log.core.bean.c.g((measuredWidth - iIntValue) / 2, ((Number) pairG.c()).intValue(), (iIntValue + measuredWidth) / 2, ((Number) pairG.d()).intValue());
        C0793b c0793b = this.j;
        com.heytap.log.collect.auto.d dVar = this.g;
        ValueAnimator valueAnimatorC = dVar.C(qVarE, qVarG, c0793b);
        C0806o c0806oF = com.heytap.log.core.bean.c.f(0.0f, 0.0f, 0.0f, 0.0f, 31);
        c0806oF.c(this.f);
        float fD = (qVarG.d() - measuredWidth2) / 2.0f;
        float fC = (qVarG.c() - measuredHeight2) / 2.0f;
        Context context2 = capsuleView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C0806o c0806o = new C0806o(0.0f, 0.1f, fD, fC, com.oplus.systemui.plugins.seedling.util.c.a(context2, 9.0f));
        C0793b c0793b2 = this.m;
        Pair pair = new Pair("alpha", c0793b2);
        C0793b c0793b3 = this.l;
        AnimatorSet animatorSetB = this.h.b(c0806oF, c0806o, c0793b3, kotlin.collections.a.J(pair, new Pair("scale", c0793b3), new Pair("blurRadius", c0793b2)));
        boolean z3 = capsuleContainer.getCapsuleViewNum() > 1;
        ValueAnimator valueAnimatorB = this.i.B(com.heytap.log.core.bean.c.h(4, z3 ? 1.0f : 0.0f, 0.0f, 0.0f), com.heytap.log.core.bean.c.h(4, 0.0f, (measuredWidth2 - qVarG.d()) / 2.0f, 0.0f), com.heytap.log.core.bean.c.h(4, z3 ? 1.0f : 0.0f, 0.0f, 0.0f), com.heytap.log.core.bean.c.h(4, 0.0f, (qVarG.d() - measuredWidth2) / 2.0f, 0.0f), this.j);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorC, animatorSetB, valueAnimatorB);
        int iIntValue2 = (((Number) pairG.d()).intValue() + ((Number) pairG.c()).intValue()) / 2;
        int i = measuredWidth / 2;
        ValueAnimator valueAnimatorC2 = dVar.C(qVarG, com.heytap.log.core.bean.c.g(i, iIntValue2, i, iIntValue2), this.k);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(animatorSet, valueAnimatorC2);
        return animatorSet2;
    }
}
