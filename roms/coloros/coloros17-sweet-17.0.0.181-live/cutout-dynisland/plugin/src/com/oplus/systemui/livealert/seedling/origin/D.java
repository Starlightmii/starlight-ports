package com.oplus.systemui.livealert.seedling.origin;

import android.os.Handler;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class D implements Runnable {
    public final String b;
    public final long c;
    public final com.oplus.systemui.livealert.classic.origin.d d;
    public final /* synthetic */ com.heytap.log.config.a e;

    public D(com.heytap.log.config.a aVar, String key, long j, com.oplus.systemui.livealert.classic.origin.d task) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(task, "task");
        this.e = aVar;
        this.b = key;
        this.c = j;
        this.d = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = com.oplus.systemui.plugins.common.util.n.a;
        Intrinsics.checkNotNullParameter(this, "runnable");
        Handler handler2 = com.oplus.systemui.plugins.common.util.n.a;
        handler2.removeCallbacks(this);
        com.heytap.log.config.a aVar = this.e;
        ((LinkedList) aVar.c).poll();
        this.d.run();
        D runnable = (D) ((LinkedList) aVar.c).peek();
        if (runnable == null) {
            ((LinkedList) aVar.b).clear();
        } else {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            handler2.postAtTime(runnable, this.c);
        }
    }
}
