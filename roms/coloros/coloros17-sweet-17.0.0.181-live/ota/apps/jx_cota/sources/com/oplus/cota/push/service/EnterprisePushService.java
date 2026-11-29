package com.oplus.cota.push.service;

import android.content.Context;
import android.content.Intent;
import com.heytap.msp.push.service.DataMessageCallbackService;
import com.oplus.cota.main.service.CotaService;
import f7.b;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class EnterprisePushService extends DataMessageCallbackService {
    @Override // com.heytap.msp.push.service.DataMessageCallbackService, d7.b
    public final void a(Context context, b bVar) {
        super.a(context, bVar);
        g0.a("EnterprisePushService", "startQueryUpdateVersion: context=" + context + ", messageId=" + bVar.f5690k);
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        if (applicationContext == null) {
            return;
        }
        Intent intent = new Intent(applicationContext, (Class<?>) CotaService.class);
        intent.setAction("com.oplus.cota.COTA_SIM_STATE_CHANGED");
        intent.putExtra("from", "simChanged");
        startService(intent);
    }
}
