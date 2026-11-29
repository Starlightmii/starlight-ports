package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {
    public final Thread d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f11002e;

    public c(kotlin.coroutines.i iVar, Thread thread, p0 p0Var) {
        super(iVar, true);
        this.d = thread;
        this.f11002e = p0Var;
    }

    @Override // kotlinx.coroutines.c1
    public final void y(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.d;
        if (kotlin.jvm.internal.j.b(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
