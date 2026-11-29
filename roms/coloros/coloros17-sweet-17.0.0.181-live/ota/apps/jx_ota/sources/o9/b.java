package o9;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ThreadPoolExecutor {
    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int activeCount = getActiveCount();
        int size = getQueue().size();
        if (activeCount >= e.f12025b) {
            StringBuilder sbR = androidx.view.e.r(activeCount, "execute: threads at limit! activeCount=", "/");
            androidx.view.e.A(sbR, e.f12025b, ", queueSize=", size, ", poolSize=");
            sbR.append(getPoolSize());
            sbR.append(", completedTasks=");
            sbR.append(getCompletedTaskCount());
            v8.d.k("IPC_EXECUTOR", sbR.toString());
        }
        super.execute(runnable);
    }
}
