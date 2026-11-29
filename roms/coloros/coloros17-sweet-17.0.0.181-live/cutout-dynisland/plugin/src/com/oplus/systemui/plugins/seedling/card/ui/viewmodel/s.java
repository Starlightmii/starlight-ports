package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import android.content.Context;
import android.view.View;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.livealert.seedling.origin.z;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0751b;
import com.oplus.systemui.plugins.seedling.animatorscenes.w0;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0807p;
import com.oplus.systemui.plugins.seedling.card.animation.y;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents$InstantCardModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s extends com.oplus.systemui.plugins.seedling.base.b {
    public static final e o = new e(2);
    public static volatile s p;
    public final com.heytap.log.collect.auto.d c;
    public final ArrayList d;
    public com.oplus.systemui.plugins.seedling.card.ui.model.n e;
    public com.oplus.systemui.plugins.seedling.card.data.model.a f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public SeedlingPlugin.IStub k;
    public final r l;
    public com.oplus.systemui.plugins.baseservice.common.d m;
    public final p n;

    public s(Context context) {
        super(context);
        com.heytap.log.collect.auto.d dVar = new com.heytap.log.collect.auto.d(18);
        dVar.c = new LinkedHashMap();
        dVar.d = new LinkedHashMap();
        this.c = dVar;
        this.d = new ArrayList();
        this.h = true;
        this.l = new r(0);
        this.n = new p(this);
        this.b = new p(this);
    }

    public static q i(s sVar, com.oplus.systemui.plugins.seedling.card.data.model.a aVar, int i, boolean z, int i2) {
        boolean z2 = (i2 & 1) == 0;
        int i3 = (i2 & 4) != 0 ? 0 : i;
        boolean z3 = (i2 & 8) != 0 ? false : z;
        sVar.getClass();
        return new q(z2, aVar, sVar, i3, z3);
    }

    public static boolean j() {
        com.oplus.systemui.plugins.baseservice.g gVar = com.oplus.systemui.plugins.seedling.state.q.i.D().c;
        return gVar.e && !gVar.b;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static boolean l(com.oplus.systemui.plugins.seedling.card.data.model.a cardModel) {
        if (j()) {
            Intrinsics.checkNotNullParameter(cardModel, "cardModel");
            com.oplus.systemui.plugins.seedling.data.config.e eVar = cardModel.s;
            if (eVar != null && eVar.d == 1) {
                if (cardModel.h) {
                    return false;
                }
            }
        } else if (cardModel.h) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.b
    public final com.oplus.systemui.plugins.seedling.common.transition.e b(View view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar = this.f;
        boolean z = false;
        if (aVar != null && k(aVar) != FluidEvents$InstantCardModel.c) {
            z = true;
        }
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "getAnimatorController: isSmallCard=" + z + ", view=" + view, null, 8);
        if (z) {
            return new C0807p(view, view);
        }
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = this.e;
        if (nVar == null || (view2 = nVar.d) == null) {
            return null;
        }
        return new y(this.a, view2);
    }

    public final void e() {
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "closeCurrentService", null, 8);
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar = this.f;
        if (aVar != null) {
            this.c.M(aVar.a);
            this.d.remove(aVar);
            aVar.k.c();
        }
    }

    public final void f(List list, boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "closeServices", null, 8);
        if (z) {
            this.d.clear();
            com.oplus.systemui.plugins.seedling.card.data.model.a aVar = this.f;
            if (aVar != null) {
                this.f = null;
                this.e = null;
                this.c.M(aVar.a);
            }
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).k.c();
            }
        }
    }

    public final void g(com.heytap.log.core.bean.b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "receive action:" + action, null, 8);
        if (Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "INSTANT_CARD_STATE")) {
            if (this.f == null) {
                return;
            }
            int i = 2;
            com.oplus.systemui.plugins.seedling.statemachine.i.m(new w0(i, action, this), new com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.f(i, action));
            return;
        }
        com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "InstantViewModel", "no dispatch: " + action + ", state: " + com.oplus.systemui.plugins.seedling.statemachine.i.b(), 8);
    }

    public final void h() {
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar = this.f;
        if (aVar != null) {
            this.g = false;
            this.j = true;
            this.c.M(aVar.a);
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "show instantCard without time", null, 8);
            o(aVar);
            com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_DATA_INSTANT", i(this, aVar, 3, true, 1), new r(1)));
        }
    }

    public final FluidEvents$InstantCardModel k(com.oplus.systemui.plugins.seedling.card.data.model.a aVar) {
        if (this.g) {
            return FluidEvents$InstantCardModel.b;
        }
        return aVar.f ? FluidEvents$InstantCardModel.c : FluidEvents$InstantCardModel.d;
    }

    public final void m(boolean z) {
        this.i = z;
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = this.e;
        if (nVar != null) {
            nVar.e.d(nVar.c, z);
        }
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVar2 = this.e;
        if (nVar2 != null) {
            nVar2.e.d(nVar2.d, this.i);
        }
    }

    public final void n() {
        ArrayList arrayList = this.d;
        arrayList.removeIf(new com.oplus.systemui.livealert.notification.source.e(5, new com.oplus.systemui.livealert.classic.origin.m(12)));
        arrayList.removeIf(new com.oplus.systemui.livealert.notification.source.e(6, new com.oplus.systemui.livealert.seedling.source.g(6, this)));
        boolean zIsEmpty = arrayList.isEmpty();
        com.heytap.log.collect.auto.d dVar = this.c;
        if (zIsEmpty) {
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "list is null", null, 8);
            com.oplus.systemui.plugins.seedling.card.data.model.a aVar = this.f;
            if (aVar != null) {
                this.f = null;
                dVar.M(aVar.a);
                com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_DATA_INSTANT", i(this, aVar, 0, false, 13), new com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.m(4, this)));
                return;
            }
            return;
        }
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "start executing instantCard preemption logic", null, 8);
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar2 = (com.oplus.systemui.plugins.seedling.card.data.model.a) arrayList.get(0);
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar3 = this.f;
        int i = -1;
        if (aVar3 == null) {
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", AbstractC0517rj.j("no old instantCard, show new instantCard, immersive:", j()), null, 8);
            this.g = l(aVar2);
            this.j = false;
            q(aVar2, -1, false);
            return;
        }
        if (Intrinsics.areEqual(aVar3.a, aVar2.a)) {
            com.oplus.systemui.plugins.seedling.card.data.model.a aVar4 = this.f;
            if (aVar4 != null && aVar4.q == aVar2.q) {
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "continue show old instantCard", null, 8);
                return;
            }
            this.f = aVar2;
            if (this.j) {
                return;
            }
            StringBuilder sb = new StringBuilder("restartTiming, key: ");
            String str = aVar2.a;
            sb.append(str);
            sb.append(", time: ");
            long j = aVar2.e;
            sb.append(j);
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", sb.toString(), null, 8);
            dVar.M(str);
            p(aVar2);
            dVar.Q(j, str);
            return;
        }
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar5 = this.f;
        Intrinsics.checkNotNull(aVar5);
        boolean zL = l(aVar2);
        FluidEvents$InstantCardModel fluidEvents$InstantCardModelK = k(aVar5);
        FluidEvents$InstantCardModel fluidEvents$InstantCardModel = FluidEvents$InstantCardModel.c;
        com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar = aVar2.i;
        if (fluidEvents$InstantCardModelK == fluidEvents$InstantCardModel) {
            if (!zL && cVar.e() != null) {
                i = 1;
            } else if (cVar.f() != null) {
                i = 2;
            }
        } else if (aVar5.i.f() != null) {
            if (!zL && cVar.e() != null) {
                i = 3;
            } else if (cVar.f() != null) {
                int i2 = aVar5.C;
                int i3 = aVar2.C;
                i = (i2 == i3 && AbstractC0751b.b(i3)) ? 6 : 4;
            }
        }
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "getInstantDateEvent, instantAnimationEvent:" + i + ", view:" + aVar5.i.e(), null, 8);
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar6 = this.f;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "show new instantCard, immersive:" + j() + ", instantAnimationEvent:" + i, null, 8);
        this.g = l(aVar2);
        q(aVar2, i, false);
        if (this.h) {
            com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", "remove old instantCard", null, 8);
            if (aVar6 != null) {
                dVar.M(aVar6.a);
                aVar6.k.c();
                arrayList.remove(aVar6);
                com.oplus.systemui.plugins.common.track.k.g.r().f(this.a, "", "", AbstractC0324kl.B(aVar6.x), AbstractC0324kl.B(aVar2.x));
            }
        }
    }

    public final void o(com.oplus.systemui.plugins.seedling.card.data.model.a aVar) {
        View viewE = aVar.i.e();
        com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar = aVar.i;
        com.heytap.log.collect.auto.d dVar = aVar.l;
        com.oplus.systemui.plugins.seedling.card.data.repo.d dVar2 = aVar.j;
        if (viewE != null) {
            com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = new com.oplus.systemui.plugins.seedling.card.ui.model.n(aVar.a, !this.g, cVar.f(), viewE, dVar2, dVar);
            this.e = nVar;
            com.oplus.systemui.plugins.baseservice.common.d dVar3 = this.m;
            if (dVar3 != null) {
                dVar3.J(nVar);
                return;
            }
            return;
        }
        boolean z = this.g;
        boolean z2 = !z;
        int i = z ? 1 : 2;
        View viewF = cVar.f();
        if (viewF == null) {
            com.oplus.systemui.plugins.common.util.o.B("Capsule", "CardsRepository", "createIrregularView null", 8);
        } else {
            Object objF = dVar2.a.F(viewF);
            if (objF instanceof com.oplus.systemui.plugins.livealert.lib.a) {
                ((com.oplus.systemui.plugins.livealert.lib.a) objF).F(i);
            }
        }
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVar2 = new com.oplus.systemui.plugins.seedling.card.ui.model.n(aVar.a, z2, viewF, viewE, dVar2, dVar);
        this.e = nVar2;
        this.g = true;
        com.oplus.systemui.plugins.baseservice.common.d dVar4 = this.m;
        if (dVar4 != null) {
            dVar4.J(nVar2);
        }
    }

    public final void p(com.oplus.systemui.plugins.seedling.card.data.model.a aVar) {
        String key = aVar.a;
        z observe = new z(7, this, aVar);
        com.heytap.log.collect.auto.d dVar = this.c;
        dVar.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observe, "observe");
        ((LinkedHashMap) dVar.d).put(key, new com.oplus.systemui.livealert.classic.source.d(22, observe, key));
        ((LinkedHashMap) dVar.c).put(key, 5000L);
    }

    public final void q(com.oplus.systemui.plugins.seedling.card.data.model.a aVar, int i, boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", com.heytap.log.a.B("show instantCard with time, key:", aVar.a), null, 8);
        this.f = aVar;
        o(aVar);
        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_DATA_INSTANT", i(this, aVar, i, z, 1), new com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.h(aVar, this, aVar, 2)));
    }

    public final void r(int i, String str, String str2) {
        com.oplus.systemui.plugins.common.track.k kVarR = com.oplus.systemui.plugins.common.track.k.g.r();
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = new ArrayList(I6.W(arrayList));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).x);
        }
        boolean z = com.oplus.systemui.plugins.seedling.state.q.i.D().c.b;
        if (str2 == null) {
            str2 = com.heytap.log.core.bean.b.c(str, null, 0);
        }
        kVarR.g(this.a, str, arrayList2, z, i, str2, com.oplus.systemui.plugins.seedling.notification.c.g.w(this.a).b());
    }
}
