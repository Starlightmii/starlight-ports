package com.oplus.ota.receiver;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.oplus.ota.service.OTAService;
import dc.a;
import hd.g;
import hd.q;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class OtaNotificationReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            l.d("OtaNotificationReceiver", "onReceive: intent is null");
        }
        String action = intent.getAction();
        a.p("onReceive: action=", action, "OtaNotificationReceiver");
        if (action == null) {
            return;
        }
        switch (action) {
            case "ACTION_INSTALL_NOW":
                l.c("OtaNotificationReceiver", "handleInstallNow: start");
                try {
                    Intent intent2 = new Intent("oplus.intent.action.OTA_REBOOT_NOW");
                    intent2.setComponent(new ComponentName(context.getPackageName(), OTAService.class.getName()));
                    context.startService(intent2);
                    l.c("OtaNotificationReceiver", "handleInstallNow: service started");
                    break;
                } catch (Exception e3) {
                    l.e("OtaNotificationReceiver", "handleInstallNow: error", e3);
                    return;
                }
                break;
            case "ACTION_DOWNLOAD_LATER":
                l.c("OtaNotificationReceiver", "handleDownloadLater: start");
                try {
                    g.j(context).b();
                    q qVarL = q.l();
                    if (qVarL != null) {
                        qVarL.n(context);
                        l.c("OtaNotificationReceiver", "handleDownloadLater: executed successfully");
                    } else {
                        l.d("OtaNotificationReceiver", "handleDownloadLater: OTADialogHelper is null");
                    }
                    break;
                } catch (Exception e10) {
                    l.e("OtaNotificationReceiver", "handleDownloadLater: error", e10);
                    return;
                }
                break;
            case "ACTION_DOWNLOAD_NOW":
                l.c("OtaNotificationReceiver", "handleDownloadNow: start");
                try {
                    Intent intent3 = new Intent("oplus.intent.action.OTA_MANUAL_DOWNLOAD");
                    intent3.setComponent(new ComponentName(context.getPackageName(), OTAService.class.getName()));
                    context.startService(intent3);
                    l.c("OtaNotificationReceiver", "handleDownloadNow: service started");
                    break;
                } catch (Exception e11) {
                    l.e("OtaNotificationReceiver", "handleDownloadNow: error", e11);
                    return;
                }
                break;
            default:
                l.i("OtaNotificationReceiver", "onReceive: unknown action=".concat(action));
                break;
        }
    }
}
