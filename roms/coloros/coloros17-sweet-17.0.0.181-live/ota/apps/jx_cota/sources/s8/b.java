package s8;

import android.os.Handler;
import android.os.Looper;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.TimeUnit;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractExecutorService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f9100a;

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) throws v9.a {
        throw new v9.a();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        i.e(runnable, "runnable");
        Handler handler = this.f9100a;
        if (i.a(handler.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() throws v9.a {
        throw new v9.a();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() throws v9.a {
        throw new v9.a();
    }
}
