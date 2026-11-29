package com.platform.usercenter.common.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import sf.b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR#\u0010\u000f\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0010\u0010\u0007R#\u0010\u0012\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0013\u0010\u0007R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\t\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/platform/usercenter/common/util/AcThreadPoolUtils;", "", "()V", "ioThread", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getIoThread", "()Ljava/util/concurrent/ExecutorService;", "ioThread$delegate", "Lkotlin/Lazy;", "mainThread", "Landroid/os/Handler;", "getMainThread", "()Landroid/os/Handler;", "mainThread$delegate", "schedulerCallBackThread", "getSchedulerCallBackThread", "schedulerCallBackThread$delegate", "schedulerThread", "getSchedulerThread", "schedulerThread$delegate", "workerThread", "Ljava/util/concurrent/ThreadPoolExecutor;", "getWorkerThread", "()Ljava/util/concurrent/ThreadPoolExecutor;", "workerThread$delegate", "Companion", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AcThreadPoolUtils {
    private static final int CORE_POOL_SIZE;
    private static final int CPU_COUNT;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcThreadPoolUtils INSTANCE = new AcThreadPoolUtils();
    private static final long KEEP_ALIVE_TIME = 1;
    private static final int MAX_POOL_SIZE;

    /* JADX INFO: renamed from: workerThread$delegate, reason: from kotlin metadata */
    private final Lazy workerThread = LazyKt.lazy(new sf.a() { // from class: com.platform.usercenter.common.util.AcThreadPoolUtils$workerThread$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final ThreadPoolExecutor mo43invoke() {
            return new ThreadPoolExecutor(AcThreadPoolUtils.CORE_POOL_SIZE, AcThreadPoolUtils.MAX_POOL_SIZE, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
    });

    /* JADX INFO: renamed from: schedulerThread$delegate, reason: from kotlin metadata */
    private final Lazy schedulerThread = LazyKt.lazy(AcThreadPoolUtils$schedulerThread$2.INSTANCE);

    /* JADX INFO: renamed from: schedulerCallBackThread$delegate, reason: from kotlin metadata */
    private final Lazy schedulerCallBackThread = LazyKt.lazy(AcThreadPoolUtils$schedulerCallBackThread$2.INSTANCE);

    /* JADX INFO: renamed from: ioThread$delegate, reason: from kotlin metadata */
    private final Lazy ioThread = LazyKt.lazy(new sf.a() { // from class: com.platform.usercenter.common.util.AcThreadPoolUtils$ioThread$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final ExecutorService mo43invoke() {
            return Executors.newSingleThreadExecutor();
        }
    });

    /* JADX INFO: renamed from: mainThread$delegate, reason: from kotlin metadata */
    private final Lazy mainThread = LazyKt.lazy(new sf.a() { // from class: com.platform.usercenter.common.util.AcThreadPoolUtils$mainThread$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final Handler mo43invoke() {
            return new Handler(Looper.getMainLooper());
        }
    });

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\bJ+\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0014\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0018\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c\u0012\u0004\u0012\u00020\u00060\u001bH\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\"¨\u0006*"}, d2 = {"Lcom/platform/usercenter/common/util/AcThreadPoolUtils$Companion;", "", "<init>", "()V", "Ljava/lang/Runnable;", "runnable", "Lkotlin/n;", "runOnWorkerThread", "(Ljava/lang/Runnable;)V", "runOnIoThread", "runOnSchedulerThread", "runOnSchedulerCallBackThread", "runOnMainThread", "T", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "lock", "Lkotlin/Function0;", "action", "readLock", "(Ljava/util/concurrent/locks/ReentrantReadWriteLock;Lsf/a;)Ljava/lang/Object;", "writeLock", "", "isMainThread", "()Z", "R", "", "timeout", "Lkotlin/Function1;", "Lcom/platform/usercenter/common/util/Submitter;", "async", "runInBlock", "(JLsf/b;)Ljava/lang/Object;", "", "CORE_POOL_SIZE", "I", "CPU_COUNT", "Lcom/platform/usercenter/common/util/AcThreadPoolUtils;", "INSTANCE", "Lcom/platform/usercenter/common/util/AcThreadPoolUtils;", "KEEP_ALIVE_TIME", "J", "MAX_POOL_SIZE", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final boolean isMainThread() {
            return j.b(Looper.myLooper(), Looper.getMainLooper());
        }

        public final <T> T readLock(ReentrantReadWriteLock lock, sf.a action) {
            j.g(lock, "lock");
            j.g(action, "action");
            ReentrantReadWriteLock.ReadLock lock2 = lock.readLock();
            lock2.lock();
            try {
                return (T) action.mo43invoke();
            } finally {
                lock2.unlock();
            }
        }

        public final <R> R runInBlock(long timeout, b async) {
            j.g(async, "async");
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            try {
                async.invoke(new Submitter<R>() { // from class: com.platform.usercenter.common.util.AcThreadPoolUtils$Companion$runInBlock$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.platform.usercenter.common.util.Submitter
                    public void submit(R res) {
                        ref$ObjectRef.element = res;
                        countDownLatch.countDown();
                    }
                });
                if (timeout == 0) {
                    countDownLatch.await();
                } else {
                    countDownLatch.await(timeout, TimeUnit.MILLISECONDS);
                }
            } catch (Exception e3) {
                AcLogUtil.e("AcThreadPoolUtils", "runInBlock error: " + e3.getMessage());
            }
            return (R) ref$ObjectRef.element;
        }

        public final void runOnIoThread(Runnable runnable) {
            j.g(runnable, "runnable");
            AcThreadPoolUtils.INSTANCE.getIoThread().execute(runnable);
        }

        public final void runOnMainThread(Runnable runnable) {
            j.g(runnable, "runnable");
            if (isMainThread()) {
                runnable.run();
            } else {
                AcThreadPoolUtils.INSTANCE.getMainThread().post(runnable);
            }
        }

        public final void runOnSchedulerCallBackThread(Runnable runnable) {
            j.g(runnable, "runnable");
            AcThreadPoolUtils.INSTANCE.getSchedulerCallBackThread().execute(runnable);
        }

        public final void runOnSchedulerThread(Runnable runnable) {
            j.g(runnable, "runnable");
            AcThreadPoolUtils.INSTANCE.getSchedulerThread().execute(runnable);
        }

        public final void runOnWorkerThread(Runnable runnable) {
            j.g(runnable, "runnable");
            AcThreadPoolUtils.INSTANCE.getWorkerThread().execute(runnable);
        }

        public final <T> T writeLock(ReentrantReadWriteLock lock, sf.a action) {
            j.g(lock, "lock");
            j.g(action, "action");
            ReentrantReadWriteLock.ReadLock lock2 = lock.readLock();
            int i9 = 0;
            int readHoldCount = lock.getWriteHoldCount() == 0 ? lock.getReadHoldCount() : 0;
            for (int i10 = 0; i10 < readHoldCount; i10++) {
                lock2.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = lock.writeLock();
            writeLock.lock();
            try {
                T t4 = (T) action.mo43invoke();
                while (i9 < readHoldCount) {
                    lock2.lock();
                    i9++;
                }
                return t4;
            } finally {
                while (i9 < readHoldCount) {
                    lock2.lock();
                    i9++;
                }
                writeLock.unlock();
            }
        }

        private Companion() {
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        CORE_POOL_SIZE = iAvailableProcessors + 1;
        MAX_POOL_SIZE = (iAvailableProcessors * 2) + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExecutorService getIoThread() {
        return (ExecutorService) this.ioThread.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler getMainThread() {
        return (Handler) this.mainThread.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExecutorService getSchedulerCallBackThread() {
        return (ExecutorService) this.schedulerCallBackThread.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExecutorService getSchedulerThread() {
        return (ExecutorService) this.schedulerThread.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ThreadPoolExecutor getWorkerThread() {
        return (ThreadPoolExecutor) this.workerThread.getValue();
    }

    public static final boolean isMainThread() {
        return INSTANCE.isMainThread();
    }

    public static final <T> T readLock(ReentrantReadWriteLock reentrantReadWriteLock, sf.a aVar) {
        return (T) INSTANCE.readLock(reentrantReadWriteLock, aVar);
    }

    public static final <R> R runInBlock(long j2, b bVar) {
        return (R) INSTANCE.runInBlock(j2, bVar);
    }

    public static final void runOnIoThread(Runnable runnable) {
        INSTANCE.runOnIoThread(runnable);
    }

    public static final void runOnMainThread(Runnable runnable) {
        INSTANCE.runOnMainThread(runnable);
    }

    public static final void runOnSchedulerCallBackThread(Runnable runnable) {
        INSTANCE.runOnSchedulerCallBackThread(runnable);
    }

    public static final void runOnSchedulerThread(Runnable runnable) {
        INSTANCE.runOnSchedulerThread(runnable);
    }

    public static final void runOnWorkerThread(Runnable runnable) {
        INSTANCE.runOnWorkerThread(runnable);
    }

    public static final <T> T writeLock(ReentrantReadWriteLock reentrantReadWriteLock, sf.a aVar) {
        return (T) INSTANCE.writeLock(reentrantReadWriteLock, aVar);
    }
}
