package com.oplus.drs.rom.sdk.comm.util;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f7740a;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iMax = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        int iMin = Math.min((iAvailableProcessors * 2) + 1, 16);
        d dVar = new d(0);
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(128);
        ThreadPoolExecutor.DiscardPolicy discardPolicy = new ThreadPoolExecutor.DiscardPolicy();
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_ThreadPoolUtil", "corePoolSize=%s, maxPoolSize=%s", Integer.valueOf(iMax), Integer.valueOf(iMin));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iMax, iMin, 30L, TimeUnit.SECONDS, linkedBlockingQueue, dVar, discardPolicy);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f7740a = new e(threadPoolExecutor);
    }

    public static void a(Runnable runnable) {
        f7740a.execute(runnable);
    }
}
