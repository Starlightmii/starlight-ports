package org.apache.commons.lang3.concurrent.locks;

import java.util.Objects;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.StampedLock;
import java.util.function.Supplier;
import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.function.FailableConsumer;
import org.apache.commons.lang3.function.FailableFunction;

/* JADX INFO: loaded from: classes.dex */
public class LockingVisitors {

    public static class LockVisitor<O, L> {
        private final L lock;
        private final O object;
        private final Supplier<Lock> readLockSupplier;
        private final Supplier<Lock> writeLockSupplier;

        public LockVisitor(O o4, L l2, Supplier<Lock> supplier, Supplier<Lock> supplier2) {
            Objects.requireNonNull(o4, "object");
            this.object = o4;
            Objects.requireNonNull(l2, "lock");
            this.lock = l2;
            Objects.requireNonNull(supplier, "readLockSupplier");
            this.readLockSupplier = supplier;
            Objects.requireNonNull(supplier2, "writeLockSupplier");
            this.writeLockSupplier = supplier2;
        }

        public void acceptReadLocked(FailableConsumer<O, ?> failableConsumer) {
            lockAcceptUnlock(this.readLockSupplier, failableConsumer);
        }

        public void acceptWriteLocked(FailableConsumer<O, ?> failableConsumer) {
            lockAcceptUnlock(this.writeLockSupplier, failableConsumer);
        }

        public <T> T applyReadLocked(FailableFunction<O, T, ?> failableFunction) {
            return (T) lockApplyUnlock(this.readLockSupplier, failableFunction);
        }

        public <T> T applyWriteLocked(FailableFunction<O, T, ?> failableFunction) {
            return (T) lockApplyUnlock(this.writeLockSupplier, failableFunction);
        }

        public L getLock() {
            return this.lock;
        }

        public O getObject() {
            return this.object;
        }

        public void lockAcceptUnlock(Supplier<Lock> supplier, FailableConsumer<O, ?> failableConsumer) {
            Lock lock = supplier.get();
            lock.lock();
            try {
                failableConsumer.accept(this.object);
                lock.unlock();
            } catch (Throwable th) {
                try {
                    throw Failable.rethrow(th);
                } catch (Throwable th2) {
                    lock.unlock();
                    throw th2;
                }
            }
        }

        public <T> T lockApplyUnlock(Supplier<Lock> supplier, FailableFunction<O, T, ?> failableFunction) {
            Lock lock = supplier.get();
            lock.lock();
            try {
                T tApply = failableFunction.apply(this.object);
                lock.unlock();
                return tApply;
            } catch (Throwable th) {
                try {
                    throw Failable.rethrow(th);
                } catch (Throwable th2) {
                    lock.unlock();
                    throw th2;
                }
            }
        }
    }

    public static class ReadWriteLockVisitor<O> extends LockVisitor<O, ReadWriteLock> {
        /* JADX WARN: Illegal instructions before constructor call */
        public ReadWriteLockVisitor(O o4, final ReadWriteLock readWriteLock) {
            Objects.requireNonNull(readWriteLock);
            final int i7 = 0;
            final int i10 = 1;
            super(o4, readWriteLock, new Supplier() { // from class: org.apache.commons.lang3.concurrent.locks.a
                @Override // java.util.function.Supplier
                public final Object get() {
                    int i11 = i7;
                    ReadWriteLock readWriteLock2 = readWriteLock;
                    switch (i11) {
                        case 0:
                            return readWriteLock2.readLock();
                        default:
                            return readWriteLock2.writeLock();
                    }
                }
            }, new Supplier() { // from class: org.apache.commons.lang3.concurrent.locks.a
                @Override // java.util.function.Supplier
                public final Object get() {
                    int i11 = i10;
                    ReadWriteLock readWriteLock2 = readWriteLock;
                    switch (i11) {
                        case 0:
                            return readWriteLock2.readLock();
                        default:
                            return readWriteLock2.writeLock();
                    }
                }
            });
        }
    }

    public static class StampedLockVisitor<O> extends LockVisitor<O, StampedLock> {
        /* JADX WARN: Illegal instructions before constructor call */
        public StampedLockVisitor(O o4, final StampedLock stampedLock) {
            Objects.requireNonNull(stampedLock);
            final int i7 = 0;
            final int i10 = 1;
            super(o4, stampedLock, new Supplier() { // from class: org.apache.commons.lang3.concurrent.locks.b
                @Override // java.util.function.Supplier
                public final Object get() {
                    int i11 = i7;
                    StampedLock stampedLock2 = stampedLock;
                    switch (i11) {
                        case 0:
                            return stampedLock2.asReadLock();
                        default:
                            return stampedLock2.asWriteLock();
                    }
                }
            }, new Supplier() { // from class: org.apache.commons.lang3.concurrent.locks.b
                @Override // java.util.function.Supplier
                public final Object get() {
                    int i11 = i10;
                    StampedLock stampedLock2 = stampedLock;
                    switch (i11) {
                        case 0:
                            return stampedLock2.asReadLock();
                        default:
                            return stampedLock2.asWriteLock();
                    }
                }
            });
        }
    }

    public static <O> ReadWriteLockVisitor<O> create(O o4, ReadWriteLock readWriteLock) {
        return new ReadWriteLockVisitor<>(o4, readWriteLock);
    }

    public static <O> ReadWriteLockVisitor<O> reentrantReadWriteLockVisitor(O o4) {
        return create(o4, new ReentrantReadWriteLock());
    }

    public static <O> StampedLockVisitor<O> stampedLockVisitor(O o4) {
        return new StampedLockVisitor<>(o4, new StampedLock());
    }
}
