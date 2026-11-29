package com.oplus.systemui.livealert.seedling.origin;

import com.oplus.systemui.plugins.livealert.lib.EntryType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import pantanal.decision.ServiceInfo;

/* JADX INFO: renamed from: com.oplus.systemui.livealert.seedling.origin.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0015a extends AbstractC0018d {
    public boolean i;

    @Override // com.oplus.systemui.livealert.seedling.origin.AbstractC0018d
    public final Pair b(v info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ArrayList arrayList = new ArrayList();
        Pair pair = new Pair(arrayList, new ArrayList());
        arrayList.add(8);
        return pair;
    }

    @Override // com.oplus.systemui.livealert.seedling.origin.AbstractC0018d
    public final G c(int i, ArrayList serviceInfo) {
        int i2;
        int i3;
        Object obj;
        v vVar;
        C0015a c0015a = this;
        Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        com.oplus.systemui.plugins.common.util.o.d("Aod", "AodDataManager", "create service data", null, 8);
        G g = new G(new ArrayList(), new LinkedHashMap());
        if (!c0015a.i) {
            com.oplus.systemui.plugins.common.util.o.d("Aod", "AodDataManager", "aod not register", null, 8);
            return g;
        }
        int size = serviceInfo.size();
        int i4 = 0;
        while (i4 < size) {
            int i5 = i4 + 1;
            ServiceInfo value = (ServiceInfo) serviceInfo.get(i4);
            if (value.getForceRebuild()) {
                i2 = i;
                vVar = null;
                i3 = i5;
            } else {
                ArrayList arrayList = c0015a.d.a;
                int size2 = arrayList.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size2) {
                        i2 = i;
                        i3 = i5;
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i6);
                    i6++;
                    v vVar2 = (v) obj;
                    if (Intrinsics.areEqual(vVar2.A, value.getServiceId()) && vVar2.b == (i2 = i)) {
                        i3 = i5;
                        if (vVar2.B == value.getTimeStamp() && Intrinsics.areEqual(vVar2.e.getServiceInstanceId(), value.getServiceInstanceId())) {
                            break;
                        }
                    } else {
                        i3 = i5;
                    }
                    i5 = i3;
                }
                vVar = (v) obj;
            }
            if (vVar == null) {
                v vVar3 = new v(value, 4, i2, c0015a, EntryType.ENTRY_AOD);
                com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.common.track.k.g;
                com.oplus.systemui.plugins.common.track.k kVarR = cVar.r();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = vVar3.C;
                kVarR.j(str, "receiveDataTime", jCurrentTimeMillis);
                cVar.r().j(str, "sendIntentTime", vVar3.B);
                g.a(vVar3);
            } else {
                Intrinsics.checkNotNullParameter(value, "value");
                vVar.e = value;
                vVar.C();
                g.a(vVar);
            }
            c0015a = this;
            i4 = i3;
        }
        return g;
    }
}
