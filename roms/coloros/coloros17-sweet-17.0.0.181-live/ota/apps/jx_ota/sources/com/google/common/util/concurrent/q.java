package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static final c0 c = new c0(q.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public sd.a f6768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6769b;

    public static void a(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e3) {
            c.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e3);
        }
    }
}
