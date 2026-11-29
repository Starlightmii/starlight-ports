package com.heytap.mspsdk.executor;

import androidx.appcompat.app.l0;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.mspsdk.util.Consumer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class ThreadExecutor implements IExecutor {
    private static final int CORE_POOL_SIZE = 3;
    private static final int KEEP_ALIVE_TIME = 60;
    private static final int MAX_POOL_SIZE = 15;
    private static final int QUEUE_SIZE = 30;
    private static final TimeUnit TIME_UNIT = TimeUnit.SECONDS;
    private static final BlockingQueue<Runnable> WORK_QUEUE = new LinkedBlockingQueue(30);
    private static ThreadExecutor sThreadExecutor;
    private Consumer<Throwable> errorHandler;
    private final ThreadPoolExecutor mExecutor;
    private final AtomicLong threadId = new AtomicLong(0);

    private ThreadExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 15, 60L, TIME_UNIT, WORK_QUEUE, threadFactory(), rejectHandler());
        this.mExecutor = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static IExecutor getInstance() {
        if (sThreadExecutor == null) {
            sThreadExecutor = new ThreadExecutor();
        }
        return sThreadExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$rejectHandler$2(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor.isShutdown()) {
            return;
        }
        threadPoolExecutor.getQueue().poll();
        threadPoolExecutor.execute(runnable);
        Consumer<Throwable> consumer = this.errorHandler;
        if (consumer != null) {
            consumer.accept(new IllegalStateException("Task rejected"));
        } else {
            MspLog.v("ThreadExecutor", "Task rejected");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$threadFactory$0(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            Consumer<Throwable> consumer = this.errorHandler;
            if (consumer == null) {
                throw th;
            }
            consumer.accept(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Thread lambda$threadFactory$1(Runnable runnable) {
        Thread thread = new Thread(new l0(15, this, runnable), "MSPSDK-Pool-" + this.threadId.incrementAndGet());
        thread.setDaemon(false);
        return thread;
    }

    private RejectedExecutionHandler rejectHandler() {
        return new RejectedExecutionHandler() { // from class: com.heytap.mspsdk.executor.a
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                this.f7113a.lambda$rejectHandler$2(runnable, threadPoolExecutor);
            }
        };
    }

    private ThreadFactory threadFactory() {
        return new androidx.emoji2.text.a(this, 2);
    }

    @Override // com.heytap.mspsdk.executor.IExecutor
    public void execute(Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor = this.mExecutor;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.execute(runnable);
        }
    }

    public Consumer<Throwable> getErrorHandler() {
        return this.errorHandler;
    }

    @Override // com.heytap.mspsdk.executor.IExecutor
    public void setErrorHandler(Consumer<Throwable> consumer) {
        this.errorHandler = consumer;
    }
}
