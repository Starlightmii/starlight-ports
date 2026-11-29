package com.oplus.systemui.plugins.r8;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.v8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0618v8 extends kotlinx.coroutines.f implements Executor {
    public static final ExecutorC0618v8 c = new ExecutorC0618v8();
    public static final kotlinx.coroutines.c d;

    static {
        kotlinx.coroutines.c c0568te;
        Xo xo = Xo.c;
        int i = AbstractC0215gn.a;
        if (64 >= i) {
            i = 64;
        }
        int iC = AbstractC0510rc.C(i, 12, "kotlinx.coroutines.io.parallelism");
        xo.getClass();
        if (iC < 1) {
            throw new IllegalArgumentException(AbstractC0517rj.h(iC, "Expected positive parallelism level, but got ").toString());
        }
        if (iC < AbstractC0466pn.d) {
            if (iC < 1) {
                throw new IllegalArgumentException(AbstractC0517rj.h(iC, "Expected positive parallelism level, but got ").toString());
            }
            c0568te = new C0568te(xo, iC);
        }
        c0568te = xo;
        d = c0568te;
    }

    @Override // kotlinx.coroutines.c
    public final void A(CoroutineContext coroutineContext, Runnable runnable) {
        d.A(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.c
    public final void B(CoroutineContext coroutineContext, Runnable runnable) {
        d.B(coroutineContext, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        A(EmptyCoroutineContext.INSTANCE, runnable);
    }

    @Override // kotlinx.coroutines.c
    public final String toString() {
        return "Dispatchers.IO";
    }
}
