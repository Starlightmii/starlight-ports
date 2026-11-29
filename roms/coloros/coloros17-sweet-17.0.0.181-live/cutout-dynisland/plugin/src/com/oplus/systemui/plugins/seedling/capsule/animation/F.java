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
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class F extends com.oplus.systemui.plugins.seedling.engine.animatorengine.a {
    public final /* synthetic */ int d;
    public final CapsuleContainer e;
    public final CapsuleView f;
    public final int g;
    public final boolean h;
    public final com.heytap.log.collect.auto.d i;
    public final C0805n j;
    public final com.heytap.log.collect.auto.d k;
    public final C0793b l;
    public final C0793b m;
    public final C0793b n;
    public final C0793b o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(CapsuleContainer capsuleContainer, CapsuleView capsuleView, View capsuleContentView, int i, boolean z, int i2) {
        super("OpenAnimatorFragment");
        this.d = i2;
        Intrinsics.checkNotNullParameter(capsuleContainer, "capsuleContainer");
        Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
        Intrinsics.checkNotNullParameter(capsuleContentView, "capsuleContentView");
        switch (i2) {
            case 1:
                super("OpenWithOffsetAnimatorFragment");
                this.e = capsuleContainer;
                this.f = capsuleView;
                this.g = i;
                this.h = z;
                AbstractC0594uc.D(capsuleView);
                this.i = new com.heytap.log.collect.auto.d(capsuleContainer, capsuleView);
                this.j = new C0805n(capsuleContentView);
                this.k = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
                this.l = new C0793b(com.oplus.systemui.plugins.seedling.util.g.f, 200L, 0L);
                PathInterpolator pathInterpolator = com.oplus.systemui.plugins.seedling.util.g.b;
                this.m = new C0793b(pathInterpolator, 200L, 0L);
                this.n = new C0793b(com.oplus.systemui.plugins.seedling.util.g.g, 500L, 0L);
                this.o = new C0793b(pathInterpolator, 500L, 0L);
                break;
            default:
                this.e = capsuleContainer;
                this.f = capsuleView;
                this.g = i;
                this.h = z;
                AbstractC0594uc.D(capsuleView);
                this.i = new com.heytap.log.collect.auto.d(capsuleContainer, capsuleView);
                this.j = new C0805n(capsuleContentView);
                this.k = new com.heytap.log.collect.auto.d(capsuleContainer.getLeftMoon(), capsuleContainer.getRightMoon());
                PathInterpolator pathInterpolator2 = com.oplus.systemui.plugins.seedling.util.g.c;
                this.l = new C0793b(pathInterpolator2, 200L, 0L);
                PathInterpolator pathInterpolator3 = com.oplus.systemui.plugins.seedling.util.g.b;
                this.m = new C0793b(pathInterpolator3, 200L, 0L);
                this.n = new C0793b(pathInterpolator2, 500L, 0L);
                this.o = new C0793b(pathInterpolator3, 500L, 0L);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.animatorengine.k
    public final Animator g(com.oplus.systemui.plugins.seedling.engine.animatorengine.o context) {
        C0793b c0793b = this.n;
        boolean z = this.h;
        int i = this.g;
        C0805n c0805n = this.j;
        com.heytap.log.collect.auto.d dVar = this.i;
        C0793b c0793b2 = this.l;
        CapsuleView capsuleView = this.f;
        CapsuleContainer capsuleContainer = this.e;
        switch (this.d) {
            case 0:
                Intrinsics.checkNotNullParameter(context, "context");
                int measuredWidth = capsuleContainer.getMeasuredWidth();
                int measuredHeight = capsuleContainer.getMeasuredHeight();
                int measuredWidth2 = capsuleView.getMeasuredWidth();
                int measuredHeight2 = capsuleView.getMeasuredHeight();
                boolean z2 = measuredWidth <= 0 || measuredHeight <= 0;
                boolean z3 = measuredWidth2 <= 0 || measuredHeight2 <= 0;
                if (z2 || z3 || capsuleView.getChildCount() <= 0) {
                    com.oplus.systemui.plugins.common.util.o.B("Capsule", "OpenAnimatorFragment", AbstractC0517rj.k(com.heytap.log.a.n("getPlayAnimator failed!: containerWidth=", measuredWidth, measuredHeight, " containerHeight=", " capsuleWidth="), measuredWidth2, measuredHeight2, " capsuleHeight="), 8);
                    return new ValueAnimator();
                }
                int dimensionPixelOffset = capsuleContainer.getResources().getDimensionPixelOffset(R.dimen.capsule_middle_state_width);
                int dimensionPixelOffset2 = capsuleView.getResources().getDimensionPixelOffset(R.dimen.capsule_appear_extra_expansion_width) + measuredWidth2;
                q qVarG = com.heytap.log.core.bean.c.g((measuredWidth - dimensionPixelOffset) / 2, (measuredHeight - measuredHeight2) / 2, (measuredWidth + dimensionPixelOffset) / 2, (measuredHeight + measuredHeight2) / 2);
                q qVarB = q.b(qVarG, (measuredWidth - dimensionPixelOffset2) / 2, 0, (measuredWidth + dimensionPixelOffset2) / 2, 0, 175);
                ValueAnimator valueAnimatorC = dVar.C(qVarG, qVarB, c0793b2);
                float f = measuredWidth2;
                float f2 = (dimensionPixelOffset * 1.0f) / f;
                float f3 = (dimensionPixelOffset - measuredWidth2) / 2.0f;
                Context context2 = capsuleView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C0806o c0806o = new C0806o(0.0f, f2, f3, 0.0f, com.oplus.systemui.plugins.seedling.util.c.a(context2, 9.0f));
                C0806o c0806o2 = new C0806o(1.0f, (dimensionPixelOffset2 * 1.0f) / f, (dimensionPixelOffset2 - measuredWidth2) / 2.0f, 0.0f, 0.0f);
                ValueAnimator valueAnimatorC2 = c0805n.c(c0806o, c0806o2, c0793b2);
                int i2 = measuredWidth2 - i;
                float fD = (i2 - qVarG.d()) / 2.0f;
                float fD2 = (qVarG.d() - i2) / 2.0f;
                v vVarH = com.heytap.log.core.bean.c.h(4, capsuleContainer.getLeftMoon().getAlpha(), fD, 0.0f);
                v vVarH2 = com.heytap.log.core.bean.c.h(4, z ? 1.0f : 0.0f, ((qVarG.d() - qVarB.d()) / 2.0f) + fD, 0.0f);
                v vVarH3 = com.heytap.log.core.bean.c.h(4, capsuleContainer.getRightMoon().getAlpha(), fD2, 0.0f);
                v vVarH4 = com.heytap.log.core.bean.c.h(4, z ? 1.0f : 0.0f, ((qVarB.d() - qVarG.d()) / 2.0f) + fD2, 0.0f);
                ValueAnimator valueAnimatorB = this.k.B(vVarH, vVarH2, vVarH3, vVarH4, this.m);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorC, valueAnimatorC2, valueAnimatorB);
                q qVarB2 = q.b(qVarB, (measuredWidth - measuredWidth2) / 2, 0, (measuredWidth + measuredWidth2) / 2, 0, 175);
                ValueAnimator valueAnimatorC3 = dVar.C(qVarB, qVarB2, c0793b);
                ValueAnimator valueAnimatorC4 = c0805n.c(c0806o2, new C0806o(1.0f, 1.0f, 0.0f, 0.0f, 0.0f), c0793b);
                ValueAnimator valueAnimatorB2 = this.k.B(vVarH2, v.b(vVarH2, ((qVarB.d() - qVarB2.d()) / 2.0f) + vVarH2.b, 5), vVarH4, v.b(vVarH4, ((qVarB2.d() - qVarB.d()) / 2.0f) + vVarH4.b, 5), this.o);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(valueAnimatorC3, valueAnimatorC4, valueAnimatorB2);
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playSequentially(animatorSet, animatorSet2);
                return animatorSet3;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                int measuredWidth3 = capsuleContainer.getMeasuredWidth();
                int measuredHeight3 = capsuleContainer.getMeasuredHeight();
                int measuredWidth4 = capsuleView.getMeasuredWidth();
                int measuredHeight4 = capsuleView.getMeasuredHeight();
                boolean z4 = measuredWidth3 <= 0 || measuredHeight3 <= 0;
                boolean z5 = measuredWidth4 <= 0 || measuredHeight4 <= 0;
                if (z4 || z5) {
                    com.oplus.systemui.plugins.common.util.o.B("Capsule", "OpenWithOffsetAnimatorFragment", AbstractC0517rj.k(com.heytap.log.a.n("getPlayAnimator failed!: containerWidth=", measuredWidth3, measuredHeight3, " containerHeight=", " capsuleWidth="), measuredWidth4, measuredHeight4, " capsuleHeight="), 8);
                    return new ValueAnimator();
                }
                int dimensionPixelOffset3 = capsuleContainer.getResources().getDimensionPixelOffset(R.dimen.capsule_middle_state_width);
                int dimensionPixelOffset4 = capsuleView.getResources().getDimensionPixelOffset(R.dimen.capsule_appear_extra_expansion_width) + measuredWidth4;
                q qVarG2 = com.heytap.log.core.bean.c.g((measuredWidth3 - dimensionPixelOffset3) / 2, (measuredHeight3 - measuredHeight4) / 2, (measuredWidth3 + dimensionPixelOffset3) / 2, (measuredHeight3 + measuredHeight4) / 2);
                q qVarB3 = q.b(qVarG2, (measuredWidth3 - dimensionPixelOffset4) / 2, 0, (measuredWidth3 + dimensionPixelOffset4) / 2, 0, 175);
                ValueAnimator valueAnimatorC5 = dVar.C(qVarG2, qVarB3, c0793b2);
                float f4 = measuredWidth4;
                Context context3 = capsuleView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C0806o c0806o3 = new C0806o(0.0f, (dimensionPixelOffset3 * 1.0f) / f4, (dimensionPixelOffset3 - measuredWidth4) / 2.0f, 0 / 2.0f, com.oplus.systemui.plugins.seedling.util.c.a(context3, 9.0f));
                C0806o c0806o4 = new C0806o(1.0f, (dimensionPixelOffset4 * 1.0f) / f4, (dimensionPixelOffset4 - measuredWidth4) / 2.0f, 0.0f, 0.0f);
                ValueAnimator valueAnimatorC6 = c0805n.c(c0806o3, c0806o4, c0793b2);
                int i3 = measuredWidth4 - i;
                float fD3 = (i3 - qVarG2.d()) / 2.0f;
                float fD4 = (qVarG2.d() - i3) / 2.0f;
                v vVarH5 = com.heytap.log.core.bean.c.h(4, capsuleContainer.getLeftMoon().getAlpha(), fD3, 0.0f);
                v vVarH6 = com.heytap.log.core.bean.c.h(4, z ? 1.0f : 0.0f, ((qVarG2.d() - qVarB3.d()) / 2.0f) + fD3, 0.0f);
                v vVarH7 = com.heytap.log.core.bean.c.h(4, capsuleContainer.getRightMoon().getAlpha(), fD4, 0.0f);
                v vVarH8 = com.heytap.log.core.bean.c.h(4, z ? 1.0f : 0.0f, ((qVarB3.d() - qVarG2.d()) / 2.0f) + fD4, 0.0f);
                ValueAnimator valueAnimatorB3 = this.k.B(vVarH5, vVarH6, vVarH7, vVarH8, this.m);
                AnimatorSet animatorSet4 = new AnimatorSet();
                animatorSet4.playTogether(valueAnimatorC5, valueAnimatorC6, valueAnimatorB3);
                q qVarB4 = q.b(qVarB3, (measuredWidth3 - measuredWidth4) / 2, 0, (measuredWidth3 + measuredWidth4) / 2, 0, 175);
                ValueAnimator valueAnimatorC7 = dVar.C(qVarB3, qVarB4, c0793b);
                ValueAnimator valueAnimatorC8 = c0805n.c(c0806o4, C0806o.b(c0806o4, 0.0f, 16), c0793b);
                ValueAnimator valueAnimatorB4 = this.k.B(vVarH6, v.b(vVarH6, ((qVarB3.d() - qVarB4.d()) / 2.0f) + vVarH6.b, 5), vVarH8, v.b(vVarH8, ((qVarB4.d() - qVarB3.d()) / 2.0f) + vVarH8.b, 5), this.o);
                AnimatorSet animatorSet5 = new AnimatorSet();
                animatorSet5.playTogether(valueAnimatorC7, valueAnimatorC8, valueAnimatorB4);
                AnimatorSet animatorSet6 = new AnimatorSet();
                animatorSet6.playSequentially(animatorSet4, animatorSet5);
                return animatorSet6;
        }
    }
}
