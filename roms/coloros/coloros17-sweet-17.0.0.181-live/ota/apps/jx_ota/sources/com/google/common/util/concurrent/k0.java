package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends h0 implements ScheduledExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f6757b;

    public k0(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f6757b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j2, TimeUnit timeUnit) {
        t0 t0Var = new t0(callable);
        return new i0(t0Var, this.f6757b.schedule(t0Var, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j2, long j3, TimeUnit timeUnit) {
        j0 j0Var = new j0(runnable);
        return new i0(j0Var, this.f6757b.scheduleAtFixedRate(j0Var, j2, j3, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j2, long j3, TimeUnit timeUnit) {
        j0 j0Var = new j0(runnable);
        return new i0(j0Var, this.f6757b.scheduleWithFixedDelay(j0Var, j2, j3, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j2, TimeUnit timeUnit) {
        t0 t0Var = new t0(Executors.callable(runnable, null));
        return new i0(t0Var, this.f6757b.schedule(t0Var, j2, timeUnit));
    }
}
