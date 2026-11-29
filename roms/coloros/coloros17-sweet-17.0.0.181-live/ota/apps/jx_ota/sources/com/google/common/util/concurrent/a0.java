package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f6741b = new a0(null);
    public static final c0 c = new c0(a0.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6742a;

    public a0(Object obj) {
        this.f6742a = obj;
    }

    @Override // com.google.common.util.concurrent.d0
    public final void addListener(Runnable runnable, Executor executor) {
        com.google.common.base.y.l(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e3) {
            c.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e3);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f6742a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f6742a + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f6742a;
    }
}
