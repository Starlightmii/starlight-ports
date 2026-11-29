package ta;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends g0 implements w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f9445c;

    public h0(Executor executor) {
        Method method;
        this.f9445c = executor;
        Method method2 = kotlinx.coroutines.internal.c.f6755a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = kotlinx.coroutines.internal.c.f6755a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // ta.o
    public final void E(aa.k kVar, Runnable runnable) {
        try {
            this.f9445c.execute(runnable);
        } catch (RejectedExecutionException e10) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e10);
            t.a(kVar, cancellationException);
            a0.f9428b.E(kVar, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f9445c;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof h0) && ((h0) obj).f9445c == this.f9445c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f9445c);
    }

    @Override // ta.o
    public final String toString() {
        return this.f9445c.toString();
    }
}
