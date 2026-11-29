package com.oplus.systemui.plugins.r8;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.pantanal.log.common.ILog;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.qp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0496qp extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Oh oh = Oh.b;
        String action = intent.getAction();
        InterfaceC0206ge interfaceC0206ge = com.pantanal.fundation.internal.userunlock.a.a;
        ILog.DefaultImpls.i$default(oh, "UserUnlockManager", "Broadcast received " + action + ", user unlock! observers count:" + ((CopyOnWriteArrayList) interfaceC0206ge.getValue()).size(), false, null, false, 0, false, null, 252, null);
        Iterator it = ((CopyOnWriteArrayList) interfaceC0206ge.getValue()).iterator();
        while (it.hasNext()) {
            pantanal.content.card.a this$0 = ((G5) it.next()).a;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            com.pantanal.fundation.internal.track.a.f.i().a(this$0.a.getEntranceType()).i("unlock");
            String strH = Hc.h(AbstractC0517rj.h(this$0.a.getHost(), "-1&-1&"), "NA", Hc.i());
            ILog.DefaultImpls.i$default(Oh.b, "CardConfigProxy", com.heytap.log.a.f(strH, ",User unlocked changed to true, try get and observe data"), false, null, false, 0, false, null, 252, null);
            this$0.b(strH);
        }
    }
}
