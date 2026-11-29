package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.IntentFilter;
import com.oplus.channel.server.IUserContext;
import com.oplus.pantanal.log.common.ILog;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Nh {
    public IUserContext a;
    public Context b;

    public final void a(C0496qp receiver, IntentFilter intentFilter) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(intentFilter, "intentFilter");
        Context context = this.b;
        String strB = com.heytap.log.a.B("registerReceiver pkgName:", context.getPackageName());
        IUserContext iUserContext = this.a;
        if (iUserContext == null) {
            ILog.DefaultImpls.i$default(Oh.b, "PantaContextProxy", com.heytap.log.a.f(strB, ", common context"), false, null, false, 0, false, null, 252, null);
            context.registerReceiver(receiver, intentFilter);
            return;
        }
        ILog.DefaultImpls.i$default(Oh.b, "PantaContextProxy", strB + ", userContext userId:" + (iUserContext != null ? Integer.valueOf(iUserContext.getUserId()) : null), false, null, false, 0, false, null, 252, null);
        iUserContext.registerReceiver(receiver, intentFilter);
    }

    public final void b(C0496qp receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Context context = this.b;
        String strB = com.heytap.log.a.B("unregisterReceiver pkgName:", context.getPackageName());
        IUserContext iUserContext = this.a;
        if (iUserContext == null) {
            ILog.DefaultImpls.i$default(Oh.b, "PantaContextProxy", com.heytap.log.a.f(strB, ", normal context"), false, null, false, 0, false, null, 252, null);
            context.unregisterReceiver(receiver);
            return;
        }
        ILog.DefaultImpls.i$default(Oh.b, "PantaContextProxy", strB + ", userContext, userId:" + (iUserContext != null ? Integer.valueOf(iUserContext.getUserId()) : null), false, null, false, 0, false, null, 252, null);
        iUserContext.unregisterReceiver(receiver);
    }
}
