package com.heytap.log.brd;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.heytap.log.util.g;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Ze;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends BroadcastReceiver {
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i) {
        this.a = i;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                Log.d("HLog_KitBrdcast", "KitBrdcast onReceive ... ");
                g.a(new a(this, intent, context));
                break;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                InterfaceC0206ge interfaceC0206ge = com.pantanal.server.content.servicelog.a.a;
                Ze.e("UserUnlockManager", Intrinsics.stringPlus("user unlock! observers count:", Integer.valueOf(((List) interfaceC0206ge.getValue()).size())));
                Ze.a("UserUnlockManager", "Broadcast received " + ((Object) intent.getAction()) + '.');
                for (com.pantanal.server.content.upkmanage.config.a aVar : (List) interfaceC0206ge.getValue()) {
                    aVar.getClass();
                    Ze.e("ConfigCenter", "user unlock, queryAndNotify");
                    aVar.a();
                }
                break;
        }
    }
}
