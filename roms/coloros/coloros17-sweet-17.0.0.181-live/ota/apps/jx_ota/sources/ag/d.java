package ag;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.internal.s;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.u;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends q0 implements Executor {
    public static final d c = new d();
    public static final u d;

    static {
        l lVar = l.c;
        int i9 = s.f11181a;
        if (64 >= i9) {
            i9 = 64;
        }
        d = lVar.l(kotlinx.coroutines.internal.a.l("kotlinx.coroutines.io.parallelism", i9, 0, 0, 12), null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        g(EmptyCoroutineContext.INSTANCE, runnable);
    }

    @Override // kotlinx.coroutines.u
    public final void g(kotlin.coroutines.i iVar, Runnable runnable) {
        d.g(iVar, runnable);
    }

    @Override // kotlinx.coroutines.u
    public final void j(kotlin.coroutines.i iVar, Runnable runnable) {
        d.j(iVar, runnable);
    }

    @Override // kotlinx.coroutines.u
    public final String toString() {
        return "Dispatchers.IO";
    }
}
