package com.oplus.systemui.plugins.seedling.data.interceptor;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.r8.C0071bi;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements c {
    public final com.oplus.systemui.livealert.classic.origin.a a;

    public d(com.oplus.systemui.livealert.classic.origin.a allData) {
        Intrinsics.checkNotNullParameter(allData, "allData");
        this.a = allData;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    @Override // com.oplus.systemui.plugins.seedling.data.interceptor.c
    public final boolean a(n model, C0071bi chain) {
        boolean z;
        Object next;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(chain, "chain");
        int i = model.i;
        m mVar = model.a;
        if (i == 3) {
            Iterator it = ((Iterable) this.a.invoke()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                n nVar = (n) next;
                if (Intrinsics.areEqual(nVar.a.e(), mVar.e()) && nVar.i != 3 && nVar.a.getUserId() == mVar.getUserId()) {
                    break;
                }
            }
            if (((n) next) != null) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        model.f = z;
        o.d("Base", "PinTaskInterceptor", mVar.getKey() + ", filter " + z, null, 8);
        return chain.g(model) || z;
    }
}
