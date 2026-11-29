package com.google.common.util.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
final class CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock extends ReentrantReadWriteLock implements n {
    private final o lockGraphNode;
    private final CycleDetectingLockFactory$CycleDetectingReentrantReadLock readLock;
    final /* synthetic */ p this$0;
    private final CycleDetectingLockFactory$CycleDetectingReentrantWriteLock writeLock;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadLock] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock] */
    public CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock(final p pVar, o oVar, boolean z10, m mVar) {
        super(z10);
        this.readLock = new ReentrantReadWriteLock.ReadLock(pVar, this) { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadLock
            final CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock readWriteLock;
            final /* synthetic */ p this$0;

            {
                super(this);
                this.readWriteLock = this;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
            public void lock() {
                c0 c0Var = p.f6766a;
                throw null;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
            public void lockInterruptibly() throws InterruptedException {
                c0 c0Var = p.f6766a;
                throw null;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
            public boolean tryLock() {
                c0 c0Var = p.f6766a;
                throw null;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
            public void unlock() {
                try {
                    super.unlock();
                } finally {
                    p.a(this.readWriteLock);
                }
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
            public boolean tryLock(long j2, TimeUnit timeUnit) throws InterruptedException {
                c0 c0Var = p.f6766a;
                throw null;
            }
        };
        this.writeLock = new ReentrantReadWriteLock.WriteLock(pVar, this) { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock
            final CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock readWriteLock;
            final /* synthetic */ p this$0;

            {
                super(this);
                this.readWriteLock = this;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
            public void lock() {
                c0 c0Var = p.f6766a;
                throw null;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
            public void lockInterruptibly() throws InterruptedException {
                c0 c0Var = p.f6766a;
                throw null;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
            public boolean tryLock() {
                c0 c0Var = p.f6766a;
                throw null;
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
            public void unlock() {
                try {
                    super.unlock();
                } finally {
                    p.a(this.readWriteLock);
                }
            }

            @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
            public boolean tryLock(long j2, TimeUnit timeUnit) throws InterruptedException {
                c0 c0Var = p.f6766a;
                throw null;
            }
        };
        throw null;
    }

    @Override // com.google.common.util.concurrent.n
    public o getLockGraphNode() {
        return null;
    }

    @Override // com.google.common.util.concurrent.n
    public boolean isAcquiredByCurrentThread() {
        return isWriteLockedByCurrentThread() || getReadHoldCount() > 0;
    }

    @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
    public ReentrantReadWriteLock.ReadLock readLock() {
        return this.readLock;
    }

    @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
    public ReentrantReadWriteLock.WriteLock writeLock() {
        return this.writeLock;
    }
}
