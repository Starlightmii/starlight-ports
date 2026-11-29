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
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0801j extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final /* synthetic */ int d;
    public final CapsuleContainer e;
    public final CapsuleView f;
    public final com.heytap.log.collect.auto.d g;
    public final C0805n h;
    public final com.heytap.log.collect.auto.d i;
    public final C0793b j;
    public final C0793b k;
    public final C0793b l;
    public final C0793b m;
    public final C0793b n;
    public final Object o;
    public final Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0801j(CapsuleContainer capsuleContainer, CapsuleView capsuleView, View capsuleContentView, int i) {
        super("AppearWithOffsetAnimatorFragment");
        this.d = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
                Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
                Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
                super("ShrinkAnimatorFragment");
                this.e = capsuleContainer;
                this.f = capsuleView;
                this.o = capsuleContentView;
                AbstractC0594uc.D(capsuleView);
                this.g = new com.heytap.log.collect.auto.d(capsuleContainer, capsuleView);
                this.h = new C0805n(capsuleContentView);
                this.i = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
                this.p = new com.oplus.systemui.plugins.baseservice.common.d(capsuleContainer.getMiniView());
                PathInterpolator pathInterpolator = com.oplus.systemui.plugins.seedling.util.g.c;
                this.j = new C0793b(pathInterpolator, 300L, 0L);
                this.k = new C0793b(pathInterpolator, 50L, 0L);
                this.l = new C0793b(com.oplus.systemui.plugins.seedling.util.g.b, 100L, 250L);
                this.m = new C0793b(pathInterpolator, 300L, 0L);
                this.n = new C0793b(pathInterpolator, (long) ((300 * ((long) 2)) / 3.0f), 0L);
                break;
            default:
                Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
                Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
                Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
                this.e = capsuleContainer;
                this.f = capsuleView;
                AbstractC0594uc.D(capsuleView);
                this.g = new com.heytap.log.collect.auto.d(capsuleContainer, capsuleView);
                this.h = new C0805n(capsuleContentView);
                this.i = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
                PathInterpolator pathInterpolator2 = com.oplus.systemui.plugins.seedling.util.g.c;
                this.j = new C0793b(pathInterpolator2, 50L, 0L);
                this.k = new C0793b(com.oplus.systemui.plugins.seedling.util.g.h, 200L, 0L);
                PathInterpolator pathInterpolator3 = com.oplus.systemui.plugins.seedling.util.g.b;
                this.l = new C0793b(pathInterpolator3, 200L, 0L);
                this.m = new C0793b(com.oplus.systemui.plugins.seedling.util.g.i, 300L, 0L);
                this.n = new C0793b(pathInterpolator3, 300L, 0L);
                this.o = new C0793b(pathInterpolator2, 400L, 0L);
                this.p = new C0793b(pathInterpolator3, 400L, 0L);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        C0793b c0793b = this.k;
        Object obj = this.p;
        C0805n c0805n = this.h;
        C0793b c0793b2 = this.m;
        Object obj2 = this.o;
        com.heytap.log.collect.auto.d dVar = this.g;
        C0793b c0793b3 = this.j;
        CapsuleView capsuleView = this.f;
        CapsuleContainer capsuleContainer = this.e;
        switch (this.d) {
            case 0:
                Intrinsics.checkNotNullParameter(context, "context");
                int measuredWidth = capsuleContainer.getMeasuredWidth();
                int measuredHeight = capsuleContainer.getMeasuredHeight();
                int measuredWidth2 = capsuleView.getMeasuredWidth();
                int measuredHeight2 = capsuleView.getMeasuredHeight();
                boolean z = measuredWidth <= 0 || measuredHeight <= 0;
                boolean z2 = measuredWidth2 <= 0 || measuredHeight2 <= 0;
                if (z || z2 || capsuleView.getChildCount() <= 0) {
                    com.oplus.systemui.plugins.common.util.o.B("Capsule", "AppearWithOffsetAnimatorFragment", AbstractC0517rj.k(com.heytap.log.a.n("getPlayAnimator failed!: containerWidth=", measuredWidth, measuredHeight, " containerHeight=", " capsuleWidth="), measuredWidth2, measuredHeight2, " capsuleHeight="), 8);
                    return new ValueAnimator();
                }
                Pair pairG = capsuleContainer.g(measuredHeight2);
                int iIntValue = ((Number) pairG.d()).intValue() - ((Number) pairG.c()).intValue();
                int iIntValue2 = (((Number) pairG.d()).intValue() + ((Number) pairG.c()).intValue()) / 2;
                int i = measuredWidth / 2;
                q qVarG = com.heytap.log.core.bean.c.g(i, iIntValue2, i, iIntValue2);
                q qVarG2 = com.heytap.log.core.bean.c.g((measuredWidth - iIntValue) / 2, ((Number) pairG.c()).intValue(), (iIntValue + measuredWidth) / 2, ((Number) pairG.d()).intValue());
                ValueAnimator valueAnimatorC = dVar.C(qVarG, qVarG2, c0793b3);
                C0806o c0806oF = com.heytap.log.core.bean.c.f(0.0f, 0.0f, 0.0f, 0.0f, 30);
                ValueAnimator valueAnimatorC2 = c0805n.c(c0806oF, c0806oF, c0793b3);
                float f = measuredWidth2;
                v vVarH = com.heytap.log.core.bean.c.h(4, 0.0f, f / 2.0f, 0.0f);
                v vVarH2 = com.heytap.log.core.bean.c.h(4, 0.0f, (measuredWidth2 - qVarG2.d()) / 2.0f, 0.0f);
                v vVarH3 = com.heytap.log.core.bean.c.h(4, 0.0f, (-measuredWidth2) / 2.0f, 0.0f);
                v vVarH4 = com.heytap.log.core.bean.c.h(4, 0.0f, (qVarG2.d() - measuredWidth2) / 2.0f, 0.0f);
                ValueAnimator valueAnimatorB = this.i.B(vVarH, vVarH2, vVarH3, vVarH4, this.j);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorC, valueAnimatorC2, valueAnimatorB);
                int dimensionPixelOffset = capsuleView.getResources().getDimensionPixelOffset(R.dimen.capsule_middle_state_width);
                int i2 = (measuredHeight + measuredHeight2) / 2;
                q qVarB = q.b(qVarG2, (measuredWidth - dimensionPixelOffset) / 2, i2 - (capsuleView.getResources().getDimensionPixelOffset(R.dimen.capsule_appear_extra_expansion_height) + measuredHeight2), (dimensionPixelOffset + measuredWidth) / 2, i2, 15);
                ValueAnimator valueAnimatorC3 = dVar.C(qVarG2, qVarB, c0793b);
                ValueAnimator valueAnimatorC4 = c0805n.c(c0806oF, c0806oF, c0793b);
                v vVarB = v.b(vVarH2, (measuredWidth2 - qVarB.d()) / 2.0f, 4);
                v vVarB2 = v.b(vVarH4, (qVarB.d() - measuredWidth2) / 2.0f, 4);
                ValueAnimator valueAnimatorB2 = this.i.B(vVarH2, vVarB, vVarH4, vVarB2, this.l);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(valueAnimatorC3, valueAnimatorC4, valueAnimatorB2);
                int dimensionPixelOffset2 = capsuleView.getResources().getDimensionPixelOffset(R.dimen.capsule_appear_extra_expansion_width) + measuredWidth2;
                Resources resources = capsuleView.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                Intrinsics.checkNotNullParameter(resources, "<this>");
                q qVarB2 = q.b(qVarB, (measuredWidth - dimensionPixelOffset2) / 2, i2 - (resources.getDimensionPixelOffset(com.oplus.systemui.plugins.seedling.util.f.a ? R.dimen.capsule_appear_extra_reduce_height_for_dewdrop_screen : R.dimen.capsule_appear_extra_reduce_height) + measuredHeight2), (measuredWidth + dimensionPixelOffset2) / 2, i2, 15);
                ValueAnimator valueAnimatorC5 = dVar.C(qVarB, qVarB2, c0793b2);
                float fD = (qVarB.d() * 1.0f) / f;
                float fD2 = (qVarB.d() - measuredWidth2) / 2.0f;
                float fC = (qVarB.c() - measuredHeight2) / 2.0f;
                Context context2 = capsuleView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C0806o c0806o = new C0806o(0.0f, fD, fD2, fC, com.oplus.systemui.plugins.seedling.util.c.a(context2, 9.0f));
                C0806o c0806o2 = new C0806o(1.0f, (dimensionPixelOffset2 * 1.0f) / f, (qVarB2.d() - measuredWidth2) / 2.0f, (qVarB2.c() - measuredHeight2) / 2.0f, 0.0f);
                ValueAnimator valueAnimatorC6 = c0805n.c(c0806o, c0806o2, c0793b2);
                v vVarB3 = v.b(vVarB, (measuredWidth2 - qVarB2.d()) / 2.0f, 4);
                v vVarB4 = v.b(vVarB2, (qVarB2.d() - measuredWidth2) / 2.0f, 4);
                ValueAnimator valueAnimatorB3 = this.i.B(vVarB, vVarB3, vVarB2, vVarB4, this.n);
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playTogether(valueAnimatorC5, valueAnimatorC6, valueAnimatorB3);
                q qVarB3 = q.b(qVarB2, (measuredWidth - measuredWidth2) / 2, (measuredHeight - measuredHeight2) / 2, (measuredWidth + measuredWidth2) / 2, i2, 15);
                C0793b c0793b4 = (C0793b) obj2;
                ValueAnimator valueAnimatorC7 = dVar.C(qVarB2, qVarB3, c0793b4);
                ValueAnimator valueAnimatorC8 = c0805n.c(c0806o2, C0806o.b(c0806o2, 0.0f, 16), c0793b4);
                ValueAnimator valueAnimatorB4 = this.i.B(vVarB3, v.b(vVarB3, 0.0f, 4), vVarB4, v.b(vVarB4, 0.0f, 4), (C0793b) obj);
                AnimatorSet animatorSet4 = new AnimatorSet();
                animatorSet4.playTogether(valueAnimatorC7, valueAnimatorC8, valueAnimatorB4);
                AnimatorSet animatorSet5 = new AnimatorSet();
                animatorSet5.playSequentially(animatorSet, animatorSet2, animatorSet3, animatorSet4);
                return animatorSet5;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                int measuredWidth3 = capsuleContainer.getMeasuredWidth();
                int measuredHeight3 = capsuleContainer.getMeasuredHeight();
                int measuredWidth4 = capsuleView.getMeasuredWidth();
                int measuredHeight4 = capsuleView.getMeasuredHeight();
                boolean z3 = measuredWidth3 <= 0 || measuredHeight3 <= 0;
                boolean z4 = measuredWidth4 <= 0 || measuredHeight4 <= 0 || capsuleView.getChildCount() <= 0;
                if (z3 || z4) {
                    com.oplus.systemui.plugins.common.util.o.B("Capsule", "ShrinkAnimatorFragment", AbstractC0517rj.k(com.heytap.log.a.n("getPlayAnimator failed!: containerWidth=", measuredWidth3, measuredHeight3, " containerHeight=", " capsuleWidth="), measuredWidth4, measuredHeight4, " capsuleHeight="), 8);
                    return new ValueAnimator();
                }
                Pair pairG2 = capsuleContainer.g(measuredHeight4);
                int iIntValue3 = ((Number) pairG2.d()).intValue() - ((Number) pairG2.c()).intValue();
                q qVarE = com.heytap.log.core.bean.c.e(capsuleView);
                q qVarG3 = com.heytap.log.core.bean.c.g((measuredWidth3 - iIntValue3) / 2, ((Number) pairG2.c()).intValue(), (measuredWidth3 + iIntValue3) / 2, ((Number) pairG2.d()).intValue());
                ValueAnimator valueAnimatorC9 = dVar.C(qVarE, qVarG3, c0793b3);
                C0806o c0806oF2 = com.heytap.log.core.bean.c.f(0.0f, 0.0f, 0.0f, 0.0f, 31);
                c0806oF2.c((View) obj2);
                float fD3 = (qVarG3.d() - measuredWidth4) / 2.0f;
                float fC2 = (qVarG3.c() - measuredHeight4) / 2.0f;
                Context context3 = capsuleView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C0806o c0806o3 = new C0806o(0.0f, 0.1f, fD3, fC2, com.oplus.systemui.plugins.seedling.util.c.a(context3, 9.0f));
                C0793b c0793b5 = this.n;
                AnimatorSet animatorSetB = c0805n.b(c0806oF2, c0806o3, c0793b2, kotlin.collections.a.J(new Pair("alpha", c0793b5), new Pair("scale", c0793b2), new Pair("blurRadius", c0793b5)));
                boolean z5 = capsuleContainer.getCapsuleViewNum() > 1;
                ValueAnimator valueAnimatorB5 = this.i.B(new v(z5 ? 1.0f : 0.0f, 0.0f, 0.0f), new v(1.0f, (measuredWidth4 - qVarG3.d()) / 2.0f, capsuleContainer.getMoonTransitionY()), new v(z5 ? 1.0f : 0.0f, 0.0f, 0.0f), new v(1.0f, (qVarG3.d() - measuredWidth4) / 2.0f, capsuleContainer.getMoonTransitionY()), this.j);
                Pa pa = new Pa();
                pa.a = 0.0f;
                Pa pa2 = new Pa();
                pa2.a = 1.0f;
                ValueAnimator valueAnimatorE = ((com.oplus.systemui.plugins.baseservice.common.d) obj).E(pa, pa2, this.l);
                AnimatorSet animatorSet6 = new AnimatorSet();
                animatorSet6.playTogether(valueAnimatorC9, animatorSetB, valueAnimatorB5, valueAnimatorE);
                int iIntValue4 = (((Number) pairG2.d()).intValue() + ((Number) pairG2.c()).intValue()) / 2;
                int i3 = measuredWidth3 / 2;
                ValueAnimator valueAnimatorC10 = dVar.C(qVarG3, com.heytap.log.core.bean.c.g(i3, iIntValue4, i3, iIntValue4), c0793b);
                AnimatorSet animatorSet7 = new AnimatorSet();
                animatorSet7.playSequentially(animatorSet6, valueAnimatorC10);
                return animatorSet7;
        }
    }
}
