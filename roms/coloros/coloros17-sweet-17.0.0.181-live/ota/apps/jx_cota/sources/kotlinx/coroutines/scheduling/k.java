package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f6809a = kotlinx.coroutines.internal.a.d(100000, 1, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.resolution.ns");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6811c;
    public static final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f6812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f6813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f6814g;

    static {
        int i7 = s.f6781a;
        if (i7 < 2) {
            i7 = 2;
        }
        f6810b = kotlinx.coroutines.internal.a.e("kotlinx.coroutines.scheduler.core.pool.size", i7, 8);
        f6811c = kotlinx.coroutines.internal.a.e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 4);
        d = TimeUnit.SECONDS.toNanos(kotlinx.coroutines.internal.a.d(60L, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.keep.alive.sec"));
        f6812e = f.f6803a;
        f6813f = new i(0);
        f6814g = new i(1);
    }
}
