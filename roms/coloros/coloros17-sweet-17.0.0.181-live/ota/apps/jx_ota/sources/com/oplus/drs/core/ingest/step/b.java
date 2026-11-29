package com.oplus.drs.core.ingest.step;

import android.text.TextUtils;
import com.oplus.drs.core.db.service.i;
import com.oplus.drs.core.db.service.j;
import com.oplus.drs.core.model.OTrackEvent;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7481b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f7480a = i9;
        this.f7481b = obj;
    }

    @Override // com.oplus.drs.core.ingest.step.a
    public final g a(n9.a aVar) {
        char c;
        switch (this.f7480a) {
            case 0:
                i iVar = (i) this.f7481b;
                if (iVar == null) {
                    v8.d.k("BodyEncryptStep", "configRepository is null, skip encryption");
                    return g.c;
                }
                boolean zC = aVar.c();
                HashMap map = aVar.d;
                if (zC) {
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        h9.c cVar = (h9.c) ((Map.Entry) it.next()).getValue();
                        if (cVar.f9580g == null && cVar.f9579f != null) {
                            String str = cVar.f9583j;
                            String str2 = cVar.f9582i;
                            h9.a aVarB = iVar.b(str2, str);
                            if (aVarB == null || TextUtils.isEmpty(aVarB.c)) {
                                StringBuilder sbV = androidx.view.e.v("missing secret for appId=", str2, ", appKey=");
                                sbV.append(cVar.f9583j);
                                v8.d.k("BodyEncryptStep", sbV.toString());
                                it.remove();
                            } else {
                                try {
                                    cVar.f9580g = j9.a.b(aVarB.c, cVar.f9579f.getBytes(StandardCharsets.UTF_8));
                                    cVar.f9579f = null;
                                } catch (Exception e3) {
                                    v8.d.d(5, "BodyEncryptStep", "encrypt error, appId=" + str2, e3);
                                    it.remove();
                                }
                            }
                        }
                    }
                    return map.isEmpty() ? g.a("all_dropped_by_encrypt") : g.c;
                }
                ArrayList arrayList = aVar.f11881b;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    r9.b bVar = (r9.b) it2.next();
                    h9.c cVar2 = (h9.c) map.get(bVar.d);
                    if (cVar2 != null && cVar2.f9580g == null && cVar2.f9579f != null) {
                        OTrackEvent oTrackEvent = bVar.f12792a;
                        String str3 = oTrackEvent != null ? oTrackEvent.app_secret : null;
                        boolean zIsEmpty = TextUtils.isEmpty(str3);
                        String str4 = cVar2.f9582i;
                        if (zIsEmpty) {
                            h9.a aVarB2 = iVar.b(str4, oTrackEvent != null ? oTrackEvent.app_key : null);
                            if (aVarB2 != null) {
                                str3 = aVarB2.c;
                            }
                        }
                        boolean zIsEmpty2 = TextUtils.isEmpty(str3);
                        String str5 = bVar.d;
                        if (zIsEmpty2) {
                            it2.remove();
                            map.remove(str5);
                            re.c.c0(bVar, "MISSING_REQUIRED_FIELD");
                        } else {
                            try {
                                cVar2.f9580g = j9.a.b(str3, cVar2.f9579f.getBytes(StandardCharsets.UTF_8));
                                cVar2.f9579f = null;
                                if (TextUtils.isEmpty(cVar2.f9583j)) {
                                    cVar2.f9583j = oTrackEvent != null ? oTrackEvent.app_key : null;
                                }
                                c = 5;
                            } catch (Exception e10) {
                                c = 5;
                                v8.d.d(5, "BodyEncryptStep", "encrypt error, appId=" + str4, e10);
                                it2.remove();
                                map.remove(str5);
                                re.c.c0(bVar, "ENCRYPTION_ERROR");
                            }
                        }
                    }
                }
                return arrayList.isEmpty() ? g.a("all_dropped_by_encrypt") : g.c;
            default:
                j jVar = (j) this.f7481b;
                for (h9.c cVar3 : aVar.d.values()) {
                    try {
                        jVar.c(cVar3);
                    } catch (Exception e11) {
                        v8.d.d(5, "HeaderProcessStep", "processForWrite error, appId=" + cVar3.f9582i, e11);
                    }
                }
                return g.c;
        }
    }

    @Override // com.oplus.drs.core.ingest.step.a
    public final String b() {
        switch (this.f7480a) {
            case 0:
                return "BodyEncrypt";
            default:
                return "HeaderProcess";
        }
    }
}
