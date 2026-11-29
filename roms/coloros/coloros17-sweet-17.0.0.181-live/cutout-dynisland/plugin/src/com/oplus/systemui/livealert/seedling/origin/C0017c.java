package com.oplus.systemui.livealert.seedling.origin;

import com.oplus.seedling.sdk.seedling.NewSeedlingCardOptions;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import pantanal.decision.DecisionObserver;
import pantanal.decision.IServiceDecision;
import pantanal.decision.ServiceInfo;

/* JADX INFO: renamed from: com.oplus.systemui.livealert.seedling.origin.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0017c implements InterfaceC0021g {
    public final /* synthetic */ AbstractC0018d a;

    public C0017c(AbstractC0018d abstractC0018d) {
        this.a = abstractC0018d;
    }

    @Override // com.oplus.systemui.livealert.seedling.origin.InterfaceC0021g
    public final void a() {
        com.oplus.systemui.plugins.common.util.o.B("Origin", "BaseDataManager", "entrance: " + this.a.b + ", register listCallback failed", 8);
    }

    @Override // com.oplus.systemui.livealert.seedling.origin.InterfaceC0021g
    public final void onDestroy() {
        AbstractC0018d abstractC0018d = this.a;
        com.oplus.systemui.plugins.common.util.o.t("Origin", "BaseDataManager", "entrance: " + abstractC0018d.b + ", flush");
        abstractC0018d.d();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.systemui.livealert.seedling.origin.b, pantanal.decision.DecisionObserver] */
    @Override // com.oplus.systemui.livealert.seedling.origin.InterfaceC0021g
    public final void onSuccess() {
        final AbstractC0018d abstractC0018d = this.a;
        com.oplus.systemui.plugins.common.util.o.t("Origin", "BaseDataManager", "entrance: " + abstractC0018d.b + ", register listCallback");
        ?? r0 = new DecisionObserver() { // from class: com.oplus.systemui.livealert.seedling.origin.b
            @Override // pantanal.decision.DecisionObserver
            public final void onListChanged(List newList) {
                String servicePkgName;
                Intrinsics.checkNotNullParameter(newList, "newList");
                ArrayList arrayList = new ArrayList();
                for (Object obj : newList) {
                    NewSeedlingCardOptions newSeedlingCardOptions = ((ServiceInfo) obj).getNewSeedlingCardOptions();
                    boolean zK = true;
                    if (newSeedlingCardOptions != null && (servicePkgName = newSeedlingCardOptions.getDataSourcePkgName()) != null) {
                        r rVarN = r.f.n();
                        Intrinsics.checkNotNullParameter(servicePkgName, "servicePkgName");
                        com.oplus.systemui.plugins.livealert.lib.l lVar = com.oplus.systemui.livealert.seedling.common.b.b.m().a;
                        if (lVar != null) {
                            zK = rVarN.c.K(lVar.a, servicePkgName);
                        }
                    }
                    if (zK) {
                        arrayList.add(obj);
                    }
                }
                AbstractC0018d abstractC0018d2 = abstractC0018d;
                com.oplus.systemui.plugins.common.util.o.t("Origin", "BaseDataManager", "entrance: " + abstractC0018d2.b + ", receive sdk data, list size: " + arrayList.size() + "-" + L6.g0(arrayList, ",", "[", "]", new com.oplus.systemui.livealert.classic.origin.m(2), 24));
                com.oplus.systemui.plugins.common.util.n.a(new com.oplus.systemui.livealert.classic.source.d(5, abstractC0018d2, arrayList));
            }
        };
        abstractC0018d.f = r0;
        IServiceDecision iServiceDecisionF = ((C) abstractC0018d.c).a().f(abstractC0018d.b);
        if (iServiceDecisionF != null) {
            IServiceDecision.DefaultImpls.registerMultiInstanceDecisionListCallBack$default(iServiceDecisionF, r0, 0, 2, null);
        }
    }
}
