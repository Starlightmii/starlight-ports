package com.oplus.systemui.livealert.classic.origin;

import android.content.ContentResolver;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;

    public /* synthetic */ c(e eVar, int i) {
        this.b = i;
        this.c = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContentResolver contentResolver;
        ContentResolver contentResolver2;
        ContentResolver contentResolver3;
        ContentResolver contentResolver4;
        int i = this.b;
        e eVar = this.c;
        switch (i) {
            case 0:
                try {
                    com.oplus.systemui.plugins.livealert.lib.l lVar = com.oplus.systemui.livealert.classic.common.c.b.i().a;
                    if (lVar != null && (contentResolver4 = lVar.a.getContentResolver()) != null) {
                        contentResolver4.call(e.w(eVar), "onLiveAlertDestroy", "", eVar.k);
                        break;
                    }
                } catch (IllegalArgumentException e) {
                    com.heytap.log.a.q(8, "onDestroy: call error: ", e.getMessage(), "EntryData", "DefaultLiveAlertDataModel");
                }
                break;
            case 1:
                try {
                    com.oplus.systemui.plugins.livealert.lib.l lVar2 = com.oplus.systemui.livealert.classic.common.c.b.i().a;
                    if (lVar2 != null && (contentResolver = lVar2.a.getContentResolver()) != null) {
                        contentResolver.call(e.w(eVar), "onLiveAlertShow", "", eVar.k);
                        break;
                    }
                } catch (IllegalArgumentException e2) {
                    com.heytap.log.a.q(8, "onShow: call error: ", e2.getMessage(), "EntryData", "DefaultLiveAlertDataModel");
                    return;
                }
                break;
            case 2:
                try {
                    com.oplus.systemui.plugins.livealert.lib.l lVar3 = com.oplus.systemui.livealert.classic.common.c.b.i().a;
                    if (lVar3 != null && (contentResolver2 = lVar3.a.getContentResolver()) != null) {
                        contentResolver2.call(e.w(eVar), "onLiveAlertHide", "", eVar.k);
                        break;
                    }
                } catch (IllegalArgumentException e3) {
                    com.heytap.log.a.q(8, "onHide: call error: ", e3.getMessage(), "EntryData", "DefaultLiveAlertDataModel");
                    return;
                }
                break;
            default:
                try {
                    com.oplus.systemui.plugins.livealert.lib.l lVar4 = com.oplus.systemui.livealert.classic.common.c.b.i().a;
                    if (lVar4 != null && (contentResolver3 = lVar4.a.getContentResolver()) != null) {
                        contentResolver3.call(e.w(eVar), "onLiveAlertCreate", "", eVar.k);
                        break;
                    }
                } catch (IllegalArgumentException e4) {
                    com.heytap.log.a.q(8, "onCreate: call error: ", e4.getMessage(), "EntryData", "DefaultLiveAlertDataModel");
                    return;
                }
                break;
        }
    }
}
