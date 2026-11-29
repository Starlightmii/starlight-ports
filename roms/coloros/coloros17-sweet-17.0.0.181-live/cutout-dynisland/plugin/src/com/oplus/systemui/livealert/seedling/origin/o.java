package com.oplus.systemui.livealert.seedling.origin;

import android.content.ContentValues;
import android.content.Context;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ o(String str, int i) {
        this.b = i;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        switch (this.b) {
            case 0:
                ContentValues contentValues = new ContentValues();
                contentValues.put("brandCode", this.c);
                contentValues.put("switchStatus", (Integer) 0);
                com.oplus.systemui.plugins.livealert.lib.l lVar = com.oplus.systemui.livealert.seedling.common.b.b.m().a;
                if (lVar != null && (context = lVar.a) != null) {
                    context.getContentResolver().insert(r.g, contentValues);
                    break;
                }
                break;
            default:
                CallHandler.Companion.getInstance().dismissNotificationLiveAlert(this.c);
                break;
        }
    }
}
