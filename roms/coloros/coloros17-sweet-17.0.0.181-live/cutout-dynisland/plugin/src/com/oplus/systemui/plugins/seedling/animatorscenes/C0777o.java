package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.engine.taskengine.SequenceTask$InterruptStrategy;
import com.oplus.systemui.plugins.seedling.statemachine.event.AnimatorStatus;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0828b;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0835i;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0837k;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0838l;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0842p;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0843q;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents$InstantCardModel;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0777o implements com.oplus.systemui.plugins.seedling.statemachine.animation.c {
    public final /* synthetic */ int a;
    public final Context b;

    public C0777o(Context context, int i) {
        this.a = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case 2:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case 3:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case 4:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case 5:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case 6:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case 7:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case 8:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case 9:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case 10:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            case 14:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:156:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:167:0x031a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0090  */
    /* JADX WARN: Code duplicated, block: B:265:0x052c  */
    /* JADX WARN: Code duplicated, block: B:366:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x0141  */
    /* JADX WARN: Code duplicated, block: B:72:0x017c  */
    @Override // com.oplus.systemui.plugins.seedling.statemachine.animation.c
    public final com.oplus.systemui.plugins.seedling.engine.taskengine.h a(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext) {
        com.oplus.systemui.plugins.seedling.statemachine.animation.c c0773m;
        com.oplus.systemui.plugins.seedling.card.ui.model.n uiState;
        Intrinsics.checkNotNullParameter(seedlingContext, "context");
        C0822a c0822aA = seedlingContext.a();
        if (!(c0822aA instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.Q)) {
            com.oplus.systemui.plugins.common.util.o.B("StatusBar", getName(), "buildScene event type is wrong!", 8);
            return new com.oplus.systemui.plugins.seedling.engine.taskengine.q(getName(), SequenceTask$InterruptStrategy.d, 4);
        }
        com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event = (com.oplus.systemui.plugins.seedling.statemachine.fluid.Q) c0822aA;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z = event instanceof C0830d;
                Context context = this.b;
                if (z) {
                    InterfaceC0831e interfaceC0831e = ((C0830d) event).e;
                    Intrinsics.checkNotNull(interfaceC0831e, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleContainerUiChangeData");
                    com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e;
                    if (oVar.y() && oVar.z().c == ContentState.d) {
                        c0773m = new C0769k(context, false);
                    } else {
                        boolean zY = oVar.y();
                        boolean z2 = oVar.c;
                        if (zY && oVar.z().c != ContentState.d) {
                            c0773m = !z2 ? new C0763h(context, false) : new C0759f(context);
                        } else {
                            com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar = oVar.j;
                            if ((fVar != null ? fVar.c : null) == ContentState.c) {
                                c0773m = new C0767j(context);
                            } else if (!z2) {
                                com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u uVar = oVar.g;
                                String str = (fVar == null ? uVar.f : fVar).b;
                                com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar2 = oVar.h;
                                if (!Intrinsics.areEqual(str, (fVar2 == null ? uVar.g : fVar2).b)) {
                                    c0773m = new C0773m(context, false);
                                } else {
                                    if (fVar == null) {
                                        fVar = uVar.f;
                                    }
                                    boolean zB = fVar.b();
                                    if (fVar2 == null) {
                                        fVar2 = uVar.g;
                                    }
                                    if (zB == fVar2.b()) {
                                        com.oplus.systemui.plugins.common.util.o.t("Capsule", "capsuleToDoo", "createSceneBuilder: CapsuleDataEvent eventData=" + oVar);
                                        c0773m = new C0791z(context);
                                    } else {
                                        c0773m = new C0779p(context);
                                    }
                                }
                            } else {
                                c0773m = new C0757e(context);
                            }
                        }
                    }
                } else if (event instanceof C0829c) {
                    c0773m = new t0(context, seedlingContext.n == AnimatorStatus.d);
                } else if (event instanceof C0833g) {
                    InterfaceC0831e interfaceC0831e2 = ((C0833g) event).e;
                    Intrinsics.checkNotNull(interfaceC0831e2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.CapsuleContainerUiChangeData");
                    com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar2 = (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e2;
                    if (oVar2.y() && oVar2.z().c == ContentState.d) {
                        c0773m = new C0769k(context, seedlingContext.n == AnimatorStatus.d);
                    } else {
                        c0773m = (oVar2.y() && oVar2.z().c != ContentState.d) ? new C0763h(context, false) : new C0773m(context, seedlingContext.n == AnimatorStatus.d);
                    }
                } else if (event instanceof C0835i) {
                    c0773m = new A(context);
                } else if (event instanceof C0828b) {
                    c0773m = new C0767j(context);
                } else if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y)) {
                    if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N)) {
                        com.oplus.systemui.plugins.common.util.o.B("Capsule", "capsuleToDoo", "createSceneBuilder: event=" + event, 8);
                        c0773m = new C0773m(context, false);
                    } else if (!AbstractC0751b.a()) {
                        c0773m = new C0771l(context, 0);
                    } else {
                        c0773m = new C0763h(context, seedlingContext.n == AnimatorStatus.d);
                    }
                } else if (!AbstractC0751b.a()) {
                    c0773m = new C0771l(context, 0);
                } else {
                    boolean z3 = seedlingContext.n == AnimatorStatus.d;
                    if (!z3) {
                        c0773m = new C0769k(context, z3);
                    } else {
                        AnimatorSceneType animatorSceneType = seedlingContext.k;
                        if (animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT) {
                            c0773m = new F(context, false);
                        } else if (animatorSceneType == AnimatorSceneType.SMALL_INSTANT_CARD_TO_CAPSULE_WITH_BLANK) {
                            c0773m = new G0(context, true, false);
                        } else if (animatorSceneType != AnimatorSceneType.SMALL_INSTANT_CARD_TO_CAPSULE) {
                            c0773m = new C0769k(context, z3);
                        } else {
                            c0773m = new G0(context, false, false);
                        }
                    }
                }
                break;
            case 1:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                c0773m = new C0785t(this.b, seedlingContext.n == AnimatorStatus.d);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z4 = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
                if (z4) {
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "capsuleToInstantCard", "createSceneBuilder canBlankTransition=" + zVar.e.m() + " instantCardModel=" + zVar.e.w(), null, 8);
                }
                Context context2 = this.b;
                if (z4 && ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event).e.w() == FluidEvents$InstantCardModel.c) {
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "capsuleToInstantCard", "createSceneBuilder->CapsuleToLargeInstantCardSceneBuilder", null, 8);
                    c0773m = new C0787v(context2);
                } else if (!z4) {
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "capsuleToInstantCard", "createSceneBuilder->CapsuleToSmallInstantCardSceneBuilder", null, 8);
                    c0773m = new C0788w(context2);
                } else {
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar2 = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
                    if (!zVar2.e.m()) {
                        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "capsuleToInstantCard", "createSceneBuilder->CapsuleToSmallInstantCardSceneBuilder", null, 8);
                        c0773m = new C0788w(context2);
                    } else if (!AbstractC0751b.c(AnimatorSceneType.CAPSULE_TO_SMALL_INSTANT_CARD_WITH_BLANK, zVar2.e.x())) {
                        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "capsuleToInstantCard", "createSceneBuilder->CapsuleToSmallInstantCardSceneBuilder", null, 8);
                        c0773m = new C0788w(context2);
                    } else {
                        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "capsuleToInstantCard", "createSceneBuilder->CapsuleToSmallInstantCardWithBlankSceneBuilder", null, 8);
                        c0773m = new C0790y(context2);
                    }
                }
                break;
            case 3:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z5 = event instanceof C0829c;
                Context context3 = this.b;
                c0773m = !z5 ? new C0769k(context3, false) : new D0(context3);
                break;
            case 4:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z6 = event instanceof C0838l;
                Context context4 = this.b;
                if (z6 || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.s)) {
                    c0773m = new X(context4);
                } else if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y)) {
                    if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N) {
                        c0773m = new D(context4, 0);
                    } else if (!(event instanceof C0843q)) {
                        c0773m = !(event instanceof C0842p) ? new D(context4, 2) : new B(context4);
                    } else {
                        c0773m = new D(context4, 1);
                    }
                } else if (AbstractC0751b.a() && seedlingContext.n == AnimatorStatus.d) {
                    int iOrdinal = seedlingContext.k.ordinal();
                    if (iOrdinal == 6) {
                        c0773m = new F(context4, true);
                    } else if (iOrdinal == 27) {
                        c0773m = new C0760f0(context4, 4);
                    } else if (iOrdinal == 34) {
                        c0773m = new D(context4, 4);
                    } else {
                        c0773m = new G(context4, 1, true);
                    }
                } else {
                    c0773m = new G(context4, 1, false);
                }
                break;
            case 5:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z7 = event instanceof C0837k;
                Context context5 = this.b;
                if (z7) {
                    c0773m = new N(context5);
                } else if ((event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.M) || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.v)) {
                    c0773m = new S(context5);
                } else if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y)) {
                    if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N)) {
                        c0773m = seedlingContext.n != AnimatorStatus.d ? new Q(context5) : new P(context5);
                    } else {
                        c0773m = new S(context5);
                    }
                } else if (!AbstractC0751b.a()) {
                    c0773m = new S(context5);
                } else if (seedlingContext.n != AnimatorStatus.d) {
                    c0773m = new G(context5, 0, true);
                } else {
                    c0773m = new F(context5, false);
                }
                break;
            case 6:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z8 = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
                Context context6 = this.b;
                c0773m = (!z8 || ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event).e.w() != FluidEvents$InstantCardModel.c) ? new W(context6) : new V(context6);
                break;
            case 7:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z9 = event instanceof C0837k;
                Context context7 = this.b;
                if (!z9) {
                    c0773m = (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.M) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.v)) ? new G(context7, 0, false) : new D(context7, 3);
                } else {
                    c0773m = new K(context7);
                }
                break;
            case 8:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z10 = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
                int i = 6;
                int i2 = 4;
                Context context8 = this.b;
                if (z10) {
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.z zVar3 = (com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event;
                    int iJ = zVar3.e.j();
                    if (iJ == 1) {
                        c0773m = new C0778o0(context8);
                    } else if (iJ == 2) {
                        c0773m = new C0782q0(context8);
                    } else if (iJ == 3) {
                        c0773m = new N0(context8);
                    } else if (iJ == 4) {
                        c0773m = new O0(context8);
                    } else if (iJ == 6) {
                        c0773m = !AbstractC0751b.c(AnimatorSceneType.SMALL_INSTANT_CARD_TO_SMALL_INSTANT_CARD_WITH_BLANK, zVar3.e.x()) ? new O0(context8) : new L0(context8);
                    } else {
                        c0773m = new C0771l(context8, 1);
                    }
                } else if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.v) {
                    c0773m = new C0754c0(context8, 0);
                } else if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y)) {
                    if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N)) {
                        c0773m = new C0771l(context8, 1);
                    } else if (!AbstractC0751b.a()) {
                        c0773m = new C0752b0(context8, 0);
                    } else {
                        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.q qVarY = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.N) event).e.y();
                        if ((qVarY != null ? qVarY.c : null) != FluidEvents$InstantCardModel.b) {
                            c0773m = new C0752b0(context8, 0);
                        } else {
                            c0773m = new F0(context8);
                        }
                    }
                } else if (!AbstractC0751b.a()) {
                    c0773m = new C0754c0(context8, 0);
                } else if (seedlingContext.n != AnimatorStatus.d) {
                    com.oplus.systemui.plugins.seedling.card.ui.viewmodel.q qVarY2 = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) event).e.y();
                    if ((qVarY2 != null ? qVarY2.c : null) != FluidEvents$InstantCardModel.b) {
                        c0773m = new C0754c0(context8, 0);
                    } else {
                        c0773m = new C0754c0(context8, 4);
                    }
                } else {
                    AnimatorSceneType animatorSceneType2 = seedlingContext.k;
                    if (animatorSceneType2 == AnimatorSceneType.CAPSULE_TO_LARGE_INSTANT_CARD) {
                        c0773m = new C0754c0(context8, 2);
                    } else if (animatorSceneType2 == AnimatorSceneType.CAPSULE_TO_SMALL_INSTANT_CARD) {
                        c0773m = new G0(context8, i);
                    } else if (animatorSceneType2 == AnimatorSceneType.CAPSULE_TO_SMALL_INSTANT_CARD_WITH_BLANK) {
                        c0773m = new G0(context8, i2);
                    } else if (animatorSceneType2 == AnimatorSceneType.SMALL_INSTANT_CARD_APPEAR) {
                        c0773m = new C0754c0(context8, 4);
                    } else if (animatorSceneType2 == AnimatorSceneType.SMALL_INSTANT_TO_SMALL_INSTANT || animatorSceneType2 == AnimatorSceneType.SMALL_INSTANT_CARD_TO_SMALL_INSTANT_CARD_WITH_BLANK) {
                        c0773m = new C0752b0(context8, 4);
                    } else if (animatorSceneType2 == AnimatorSceneType.CARD_TO_LARGE_INSTANT_CARD) {
                        c0773m = new C0760f0(context8, 2);
                    } else if (animatorSceneType2 == AnimatorSceneType.SMALL_INSTANT_TO_LARGE_INSTANT) {
                        c0773m = new C0752b0(context8, 2);
                    } else if (animatorSceneType2 == AnimatorSceneType.LARGE_INSTANT_CARD_APPEAR) {
                        c0773m = new C0752b0(context8, 1);
                    } else if (animatorSceneType2 == AnimatorSceneType.LARGE_INSTANT_TO_SMALL_INSTANT) {
                        c0773m = new C0752b0(context8, 3);
                    } else if (animatorSceneType2 != AnimatorSceneType.CARD_TO_SMALL_INSTANT_CARD) {
                        c0773m = new C0754c0(context8, 0);
                    } else {
                        c0773m = new E0(context8);
                    }
                }
                break;
            case 9:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z11 = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
                Context context9 = this.b;
                if (z11 || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) {
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.x xVarH = event.h();
                    Intrinsics.checkNotNull(xVarH, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.C c = (com.oplus.systemui.plugins.seedling.statemachine.fluid.C) xVarH;
                    if (c.j() != 5) {
                        c0773m = c.w() != FluidEvents$InstantCardModel.c ? new I0(context9) : new C0770k0(context9);
                    } else if (c.w() != FluidEvents$InstantCardModel.c) {
                        c0773m = new H0(context9);
                    } else {
                        c0773m = new C0768j0(context9);
                    }
                } else if (!(event instanceof C0830d)) {
                    c0773m = (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.M) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.v)) ? new C0771l(context9, 1) : new C0754c0(context9, 1);
                } else {
                    InterfaceC0831e interfaceC0831e3 = ((C0830d) event).e;
                    if (!(interfaceC0831e3 instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o)) {
                        c0773m = new I0(context9);
                    } else if (!AbstractC0751b.c(AnimatorSceneType.SMALL_INSTANT_CARD_TO_CAPSULE_WITH_BLANK, ((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e3).e)) {
                        c0773m = new I0(context9);
                    } else {
                        c0773m = new J0(context9);
                    }
                }
                break;
            case 10:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Context context10 = this.b;
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context10, null).g;
                InstantContainer instantContainer = eVar != null ? eVar.getInstantContainer() : null;
                if (instantContainer == null || (uiState = instantContainer.getUiState()) == null || !uiState.b) {
                    c0773m = new K0(context10);
                } else {
                    com.oplus.systemui.plugins.seedling.card.ui.model.n uiState2 = instantContainer.getUiState();
                    if ((uiState2 != null ? uiState2.d : null) == null) {
                        c0773m = new K0(context10);
                    } else {
                        c0773m = new C0774m0(context10);
                    }
                }
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z12 = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
                Context context11 = this.b;
                if (z12 || (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.G)) {
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.x xVarH2 = event.h();
                    Intrinsics.checkNotNull(xVarH2, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents.InstantCardEventData");
                    com.oplus.systemui.plugins.seedling.statemachine.fluid.C c2 = (com.oplus.systemui.plugins.seedling.statemachine.fluid.C) xVarH2;
                    if (c2.j() != 5) {
                        c0773m = c2.w() != FluidEvents$InstantCardModel.c ? new C0754c0(context11, 4) : new C0754c0(context11, 3);
                    } else if (c2.w() != FluidEvents$InstantCardModel.c) {
                        c0773m = new C0764h0(context11, 1);
                    } else {
                        c0773m = new C0764h0(context11, 0);
                    }
                } else {
                    c0773m = (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.M) && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.v)) ? new C0771l(context11, 1) : new C0754c0(context11, 0);
                }
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z13 = event instanceof C0830d;
                Context context12 = this.b;
                if (!z13) {
                    c0773m = new C0763h(context12, false);
                } else {
                    InterfaceC0831e interfaceC0831e4 = ((C0830d) event).e;
                    if ((interfaceC0831e4 instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) && ((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e4).c) {
                        c0773m = new C0759f(context12);
                    } else {
                        c0773m = new C0763h(context12, false);
                    }
                }
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                c0773m = new C(this.b);
                break;
            default:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                boolean z14 = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
                Context context13 = this.b;
                c0773m = (!z14 || ((com.oplus.systemui.plugins.seedling.statemachine.fluid.z) event).e.w() != FluidEvents$InstantCardModel.c) ? new F0(context13) : new C0758e0(context13);
                break;
        }
        return c0773m.a(seedlingContext);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.animation.c
    public final String getName() {
        switch (this.a) {
            case 0:
                return "capsuleToDoo";
            case 1:
                return "CAPSULE_TO_CARD";
            case 2:
                return "capsuleToInstantCard";
            case 3:
                return "capsuleToStart";
            case 4:
                return "CARD_STATE_DOO";
            case 5:
                return "CARD_TO_CAPSULE";
            case 6:
                return "cardToInstantCard";
            case 7:
                return "CARD_TO_START";
            case 8:
                return "InstantCardStateDooSceneDispatcher";
            case 9:
                return "instantCardToCapsule";
            case 10:
                return "instantCardToCard";
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                return "instantCardToStart";
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                return "startToCapsule";
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                return "START_TO_CARD";
            default:
                return "StartToInstantCardSceneBuilder";
        }
    }
}
