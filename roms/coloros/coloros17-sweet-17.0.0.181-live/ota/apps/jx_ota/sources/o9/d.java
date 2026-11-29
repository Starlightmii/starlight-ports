package o9;

import com.heytap.msp.okipc.exception.IPCServerRejectedException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class d implements RejectedExecutionHandler {
    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        throw new IPCServerRejectedException("IPC dispatch blocked: all " + threadPoolExecutor.getActiveCount() + " worker threads are busy, queue full (" + threadPoolExecutor.getQueue().size() + "/" + (threadPoolExecutor.getQueue().remainingCapacity() + threadPoolExecutor.getQueue().size()) + "). Check for blocking operations in IPC handlers.");
    }
}
