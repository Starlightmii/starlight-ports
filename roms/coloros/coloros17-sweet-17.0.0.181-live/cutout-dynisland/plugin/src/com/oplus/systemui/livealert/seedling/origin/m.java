package com.oplus.systemui.livealert.seedling.origin;

import android.database.ContentObserver;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ r c;

    public /* synthetic */ m(r rVar, int i) {
        this.b = i;
        this.c = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                r rVar = this.c;
                com.oplus.systemui.plugins.livealert.lib.l lVar = com.oplus.systemui.livealert.seedling.common.b.b.m().a;
                if (lVar != null) {
                    lVar.a.getContentResolver().unregisterContentObserver((ContentObserver) rVar.d.getValue());
                }
                rVar.d();
                break;
            default:
                r rVar2 = this.c;
                rVar2.c();
                com.oplus.systemui.plugins.livealert.lib.l lVar2 = com.oplus.systemui.livealert.seedling.common.b.b.m().a;
                if (lVar2 != null) {
                    lVar2.a.getContentResolver().registerContentObserver(Settings.Global.getUriFor("livealert_disable_seedling"), false, (ContentObserver) rVar2.d.getValue());
                }
                break;
        }
    }
}
