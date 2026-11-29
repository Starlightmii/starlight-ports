package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final CapsuleContainer d;
    public final CapsuleView e;
    public final com.heytap.log.collect.auto.d f;
    public final C0805n g;
    public final com.heytap.log.collect.auto.d h;
    public final com.oplus.systemui.plugins.baseservice.common.d i;
    public final C0793b j;
    public final C0793b k;
    public final C0793b l;
    public final C0793b m;
    public final C0793b n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(CapsuleContainer capsuleContainer, CapsuleView capsuleView, View capsuleContentView) {
        super("ExpandAnimatorFragment");
        Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
        Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
        Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
        this.d = capsuleContainer;
        this.e = capsuleView;
        AbstractC0594uc.D(capsuleView);
        this.f = new com.heytap.log.collect.auto.d(capsuleContainer, capsuleView);
        this.g = new C0805n(capsuleContentView);
        this.h = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
        this.i = new com.oplus.systemui.plugins.baseservice.common.d(capsuleContainer.getMiniView());
        PathInterpolator pathInterpolator = com.oplus.systemui.plugins.seedling.util.g.c;
        this.j = new C0793b(pathInterpolator, 50L, 0L);
        this.k = new C0793b(pathInterpolator, 300L, 0L);
        this.l = new C0793b(pathInterpolator, 250L, 50L);
        this.m = new C0793b(pathInterpolator, 500L, 0L);
        this.n = new C0793b(com.oplus.systemui.plugins.seedling.util.g.b, 100L, 0L);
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
        boolean z2 = measuredWidth2 <= 0 || measuredHeight2 <= 0;
        if (z || z2 || capsuleView.getChildCount() <= 0) {
            com.oplus.systemui.plugins.common.util.o.B("Capsule", "ExpandAnimatorFragment", AbstractC0517rj.k(com.heytap.log.a.n("getPlayAnimator failed!: containerWidth=", measuredWidth, measuredHeight, " containerHeight=", " capsuleWidth="), measuredWidth2, measuredHeight2, " capsuleHeight="), 8);
            return new ValueAnimator();
        }
        Pair pairG = capsuleContainer.g(measuredHeight2);
        int iIntValue = ((Number) pairG.d()).intValue() - ((Number) pairG.c()).intValue();
        int i = measuredWidth / 2;
        q qVarG = com.heytap.log.core.bean.c.g(i, (((Number) pairG.d()).intValue() + ((Number) pairG.c()).intValue()) / 2, i, (((Number) pairG.d()).intValue() + ((Number) pairG.c()).intValue()) / 2);
        q qVarG2 = com.heytap.log.core.bean.c.g((measuredWidth - iIntValue) / 2, ((Number) pairG.c()).intValue(), (iIntValue + measuredWidth) / 2, ((Number) pairG.d()).intValue());
        C0793b c0793b = this.j;
        com.heytap.log.collect.auto.d dVar = this.f;
        ValueAnimator valueAnimatorC = dVar.C(qVarG, qVarG2, c0793b);
        C0806o c0806oF = com.heytap.log.core.bean.c.f(0.0f, 0.0f, 0.0f, 0.0f, 30);
        C0806o c0806oF2 = com.heytap.log.core.bean.c.f(0.0f, 0.0f, 0.0f, 0.0f, 30);
        C0805n c0805n = this.g;
        ValueAnimator valueAnimatorC2 = c0805n.c(c0806oF, c0806oF2, c0793b);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorC, valueAnimatorC2);
        int dimensionPixelOffset = capsuleView.getResources().getDimensionPixelOffset(R.dimen.capsule_appear_extra_expansion_width) + measuredWidth2;
        int i2 = (measuredHeight - measuredHeight2) / 2;
        int i3 = (measuredHeight + measuredHeight2) / 2;
        q qVarB = q.b(qVarG2, (measuredWidth - dimensionPixelOffset) / 2, i2, (dimensionPixelOffset + measuredWidth) / 2, i3, 15);
        C0793b c0793b2 = this.k;
        ValueAnimator valueAnimatorC3 = dVar.C(qVarG2, qVarB, c0793b2);
        float fD = (qVarG2.d() - measuredWidth2) / 2.0f;
        float fC = (qVarG2.c() - measuredHeight2) / 2.0f;
        Context context2 = capsuleView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C0806o c0806o = new C0806o(0.0f, 0.0f, fD, fC, com.oplus.systemui.plugins.seedling.util.c.a(context2, 9.0f));
        C0806o c0806o2 = new C0806o(1.0f, 1.1f, (qVarB.d() - measuredWidth2) / 2.0f, (qVarB.c() - measuredHeight2) / 2.0f, 0.0f);
        C0793b c0793b3 = this.l;
        AnimatorSet animatorSetB = c0805n.b(c0806o, c0806o2, c0793b2, kotlin.collections.a.J(new Pair("alpha", c0793b3), new Pair("blurRadius", c0793b3)));
        boolean z3 = capsuleContainer.getCapsuleViewNum() > 1;
        v vVar = new v(1.0f, capsuleContainer.getLeftMoon().getTranslationX(), capsuleContainer.getLeftMoon().getTranslationY());
        v vVar2 = new v(z3 ? 1.0f : 0.0f, (measuredWidth2 - qVarB.d()) / 2.0f, 0.0f);
        v vVar3 = new v(1.0f, capsuleContainer.getRightMoon().getTranslationX(), capsuleContainer.getLeftMoon().getTranslationY());
        v vVar4 = new v(z3 ? 1.0f : 0.0f, (qVarB.d() - measuredWidth2) / 2.0f, 0.0f);
        ValueAnimator valueAnimatorB = this.h.B(vVar, vVar2, vVar3, vVar4, this.k);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(valueAnimatorC3, animatorSetB, valueAnimatorB);
        q qVarB2 = q.b(qVarB, (measuredWidth - measuredWidth2) / 2, i2, (measuredWidth + measuredWidth2) / 2, i3, 15);
        C0793b c0793b4 = this.m;
        ValueAnimator valueAnimatorC4 = dVar.C(qVarB, qVarB2, c0793b4);
        ValueAnimator valueAnimatorC5 = c0805n.c(c0806o2, C0806o.b(c0806o2, (qVarB2.d() - measuredWidth2) / 2.0f, 25), c0793b4);
        ValueAnimator valueAnimatorB2 = this.h.B(vVar2, v.b(vVar2, (measuredWidth2 - qVarB2.d()) / 2.0f, 5), vVar4, v.b(vVar4, (qVarB2.d() - measuredWidth2) / 2.0f, 5), this.m);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(valueAnimatorC4, valueAnimatorC5, valueAnimatorB2);
        Pa pa = new Pa();
        pa.a = 1.0f;
        Pa pa2 = new Pa();
        pa2.a = 0.0f;
        ValueAnimator valueAnimatorE = this.i.E(pa, pa2, this.n);
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playSequentially(animatorSet, animatorSet2, animatorSet3);
        AnimatorSet animatorSet5 = new AnimatorSet();
        animatorSet5.playTogether(animatorSet4, valueAnimatorE);
        return animatorSet5;
    }
}
