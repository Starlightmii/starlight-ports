package com.oplus.drs.core.ingest.step;

import com.oplus.drs.core.db.service.i;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.ota.opex.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j8.b f7484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f7485b = x8.b.f13586f;

    public d(i iVar) {
        this.f7484a = new j8.b(iVar, new te.a(9), new i6.e(10));
    }

    @Override // com.oplus.drs.core.ingest.step.a
    public final g a(n9.a aVar) {
        byte b4;
        boolean zC = aVar.c();
        HashMap map = aVar.d;
        h hVar = this.f7485b;
        j8.b bVar = this.f7484a;
        String str = aVar.f11880a;
        if (zC) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                h9.c cVar = (h9.c) entry.getValue();
                androidx.appcompat.app.i iVarA = hVar.a(bVar.u(cVar));
                h9.c cVar2 = (h9.c) iVarA.f477b;
                if (cVar2 == null) {
                    int i9 = iVarA.f476a;
                    if (i9 == -1001) {
                        aVar.f11889l++;
                        aVar.d(cVar.f9582i, "RULE_DISABLED");
                    } else if (i9 == -1002) {
                        aVar.f11890m++;
                        aVar.d(cVar.f9582i, "SAMPLE_REJECT");
                    }
                    StringBuilder sbR = androidx.view.e.r(i9, "filtered (direct), status=", ", appId=");
                    sbR.append(cVar.f9582i);
                    v8.d.e("FilterStep", sbR.toString());
                    it.remove();
                } else {
                    entry.setValue(cVar2);
                }
            }
            if (!map.isEmpty()) {
                return g.c;
            }
            v8.d.j("FilterStep", "[" + str + "] all filtered (direct)");
            return g.a("all_filtered");
        }
        ArrayList arrayList = aVar.f11881b;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            r9.b bVar2 = (r9.b) it2.next();
            OTrackEvent oTrackEvent = bVar2.f12792a;
            int i10 = (oTrackEvent != null ? oTrackEvent.source_sdk : null) == TrackType.OBUS ? 1 : 2;
            String strA = bVar2.a();
            String strB = bVar2.b();
            OTrackEvent oTrackEvent2 = bVar2.f12792a;
            h9.c cVar3 = new h9.c(strA, strB, oTrackEvent2 != null ? oTrackEvent2.event_id : null, null, oTrackEvent2 != null ? oTrackEvent2.sequence_id : null, bVar2.c(), i10);
            cVar3.f9596w = oTrackEvent2 != null ? oTrackEvent2.duid : null;
            androidx.appcompat.app.i iVarA2 = hVar.a(bVar.u(cVar3));
            h9.c cVar4 = (h9.c) iVarA2.f477b;
            if (cVar4 == null) {
                int i11 = iVarA2.f476a;
                b4 = -1001;
                if (i11 == -1001) {
                    aVar.a(bVar2, -1001);
                    aVar.d(bVar2.a(), "RULE_DISABLED");
                } else if (i11 == -1002) {
                    aVar.a(bVar2, -1002);
                    aVar.d(bVar2.a(), "SAMPLE_REJECT");
                } else {
                    aVar.b(bVar2);
                }
                it2.remove();
            } else {
                b4 = -1001;
                map.put(bVar2.d, cVar4);
            }
        }
        if (!arrayList.isEmpty()) {
            return g.c;
        }
        v8.d.j("FilterStep", "[" + str + "] all filtered");
        return g.a("all_filtered");
    }

    @Override // com.oplus.drs.core.ingest.step.a
    public final String b() {
        return "Filter";
    }
}
