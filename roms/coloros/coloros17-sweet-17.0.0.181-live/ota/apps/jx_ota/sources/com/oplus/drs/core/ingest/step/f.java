package com.oplus.drs.core.ingest.step;

import android.text.TextUtils;
import com.oplus.drs.core.model.OTrackEvent;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a {
    @Override // com.oplus.drs.core.ingest.step.a
    public final g a(n9.a aVar) {
        if (!aVar.c() && x8.b.c != null) {
            HashSet hashSet = new HashSet();
            for (r9.b bVar : aVar.f11881b) {
                String strA = bVar.a();
                OTrackEvent oTrackEvent = bVar.f12792a;
                String str = oTrackEvent != null ? oTrackEvent.app_key : null;
                String str2 = oTrackEvent != null ? oTrackEvent.app_secret : null;
                if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    if (hashSet.add(strA + (char) 1 + str)) {
                        try {
                            x8.b.c.o(strA, str, str2);
                        } catch (Exception e3) {
                            v8.d.d(5, "SecretStoreStep", dc.a.f("setAppKeySecret error, appId=", strA, ", appKey=", str), e3);
                        }
                    }
                }
            }
            return g.c;
        }
        return g.c;
    }
}
