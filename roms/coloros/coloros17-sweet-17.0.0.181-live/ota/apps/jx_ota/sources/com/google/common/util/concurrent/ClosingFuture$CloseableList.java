package com.google.common.util.concurrent;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class ClosingFuture$CloseableList extends IdentityHashMap<AutoCloseable, Executor> implements AutoCloseable {
    private volatile boolean closed;
    private final j closer;
    private volatile CountDownLatch whenClosed;

    private ClosingFuture$CloseableList() {
        this.closer = new j();
    }

    public void add(AutoCloseable autoCloseable, Executor executor) {
        executor.getClass();
        if (autoCloseable == null) {
            return;
        }
        synchronized (this) {
            try {
                if (this.closed) {
                    k.a(autoCloseable, executor);
                } else {
                    put(autoCloseable, executor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public <V, U> u applyAsyncClosingFunction(h hVar, V v5) throws Exception {
        ClosingFuture$CloseableList closingFuture$CloseableList = new ClosingFuture$CloseableList();
        try {
            hVar.apply();
            c0 c0Var = k.f6756a;
            throw null;
        } catch (Throwable th) {
            add(closingFuture$CloseableList, DirectExecutor.INSTANCE);
            throw th;
        }
    }

    public <V, U> d0 applyClosingFunction(i iVar, V v5) throws Exception {
        ClosingFuture$CloseableList closingFuture$CloseableList = new ClosingFuture$CloseableList();
        try {
            Object objApply = iVar.apply();
            return objApply == null ? a0.f6741b : new a0(objApply);
        } finally {
            add(closingFuture$CloseableList, DirectExecutor.INSTANCE);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        synchronized (this) {
            try {
                if (this.closed) {
                    return;
                }
                this.closed = true;
                for (Map.Entry<AutoCloseable, Executor> entry : entrySet()) {
                    k.a(entry.getKey(), entry.getValue());
                }
                clear();
                if (this.whenClosed != null) {
                    this.whenClosed.countDown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public CountDownLatch whenClosedCountDown() {
        if (this.closed) {
            return new CountDownLatch(0);
        }
        synchronized (this) {
            try {
                if (this.closed) {
                    return new CountDownLatch(0);
                }
                com.google.common.base.y.q(this.whenClosed == null);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                this.whenClosed = countDownLatch;
                return countDownLatch;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ ClosingFuture$CloseableList(g gVar) {
        this();
    }
}
