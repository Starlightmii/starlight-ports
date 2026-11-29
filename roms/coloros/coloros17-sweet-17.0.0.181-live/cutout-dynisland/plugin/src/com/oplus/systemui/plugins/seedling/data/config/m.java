package com.oplus.systemui.plugins.seedling.data.config;

import android.content.Context;
import android.content.IntentFilter;
import android.provider.Settings;
import com.oplus.systemui.plugins.common.util.o;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ n c;

    public /* synthetic */ m(n nVar, int i) {
        this.b = i;
        this.c = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                n nVar = this.c;
                if (nVar.c) {
                    nVar.c = false;
                    Context context = nVar.d;
                    if (context != null) {
                        context.unregisterReceiver(nVar.g);
                    }
                }
                break;
            case 1:
                n nVar2 = this.c;
                if (!nVar2.c) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS");
                    Context context2 = nVar2.d;
                    if (context2 != null) {
                        context2.registerReceiver(nVar2.g, intentFilter, "oplus.permission.OPLUS_COMPONENT_SAFE", null, 2);
                    }
                    o.d("EntryData", "WhiteListDataManager", "the rusBroadcastReceiver Registered", null, 8);
                    nVar2.c = true;
                }
                break;
            default:
                n nVar3 = this.c;
                Context context3 = nVar3.d;
                Settings.Global.putString(context3 != null ? context3.getContentResolver() : null, "livealert_disable_seedling", nVar3.c().d);
                break;
        }
    }
}
