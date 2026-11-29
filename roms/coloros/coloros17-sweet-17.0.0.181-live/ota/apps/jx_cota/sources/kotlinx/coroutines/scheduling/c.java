package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlinx.coroutines.internal.s;
import ta.g0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends g0 implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f6802c = new c();
    public static final kotlinx.coroutines.internal.f d;

    static {
        l lVar = l.f6815c;
        int i7 = s.f6781a;
        if (64 >= i7) {
            i7 = 64;
        }
        int iE = kotlinx.coroutines.internal.a.e("kotlinx.coroutines.io.parallelism", i7, 12);
        lVar.getClass();
        if (iE < 1) {
            throw new IllegalArgumentException(okio.a.f(iE, "Expected positive parallelism level, but got ").toString());
        }
        d = new kotlinx.coroutines.internal.f(lVar, iE);
    }

    @Override // ta.o
    public final void E(aa.k kVar, Runnable runnable) {
        d.E(kVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        E(aa.l.f198a, runnable);
    }

    @Override // ta.o
    public final String toString() {
        return "Dispatchers.IO";
    }
}
