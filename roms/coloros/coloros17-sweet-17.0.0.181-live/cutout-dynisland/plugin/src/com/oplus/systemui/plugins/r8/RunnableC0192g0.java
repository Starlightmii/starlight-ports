package com.oplus.systemui.plugins.r8;

import android.content.ContentProviderClient;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.utrace.hlog.HLogUploaderTaskKt;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0192g0 implements Runnable {
    public final /* synthetic */ int b;
    public Object c;
    public final Object d;

    public /* synthetic */ RunnableC0192g0(int i, Object obj, Object obj2) {
        this.b = i;
        this.d = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Zf zf;
        C0568te c0568te;
        switch (this.b) {
            case 0:
                C0275j0 c0275j0 = (C0275j0) this.d;
                MenuC0069bg menuC0069bg = c0275j0.d;
                if (menuC0069bg != null && (zf = menuC0069bg.e) != null) {
                    zf.d(menuC0069bg);
                }
                View view = (View) c0275j0.i;
                if (view != null && view.getWindowToken() != null) {
                    C0136e0 c0136e0 = (C0136e0) this.c;
                    if (c0136e0.b()) {
                        c0275j0.t = c0136e0;
                    } else if (c0136e0.e != null) {
                        c0136e0.d(0, 0, false, false);
                        c0275j0.t = c0136e0;
                    }
                }
                c0275j0.v = null;
                return;
            case 1:
                Q1 q1 = (Q1) ((Vg) this.c).c;
                if (q1 != null) {
                    q1.b((Typeface) this.d);
                    return;
                }
                return;
            case 2:
                ((C0052b) this.d).d((Context) this.c);
                return;
            case 3:
                ContentProviderClient contentProviderClient = (ContentProviderClient) this.c;
                R7 r7 = (R7) this.d;
                r7.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z = false;
                try {
                    Bundle bundleCall = contentProviderClient.call("support", null, null);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    boolean z2 = bundleCall != null;
                    AbstractC0594uc.f("DRS_SDK_COMM_CPClientPool", "evict ping: authority=com.oplus.framework.network.drs.sdk.track, alive=" + z2 + ", costMs=" + jCurrentTimeMillis2);
                    z = z2;
                } catch (Throwable th) {
                    AbstractC0594uc.f("DRS_SDK_COMM_CPClientPool", "evict ping: authority=com.oplus.framework.network.drs.sdk.track, dead (" + th.getMessage() + "), costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                if (z) {
                    ((Set) r7.c).remove("com.oplus.framework.network.drs.sdk.track");
                    AbstractC0594uc.m("DRS_SDK_COMM_CPClientPool", "evict cancelled: ping ok, client retained for authority=com.oplus.framework.network.drs.sdk.track");
                    return;
                } else {
                    ((ConcurrentHashMap) r7.b).remove("com.oplus.framework.network.drs.sdk.track", contentProviderClient);
                    AbstractC0594uc.K("DRS_SDK_COMM_CPClientPool", "evict confirmed: ping failed, removed from pool, close in 30000ms, authority=com.oplus.framework.network.drs.sdk.track");
                    ((Handler) r7.d).postDelayed(new M2(2, this), HLogUploaderTaskKt.DELAY_UPLOAD);
                    return;
                }
            case 4:
                ((C5) this.c).w((kotlinx.coroutines.android.a) this.d, Unit.a);
                return;
            case 5:
                int i = 0;
                do {
                    try {
                        ((Runnable) this.c).run();
                    } catch (Throwable th2) {
                        AbstractC0089c8.a(EmptyCoroutineContext.INSTANCE, th2);
                    }
                    c0568te = (C0568te) this.d;
                    Runnable runnableD = c0568te.D();
                    if (runnableD == null) {
                        return;
                    }
                    this.c = runnableD;
                    i++;
                    break;
                } while (i < 16);
                Xo xo = c0568te.c;
                xo.getClass();
                xo.A(c0568te, this);
                return;
            case 6:
                ((kotlinx.coroutines.selects.b) ((InterfaceC0380ml) this.c)).g((C0599uh) this.d, Unit.a);
                return;
            case 7:
                ((C0120db) this.c).a(this.d);
                return;
            case 8:
                ((C5) this.d).w((C0369ma) this.c, Unit.a);
                return;
            case 9:
                try {
                    boolean zE = SimplerRouter.e((Context) this.c);
                    if (zE != ((SimplerRouter) this.d).c) {
                        AbstractC0594uc.f("SimplerRouter", "DRS channel recheck: " + ((SimplerRouter) this.d).c + " -> " + zE);
                        ((SimplerRouter) this.d).c = zE;
                    }
                    if (zE) {
                        ((SimplerRouter) this.d).l((Context) this.c, false);
                    } else {
                        ((SimplerRouter) this.d).h = false;
                    }
                } catch (Throwable unused) {
                }
                ((SimplerRouter) this.d).e = false;
                return;
            default:
                ExecutorC0216go executorC0216go = (ExecutorC0216go) this.d;
                try {
                    ((Runnable) this.c).run();
                    return;
                } finally {
                    executorC0216go.a();
                }
        }
    }

    public /* synthetic */ RunnableC0192g0(int i, Object obj, Object obj2, boolean z) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }
}
