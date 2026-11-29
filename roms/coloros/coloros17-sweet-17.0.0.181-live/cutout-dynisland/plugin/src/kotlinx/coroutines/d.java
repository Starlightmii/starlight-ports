package kotlinx.coroutines;

import com.oplus.systemui.plugins.r8.AbstractC0745zn;
import com.oplus.systemui.plugins.r8.V8;
import com.oplus.systemui.plugins.r8.W9;
import com.oplus.systemui.plugins.r8.X9;
import com.oplus.systemui.plugins.r8.Zg;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final d j;
    public static final long k;

    static {
        Long l;
        d dVar = new d();
        j = dVar;
        dVar.F(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        k = timeUnit.toNanos(l.longValue());
    }

    @Override // kotlinx.coroutines.e, com.oplus.systemui.plugins.r8.U9
    public final void I() {
        debugStatus = 4;
        super.I();
    }

    @Override // com.oplus.systemui.plugins.r8.Z9
    public final Thread J() {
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

    @Override // com.oplus.systemui.plugins.r8.Z9
    public final void K(long j2, X9 x9) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.e
    public final void L(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.L(runnable);
    }

    public final synchronized void P() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            e.g.set(this, null);
            e.h.set(this, null);
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    @Override // kotlinx.coroutines.e, com.oplus.systemui.plugins.r8.F8
    public final V8 m(long j2, Runnable runnable, CoroutineContext coroutineContext) {
        long j3 = 0;
        if (j2 > 0) {
            j3 = j2 >= 9223372036854L ? LongCompanionObject.MAX_VALUE : 1000000 * j2;
        }
        if (j3 >= 4611686018427387903L) {
            return Zg.b;
        }
        long jNanoTime = System.nanoTime();
        W9 w9 = new W9(j3 + jNanoTime, runnable);
        O(jNanoTime, w9);
        return w9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0745zn.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    P();
                    if (N()) {
                        return;
                    }
                    J();
                    return;
                }
                debugStatus = 1;
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
                long j2 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jG = G();
                    if (jG == LongCompanionObject.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j2 == LongCompanionObject.MAX_VALUE) {
                            j2 = k + jNanoTime;
                        }
                        long j3 = j2 - jNanoTime;
                        if (j3 <= 0) {
                            _thread = null;
                            P();
                            if (N()) {
                                return;
                            }
                            J();
                            return;
                        }
                        if (jG > j3) {
                            jG = j3;
                        }
                    } else {
                        j2 = Long.MAX_VALUE;
                    }
                    if (jG > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            P();
                            if (N()) {
                                return;
                            }
                            J();
                            return;
                        }
                        LockSupport.parkNanos(this, jG);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            P();
            if (!N()) {
                J();
            }
            throw th;
        }
    }
}
