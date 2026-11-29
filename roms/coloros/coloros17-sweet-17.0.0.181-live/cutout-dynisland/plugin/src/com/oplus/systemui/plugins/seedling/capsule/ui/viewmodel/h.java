package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h implements com.oplus.systemui.plugins.seedling.statemachine.event.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void a() {
        switch (this.a) {
            case 0:
                com.oplus.systemui.plugins.common.util.o.B("Capsule", "BaseCapsuleContainerViewModel", com.heytap.log.a.j(new StringBuilder("jump refused: item="), (String) this.d, ", should not happen!"), 8);
                b();
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void b() {
        com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar;
        switch (this.a) {
            case 0:
                ((u) this.b).y = false;
                com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", "remove mark to recover: item=".concat((String) this.d), null, 8);
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) this.c;
                if (aVar != null && (cVar = aVar.o) != null) {
                    com.oplus.systemui.plugins.seedling.data.interactor.m mVar = com.oplus.systemui.plugins.seedling.data.interactor.m.o;
                    com.oplus.systemui.plugins.seedling.data.interactor.n nVar = cVar.a;
                    mVar.i(nVar, nVar.c.d(com.oplus.systemui.plugins.seedling.data.interactor.r.g), true);
                    break;
                }
                break;
            case 1:
                break;
            default:
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "accept showInstantCardWithTime--" + ((com.oplus.systemui.plugins.seedling.card.data.model.a) this.b).e, null, 8);
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s sVar = (com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s) this.d;
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar2 = (com.oplus.systemui.plugins.seedling.card.data.model.a) this.c;
                sVar.p(aVar2);
                sVar.c.Q(aVar2.e, aVar2.a);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void onStart() {
        com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar;
        switch (this.a) {
            case 0:
                u uVar = (u) this.b;
                uVar.y = true;
                uVar.x("mark to delete: item=" + ((String) this.d));
                uVar.z = true;
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) this.c;
                if (aVar != null && (cVar = aVar.o) != null) {
                    com.oplus.systemui.plugins.seedling.data.interactor.m mVar = com.oplus.systemui.plugins.seedling.data.interactor.m.o;
                    com.oplus.systemui.plugins.seedling.data.interactor.n nVar = cVar.a;
                    com.oplus.systemui.plugins.seedling.data.interactor.r rVar = nVar.c;
                    com.oplus.systemui.plugins.seedling.data.interactor.r newState = com.oplus.systemui.plugins.seedling.data.interactor.r.g;
                    rVar.getClass();
                    Intrinsics.checkNotNullParameter(newState, "newState");
                    mVar.i(nVar, rVar.c(newState), true);
                    break;
                }
                break;
            case 1:
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar2 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) this.c;
                u uVar2 = (u) this.b;
                uVar2.G(aVar2.a, aVar2.v, false, false);
                uVar2.s.u();
                uVar2.g = (com.oplus.systemui.plugins.seedling.capsule.ui.model.f) this.d;
                break;
        }
    }

    public h(u uVar, com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar, com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar) {
        this.a = 1;
        this.b = uVar;
        this.c = aVar;
        this.d = fVar;
    }
}
