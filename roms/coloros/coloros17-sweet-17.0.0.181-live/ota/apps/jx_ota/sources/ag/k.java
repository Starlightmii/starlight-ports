package ag;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.s;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f290b;
    public static final int c;
    public static final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f292f;

    static {
        String property;
        int i9 = s.f11181a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f289a = property;
        f290b = kotlinx.coroutines.internal.a.k("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i10 = s.f11181a;
        if (i10 < 2) {
            i10 = 2;
        }
        c = kotlinx.coroutines.internal.a.l("kotlinx.coroutines.scheduler.core.pool.size", i10, 1, 0, 8);
        d = kotlinx.coroutines.internal.a.l("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f291e = TimeUnit.SECONDS.toNanos(kotlinx.coroutines.internal.a.k("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f292f = g.f286a;
    }
}
