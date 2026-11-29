package r8;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class d extends FutureTask implements Comparable {
    public static final AtomicLong c = new AtomicLong(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12778b;

    public d(Callable callable) {
        super(callable);
        this.f12777a = 10;
        this.f12778b = c.getAndIncrement();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d dVar = (d) obj;
        int iCompare = Integer.compare(this.f12777a, dVar.f12777a);
        return iCompare != 0 ? iCompare : Long.compare(this.f12778b, dVar.f12778b);
    }
}
