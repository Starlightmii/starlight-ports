package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.C0555t1;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.card.animation.C0818h;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import com.oplus.systemui.plugins.seedling.util.CapsuleCardUtil$RoundCornerSize;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0764h0 extends C0 {
    public final /* synthetic */ int i;
    public final Context j;
    public final AnimatorSceneType k;
    public final com.oplus.systemui.plugins.seedling.card.window.i l;
    public com.oplus.systemui.plugins.seedling.common.transition.w m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0764h0(Context context, int i) {
        super(context);
        this.i = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.j = context;
                this.k = AnimatorSceneType.SMALL_INSTANT_TO_APP;
                this.l = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
                break;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                this.j = context;
                this.k = AnimatorSceneType.LARGE_INSTANT_TO_APP;
                this.l = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar;
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.l;
        int i = this.i;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (i) {
            case 0:
                if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) {
                    com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "LargeInstantCardToApp", "buildScene failed: wrong event!", 8);
                    return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                }
                com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
                InstantContainer card = fVar != null ? fVar.r : null;
                View instantView = card != null ? card.getInstantView() : null;
                if (card == null || instantView == null) {
                    com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "LargeInstantCardToApp", "buildScene failed: instantContainer=" + card + ", instantView=" + instantView + ", windowData=" + this.m, 8);
                    return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                }
                com.oplus.systemui.plugins.seedling.common.transition.w wVar = this.m;
                if (wVar == null) {
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "LargeInstantCardToApp", "window data is null, create disappear scene", null, 8);
                    return new com.oplus.systemui.plugins.seedling.card.animation.A(card, false, (View) null, 12).k();
                }
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeInstantCardToApp", "getAnimationScene, animatorSceneType: " + this.k + ", instantContainer: " + card + ", instantView: " + instantView + ", windowData: " + wVar);
                com.oplus.systemui.plugins.seedling.common.transition.w windowData = this.m;
                if (windowData == null) {
                    return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                }
                View instantView2 = card.getInstantView();
                Intrinsics.checkNotNullParameter(windowData, "windowData");
                Intrinsics.checkNotNullParameter(card, "card");
                if (instantView2 == null) {
                    hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                } else {
                    Resources resources = card.getContext().getResources();
                    int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.card_middle_width);
                    int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.card_middle_height);
                    resources.getDimensionPixelSize(CapsuleCardUtil$RoundCornerSize.FLUID_CLOUD.a());
                    com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                    hVar2.t(new com.oplus.systemui.plugins.seedling.card.animation.x(instantView2, windowData, dimensionPixelSize, dimensionPixelSize2));
                    hVar = hVar2;
                }
                hVar.f(new C0762g0(card, 0));
                return hVar;
            default:
                if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) {
                    com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "SmallInstantCardToApp", "buildScene failed: wrong event!", 8);
                    return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                }
                com.oplus.systemui.plugins.seedling.statemachine.fluid.x xVarH = event.h();
                Intrinsics.checkNotNull(xVarH, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                com.oplus.systemui.plugins.seedling.statemachine.fluid.C c = (com.oplus.systemui.plugins.seedling.statemachine.fluid.C) xVarH;
                com.oplus.systemui.plugins.seedling.card.window.f fVar2 = iVar.h;
                InstantContainer instantContainer = fVar2 != null ? fVar2.r : null;
                View instantView3 = instantContainer != null ? instantContainer.getInstantView() : null;
                if (instantContainer == null || instantView3 == null) {
                    InstantContainer instantContainer2 = instantContainer;
                    com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "SmallInstantCardToApp", "buildScene failed: instantContainer=" + instantContainer2 + ", instantView=" + instantView3 + ", windowData=" + this.m, 8);
                    return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                }
                com.oplus.systemui.plugins.seedling.common.transition.w windowData2 = this.m;
                if (windowData2 == null) {
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SmallInstantCardToApp", "window data is null, create disappear scene", null, 8);
                    com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI = c.i();
                    com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI2 = c.i();
                    com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = new C0555t1(2, nVarI, nVarI2 != null ? nVarI2.c : null).k();
                    long[] jArr = {300, 600};
                    R0 r0 = new R0(instantContainer, hVarK.b, new P0(StatusBarAnimationType.SHRINK_IN, jArr, F2.V(jArr)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), 0, c.i());
                    com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar3 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                    hVar3.t(hVarK).R(r0);
                    return hVar3;
                }
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SmallInstantCardToApp", "build ShapeToAppScene: windowData=" + windowData2, null, 8);
                com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI3 = c.i();
                com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI4 = c.i();
                View view = nVarI4 != null ? nVarI4.c : null;
                Intrinsics.checkNotNullParameter(windowData2, "windowData");
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar4 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                hVar4.t(new C0555t1(2, nVarI3, view).k()).R(new com.oplus.systemui.plugins.seedling.engine.animatorengine.i(new C0818h(windowData2), 83L));
                return hVar4;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        switch (this.i) {
            case 0:
                break;
        }
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        switch (this.i) {
        }
        return 4;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        switch (this.i) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                if ((event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) {
                    com.oplus.systemui.plugins.seedling.card.window.f fVar = this.l.h;
                    if (fVar != null) {
                        fVar.r.o();
                        fVar.j();
                        com.oplus.systemui.plugins.seedling.card.window.i.o.s(this.j, null).e();
                        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeInstantCardToApp", "onAfterAnimation, remove view.");
                    }
                    com.oplus.systemui.plugins.seedling.common.transition.w wVar = this.m;
                    if (wVar != null) {
                        wVar.g.b();
                    }
                }
                super.m(seedlingContext, event, finish);
                break;
            default:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                if ((event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) {
                    com.oplus.systemui.plugins.seedling.card.window.f fVar2 = this.l.h;
                    if (fVar2 != null) {
                        fVar2.r.o();
                        fVar2.j();
                        com.oplus.systemui.plugins.seedling.card.window.i.o.s(this.j, null).e();
                        com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "SmallInstantCardToApp", "onAfterAnimation, remove view.", 8);
                    }
                    com.oplus.systemui.plugins.seedling.common.transition.w wVar2 = this.m;
                    if (wVar2 != null) {
                        wVar2.g.b();
                    }
                }
                super.m(seedlingContext, event, finish);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        switch (this.i) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "LargeInstantCardToApp", "onPreAnimation", null, 8);
                com.oplus.systemui.plugins.seedling.common.transition.r.j.t().h(new com.oplus.systemui.livealert.seedling.origin.z(4, this, (v0) finish));
                break;
            default:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SmallInstantCardToApp", "onPreAnimation", null, 8);
                com.oplus.systemui.plugins.seedling.common.transition.r.j.t().h(new com.oplus.systemui.livealert.seedling.origin.z(5, this, (v0) finish));
                break;
        }
    }
}
