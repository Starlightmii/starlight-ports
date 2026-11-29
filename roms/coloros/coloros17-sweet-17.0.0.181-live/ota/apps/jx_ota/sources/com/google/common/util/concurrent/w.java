package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static void a(d0 d0Var, v vVar, Executor executor) {
        d0Var.addListener(new m0(d0Var, vVar), executor);
    }

    public static Executor b() {
        return DirectExecutor.INSTANCE;
    }

    public static Object c(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static c d(d0 d0Var, androidx.window.area.c cVar, final Executor executor) {
        final c cVar2 = new c();
        cVar2.f6743a = d0Var;
        cVar2.f6744b = cVar;
        executor.getClass();
        if (executor != DirectExecutor.INSTANCE) {
            executor = new Executor() { // from class: com.google.common.util.concurrent.g0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    try {
                        executor.execute(runnable);
                    } catch (RejectedExecutionException e3) {
                        cVar2.setException(e3);
                    }
                }
            };
        }
        d0Var.addListener(cVar2, executor);
        return cVar2;
    }
}
