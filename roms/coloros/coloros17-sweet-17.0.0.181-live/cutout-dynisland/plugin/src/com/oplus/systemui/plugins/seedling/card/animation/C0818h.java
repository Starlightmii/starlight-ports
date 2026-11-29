package com.oplus.systemui.plugins.seedling.card.animation;

import android.graphics.PointF;
import android.util.Size;
import android.util.SizeF;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.systemui.plugins.seedling.base.BaseWindowFragment$AlignType;
import kotlin.jvm.internal.Intrinsics;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.card.animation.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0818h extends com.oplus.systemui.plugins.seedling.base.g {
    public static final PathInterpolator E = new PathInterpolator(0.47f, 0.0f, 0.83f, 0.96f);
    public static final PathInterpolator F = new PathInterpolator(0.17f, 0.03f, 0.1f, 1.0f);
    public static final PathInterpolator G = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public final Size A;
    public final float B;
    public final float C;
    public final BaseWindowFragment$AlignType D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0818h(com.oplus.systemui.plugins.seedling.common.transition.w windowData) {
        super(windowData, new com.oplus.systemui.plugins.seedling.common.transition.u(500L, 0L, 0L, 500L));
        Intrinsics.checkNotNullParameter(windowData, "windowData");
        this.A = new Size(l(EntranceTypeKt.ENTRANCE_HOST_ID_POI), l(230));
        this.B = l(36);
        this.C = 200 / 500;
        this.D = BaseWindowFragment$AlignType.c;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.g
    public final BaseWindowFragment$AlignType i() {
        return this.D;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.g
    public final void k(com.oplus.systemui.plugins.seedling.common.transition.t animatingState, float f, com.oplus.systemui.plugins.seedling.common.transition.t startState, com.oplus.systemui.plugins.seedling.common.transition.t endState) {
        SizeF sizeF;
        Intrinsics.checkNotNullParameter(animatingState, "animatingState");
        Intrinsics.checkNotNullParameter(startState, "startState");
        Intrinsics.checkNotNullParameter(endState, "endState");
        PointF pointF = new PointF(endState.b(), com.oplus.systemui.plugins.common.util.o.v(startState.c(), endState.c(), G.getInterpolation(f)));
        float fV = startState.e;
        float fV2 = startState.f;
        float f2 = this.C;
        Size size = this.A;
        float f3 = this.B;
        if (f <= f2) {
            float interpolation = E.getInterpolation(com.oplus.systemui.plugins.common.util.o.w(f, new PointF(0.0f, f2), new PointF(0.0f, 1.0f)));
            if (interpolation >= 0.5f) {
                float f4 = (interpolation / 0.5f) - 1;
                fV = com.oplus.systemui.plugins.common.util.o.v(startState.e, f3, f4);
                fV2 = com.oplus.systemui.plugins.common.util.o.v(startState.f, f3, f4);
            }
            sizeF = new SizeF(com.oplus.systemui.plugins.common.util.o.v(startState.e(), size.getWidth(), interpolation), com.oplus.systemui.plugins.common.util.o.v(startState.d(), size.getHeight(), interpolation));
        } else {
            float interpolation2 = F.getInterpolation(com.oplus.systemui.plugins.common.util.o.w(f, new PointF(f2, 1.0f), new PointF(0.0f, 1.0f)));
            fV = com.oplus.systemui.plugins.common.util.o.v(f3, endState.e, interpolation2);
            fV2 = com.oplus.systemui.plugins.common.util.o.v(f3, endState.f, interpolation2);
            sizeF = new SizeF(com.oplus.systemui.plugins.common.util.o.v(size.getWidth(), endState.e(), interpolation2), com.oplus.systemui.plugins.common.util.o.v(size.getHeight(), endState.d(), interpolation2));
        }
        float interpolation3 = com.oplus.systemui.plugins.seedling.util.g.b.getInterpolation(f);
        float interpolation4 = com.oplus.systemui.plugins.seedling.util.g.c.getInterpolation(f);
        int i = (int) (VibrateUtils.STRENGTH_OFFSET * interpolation3);
        animatingState.c = (int) (pointF.x - (sizeF.getWidth() / 2.0f));
        animatingState.a = (int) (pointF.y - (sizeF.getHeight() / 2.0f));
        animatingState.d = (int) ((sizeF.getWidth() / 2.0f) + pointF.x);
        animatingState.b = (int) ((sizeF.getHeight() / 2.0f) + pointF.y);
        animatingState.e = fV;
        animatingState.f = fV2;
        animatingState.j = false;
        animatingState.k = 1.0f;
        animatingState.g = i;
        OplusBlurParam oplusBlurParam = new OplusBlurParam();
        oplusBlurParam.setMirrorParams(2, 1.0f - (interpolation4 * 0.100000024f));
        oplusBlurParam.setBlurType(5);
        animatingState.h = oplusBlurParam;
    }

    public final int l(int i) {
        return (int) (i * this.f.getContext().getResources().getDisplayMetrics().density);
    }
}
