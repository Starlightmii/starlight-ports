package r8;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.common.util.concurrent.l0;
import com.oplus.drs.base.concurrent.DeviceTier;
import com.oplus.ota.shelf.s;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static volatile ScheduledThreadPoolExecutor c;
    public static volatile ThreadPoolExecutor d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile ThreadPoolExecutor f12781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile ThreadPoolExecutor f12782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile ThreadPoolExecutor f12783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile ThreadPoolExecutor f12784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile ExecutorService f12785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile ExecutorService f12786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile ThreadPoolExecutor f12787k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile HandlerThread f12789m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile Handler f12790n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile DeviceTier f12779a = DeviceTier.MID;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f12780b = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final LinkedBlockingQueue f12788l = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AtomicInteger f12791o = new AtomicInteger(0);

    public static ExecutorService a() {
        int i9;
        if (f12781e == null) {
            synchronized (e.class) {
                try {
                    if (f12781e == null) {
                        int i10 = a.f12771a[f12779a.ordinal()];
                        int i11 = 2;
                        if (i10 == 1) {
                            i9 = Segment.SHARE_MINIMUM;
                        } else if (i10 != 2) {
                            i11 = 3;
                            i9 = 2048;
                        } else {
                            i11 = 4;
                            i9 = 4096;
                        }
                        int i12 = i11;
                        f12781e = new ThreadPoolExecutor(i12, i12, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(i9), new b("DRS-CommonBg", true, null), new ThreadPoolExecutor.CallerRunsPolicy());
                        f12781e.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12781e;
    }

    public static ThreadPoolExecutor b() {
        if (f12783g == null) {
            synchronized (e.class) {
                try {
                    if (f12783g == null) {
                        f12783g = new ThreadPoolExecutor(2, 2, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(512), new b("DRS-DB-Read", false, null), new ThreadPoolExecutor.CallerRunsPolicy());
                        f12783g.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12783g;
    }

    public static ThreadPoolExecutor c() {
        if (f12782f == null) {
            synchronized (e.class) {
                try {
                    if (f12782f == null) {
                        f12782f = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(256), new b("DRS-DB-Write", false, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12782f;
    }

    public static ThreadPoolExecutor d() {
        if (f12787k == null) {
            synchronized (e.class) {
                try {
                    if (f12787k == null) {
                        f12787k = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, f12788l, new b("DRS-Ingest-Worker", false, null));
                        f12787k.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12787k;
    }

    public static void e(Context context) {
        int i9;
        int i10;
        if (f12780b) {
            return;
        }
        synchronized (e.class) {
            try {
                if (f12780b) {
                    return;
                }
                f12779a = new s(context, 10).v();
                int i11 = a.f12771a[f12779a.ordinal()];
                if (i11 != 1) {
                    int i12 = 2;
                    if (i11 != 2) {
                        i9 = 512;
                    } else {
                        i12 = 3;
                        i9 = Segment.SHARE_MINIMUM;
                    }
                    i10 = i12;
                } else {
                    i9 = 256;
                    i10 = 1;
                }
                f12782f = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(256), new b("DRS-DB-Write", false, null));
                TimeUnit timeUnit = TimeUnit.SECONDS;
                f12783g = new ThreadPoolExecutor(i10, i10, 30L, timeUnit, new LinkedBlockingQueue(i9), new b("DRS-DB-Read", false, null), new ThreadPoolExecutor.CallerRunsPolicy());
                f12783g.allowCoreThreadTimeOut(true);
                f12784h = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingQueue(256), new b("DRS-DB-Read-RT", false, null), new ThreadPoolExecutor.CallerRunsPolicy());
                f12784h.allowCoreThreadTimeOut(true);
                c = new ScheduledThreadPoolExecutor(1, new b("DRS-Scheduler", false, null));
                c.setRemoveOnCancelPolicy(true);
                c.setKeepAliveTime(60L, timeUnit);
                c.allowCoreThreadTimeOut(true);
                f12780b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ExecutorService f() {
        int i9;
        int i10;
        if (d == null) {
            synchronized (e.class) {
                try {
                    if (d == null) {
                        int i11 = a.f12771a[f12779a.ordinal()];
                        if (i11 != 1) {
                            int i12 = 2;
                            if (i11 != 2) {
                                i9 = 256;
                            } else {
                                i12 = 3;
                                i9 = 512;
                            }
                            i10 = i12;
                        } else {
                            i9 = 128;
                            i10 = 1;
                        }
                        d = new ThreadPoolExecutor(i10, i10, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(i9), new b("DRS-Net", true, null), new ThreadPoolExecutor.CallerRunsPolicy());
                        d.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public static void g(Runnable runnable) {
        int iIncrementAndGet = f12791o.incrementAndGet();
        if (iIncrementAndGet > 5000) {
            v8.d.k("DrsExecutors", "Reconciliation queue depth warning: pending=" + iIncrementAndGet);
        }
        if (f12790n == null) {
            synchronized (e.class) {
                try {
                    if (f12790n == null) {
                        f12789m = new HandlerThread("DRS-Reconciliation-V2", 10);
                        f12789m.start();
                        f12790n = new Handler(f12789m.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        f12790n.post(new l0(runnable, 6));
    }

    public static ScheduledExecutorService h() {
        if (c == null) {
            synchronized (e.class) {
                try {
                    if (c == null) {
                        c = new ScheduledThreadPoolExecutor(2, new b("DRS-Schedule", false, null));
                        c.setKeepAliveTime(60L, TimeUnit.SECONDS);
                        c.setRemoveOnCancelPolicy(true);
                        c.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static d i(Callable callable) {
        d dVar = new d(callable);
        c().execute(dVar);
        return dVar;
    }

    public static ExecutorService j() {
        if (f12786j == null) {
            synchronized (e.class) {
                try {
                    if (f12786j == null) {
                        f12786j = Executors.newSingleThreadExecutor(new b("DRS-Upload-Nr", false, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12786j;
    }

    public static ExecutorService k() {
        if (f12785i == null) {
            synchronized (e.class) {
                try {
                    if (f12785i == null) {
                        f12785i = Executors.newSingleThreadExecutor(new b("DRS-Upload-Rt", false, -8));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12785i;
    }
}
