package com.oplus.systemui.plugins.shared.data.parse;

import android.service.notification.StatusBarNotification;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class v implements p {
    public abstract com.oplus.systemui.plugins.shared.data.model.c b(StatusBarNotification statusBarNotification, LinkedHashMap linkedHashMap);

    public abstract com.oplus.systemui.plugins.shared.data.model.c c(StatusBarNotification statusBarNotification, LinkedHashMap linkedHashMap);

    @Override // com.oplus.systemui.plugins.shared.data.parse.p
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final com.oplus.systemui.plugins.shared.api.d a(StatusBarNotification statusBarNotification) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        com.oplus.systemui.plugins.shared.data.model.c cVarB = b(statusBarNotification, linkedHashMap);
        if (cVarB != null) {
        }
        com.oplus.systemui.plugins.shared.data.model.c cVarE = e(statusBarNotification, linkedHashMap);
        if (cVarE != null) {
            linkedHashMap2.put("immersiveCard", cVarE);
        }
        return new com.oplus.systemui.plugins.shared.api.d(new com.oplus.systemui.plugins.shared.data.model.g(linkedHashMap2, linkedHashMap));
    }

    public abstract com.oplus.systemui.plugins.shared.data.model.c e(StatusBarNotification statusBarNotification, LinkedHashMap linkedHashMap);

    public abstract com.oplus.systemui.plugins.shared.data.model.c f(StatusBarNotification statusBarNotification, LinkedHashMap linkedHashMap);
}
