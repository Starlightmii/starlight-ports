package com.oplus.systemui.plugins.seedling.animatorscenes;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.StateMachineListener$Action;
import com.oplus.systemui.plugins.seedling.engine.taskengine.ActionStatus;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.systemui.plugins.seedling.statemachine.event.AnimatorStatus;
import java.util.LinkedHashMap;
import java.util.function.Consumer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w0 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar;
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar2;
        com.oplus.systemui.plugins.livealert.lib.c cVarB;
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar3;
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar4;
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar5;
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar6;
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar7;
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar8;
        switch (this.a) {
            case 0:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r it = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = (com.oplus.systemui.plugins.seedling.statemachine.event.b) this.b;
                bVar.n = AnimatorStatus.b;
                bVar.e(((C0) this.c).f());
                return;
            case 1:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r it2 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                ActionStatus actionStatusK = ((com.oplus.systemui.plugins.seedling.statemachine.animation.b) this.c).k();
                ActionStatus actionStatus = ActionStatus.d;
                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar2 = (com.oplus.systemui.plugins.seedling.statemachine.event.b) this.b;
                if (actionStatusK == actionStatus) {
                    bVar2.getClass();
                    bVar2.n = AnimatorStatus.c;
                } else {
                    bVar2.getClass();
                    bVar2.n = AnimatorStatus.d;
                }
                bVar2.e(AnimatorSceneType.NONE);
                return;
            case 2:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it3 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                com.oplus.systemui.plugins.seedling.card.ui.model.l lVar = com.oplus.systemui.plugins.seedling.card.ui.model.l.i;
                com.heytap.log.core.bean.b bVar3 = (com.heytap.log.core.bean.b) this.b;
                boolean zAreEqual = Intrinsics.areEqual(bVar3, lVar);
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s sVar = (com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s) this.c;
                if (zAreEqual) {
                    com.oplus.systemui.plugins.seedling.card.data.model.a aVar9 = sVar.f;
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", com.heytap.log.a.B("handleLongClick, key: ", aVar9 != null ? aVar9.a : null), null, 8);
                    CallHandler.Companion.getInstance().schedForEventTriggered("InstantLongClick", true);
                    if (sVar.g && (aVar8 = sVar.f) != null && aVar8.f) {
                        sVar.h();
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(bVar3, com.oplus.systemui.plugins.seedling.card.ui.model.l.e)) {
                    com.oplus.systemui.plugins.seedling.card.data.model.a aVar10 = sVar.f;
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", com.heytap.log.a.B("handleClick, key: ", aVar10 != null ? aVar10.a : null), null, 8);
                    if (sVar.g && (aVar7 = sVar.f) != null && aVar7.f) {
                        sVar.h();
                        return;
                    }
                    CallHandler.Companion.getInstance().schedForEventTriggered("InstantClick", true);
                    com.oplus.systemui.plugins.seedling.card.data.model.a aVar11 = sVar.f;
                    if (aVar11 != null) {
                        sVar.r(3, aVar11.a, null);
                        com.oplus.systemui.plugins.seedling.card.data.model.a aVar12 = sVar.f;
                        if (aVar12 != null) {
                            boolean z = sVar.g;
                            com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar = aVar12.k;
                            if (z) {
                                cVar.b(kotlin.collections.a.E());
                                return;
                            } else if (aVar12.f) {
                                cVar.b(kotlin.collections.a.E());
                                return;
                            } else {
                                cVar.b(kotlin.collections.a.E());
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(bVar3, com.oplus.systemui.plugins.seedling.card.ui.model.l.f)) {
                    sVar.getClass();
                    CallHandler.Companion.getInstance().schedForEventTriggered("InstantClickBlank", true);
                    if (sVar.g || (aVar6 = sVar.f) == null || !aVar6.f || !sVar.j) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder("handleClickBlank, key: ");
                    String str = aVar6.a;
                    sb.append(str);
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", sb.toString(), null, 8);
                    sVar.g = true;
                    sVar.j = false;
                    sVar.c.M(str);
                    sVar.q(aVar6, 2, true);
                    return;
                }
                if (Intrinsics.areEqual(bVar3, com.oplus.systemui.plugins.seedling.card.ui.model.l.j)) {
                    sVar.getClass();
                    CallHandler.Companion.getInstance().schedForEventTriggered("InstantNavigationKey", true);
                    if (sVar.g || (aVar5 = sVar.f) == null || !aVar5.f || !sVar.j) {
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder("handleNavigationKey, key: ");
                    String str2 = aVar5.a;
                    sb2.append(str2);
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", sb2.toString(), null, 8);
                    sVar.g = true;
                    sVar.j = false;
                    sVar.c.M(str2);
                    sVar.q(aVar5, 2, true);
                    return;
                }
                if (Intrinsics.areEqual(bVar3, com.oplus.systemui.plugins.seedling.card.ui.model.l.m)) {
                    sVar.getClass();
                    CallHandler.Companion.getInstance().schedForEventTriggered("InstantSwipeUp", true);
                    if (!sVar.g && (aVar4 = sVar.f) != null && aVar4.f) {
                        StringBuilder sb3 = new StringBuilder("handleSwipeUp, key: ");
                        String str3 = aVar4.a;
                        sb3.append(str3);
                        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", sb3.toString(), null, 8);
                        sVar.g = true;
                        sVar.j = false;
                        sVar.c.M(str3);
                        sVar.q(aVar4, 2, true);
                    }
                    com.oplus.systemui.plugins.seedling.card.data.model.a aVar13 = sVar.f;
                    if (aVar13 != null) {
                        sVar.r(7, aVar13.a, null);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(bVar3, com.oplus.systemui.plugins.seedling.card.ui.model.l.k) || Intrinsics.areEqual(bVar3, com.oplus.systemui.plugins.seedling.card.ui.model.l.l)) {
                    sVar.getClass();
                    CallHandler.Companion.getInstance().schedForEventTriggered("InstantSwipeLeftOrRight", true);
                    com.oplus.systemui.plugins.seedling.card.data.model.a aVar14 = sVar.f;
                    if (aVar14 != null) {
                        sVar.r(11, aVar14.a, null);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(bVar3, com.oplus.systemui.plugins.seedling.card.ui.model.l.c)) {
                    com.oplus.systemui.plugins.seedling.card.data.model.a aVar15 = sVar.f;
                    if (aVar15 != null) {
                        boolean z2 = sVar.g;
                        StringBuilder sb4 = new StringBuilder("handleActionDown, key: ");
                        String str4 = aVar15.a;
                        sb4.append(str4);
                        sb4.append(",isSmall:");
                        sb4.append(z2);
                        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", sb4.toString(), null, 8);
                        if (sVar.g) {
                            return;
                        }
                        sVar.c.M(str4);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(bVar3, com.oplus.systemui.plugins.seedling.card.ui.model.l.d)) {
                    com.oplus.systemui.plugins.seedling.card.data.model.a aVar16 = sVar.f;
                    if (aVar16 != null) {
                        boolean z3 = sVar.g;
                        StringBuilder sb5 = new StringBuilder("handleActionUp, key: ");
                        String str5 = aVar16.a;
                        sb5.append(str5);
                        sb5.append(", time: ");
                        long j = aVar16.e;
                        sb5.append(j);
                        sb5.append(",isSmall:");
                        sb5.append(z3);
                        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", sb5.toString(), null, 8);
                        if (sVar.g || sVar.j) {
                            return;
                        }
                        sVar.p(aVar16);
                        sVar.c.Q(j, str5);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(bVar3, com.oplus.systemui.plugins.seedling.card.ui.model.l.g)) {
                    if (sVar.g || (aVar3 = sVar.f) == null || !aVar3.f) {
                        return;
                    }
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "closeService", null, 8);
                    com.oplus.systemui.plugins.seedling.card.data.model.a aVar17 = sVar.f;
                    if (aVar17 != null) {
                        sVar.c.M(aVar17.a);
                        sVar.d.remove(aVar17);
                        aVar17.k.c();
                        sVar.n();
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(bVar3, com.oplus.systemui.plugins.seedling.card.ui.model.l.h)) {
                    if (!Intrinsics.areEqual(bVar3, com.oplus.systemui.plugins.seedling.card.ui.model.m.c)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    sVar.getClass();
                    CallHandler.Companion.getInstance().schedForEventTriggered("InstantCollapse", true);
                    if (sVar.g || (aVar = sVar.f) == null || !aVar.f) {
                        return;
                    }
                    StringBuilder sb6 = new StringBuilder("handleCollapse, key: ");
                    String str6 = aVar.a;
                    sb6.append(str6);
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", sb6.toString(), null, 8);
                    sVar.g = true;
                    sVar.j = false;
                    sVar.c.M(str6);
                    sVar.q(aVar, 2, false);
                    return;
                }
                if (sVar.g || (aVar2 = sVar.f) == null || !aVar2.f) {
                    return;
                }
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "disableSubdomain", null, 8);
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar18 = sVar.f;
                if (aVar18 != null) {
                    sVar.c.M(aVar18.a);
                    sVar.d.remove(aVar18);
                    com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar2 = aVar18.k;
                    com.oplus.systemui.plugins.seedling.data.interactor.m mVar = com.oplus.systemui.plugins.seedling.data.interactor.m.o;
                    mVar.getClass();
                    com.oplus.systemui.plugins.seedling.data.interactor.n model = cVar2.a;
                    Intrinsics.checkNotNullParameter(model, "model");
                    LinkedHashMap linkedHashMap = mVar.b;
                    com.oplus.systemui.plugins.livealert.lib.m mVar2 = model.a;
                    com.oplus.systemui.plugins.livealert.lib.d dVar = (com.oplus.systemui.plugins.livealert.lib.d) linkedHashMap.get(mVar2.getSourceType());
                    if (dVar != null && (cVarB = dVar.b()) != null) {
                        cVarB.d(mVar2);
                    }
                    sVar.n();
                    return;
                }
                return;
            case 3:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.r it4 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.r) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                ((AbstractC0825d) this.b).d = (String) this.c;
                return;
            case 4:
                InterfaceC0826e it5 = (InterfaceC0826e) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.n nVar = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.n) this.b;
                it5.a(nVar.a, nVar.b, ((com.oplus.systemui.plugins.seedling.engine.statemachineengine.p) this.c).b);
                return;
            case 5:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.f it6 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.f) obj;
                Intrinsics.checkNotNullParameter(it6, "it");
                it6.c(((com.oplus.systemui.plugins.seedling.engine.statemachineengine.q) this.b).f(), ((com.oplus.systemui.plugins.seedling.engine.statemachineengine.p) this.c).b);
                return;
            default:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.C it7 = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.C) obj;
                Intrinsics.checkNotNullParameter(it7, "it");
                it7.a((StateMachineListener$Action) this.b, ((com.oplus.systemui.plugins.seedling.engine.statemachineengine.p) this.c).b);
                return;
        }
    }

    public /* synthetic */ w0(com.oplus.systemui.plugins.seedling.statemachine.animation.b bVar, com.oplus.systemui.plugins.seedling.statemachine.event.b bVar2) {
        this.a = 1;
        this.c = bVar;
        this.b = bVar2;
    }
}
