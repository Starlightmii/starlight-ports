package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0802k extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final CapsuleContainer d;
    public final CapsuleView e;
    public final com.heytap.log.collect.auto.d f;
    public final C0805n g;
    public final com.heytap.log.collect.auto.d h;
    public final C0793b i;
    public final C0793b j;
    public final C0793b k;
    public final C0793b l;
    public final C0793b m;
    public final C0793b n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0802k(CapsuleContainer capsuleContainer, CapsuleView capsuleView, View capsuleContentView) {
        super("AppearWithOffsetByInterruptAnimatorFragment");
        Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
        Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
        Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
        this.d = capsuleContainer;
        this.e = capsuleView;
        AbstractC0594uc.D(capsuleView);
        this.f = new com.heytap.log.collect.auto.d(capsuleContainer, capsuleView);
        this.g = new C0805n(capsuleContentView);
        this.h = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
        this.i = new C0793b(com.oplus.systemui.plugins.seedling.util.g.h, 200L, 0L);
        PathInterpolator pathInterpolator = com.oplus.systemui.plugins.seedling.util.g.b;
        this.j = new C0793b(pathInterpolator, 200L, 0L);
        this.k = new C0793b(com.oplus.systemui.plugins.seedling.util.g.i, 300L, 0L);
        this.l = new C0793b(pathInterpolator, 300L, 0L);
        this.m = new C0793b(com.oplus.systemui.plugins.seedling.util.g.c, 400L, 0L);
        this.n = new C0793b(pathInterpolator, 400L, 0L);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        q qVar;
        AnimatorSet animatorSet;
        v vVar;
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
            com.oplus.systemui.plugins.common.util.o.B("Capsule", "AppearWithOffsetByInterruptAnimatorFragment", AbstractC0517rj.k(com.heytap.log.a.n("getPlayAnimator failed!: containerWidth=", measuredWidth, measuredHeight, " containerHeight=", " capsuleWidth="), measuredWidth2, measuredHeight2, " capsuleHeight="), 8);
            return new ValueAnimator();
        }
        Pair pairG = capsuleContainer.g(measuredHeight2);
        int iIntValue = ((Number) pairG.d()).intValue() - ((Number) pairG.c()).intValue();
        ((Number) pairG.c()).intValue();
        ((Number) pairG.d()).intValue();
        q qVarE = com.heytap.log.core.bean.c.e(capsuleView);
        q qVarG = com.heytap.log.core.bean.c.g((measuredWidth - iIntValue) / 2, ((Number) pairG.c()).intValue(), (iIntValue + measuredWidth) / 2, ((Number) pairG.d()).intValue());
        C0806o c0806oF = com.heytap.log.core.bean.c.f(0.0f, 0.0f, 0.0f, 0.0f, 30);
        float f = measuredWidth2;
        v vVarH = com.heytap.log.core.bean.c.h(4, 0.0f, (measuredWidth2 - qVarG.d()) / 2.0f, 0.0f);
        v vVarH2 = com.heytap.log.core.bean.c.h(4, 0.0f, (qVarG.d() - measuredWidth2) / 2.0f, 0.0f);
        int dimensionPixelOffset = capsuleView.getResources().getDimensionPixelOffset(R.dimen.capsule_middle_state_width);
        int i = (measuredHeight + measuredHeight2) / 2;
        q qVarB = q.b(qVarG, (measuredWidth - dimensionPixelOffset) / 2, i - (capsuleView.getResources().getDimensionPixelOffset(R.dimen.capsule_appear_extra_expansion_height) + measuredHeight2), (dimensionPixelOffset + measuredWidth) / 2, i, 15);
        int dimensionPixelOffset2 = capsuleView.getResources().getDimensionPixelOffset(R.dimen.capsule_middle_state_width);
        int iD = qVarE.d();
        C0805n c0805n = this.g;
        com.heytap.log.collect.auto.d dVar = this.f;
        if (iD < dimensionPixelOffset2) {
            C0793b c0793b = this.i;
            ValueAnimator valueAnimatorC = dVar.C(qVarE, qVarB, c0793b);
            ValueAnimator valueAnimatorC2 = c0805n.c(c0806oF, c0806oF, c0793b);
            v vVarB = v.b(vVarH, (measuredWidth2 - qVarB.d()) / 2.0f, 4);
            v vVarB2 = v.b(vVarH2, (qVarB.d() - measuredWidth2) / 2.0f, 4);
            ValueAnimator valueAnimatorB = this.h.B(vVarH, vVarB, vVarH2, vVarB2, this.j);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(valueAnimatorC, valueAnimatorC2, valueAnimatorB);
            qVar = qVarB;
            qVarE = q.b(qVar, 0, 0, 0, 0, 255);
            animatorSet = animatorSet2;
            vVarH = vVarB;
            vVar = vVarB2;
        } else {
            qVar = qVarB;
            animatorSet = null;
            vVar = vVarH2;
        }
        int dimensionPixelOffset3 = capsuleView.getResources().getDimensionPixelOffset(R.dimen.capsule_appear_extra_expansion_width) + measuredWidth2;
        Resources resources = capsuleView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        Intrinsics.checkNotNullParameter(resources, "<this>");
        q qVarB2 = q.b(qVar, (measuredWidth - dimensionPixelOffset3) / 2, i - (resources.getDimensionPixelOffset(com.oplus.systemui.plugins.seedling.util.f.a ? R.dimen.capsule_appear_extra_reduce_height_for_dewdrop_screen : R.dimen.capsule_appear_extra_reduce_height) + measuredHeight2), (measuredWidth + dimensionPixelOffset3) / 2, i, 15);
        C0793b c0793b2 = this.k;
        ValueAnimator valueAnimatorC3 = dVar.C(qVarE, qVarB2, c0793b2);
        AnimatorSet animatorSet3 = animatorSet;
        float fD = (qVarE.d() * 1.0f) / f;
        float fD2 = (qVarE.d() - measuredWidth2) / 2.0f;
        float fC = (qVarE.c() - measuredHeight2) / 2.0f;
        Context context2 = capsuleView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C0806o c0806o = new C0806o(0.0f, fD, fD2, fC, com.oplus.systemui.plugins.seedling.util.c.a(context2, 9.0f));
        C0806o c0806o2 = new C0806o(1.0f, (dimensionPixelOffset3 * 1.0f) / f, (qVarB2.d() - measuredWidth2) / 2.0f, (qVarB2.c() - measuredHeight2) / 2.0f, 0.0f);
        ValueAnimator valueAnimatorC4 = c0805n.c(c0806o, c0806o2, c0793b2);
        v vVarB3 = v.b(vVarH, (measuredWidth2 - qVarB2.d()) / 2.0f, 4);
        v vVarB4 = v.b(vVar, (qVarB2.d() - measuredWidth2) / 2.0f, 4);
        ValueAnimator valueAnimatorB2 = this.h.B(vVarH, vVarB3, vVar, vVarB4, this.l);
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playTogether(valueAnimatorC3, valueAnimatorC4, valueAnimatorB2);
        q qVarB3 = q.b(qVarB2, (measuredWidth - measuredWidth2) / 2, (measuredHeight - measuredHeight2) / 2, (measuredWidth + measuredWidth2) / 2, i, 15);
        C0793b c0793b3 = this.m;
        ValueAnimator valueAnimatorC5 = dVar.C(qVarB2, qVarB3, c0793b3);
        ValueAnimator valueAnimatorC6 = c0805n.c(c0806o2, C0806o.b(c0806o2, 0.0f, 16), c0793b3);
        ValueAnimator valueAnimatorB3 = this.h.B(vVarB3, v.b(vVarB3, 0.0f, 4), vVarB4, v.b(vVarB4, 0.0f, 4), this.n);
        AnimatorSet animatorSet5 = new AnimatorSet();
        animatorSet5.playTogether(valueAnimatorC5, valueAnimatorC6, valueAnimatorB3);
        if (animatorSet3 == null) {
            AnimatorSet animatorSet6 = new AnimatorSet();
            animatorSet6.playSequentially(animatorSet4, animatorSet5);
            return animatorSet6;
        }
        AnimatorSet animatorSet7 = new AnimatorSet();
        animatorSet7.playSequentially(animatorSet3, animatorSet4, animatorSet5);
        return animatorSet7;
    }
}
