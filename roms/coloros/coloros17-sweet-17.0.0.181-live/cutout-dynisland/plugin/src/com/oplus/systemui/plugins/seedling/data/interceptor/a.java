package com.oplus.systemui.plugins.seedling.data.interceptor;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0071bi;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.state.h;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {
    public final boolean a = com.oplus.systemui.plugins.common.config.b.d.q().a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.StringBuilder] */
    @Override // com.oplus.systemui.plugins.seedling.data.interceptor.c
    public final boolean a(n model, C0071bi chain) {
        boolean zQ;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(chain, "chain");
        e eVar = com.oplus.systemui.plugins.seedling.state.c.g;
        Pair pair = eVar.z().c;
        Object obj = eVar.z().e;
        ?? D = obj;
        if (obj == null) {
            D = AbstractC0594uc.D(-1);
        }
        String[] strArr = null;
        String str = pair != null ? (String) pair.c() : null;
        if (str == null || str.length() == 0) {
            o.B("Base", "AppFrontInterceptor", hashCode() + " invalid front app info", 8);
        }
        boolean zL = model.L();
        boolean z = false;
        m mVar = model.a;
        if (!zL) {
            boolean z2 = Intrinsics.areEqual(pair != null ? (String) pair.c() : null, mVar.e()) && pair != null && ((Number) pair.d()).intValue() == mVar.getUserId();
            if (model.i == 3) {
                int i = mVar.t().getInt("taskId");
                boolean zContains = D.contains(Integer.valueOf(i));
                o.d("Base", "AppFrontInterceptor", "curId " + i + " frontTasks " + D, null, 8);
                z2 = zContains;
            }
            if (z2) {
                Object obj2 = h.j;
                h hVarP = com.heytap.log.core.bean.b.p();
                String strE = mVar.e();
                if (strE != null) {
                    String[] strArr2 = hVarP.b;
                    if (strArr2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("frontBlackList");
                    } else {
                        strArr = strArr2;
                    }
                    zQ = F2.Q(strArr, strE);
                } else {
                    hVarP.getClass();
                    zQ = false;
                }
                if (!zQ) {
                    z = true;
                }
            }
        }
        model.e = z;
        if (this.a) {
            o.t("Base", "AppFrontInterceptor", hashCode() + " shouldFilter ret " + z + ", package " + pair + " frontTaskId " + D + " vs " + mVar.e() + " " + mVar.getUserId());
        }
        return chain.g(model);
    }
}
