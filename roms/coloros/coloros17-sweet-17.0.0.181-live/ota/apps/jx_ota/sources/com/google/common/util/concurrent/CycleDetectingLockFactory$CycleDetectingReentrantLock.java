package com.google.common.util.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
final class CycleDetectingLockFactory$CycleDetectingReentrantLock extends ReentrantLock implements n {
    private final o lockGraphNode;
    final /* synthetic */ p this$0;

    public CycleDetectingLockFactory$CycleDetectingReentrantLock(p pVar, o oVar, boolean z10, m mVar) {
        super(z10);
        throw null;
    }

    @Override // com.google.common.util.concurrent.n
    public o getLockGraphNode() {
        return null;
    }

    @Override // com.google.common.util.concurrent.n
    public boolean isAcquiredByCurrentThread() {
        return isHeldByCurrentThread();
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public void lock() {
        c0 c0Var = p.f6766a;
        throw null;
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public void lockInterruptibly() throws InterruptedException {
        c0 c0Var = p.f6766a;
        throw null;
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public boolean tryLock() {
        c0 c0Var = p.f6766a;
        throw null;
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public void unlock() {
        try {
            super.unlock();
        } finally {
            p.a(this);
        }
    }

    @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
    public boolean tryLock(long j2, TimeUnit timeUnit) throws InterruptedException {
        c0 c0Var = p.f6766a;
        throw null;
    }
}
