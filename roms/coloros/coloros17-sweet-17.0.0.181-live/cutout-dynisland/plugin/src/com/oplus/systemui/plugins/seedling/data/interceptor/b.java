package com.oplus.systemui.plugins.seedling.data.interceptor;

import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.r8.C0071bi;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.data.config.e;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.state.h;
import com.oplus.systemui.plugins.seedling.state.q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    @Override // com.oplus.systemui.plugins.seedling.data.interceptor.c
    public final boolean a(n model, C0071bi chain) {
        boolean z;
        e eVar;
        String[] strArr = null;
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar2 = q.i;
        int i = this.a;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(chain, "chain");
        switch (i) {
            case 0:
                if (eVar2.D().b.f) {
                    if (model.a()) {
                        Object obj = h.j;
                        h hVarP = com.heytap.log.core.bean.b.p();
                        String strQ = model.a.q();
                        if (strQ != null) {
                            String[] strArr2 = hVarP.a;
                            if (strArr2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("deepBrickWhiteList");
                            } else {
                                strArr = strArr2;
                            }
                            if (F2.Q(strArr, strQ)) {
                                z = false;
                            }
                        } else {
                            hVarP.getClass();
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
                return chain.g(model) || z;
            default:
                m mVar = model.a;
                if ((mVar.getSourceType() == SourceType.SOURCE_SEEDLING || mVar.getSourceType() == SourceType.SOURCE_COMMON) && eVar2.D().b.a && ((eVar = model.d) == null || eVar.j == 0)) {
                    com.oplus.systemui.plugins.seedling.data.interactor.m.o.b(model, false);
                    return true;
                }
                Object obj2 = h.j;
                h hVarP2 = com.heytap.log.core.bean.b.p();
                String serviceId = mVar.q();
                hVarP2.getClass();
                Intrinsics.checkNotNullParameter(serviceId, "serviceId");
                String[] strArr3 = hVarP2.d;
                if (strArr3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("animaInSuperpowerList");
                } else {
                    strArr = strArr3;
                }
                for (String str : strArr) {
                    if (Intrinsics.areEqual(str, serviceId)) {
                        model.g = true;
                        return chain.g(model);
                    }
                }
                return chain.g(model);
        }
    }
}
