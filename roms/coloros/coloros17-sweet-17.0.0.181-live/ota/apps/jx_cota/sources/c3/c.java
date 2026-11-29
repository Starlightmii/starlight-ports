package c3;

import a8.k;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f2670c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicInteger f2671e;

    public c(b bVar, String str, boolean z10) {
        d dVar = d.f2672a;
        this.f2671e = new AtomicInteger();
        this.f2668a = bVar;
        this.f2669b = str;
        this.f2670c = dVar;
        this.d = z10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        k kVar = new k(1, this, runnable);
        this.f2668a.getClass();
        a aVar = new a(kVar);
        aVar.setName("glide-" + this.f2669b + "-thread-" + this.f2671e.getAndIncrement());
        return aVar;
    }
}
