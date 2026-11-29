package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import android.content.Context;
import com.oplus.systemui.plugins.r8.C0108d;
import com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0751b;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e;
import com.oplus.systemui.plugins.seedling.statemachine.event.AnimatorStatus;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y implements InterfaceC0826e {
    public final /* synthetic */ z a;
    public final /* synthetic */ Context b;

    public y(z zVar, Context context) {
        this.a = zVar;
        this.b = context;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e
    public final void a(AbstractC0825d source, AbstractC0825d target, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(arg, "arg");
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e
    public final void b(AbstractC0825d source, AbstractC0825d target, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(arg, "arg");
        String str = target.i;
        boolean zAreEqual = Intrinsics.areEqual(str, "CAPSULE_STATE");
        z zVar = this.a;
        if (zAreEqual) {
            if (zVar.i && !zVar.k) {
                zVar.h(0);
            }
            zVar.s.w("SHOW_STATUS_BAR");
        } else if (Intrinsics.areEqual(str, "CARD_STATE")) {
            zVar.I();
        }
        com.oplus.systemui.plugins.seedling.capsule.l lVar = (com.oplus.systemui.plugins.seedling.capsule.l) com.oplus.systemui.plugins.seedling.capsule.l.e.getValue();
        boolean z = (target instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.card.a) | (target instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.card.b);
        if (z != lVar.c) {
            lVar.c = z;
            com.oplus.systemui.plugins.seedling.capsule.l.a(lVar);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e
    public final void c(AbstractC0825d source, AbstractC0825d target, com.oplus.systemui.plugins.seedling.engine.statemachineengine.r arg) {
        String str;
        boolean z;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(arg, "arg");
        String targetState = target.i;
        boolean zAreEqual = Intrinsics.areEqual(targetState, "START_STATE");
        String str2 = "Capsule";
        z zVar = this.a;
        if (zAreEqual) {
            zVar.getClass();
            if (u.r()) {
                com.heytap.log.collect.auto.d dVar = zVar.s;
                if (dVar.N("CANCEL_STATUS_BAR")) {
                    com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsuleContainerViewModel", "executeImmediate:target=" + target + ",event=" + arg.b.d, null, 8);
                    dVar.w("CANCEL_STATUS_BAR");
                }
            }
        }
        if (!Intrinsics.areEqual(targetState, "CARD_STATE")) {
            zVar.s.u();
        }
        if (Intrinsics.areEqual(targetState, "CAPSULE_STATE")) {
            z.K(zVar);
        }
        if (com.oplus.systemui.plugins.seedling.statemachine.i.a.a.n != AnimatorStatus.d) {
            com.oplus.systemui.plugins.seedling.capsule.h hVarI = com.oplus.systemui.plugins.seedling.capsule.i.e.u(this.b).i(zVar.l);
            boolean z2 = Intrinsics.areEqual(targetState, "CAPSULE_STATE") && !zVar.t();
            if (AbstractC0751b.a()) {
                if (hVarI != null) {
                    hVarI.y(z2, false);
                }
            } else if (hVarI != null) {
                hVarI.y(z2, zVar.t());
            }
        }
        if (Intrinsics.areEqual(source.i, "CAPSULE_STATE") && !Intrinsics.areEqual(targetState, "CAPSULE_STATE")) {
            com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar2 = zVar.J;
            if (fVar2 != null && (fVar = zVar.K) != null) {
                super/*com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u*/.D(fVar2, fVar, zVar.L);
            }
            zVar.J = null;
            zVar.K = null;
        }
        com.oplus.systemui.plugins.seedling.capsule.strategy.d dVar2 = zVar.t;
        String sourceState = source.i;
        if (dVar2 != null) {
            ContentState contentState = zVar.g.c;
            C0822a c0822a = arg.b;
            Intrinsics.checkNotNullParameter(contentState, "contentState");
            Intrinsics.checkNotNullParameter(sourceState, "sourceState");
            Intrinsics.checkNotNullParameter(targetState, "targetState");
            String eventName = c0822a.d;
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            dVar2.g = contentState;
            boolean z3 = Intrinsics.areEqual(targetState, "CAPSULE_STATE") && dVar2.h();
            com.heytap.log.collect.auto.d dVar3 = dVar2.a;
            if (z3) {
                long jD = dVar3.D();
                z = z3;
                str = "targetState";
                str2 = "Capsule";
                com.oplus.systemui.plugins.common.util.o.d(str2, "CapsuleBubbleEx", "remainingTime: " + jD, null, 8);
                if (!com.heytap.log.core.bean.b.z(dVar2.c) || jD < 0 || !Intrinsics.areEqual(eventName, "EVENT_KEYGUARD_OFF")) {
                }
            } else {
                str = "targetState";
                z = z3;
            }
            if (z) {
                dVar2.o();
                dVar3.s(-1L, "capsuleToBubble");
            } else if (Intrinsics.areEqual(eventName, "EVENT_KEYGUARD_ON") && com.heytap.log.core.bean.b.z(dVar2.c) && dVar2.i() && Intrinsics.areEqual(sourceState, "CAPSULE_STATE") && Intrinsics.areEqual(targetState, "START_STATE")) {
                com.oplus.systemui.plugins.common.util.o.d(str2, "CapsuleBubbleEx", "onStateChanged: CAPSULE_TO_START", null, 8);
                dVar3.O("capsuleToBubble");
            } else if (Intrinsics.areEqual(sourceState, "CAPSULE_STATE") && ((Intrinsics.areEqual(targetState, "CARD_STATE") || Intrinsics.areEqual(targetState, "INSTANT_CARD_STATE") || Intrinsics.areEqual(targetState, "START_STATE")) && dVar2.i())) {
                dVar3.O("capsuleToBubble");
                dVar2.l(false);
            }
        } else {
            str = "targetState";
        }
        C0108d c0108d = zVar.u;
        if (c0108d != null) {
            ContentState contentState2 = zVar.g.c;
            Intrinsics.checkNotNullParameter(contentState2, "contentState");
            Intrinsics.checkNotNullParameter(sourceState, "sourceState");
            Intrinsics.checkNotNullParameter(targetState, str);
            StringBuilder sb = new StringBuilder("onStateChanged: sourceState:");
            com.heytap.log.a.z(sb, sourceState, ", targetState:", targetState, ", contentState:");
            sb.append(contentState2);
            com.oplus.systemui.plugins.common.util.o.t(str2, "CapsuleVisEx", sb.toString());
            if (!Intrinsics.areEqual(sourceState, "CAPSULE_STATE") || !Intrinsics.areEqual(targetState, "CARD_STATE")) {
                if (contentState2 == ContentState.d || !Intrinsics.areEqual(sourceState, "CAPSULE_STATE") || Intrinsics.areEqual(targetState, "CAPSULE_STATE")) {
                    return;
                }
                c0108d.d();
                return;
            }
            c0108d.d();
            ContentState contentState3 = ContentState.b;
            l lVar = (l) c0108d.c;
            lVar.getClass();
            Intrinsics.checkNotNullParameter(contentState3, "contentState");
            u uVar = lVar.a;
            if (!Intrinsics.areEqual(uVar.n, uVar.v) || uVar.m.isEmpty()) {
                return;
            }
            uVar.G(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) uVar.m.get(0)).a, ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) uVar.m.get(0)).v, false, true);
            com.oplus.systemui.plugins.seedling.capsule.ui.model.f newUiState = uVar.j(contentState3);
            Intrinsics.checkNotNullParameter(newUiState, "newUiState");
            uVar.g = newUiState;
            com.oplus.systemui.plugins.baseservice.common.d dVar4 = uVar.d;
            if (dVar4 != null) {
                dVar4.I(newUiState);
            }
        }
    }
}
