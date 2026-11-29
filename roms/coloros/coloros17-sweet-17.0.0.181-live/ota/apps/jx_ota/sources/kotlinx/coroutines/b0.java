package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends o0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b0 f10997j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final long f10998p;

    static {
        Long l4;
        b0 b0Var = new b0();
        f10997j = b0Var;
        b0Var.r(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l4 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l4 = 1000L;
        }
        f10998p = timeUnit.toNanos(l4.longValue());
    }

    public final synchronized void D() {
        int i9 = debugStatus;
        if (i9 == 2 || i9 == 3) {
            debugStatus = 3;
            o0.f11193g.set(this, null);
            o0.f11194h.set(this, null);
            notifyAll();
        }
    }

    @Override // kotlinx.coroutines.o0, kotlinx.coroutines.d0
    public final h0 e(long j2, Runnable runnable, kotlin.coroutines.i iVar) {
        long jF = a0.f(j2);
        if (jF >= 4611686018427387903L) {
            return h1.f11142a;
        }
        long jNanoTime = System.nanoTime();
        l0 l0Var = new l0(runnable, jF + jNanoTime);
        C(jNanoTime, l0Var);
        return l0Var;
    }

    @Override // kotlinx.coroutines.p0
    public final Thread o() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(f10997j.getClass().getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n1.f11192a.set(this);
        try {
            synchronized (this) {
                int i9 = debugStatus;
                if (i9 == 2 || i9 == 3) {
                    _thread = null;
                    D();
                    if (B()) {
                        return;
                    }
                    o();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j2 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jV = v();
                    if (jV == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j2 == Long.MAX_VALUE) {
                            j2 = f10998p + jNanoTime;
                        }
                        long j3 = j2 - jNanoTime;
                        if (j3 <= 0) {
                            _thread = null;
                            D();
                            if (B()) {
                                return;
                            }
                            o();
                            return;
                        }
                        if (jV > j3) {
                            jV = j3;
                        }
                    } else {
                        j2 = Long.MAX_VALUE;
                    }
                    if (jV > 0) {
                        int i10 = debugStatus;
                        if (i10 == 2 || i10 == 3) {
                            _thread = null;
                            D();
                            if (B()) {
                                return;
                            }
                            o();
                            return;
                        }
                        LockSupport.parkNanos(this, jV);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            D();
            if (!B()) {
                o();
            }
            throw th;
        }
    }

    @Override // kotlinx.coroutines.o0, kotlinx.coroutines.p0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // kotlinx.coroutines.u
    public final String toString() {
        return "DefaultExecutor";
    }

    @Override // kotlinx.coroutines.p0
    public final void x(long j2, m0 m0Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.o0
    public final void y(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.y(runnable);
    }
}
