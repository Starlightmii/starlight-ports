package com.oplus.systemui.plugins.seedling.notification;

import android.content.IntentFilter;
import com.oplus.systemui.plugins.common.util.o;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ j c;

    public /* synthetic */ e(j jVar, int i) {
        this.b = i;
        this.c = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                d dVarX = d.e.x(this.c.a);
                if (dVarX.c) {
                    dVarX.a.unregisterReceiver(dVarX.d);
                    dVarX.b = null;
                    dVarX.c = false;
                    break;
                }
                break;
            case 1:
                d dVarX2 = d.e.x(this.c.a);
                o.t("Notification", "NotificationBrodacastReceiver", "registRecive");
                if (!dVarX2.c) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_SETTING_CLICK");
                    intentFilter.addAction("oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_CLOCE_ONCE_CLICK");
                    intentFilter.addAction("oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_CLOCE_SERVICE_CLICK");
                    dVarX2.a.registerReceiver(dVarX2.d, intentFilter, 2);
                    dVarX2.c = true;
                    break;
                }
                break;
            default:
                j jVar = this.c;
                jVar.e();
                jVar.f("panormic state change", jVar.g, false);
                break;
        }
    }
}
