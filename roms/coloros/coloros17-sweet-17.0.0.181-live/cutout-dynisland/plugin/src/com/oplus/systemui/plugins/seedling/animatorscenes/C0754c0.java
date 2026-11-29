package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.C0555t1;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0792a;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.plugin.process.StatusBarAnimationType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0754c0 extends C0 {
    public final /* synthetic */ int i;
    public final Context j;
    public final AnimatorSceneType k;
    public final com.oplus.systemui.plugins.seedling.card.window.i l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0754c0(Context context, int i) {
        super(context);
        this.i = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.j = context;
                this.k = AnimatorSceneType.INSTANT_CARD_TO_CAPSULE_WITHOUT_ANIM;
                this.l = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.j = context;
                this.k = AnimatorSceneType.LARGE_INSTANT_CARD_CAPSULE_DISAPPEAR_BY_INTERRUPT;
                this.l = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.j = context;
                this.k = AnimatorSceneType.LARGE_INSTANT_CARD_DISAPPEAR;
                this.l = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
                break;
            case 4:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.j = context;
                this.k = AnimatorSceneType.SMALL_INSTANT_CARD_DISAPPEAR;
                this.l = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
                break;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                this.j = context;
                this.k = AnimatorSceneType.INSTANT_CARD_TO_START_WITHOUT_ANIM;
                this.l = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
                break;
        }
    }

    public static com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o s(com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q) {
        if (q instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) {
            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q qVar = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) q).e;
            if (qVar == null) {
                qVar = null;
            }
            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = qVar != null ? qVar.c : null;
            if (oVar != null) {
                return oVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.statemachine.fluid.C cY;
        com.oplus.systemui.plugins.seedling.card.window.i iVar = this.l;
        AnimatorSceneType animatorSceneType = this.k;
        switch (this.i) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "InstantCardDisappearNoAnim", "createAnimationScene, animatorSceneType " + animatorSceneType + ".");
                return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
            case 1:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "InstantCardToCapsuleNoAnim", "createAnimationScene, animatorSceneType: " + animatorSceneType + ".");
                return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
            case 2:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(animatorSceneType.name(), true);
                com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarS = s(event);
                if (oVarS != null) {
                    com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
                    InstantContainer instantContainer = eVar != null ? eVar.getInstantContainer() : null;
                    com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = (instantContainer == null || !instantContainer.isAttachedToWindow()) ? null : new com.oplus.systemui.plugins.seedling.card.animation.B(instantContainer).k();
                    Intrinsics.checkNotNullParameter(event, "event");
                    hVar.t(new com.oplus.systemui.plugins.seedling.capsule.animation.A(this.j, oVarS.f, true, false, event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y ? new C0792a() : null, false, 40).k()).U(hVarK);
                }
                return hVar;
            case 3:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y)) {
                    com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "LargeInstantCardDisappearSceneBuilder", "buildScene failed: wrong event!", 8);
                    return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                }
                com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
                InstantContainer instantContainer2 = fVar != null ? fVar.r : null;
                View instantView = instantContainer2 != null ? instantContainer2.getInstantView() : null;
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "LargeInstantCardDisappearSceneBuilder", "getAnimationScene, animatorSceneType: " + animatorSceneType + ", instantContainer: " + instantContainer2 + ", instantView: " + instantView);
                if (instantView != null) {
                    return new com.oplus.systemui.plugins.seedling.card.animation.A(instantContainer2, false, (View) null, 12).k();
                }
                return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
            default:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
                if (!z && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y)) {
                    com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "SmallInstantCardDisappear", "buildScene failed: wrong event!", 8);
                    return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                }
                if (z || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) {
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.x xVarH = event.h();
                    if (xVarH instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.C) {
                        cY = (com.oplus.systemui.plugins.seedling.statemachine.fluid.C) xVarH;
                    } else {
                        cY = null;
                    }
                } else if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) {
                    cY = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) event).e.y();
                } else {
                    cY = null;
                }
                if (cY == null) {
                    return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                }
                com.oplus.systemui.plugins.seedling.card.window.f fVar2 = iVar.h;
                InstantContainer instantContainer3 = fVar2 != null ? fVar2.r : null;
                View instantView2 = instantContainer3 != null ? instantContainer3.getInstantView() : null;
                if (instantView2 == null) {
                    return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                }
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "SmallInstantCardDisappear", "getAnimationScene, animatorSceneType: " + animatorSceneType + ", instantContainer: " + instantContainer3 + ", instantView: " + instantView2);
                com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI = cY.i();
                com.oplus.systemui.plugins.seedling.card.ui.model.n nVarI2 = cY.i();
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = new C0555t1(2, nVarI, nVarI2 != null ? nVarI2.c : null).k();
                long[] jArr = {300, 600};
                R0 r0 = new R0(instantContainer3, hVarK2.b, new P0(StatusBarAnimationType.SHRINK_IN, jArr, F2.V(jArr)), com.oplus.systemui.plugins.seedling.statemachine.event.b.b(), 0, cY.i());
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
                hVar2.t(hVarK2).R(r0);
                return hVar2;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        switch (this.i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        switch (this.i) {
            case 0:
                return 4;
            case 1:
                return 5;
            case 2:
                return 5;
            case 3:
                return 4;
            default:
                return 4;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        com.oplus.systemui.plugins.seedling.card.window.f fVar;
        com.oplus.systemui.plugins.seedling.card.window.f fVar2;
        com.oplus.systemui.plugins.seedling.card.window.f fVar3;
        switch (this.i) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                boolean z = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.M;
                com.oplus.systemui.plugins.seedling.card.window.i iVar = this.l;
                if (z || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.v)) {
                    com.oplus.systemui.plugins.seedling.card.window.f fVar4 = iVar.h;
                    if (fVar4 != null) {
                        fVar4.r.o();
                        fVar4.j();
                        com.oplus.systemui.plugins.seedling.card.window.i.o.s(this.j, null).e();
                        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "InstantCardDisappearNoAnim", "onAfterAnimation, remove view.");
                    }
                } else if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) {
                    com.oplus.systemui.plugins.seedling.card.window.f fVar5 = iVar.h;
                    if (fVar5 != null) {
                        InstantContainer instantContainer = fVar5.r;
                        instantContainer.setAlpha(0.0f);
                        instantContainer.j();
                        iVar.j(false);
                    }
                } else {
                    com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "InstantCardDisappearNoAnim", "onAfterAnimation, other event.");
                }
                super.m(seedlingContext, event, finish);
                break;
            case 1:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.j).c;
                if (nVar != null) {
                    nVar.l().setAlpha(1.0f);
                    nVar.l().o();
                    nVar.u(false, false);
                }
                com.oplus.systemui.plugins.seedling.card.window.i iVar2 = this.l;
                com.oplus.systemui.plugins.seedling.card.window.f fVar6 = iVar2.h;
                if (fVar6 != null) {
                    InstantContainer instantContainer2 = fVar6.r;
                    if (instantContainer2 != null) {
                        instantContainer2.o();
                    }
                    fVar6.j();
                    iVar2.e();
                    com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "InstantCardToCapsuleNoAnim", "onAfterAnimation, remove view. ", 8);
                }
                super.m(seedlingContext, event, finish);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.card.window.i iVar3 = this.l;
                iVar3.h();
                com.oplus.systemui.plugins.seedling.card.window.f fVar7 = iVar3.h;
                if (fVar7 != null) {
                    InstantContainer instantContainer3 = fVar7.r;
                    instantContainer3.setAlpha(0.0f);
                    instantContainer3.j();
                    instantContainer3.l = null;
                }
                iVar3.j(false);
                com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarS = s(event);
                com.oplus.systemui.plugins.seedling.capsule.h hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.j).i(oVarS != null ? oVarS.f : false);
                if (hVarI != null) {
                    hVarI.y(false, false);
                    hVarI.u(false, false);
                }
                super.m(seedlingContext, event, finish);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                if (((event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z) || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) && (fVar = this.l.h) != null) {
                    fVar.r.o();
                    fVar.j();
                    com.oplus.systemui.plugins.seedling.card.window.i.o.s(this.j, null).e();
                    com.oplus.systemui.plugins.common.util.o.t("StatusBar", "LargeInstantCardDisappearSceneBuilder", "onAfterAnimation, remove view.");
                }
                super.m(seedlingContext, event, finish);
                break;
            default:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                boolean z2 = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
                com.oplus.systemui.plugins.seedling.card.window.i iVar4 = this.l;
                if ((z2 || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) && (fVar2 = iVar4.h) != null) {
                    fVar2.r.o();
                    fVar2.j();
                    com.oplus.systemui.plugins.seedling.card.window.i.o.s(this.j, null).e();
                    com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "SmallInstantCardDisappear", "onAfterAnimation, remove view.", 8);
                }
                if ((event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) && (fVar3 = iVar4.h) != null) {
                    InstantContainer instantContainer4 = fVar3.r;
                    instantContainer4.setAlpha(0.0f);
                    instantContainer4.j();
                    iVar4.j(false);
                }
                super.m(seedlingContext, event, finish);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        com.oplus.systemui.plugins.seedling.capsule.h hVarI;
        switch (this.i) {
            case 1:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.capsule.n nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.j).c;
                if (nVar != null) {
                    nVar.v(this.k);
                    nVar.y(true, false);
                    nVar.t();
                }
                super.p(seedlingContext, event, finish);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarS = s(event);
                if (oVarS != null && (hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.j).i(oVarS.f)) != null) {
                    AnimatorSceneType animatorSceneType = this.k;
                    hVarI.v(animatorSceneType);
                    hVarI.p(animatorSceneType.name(), new C0755d((v0) finish, 16));
                }
                super.p(seedlingContext, event, finish);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                this.l.i(false);
                super.p(seedlingContext, event, finish);
                break;
            default:
                super.p(seedlingContext, event, finish);
                break;
        }
    }
}
