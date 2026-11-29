package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0810c implements Function1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ u c;

    public /* synthetic */ C0810c(u uVar, int i) {
        this.b = i;
        this.c = uVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b8  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar;
        Object obj2;
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar2;
        com.oplus.systemui.plugins.seedling.capsule.data.model.a data;
        Object obj3 = null;
        u uVar = this.c;
        int i = 0;
        switch (this.b) {
            case 0:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                uVar.k = false;
                int i2 = uVar.j;
                uVar.x("cancelPostApply");
                if (uVar.i) {
                    uVar.i = false;
                    uVar.j = 0;
                    com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                    com.oplus.systemui.plugins.seedling.statemachine.i.k(uVar.B);
                }
                uVar.g(i2, false);
                break;
            case 1:
                String it2 = (String) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                com.oplus.systemui.plugins.common.util.o.t("Capsule", "BaseCapsuleContainerViewModel", "start restore showing capsule!");
                if (!uVar.m.isEmpty()) {
                    com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar3 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) uVar.m.get(0);
                    if (!Intrinsics.areEqual(aVar3.a, uVar.n)) {
                        uVar.G(aVar3.a, aVar3.v, false, true);
                        uVar.A(0);
                    }
                }
                uVar.s.i("seizeCapsule");
                break;
            case 2:
                String key = (String) obj;
                Intrinsics.checkNotNullParameter(key, "it");
                uVar.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                uVar.x("hideService");
                ArrayList arrayList = uVar.m;
                int size = arrayList.size();
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    if (Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj4).a, key)) {
                        obj3 = obj4;
                        aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj3;
                        if (aVar != null) {
                            com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar = aVar.o;
                            cVar.getClass();
                            com.oplus.systemui.plugins.seedling.data.interactor.m mVar = com.oplus.systemui.plugins.seedling.data.interactor.m.o;
                            com.oplus.systemui.plugins.seedling.data.interactor.n nVar = cVar.a;
                            com.oplus.systemui.plugins.seedling.data.interactor.r rVar = nVar.c;
                            com.oplus.systemui.plugins.seedling.data.interactor.r newState = com.oplus.systemui.plugins.seedling.data.interactor.r.d;
                            rVar.getClass();
                            Intrinsics.checkNotNullParameter(newState, "newState");
                            mVar.i(nVar, rVar.c(newState), true);
                        }
                        break;
                    }
                }
                aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj3;
                if (aVar != null) {
                    com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar2 = aVar.o;
                    cVar2.getClass();
                    com.oplus.systemui.plugins.seedling.data.interactor.m mVar2 = com.oplus.systemui.plugins.seedling.data.interactor.m.o;
                    com.oplus.systemui.plugins.seedling.data.interactor.n nVar2 = cVar2.a;
                    com.oplus.systemui.plugins.seedling.data.interactor.r rVar2 = nVar2.c;
                    com.oplus.systemui.plugins.seedling.data.interactor.r newState2 = com.oplus.systemui.plugins.seedling.data.interactor.r.d;
                    rVar2.getClass();
                    Intrinsics.checkNotNullParameter(newState2, "newState");
                    mVar2.i(nVar2, rVar2.c(newState2), true);
                }
                break;
            default:
                String it3 = (String) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                u uVar2 = this.c;
                ContentState contentState = uVar2.g.c;
                ContentState contentState2 = ContentState.d;
                com.heytap.log.collect.auto.d dVar = uVar2.s;
                if (contentState == contentState2) {
                    ArrayList arrayList2 = uVar2.m;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    do {
                        if (i3 < size2) {
                            obj2 = arrayList2.get(i3);
                            i3++;
                            data = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2;
                            Intrinsics.checkNotNullParameter(data, "data");
                            if (data.h != 0) {
                                Intrinsics.checkNotNullParameter(data, "data");
                            }
                        } else {
                            obj2 = null;
                        }
                        aVar2 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2;
                        if (aVar2 != null) {
                            com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", "hideToShow by T0 level capsule!", null, 8);
                            uVar2.G(aVar2.a, aVar2.v, false, true);
                            dVar.u();
                            com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar = uVar2.g;
                            uVar2.f = fVar;
                            uVar2.g = com.oplus.systemui.plugins.seedling.capsule.ui.model.f.a(fVar, uVar2.n, ContentState.b, 1);
                            com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CAPSULE_SLIDE", u.m(uVar2, Boolean.FALSE, false, false, uVar2.f, uVar2.g, 155), null));
                        }
                    } while (!data.E);
                    aVar2 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2;
                    if (aVar2 != null) {
                        com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", "hideToShow by T0 level capsule!", null, 8);
                        uVar2.G(aVar2.a, aVar2.v, false, true);
                        dVar.u();
                        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar2 = uVar2.g;
                        uVar2.f = fVar2;
                        uVar2.g = com.oplus.systemui.plugins.seedling.capsule.ui.model.f.a(fVar2, uVar2.n, ContentState.b, 1);
                        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CAPSULE_SLIDE", u.m(uVar2, Boolean.FALSE, false, false, uVar2.f, uVar2.g, 155), null));
                    }
                }
                dVar.i("call");
                break;
        }
        return Unit.a;
    }
}
