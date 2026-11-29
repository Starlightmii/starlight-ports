package com.oplus.systemui.plugins.seedling.card.animation;

import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.systemui.plugins.seedling.base.BaseWindowFragment$AlignType;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends com.oplus.systemui.plugins.seedling.base.g {
    public static final PathInterpolator E = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public static final PathInterpolator F = new PathInterpolator(0.3f, 0.0f, 0.83f, 1.0f);
    public static final PathInterpolator G = new PathInterpolator(0.17f, 0.0f, 0.1f, 1.0f);
    public static final PathInterpolator H = new PathInterpolator(0.17f, 0.17f, 0.1f, 1.0f);
    public static final long I;
    public static final float J;
    public final View A;
    public final int B;
    public final int C;
    public final BaseWindowFragment$AlignType D;

    static {
        I = com.oplus.systemui.plugins.common.config.a.b() ? 400L : 500L;
        long j = com.oplus.systemui.plugins.common.config.a.b() ? 150L : 200L;
        J = j / (j + (com.oplus.systemui.plugins.common.config.a.b() ? 250L : 300L));
    }

    public x(View view, com.oplus.systemui.plugins.seedling.common.transition.w windowData, int i, int i2) {
        long j = I;
        com.oplus.systemui.plugins.seedling.common.transition.u timings = new com.oplus.systemui.plugins.seedling.common.transition.u(j, 0L, 0L, j);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowData, "windowData");
        Intrinsics.checkNotNullParameter(timings, "timings");
        super(windowData, timings);
        this.A = view;
        this.B = i;
        this.C = i2;
        this.D = BaseWindowFragment$AlignType.c;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.g
    public final BaseWindowFragment$AlignType i() {
        return this.D;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.g
    public final void j(com.oplus.systemui.plugins.seedling.common.transition.t startState, float f, com.oplus.systemui.plugins.seedling.common.transition.t animatingState) {
        float measuredHeight;
        Intrinsics.checkNotNullParameter(startState, "startState");
        Intrinsics.checkNotNullParameter(animatingState, "animatingState");
        if (f <= J) {
            View view = this.A;
            if (view.getMeasuredWidth() == 0 || view.getMeasuredHeight() == 0) {
                return;
            }
            view.setAlpha(1 - animatingState.k);
            ViewParent parent = view.getParent();
            CardContainer cardContainer = parent instanceof CardContainer ? (CardContainer) parent : null;
            float f2 = 0.0f;
            view.setTranslationY(animatingState.c() - (((view.getMeasuredHeight() / 2) + view.getTop()) + (cardContainer != null ? cardContainer.getTranslationY() : 0.0f)));
            float fE = animatingState.e() / view.getMeasuredWidth();
            float fD = animatingState.d() / view.getMeasuredHeight();
            float fMax = Math.max(fE, fD);
            view.setScaleX(fMax);
            view.setScaleY(fMax);
            float measuredWidth = view.getMeasuredWidth();
            float measuredHeight2 = view.getMeasuredHeight();
            if (fMax <= 0.0f) {
                measuredHeight = 0.0f;
            } else if (fE >= fD) {
                measuredHeight = (view.getMeasuredHeight() - (animatingState.d() / fMax)) / 2.0f;
                measuredHeight2 = ((animatingState.d() / fMax) + view.getMeasuredHeight()) / 2.0f;
            } else {
                float measuredWidth2 = (view.getMeasuredWidth() - (animatingState.e() / fMax)) / 2.0f;
                measuredWidth = ((animatingState.e() / fMax) + view.getMeasuredWidth()) / 2.0f;
                f2 = measuredWidth2;
                measuredHeight = 0.0f;
            }
            Rect rect = new Rect((int) f2, (int) measuredHeight, (int) measuredWidth, (int) measuredHeight2);
            CardView cardView = view instanceof CardView ? (CardView) view : null;
            if (cardView != null) {
                cardView.setLeftTopRightBottomForBlur(rect);
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof InstantContainer ? (InstantContainer) parent2 : null) != null) {
                InstantContainer.p(view, rect, animatingState.k, 255, 0);
            }
            com.oplus.systemui.plugins.common.util.k.c(view, rect, fMax, com.oplus.systemui.plugins.seedling.util.c.f(), 4);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.base.g
    public final void k(com.oplus.systemui.plugins.seedling.common.transition.t animatingState, float f, com.oplus.systemui.plugins.seedling.common.transition.t startState, com.oplus.systemui.plugins.seedling.common.transition.t endState) {
        PointF pointF;
        float f2;
        float fV;
        float f3;
        Intrinsics.checkNotNullParameter(animatingState, "animatingState");
        Intrinsics.checkNotNullParameter(startState, "startState");
        Intrinsics.checkNotNullParameter(endState, "endState");
        float fB = endState.b();
        float fV2 = com.oplus.systemui.plugins.common.util.o.v(startState.c(), endState.c(), E.getInterpolation(f));
        float f4 = J;
        int i = this.C;
        int i2 = this.B;
        if (f <= f4) {
            float interpolation = F.getInterpolation(com.oplus.systemui.plugins.common.util.o.w(f, new PointF(0.0f, f4), new PointF(0.0f, 1.0f)));
            fV = com.oplus.systemui.plugins.common.util.o.v(0.0f, 1.0f, com.oplus.systemui.plugins.seedling.util.g.c.getInterpolation(com.oplus.systemui.plugins.common.util.o.w(f, new PointF(0.0f, f4), new PointF(0.0f, 1.0f))));
            f2 = startState.e;
            f3 = startState.f;
            pointF = new PointF(com.oplus.systemui.plugins.common.util.o.v(startState.e(), i2, interpolation), com.oplus.systemui.plugins.common.util.o.v(startState.d(), i, interpolation));
        } else {
            float interpolation2 = G.getInterpolation(com.oplus.systemui.plugins.common.util.o.w(f, new PointF(f4, 1.0f), new PointF(0.0f, 1.0f)));
            float interpolation3 = H.getInterpolation(com.oplus.systemui.plugins.common.util.o.w(f, new PointF(f4, 1.0f), new PointF(0.0f, 1.0f)));
            float fV3 = com.oplus.systemui.plugins.common.util.o.v(startState.e, endState.e, interpolation3);
            float fV4 = com.oplus.systemui.plugins.common.util.o.v(startState.f, endState.f, interpolation3);
            pointF = new PointF(com.oplus.systemui.plugins.common.util.o.v(i2, endState.e(), interpolation2), com.oplus.systemui.plugins.common.util.o.v(i, endState.d(), interpolation2));
            f2 = fV3;
            fV = 1.0f;
            f3 = fV4;
        }
        float interpolation4 = com.oplus.systemui.plugins.seedling.util.g.b.getInterpolation(f);
        float interpolation5 = com.oplus.systemui.plugins.seedling.util.g.c.getInterpolation(f);
        int i3 = (int) (VibrateUtils.STRENGTH_OFFSET * interpolation4);
        float f5 = 1.0f - (interpolation5 * 0.100000024f);
        float f6 = pointF.x / 2.0f;
        animatingState.c = (int) (fB - f6);
        float f7 = pointF.y / 2.0f;
        animatingState.a = (int) (fV2 - f7);
        animatingState.d = (int) (f6 + fB);
        animatingState.b = (int) (f7 + fV2);
        animatingState.e = f2;
        animatingState.f = f3;
        animatingState.k = fV;
        animatingState.g = i3;
        OplusBlurParam oplusBlurParam = new OplusBlurParam();
        oplusBlurParam.setMirrorParams(2, f5);
        oplusBlurParam.setBlurType(5);
        animatingState.h = oplusBlurParam;
    }
}
