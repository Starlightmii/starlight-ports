package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f6756a = new c0(k.class);

    public static void a(AutoCloseable autoCloseable, Executor executor) {
        if (autoCloseable == null) {
            return;
        }
        try {
            executor.execute(new androidx.view.b(autoCloseable, 9));
        } catch (RejectedExecutionException e3) {
            c0 c0Var = f6756a;
            Logger loggerA = c0Var.a();
            Level level = Level.WARNING;
            if (loggerA.isLoggable(level)) {
                c0Var.a().log(level, String.format("while submitting close to %s; will close inline", executor), (Throwable) e3);
            }
            a(autoCloseable, DirectExecutor.INSTANCE);
        }
    }
}
