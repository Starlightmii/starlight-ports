package ta;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class u extends e0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f9482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f9483h;

    static {
        Long l2;
        u uVar = new u();
        f9482g = uVar;
        uVar.J(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l2 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l2 = 1000L;
        }
        f9483h = timeUnit.toNanos(l2.longValue());
    }

    @Override // ta.f0
    public final Thread I() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // ta.e0
    public final void L(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.L(runnable);
    }

    public final synchronized void P() {
        int i7 = debugStatus;
        if (i7 == 2 || i7 == 3) {
            debugStatus = 3;
            O();
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        d1.f9436a.set(this);
        try {
            synchronized (this) {
                int i7 = debugStatus;
                if (i7 == 2 || i7 == 3) {
                    _thread = null;
                    P();
                    if (M()) {
                        return;
                    }
                    I();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jN = N();
                    if (jN == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = f9483h + jNanoTime;
                        }
                        long j3 = j - jNanoTime;
                        if (j3 <= 0) {
                            _thread = null;
                            P();
                            if (M()) {
                                return;
                            }
                            I();
                            return;
                        }
                        if (jN > j3) {
                            jN = j3;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jN > 0) {
                        int i10 = debugStatus;
                        if (i10 == 2 || i10 == 3) {
                            _thread = null;
                            P();
                            if (M()) {
                                return;
                            }
                            I();
                            return;
                        }
                        LockSupport.parkNanos(this, jN);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            P();
            if (!M()) {
                I();
            }
            throw th;
        }
    }

    @Override // ta.e0, ta.f0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
