package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.oplus.systemui.plugins.seedling.statemachine.event.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    private final void c() {
    }

    private final void d() {
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void a() {
        com.oplus.systemui.plugins.seedling.capsule.n nVar;
        switch (this.a) {
            case 0:
                b();
                break;
            case 1:
                if (Intrinsics.areEqual((String) this.b, "EVENT_KEYGUARD_OFF") && (nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(((o) this.c).a).c) != null) {
                    Intrinsics.checkNotNullParameter("keyguard_off", "reason");
                    if (com.oplus.systemui.plugins.seedling.statemachine.i.a.a.j == AnimatorSceneType.NONE) {
                        nVar.C("keyguard_off");
                    }
                    break;
                }
                break;
            default:
                com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "InstantViewModel", "jump refused: item=" + ((com.oplus.systemui.plugins.seedling.card.data.model.a) this.c) + ", should not happen!", 8);
                ((s) this.b).l.getClass();
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void b() {
        com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar;
        switch (this.a) {
            case 0:
                ((h) this.b).n.b();
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) this.c;
                if (aVar != null && (cVar = aVar.k) != null) {
                    com.oplus.systemui.plugins.seedling.data.interactor.m mVar = com.oplus.systemui.plugins.seedling.data.interactor.m.o;
                    com.oplus.systemui.plugins.seedling.data.interactor.n nVar = cVar.a;
                    mVar.i(nVar, nVar.c.d(com.oplus.systemui.plugins.seedling.data.interactor.r.g), true);
                    break;
                }
                break;
            case 1:
                break;
            default:
                ((s) this.b).l.getClass();
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Iterable, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void onStart() {
        switch (this.a) {
            case 0:
                h hVar = (h) this.b;
                l lVar = hVar.m;
                if (lVar != null) {
                    lVar.b();
                }
                for (com.oplus.systemui.plugins.seedling.card.data.model.a aVar : hVar.e) {
                    if (aVar.k.h() == 2) {
                        aVar.k.c();
                    }
                }
                z.O.w(hVar.c).z = true;
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar2 = (com.oplus.systemui.plugins.seedling.card.data.model.a) this.c;
                if (aVar2 != null) {
                    com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar = aVar2.k;
                    com.oplus.systemui.plugins.seedling.data.interactor.m mVar = com.oplus.systemui.plugins.seedling.data.interactor.m.o;
                    com.oplus.systemui.plugins.seedling.data.interactor.n nVar = cVar.a;
                    com.oplus.systemui.plugins.seedling.data.interactor.r rVar = nVar.c;
                    com.oplus.systemui.plugins.seedling.data.interactor.r newState = com.oplus.systemui.plugins.seedling.data.interactor.r.g;
                    rVar.getClass();
                    Intrinsics.checkNotNullParameter(newState, "newState");
                    mVar.i(nVar, rVar.c(newState), true);
                }
                break;
            case 1:
                break;
            default:
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "onStart: clear instant data", null, 8);
                s sVar = (s) this.b;
                if (sVar.h) {
                    sVar.h = false;
                }
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar3 = (com.oplus.systemui.plugins.seedling.card.data.model.a) this.c;
                sVar.c.M(aVar3.a);
                sVar.d.remove(aVar3);
                sVar.f = null;
                sVar.e = null;
                aVar3.k.c();
                break;
        }
    }
}
