package com.google.common.util.concurrent;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class ExecutionSequencer$TaskNonReentrantExecutor extends AtomicReference<ExecutionSequencer$RunningState> implements Executor, Runnable {
    Executor delegate;
    s sequencer;
    Thread submitting;
    Runnable task;

    public ExecutionSequencer$TaskNonReentrantExecutor(Executor executor, s sVar, r rVar) {
        super(ExecutionSequencer$RunningState.NOT_RUN);
        this.delegate = executor;
    }

    public static boolean access$200(ExecutionSequencer$TaskNonReentrantExecutor executionSequencer$TaskNonReentrantExecutor) {
        executionSequencer$TaskNonReentrantExecutor.getClass();
        return executionSequencer$TaskNonReentrantExecutor.compareAndSet(ExecutionSequencer$RunningState.NOT_RUN, ExecutionSequencer$RunningState.STARTED);
    }

    public static boolean access$300(ExecutionSequencer$TaskNonReentrantExecutor executionSequencer$TaskNonReentrantExecutor) {
        executionSequencer$TaskNonReentrantExecutor.getClass();
        return executionSequencer$TaskNonReentrantExecutor.compareAndSet(ExecutionSequencer$RunningState.NOT_RUN, ExecutionSequencer$RunningState.CANCELLED);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (get() == ExecutionSequencer$RunningState.CANCELLED) {
            this.delegate = null;
            return;
        }
        this.submitting = Thread.currentThread();
        try {
            throw null;
        } catch (Throwable th) {
            this.submitting = null;
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (Thread.currentThread() == this.submitting) {
            throw null;
        }
        Runnable runnable = this.task;
        Objects.requireNonNull(runnable);
        this.task = null;
        runnable.run();
    }
}
