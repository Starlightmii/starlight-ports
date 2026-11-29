package com.oplus.systemui.plugins.r8;

import com.oplus.pantanal.log.common.ILog;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.x5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RejectedExecutionHandlerC0671x5 implements RejectedExecutionHandler {
    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        ILog.DefaultImpls.e$default(Oh.b, "CaCheDiscardOldestPolicy", "rejectedExecution r:" + runnable, false, null, false, 0, false, null, 252, null);
        threadPoolExecutor.getQueue().poll();
        threadPoolExecutor.execute(runnable);
    }
}
