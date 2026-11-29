package com.oplus.ota.amapi;

import com.google.android.managementapi.notification.NotificationReceiverService;
import com.google.android.managementapi.oemsystemupdate.OemSystemUpdateHandler;
import fc.a;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class OtaAmapiNotificationReceiverService extends NotificationReceiverService {
    @Override // com.google.android.managementapi.notification.NotificationReceiverService
    public OemSystemUpdateHandler getOemSystemUpdateHandler() {
        if (a.b(this)) {
            return OemSystemUpdateHandlerImpl.asHandler();
        }
        return null;
    }

    @Override // com.google.android.managementapi.notification.NotificationReceiverService
    public void setupInjection() {
        super.setupInjection();
        l.g("OemSysUpdate/AMAPI", "AMAPI: UUC NotificationReceiverService started");
    }
}
