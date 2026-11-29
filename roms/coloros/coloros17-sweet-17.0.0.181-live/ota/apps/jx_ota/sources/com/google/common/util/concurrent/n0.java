package com.google.common.util.concurrent;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c0 f6762f = new c0(n0.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f6763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f6764b = new ArrayDeque();
    public SequentialExecutor$WorkerRunningState c = SequentialExecutor$WorkerRunningState.IDLE;
    public long d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m0 f6765e = new m0(this);

    public n0(Executor executor) {
        this.f6763a = executor;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0060  */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        SequentialExecutor$WorkerRunningState sequentialExecutor$WorkerRunningState;
        boolean z10;
        runnable.getClass();
        synchronized (this.f6764b) {
            SequentialExecutor$WorkerRunningState sequentialExecutor$WorkerRunningState2 = this.c;
            if (sequentialExecutor$WorkerRunningState2 != SequentialExecutor$WorkerRunningState.RUNNING && sequentialExecutor$WorkerRunningState2 != (sequentialExecutor$WorkerRunningState = SequentialExecutor$WorkerRunningState.QUEUED)) {
                long j2 = this.d;
                l0 l0Var = new l0(runnable, 0);
                this.f6764b.add(l0Var);
                SequentialExecutor$WorkerRunningState sequentialExecutor$WorkerRunningState3 = SequentialExecutor$WorkerRunningState.QUEUING;
                this.c = sequentialExecutor$WorkerRunningState3;
                try {
                    this.f6763a.execute(this.f6765e);
                    if (this.c != sequentialExecutor$WorkerRunningState3) {
                        return;
                    }
                    synchronized (this.f6764b) {
                        try {
                            if (this.d == j2 && this.c == sequentialExecutor$WorkerRunningState3) {
                                this.c = sequentialExecutor$WorkerRunningState;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    synchronized (this.f6764b) {
                        try {
                            SequentialExecutor$WorkerRunningState sequentialExecutor$WorkerRunningState4 = this.c;
                            if (sequentialExecutor$WorkerRunningState4 != SequentialExecutor$WorkerRunningState.IDLE && sequentialExecutor$WorkerRunningState4 != SequentialExecutor$WorkerRunningState.QUEUING) {
                                z10 = false;
                            } else if (this.f6764b.removeLastOccurrence(l0Var)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!(th2 instanceof RejectedExecutionException) || z10) {
                                throw th2;
                            }
                            return;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            this.f6764b.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f6763a + "}";
    }
}
