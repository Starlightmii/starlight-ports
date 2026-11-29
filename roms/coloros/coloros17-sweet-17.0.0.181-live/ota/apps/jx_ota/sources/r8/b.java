package r8;

import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12773b;
    public final Integer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicInteger f12774e = new AtomicInteger(1);
    public final int c = 5;

    public b(String str, boolean z10, Integer num) {
        this.f12772a = str;
        this.f12773b = z10;
        this.d = num;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Locale locale = Locale.US;
        Thread thread = new Thread(new ab.d(this, this.f12773b, runnable), this.f12772a + "-" + this.f12774e.getAndIncrement());
        try {
            thread.setPriority(this.c);
        } catch (Throwable unused) {
        }
        return thread;
    }
}
