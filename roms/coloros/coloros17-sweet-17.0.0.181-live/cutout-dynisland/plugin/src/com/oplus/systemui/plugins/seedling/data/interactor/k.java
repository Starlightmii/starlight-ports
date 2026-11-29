package com.oplus.systemui.plugins.seedling.data.interactor;

import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.seedling.state.v;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k implements com.oplus.systemui.plugins.seedling.state.f {
    public final /* synthetic */ m a;

    public k(m mVar) {
        this.a = mVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void a() {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void b(int i) {
        com.oplus.systemui.plugins.common.util.n.a(new a(1, this.a));
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void c(final int i, final boolean z) {
        final m mVar = this.a;
        com.oplus.systemui.plugins.common.util.n.a(new Runnable() { // from class: com.oplus.systemui.plugins.seedling.data.interactor.h
            /* JADX WARN: Code duplicated, block: B:20:0x0079  */
            @Override // java.lang.Runnable
            public final void run() {
                n nVar;
                Object next;
                m mVar2 = mVar;
                for (Map.Entry entry : mVar2.h.entrySet()) {
                    EntryType entryType = (EntryType) entry.getKey();
                    List<com.oplus.systemui.plugins.livealert.lib.m> list = (List) entry.getValue();
                    List list2 = (List) mVar2.g.get(entryType);
                    for (com.oplus.systemui.plugins.livealert.lib.m mVar3 : list) {
                        int i2 = j.a[mVar3.getSourceType().ordinal()];
                        boolean z2 = z;
                        int i3 = i;
                        if (i2 == 1) {
                            if (list2 != null) {
                                Iterator it = list2.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                } while (!Intrinsics.areEqual(((n) next).a.getKey(), mVar3.getKey()));
                                nVar = (n) next;
                                if (nVar == null) {
                                    nVar = new n(mVar3);
                                    Object obj = com.oplus.systemui.plugins.seedling.data.config.n.h;
                                    nVar.d = com.heytap.log.strategy.f.z().f(mVar3.q());
                                }
                            } else {
                                nVar = new n(mVar3);
                                Object obj2 = com.oplus.systemui.plugins.seedling.data.config.n.h;
                                nVar.d = com.heytap.log.strategy.f.z().f(mVar3.q());
                            }
                            com.oplus.systemui.plugins.livealert.lib.h hVarE = nVar.E(ViewSize.e);
                            if (hVarE == null) {
                                hVarE = nVar.E(ViewSize.d);
                            }
                            com.oplus.systemui.plugins.livealert.lib.a aVar = hVarE instanceof com.oplus.systemui.plugins.livealert.lib.a ? (com.oplus.systemui.plugins.livealert.lib.a) hVarE : null;
                            if (aVar != null) {
                                aVar.G(z2 && i3 == 1 && nVar.x() && nVar.l);
                            }
                        } else {
                            List<Object> listJ = mVar3.j();
                            if (listJ != null) {
                                for (Object obj3 : listJ) {
                                    com.oplus.systemui.plugins.livealert.lib.a aVar2 = obj3 instanceof com.oplus.systemui.plugins.livealert.lib.a ? (com.oplus.systemui.plugins.livealert.lib.a) obj3 : null;
                                    if (aVar2 != null) {
                                        aVar2.C(i3, z2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        });
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void d(v windowState) {
        Intrinsics.checkNotNullParameter(windowState, "windowState");
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void e(int i) {
        com.oplus.systemui.plugins.common.util.n.a(new f(this.a, i, 1));
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void f() {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void g(boolean z) {
        com.oplus.systemui.plugins.common.util.n.a(new g(this.a, z, 0));
    }

    public final void onDeepBrickModeChanged(boolean z) {
        this.a.j.a(AbstractC0423o8.e(new Pair("SCENE", "DEEP_BRICK")));
    }

    public final void onQSExpandedChanged(boolean z) {
        com.oplus.systemui.plugins.common.util.n.a(new g(this.a, z, 1));
    }

    public final void onSuperPowerModeChanged(boolean z) {
        this.a.j.a(AbstractC0423o8.e(new Pair("SCENE", "SUPERPOWER_MOD")));
    }
}
