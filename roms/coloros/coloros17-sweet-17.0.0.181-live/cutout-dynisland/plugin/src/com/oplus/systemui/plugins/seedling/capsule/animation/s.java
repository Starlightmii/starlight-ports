package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final /* synthetic */ int d;
    public final CapsuleContainer e;
    public final CapsuleView f;
    public final Object g;
    public final com.heytap.log.collect.auto.d h;
    public final C0805n i;
    public final com.heytap.log.collect.auto.d j;
    public final C0793b k;
    public final C0793b l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(CapsuleContainer capsuleContainer, CapsuleView capsuleView, View capsuleContentView, long j) {
        super("DisappearByInterruptAnimatorFragment");
        this.d = 1;
        Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
        Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
        Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
        this.e = capsuleContainer;
        this.f = capsuleView;
        this.g = capsuleContentView;
        AbstractC0594uc.D(capsuleView);
        this.h = new com.heytap.log.collect.auto.d(capsuleContainer, capsuleView);
        this.i = new C0805n(capsuleContentView);
        this.j = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
        LinearInterpolator linearInterpolator = com.oplus.systemui.plugins.seedling.util.g.a;
        this.k = new C0793b(linearInterpolator, j, 0L);
        this.l = new C0793b(linearInterpolator, 50L, 0L);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        C0793b c0793b = this.l;
        C0805n c0805n = this.i;
        com.heytap.log.collect.auto.d dVar = this.h;
        C0793b c0793b2 = this.k;
        CapsuleView capsuleView = this.f;
        CapsuleContainer capsuleContainer = this.e;
        Object obj = this.g;
        int i = this.d;
        Intrinsics.checkNotNullParameter(context, "context");
        switch (i) {
            case 0:
                int measuredWidth = capsuleContainer.getMeasuredWidth();
                int measuredHeight = capsuleContainer.getMeasuredHeight();
                int measuredWidth2 = capsuleView.getMeasuredWidth();
                int measuredHeight2 = capsuleView.getMeasuredHeight();
                boolean z = measuredWidth <= 0 || measuredHeight <= 0;
                boolean z2 = measuredWidth2 <= 0 || measuredHeight2 <= 0;
                if (z || z2) {
                    com.oplus.systemui.plugins.common.util.o.B("Capsule", "CloseWithOffsetAnimatorFragment", AbstractC0517rj.k(com.heytap.log.a.n("getPlayAnimator failed!: containerWidth=", measuredWidth, measuredHeight, " containerHeight=", " capsuleWidth="), measuredWidth2, measuredHeight2, " capsuleHeight="), 8);
                    return new ValueAnimator();
                }
                int dimensionPixelOffset = capsuleContainer.getResources().getDimensionPixelOffset(R.dimen.capsule_middle_state_width);
                int i2 = (measuredHeight - measuredHeight2) / 2;
                int i3 = (measuredHeight + measuredHeight2) / 2;
                q qVarG = com.heytap.log.core.bean.c.g((measuredWidth - measuredWidth2) / 2, i2, (measuredWidth + measuredWidth2) / 2, i3);
                q qVarB = q.b(qVarG, (measuredWidth - dimensionPixelOffset) / 2, i2, (measuredWidth + dimensionPixelOffset) / 2, i3, 15);
                ValueAnimator valueAnimatorC = dVar.C(qVarG, qVarB, c0793b2);
                C0806o c0806oF = com.heytap.log.core.bean.c.f(0.0f, 0.0f, 0.0f, 0.0f, 31);
                c0806oF.c((View) obj);
                Context context2 = capsuleView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ValueAnimator valueAnimatorC2 = c0805n.c(c0806oF, new C0806o(0.0f, (dimensionPixelOffset * 1.0f) / measuredWidth2, (dimensionPixelOffset - measuredWidth2) / 2.0f, 0 / 2.0f, com.oplus.systemui.plugins.seedling.util.c.a(context2, 9.0f)), c0793b2);
                ValueAnimator valueAnimatorB = this.j.B(com.heytap.log.core.bean.c.h(4, capsuleContainer.getLeftMoon().getAlpha(), 0.0f, 0.0f), com.heytap.log.core.bean.c.h(4, capsuleContainer.getLeftMoon().getAlpha(), (qVarG.d() - qVarB.d()) / 2.0f, 0.0f), com.heytap.log.core.bean.c.h(4, capsuleContainer.getRightMoon().getAlpha(), 0.0f, 0.0f), com.heytap.log.core.bean.c.h(4, capsuleContainer.getRightMoon().getAlpha(), (qVarB.d() - qVarG.d()) / 2.0f, 0.0f), this.l);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorC, valueAnimatorC2, valueAnimatorB);
                animatorSet.addListener(new X(5, this));
                return animatorSet;
            case 1:
                int measuredWidth3 = capsuleContainer.getMeasuredWidth();
                int measuredHeight3 = capsuleContainer.getMeasuredHeight();
                int measuredWidth4 = capsuleView.getMeasuredWidth();
                int measuredHeight4 = capsuleView.getMeasuredHeight();
                boolean z3 = measuredWidth3 <= 0 || measuredHeight3 <= 0;
                boolean z4 = measuredWidth4 <= 0 || measuredHeight4 <= 0;
                if (z3 || z4 || capsuleView.getChildCount() <= 0) {
                    com.oplus.systemui.plugins.common.util.o.B("Capsule", "DisappearByInterruptAnimatorFragment", AbstractC0517rj.k(com.heytap.log.a.n("getPlayAnimator failed!: containerWidth=", measuredWidth3, measuredHeight3, " containerHeight=", " capsuleWidth="), measuredWidth4, measuredHeight4, " capsuleHeight="), 8);
                    return new ValueAnimator();
                }
                ArrayList arrayList = new ArrayList();
                q qVarE = com.heytap.log.core.bean.c.e(capsuleView);
                if (qVarE.d() > capsuleView.getResources().getDimensionPixelOffset(R.dimen.capsule_appear_init_width_height)) {
                    Pair pairG = capsuleContainer.g(measuredHeight4);
                    int iIntValue = ((Number) pairG.d()).intValue() - ((Number) pairG.c()).intValue();
                    q qVarG2 = com.heytap.log.core.bean.c.g((measuredWidth3 - iIntValue) / 2, ((Number) pairG.c()).intValue(), (iIntValue + measuredWidth3) / 2, ((Number) pairG.d()).intValue());
                    ValueAnimator valueAnimatorC3 = dVar.C(qVarE, qVarG2, c0793b2);
                    C0806o c0806oF2 = com.heytap.log.core.bean.c.f(0.0f, 0.0f, 0.0f, 0.0f, 31);
                    c0806oF2.c((View) obj);
                    float f = measuredWidth4;
                    c0806oF2.b = (qVarE.d() * 1.0f) / f;
                    c0806oF2.c = (qVarE.d() - measuredWidth4) / 2.0f;
                    c0806oF2.d = (qVarE.c() - measuredHeight4) / 2.0f;
                    ValueAnimator valueAnimatorC4 = c0805n.c(c0806oF2, com.heytap.log.core.bean.c.f(0.0f, (qVarG2.d() * 1.0f) / f, (qVarG2.d() - measuredWidth4) / 2.0f, (qVarG2.c() - measuredHeight4) / 2.0f, 16), c0793b2);
                    v vVarH = com.heytap.log.core.bean.c.h(7, 0.0f, 0.0f, 0.0f);
                    vVarH.c(capsuleContainer.getLeftMoon());
                    v vVar = new v(0.0f, (measuredWidth4 - qVarG2.d()) / 2.0f, 0.0f);
                    v vVarH2 = com.heytap.log.core.bean.c.h(7, 0.0f, 0.0f, 0.0f);
                    vVarH2.c(capsuleContainer.getRightMoon());
                    ValueAnimator valueAnimatorB2 = this.j.B(vVarH, vVar, vVarH2, new v(0.0f, (qVarG2.d() - measuredWidth4) / 2.0f, 0.0f), this.k);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(valueAnimatorC3, valueAnimatorC4, valueAnimatorB2);
                    arrayList.add(animatorSet2);
                    qVarE = qVarG2;
                }
                Pair pairG2 = capsuleContainer.g(measuredHeight4);
                int iIntValue2 = (((Number) pairG2.d()).intValue() + ((Number) pairG2.c()).intValue()) / 2;
                int i4 = measuredWidth3 / 2;
                arrayList.add(dVar.C(qVarE, com.heytap.log.core.bean.c.g(i4, iIntValue2, i4, iIntValue2), c0793b));
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playSequentially(arrayList);
                return animatorSet3;
            default:
                int measuredWidth5 = capsuleContainer.getMeasuredWidth();
                int measuredHeight5 = capsuleContainer.getMeasuredHeight();
                int measuredWidth6 = capsuleView.getMeasuredWidth();
                int measuredHeight6 = capsuleView.getMeasuredHeight();
                boolean z5 = measuredWidth5 <= 0 || measuredHeight5 <= 0;
                boolean z6 = measuredWidth6 <= 0 || measuredHeight6 <= 0;
                if (z5 || z6 || capsuleView.getChildCount() <= 0) {
                    return new ValueAnimator();
                }
                int dimensionPixelOffset2 = capsuleView.getResources().getDimensionPixelOffset(R.dimen.capsule_appear_extra_expansion_width) + measuredWidth6;
                Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
                q qVar = new q(capsuleView.getAlpha(), capsuleView.getScaleX(), capsuleView.getTranslationX(), capsuleView.getTranslationY(), capsuleView.getLeft(), capsuleView.getTop(), capsuleView.getRight(), capsuleView.getBottom());
                int i5 = (measuredHeight5 - measuredHeight6) / 2;
                int i6 = (measuredHeight5 + measuredHeight6) / 2;
                q qVarB2 = q.b(qVar, (measuredWidth5 - dimensionPixelOffset2) / 2, i5, (dimensionPixelOffset2 + measuredWidth5) / 2, i6, 15);
                ValueAnimator valueAnimatorC5 = dVar.C(qVar, qVarB2, c0793b2);
                float fD = (qVar.d() - measuredWidth6) / 2.0f;
                float fC = (qVar.c() - measuredHeight6) / 2.0f;
                Context context3 = capsuleView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C0806o c0806o = new C0806o(0.0f, 0.0f, fD, fC, com.oplus.systemui.plugins.seedling.util.c.a(context3, 9.0f));
                C0806o c0806o2 = new C0806o(1.0f, 1.1f, (qVarB2.d() - measuredWidth6) / 2.0f, (qVarB2.c() - measuredHeight6) / 2.0f, 0.0f);
                AnimatorSet animatorSetB = c0805n.b(c0806o, c0806o2, c0793b2, kotlin.collections.a.J(new Pair("alpha", c0793b), new Pair("blurRadius", c0793b)));
                boolean z7 = capsuleContainer.getCapsuleViewNum() > 1;
                v vVarH3 = com.heytap.log.core.bean.c.h(4, 0.0f, (measuredWidth6 - qVar.d()) / 2.0f, 0.0f);
                v vVarH4 = com.heytap.log.core.bean.c.h(4, z7 ? 1.0f : 0.0f, (measuredWidth6 - qVarB2.d()) / 2.0f, 0.0f);
                v vVarH5 = com.heytap.log.core.bean.c.h(4, 0.0f, (qVar.d() - measuredWidth6) / 2.0f, 0.0f);
                v vVarH6 = com.heytap.log.core.bean.c.h(4, z7 ? 1.0f : 0.0f, (qVarB2.d() - measuredWidth6) / 2.0f, 0.0f);
                ValueAnimator valueAnimatorB3 = this.j.B(vVarH3, vVarH4, vVarH5, vVarH6, this.k);
                AnimatorSet animatorSet4 = new AnimatorSet();
                animatorSet4.playTogether(valueAnimatorC5, animatorSetB, valueAnimatorB3);
                q qVarB3 = q.b(qVarB2, (measuredWidth5 - measuredWidth6) / 2, i5, (measuredWidth5 + measuredWidth6) / 2, i6, 15);
                C0793b c0793b3 = (C0793b) obj;
                ValueAnimator valueAnimatorC6 = dVar.C(qVarB2, qVarB3, c0793b3);
                ValueAnimator valueAnimatorC7 = c0805n.c(c0806o2, C0806o.b(c0806o2, (qVarB3.d() - measuredWidth6) / 2.0f, 25), c0793b3);
                ValueAnimator valueAnimatorB4 = this.j.B(vVarH4, v.b(vVarH4, (measuredWidth6 - qVarB3.d()) / 2.0f, 5), vVarH6, v.b(vVarH6, (qVarB3.d() - measuredWidth6) / 2.0f, 5), (C0793b) obj);
                AnimatorSet animatorSet5 = new AnimatorSet();
                animatorSet5.playTogether(valueAnimatorC6, valueAnimatorC7, valueAnimatorB4);
                AnimatorSet animatorSet6 = new AnimatorSet();
                animatorSet6.playSequentially(animatorSet4, animatorSet5);
                return animatorSet6;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(CapsuleContainer capsuleContainer, CapsuleView capsuleView, View capsuleContentView, int i) {
        super("CloseWithOffsetAnimatorFragment");
        this.d = i;
        switch (i) {
            case 2:
                Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
                Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
                Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
                super("AppearByInterruptAnimatorFragment");
                this.e = capsuleContainer;
                this.f = capsuleView;
                AbstractC0594uc.D(capsuleView);
                this.h = new com.heytap.log.collect.auto.d(capsuleContainer, capsuleView);
                this.i = new C0805n(capsuleContentView);
                this.j = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
                PathInterpolator pathInterpolator = com.oplus.systemui.plugins.seedling.util.g.c;
                this.k = new C0793b(pathInterpolator, 300L, 0L);
                this.l = new C0793b(pathInterpolator, 250L, 50L);
                this.g = new C0793b(pathInterpolator, 500L, 0L);
                break;
            default:
                Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
                Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
                Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
                this.e = capsuleContainer;
                this.f = capsuleView;
                this.g = capsuleContentView;
                AbstractC0594uc.D(capsuleView);
                this.h = new com.heytap.log.collect.auto.d(capsuleContainer, capsuleView);
                this.i = new C0805n(capsuleContentView);
                this.j = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
                LinearInterpolator linearInterpolator = com.oplus.systemui.plugins.seedling.util.g.a;
                this.k = new C0793b(linearInterpolator, 200L, 50L);
                this.l = new C0793b(linearInterpolator, 200L, 50L);
                break;
        }
    }
}
