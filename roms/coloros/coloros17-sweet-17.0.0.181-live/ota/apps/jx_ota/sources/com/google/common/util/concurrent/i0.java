package com.google.common.util.concurrent;

import com.google.common.collect.i2;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends i2 implements ScheduledFuture, d0, Future {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractFuture f6753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledFuture f6754b;

    public i0(AbstractFuture abstractFuture, ScheduledFuture scheduledFuture) {
        this.f6753a = abstractFuture;
        this.f6754b = scheduledFuture;
    }

    public final boolean a(boolean z10) {
        return this.f6753a.cancel(z10);
    }

    @Override // com.google.common.util.concurrent.d0
    public final void addListener(Runnable runnable, Executor executor) {
        this.f6753a.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        boolean zA = a(z10);
        if (zA) {
            this.f6754b.cancel(z10);
        }
        return zA;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f6754b.compareTo(delayed);
    }

    @Override // com.google.common.collect.i2
    public final Object delegate() {
        return this.f6753a;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f6753a.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f6754b.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f6753a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f6753a.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) {
        return this.f6753a.get(j2, timeUnit);
    }
}
