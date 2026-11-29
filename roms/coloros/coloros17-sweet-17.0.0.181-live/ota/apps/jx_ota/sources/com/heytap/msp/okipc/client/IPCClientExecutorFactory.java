package com.heytap.msp.okipc.client;

import android.os.Process;
import com.heytap.msp.okipc.IErrorHandler;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class IPCClientExecutorFactory {
    private static final long KEEP_ALIVE_SECONDS = 30;
    private static final int RECV_CORE_SIZE = 2;
    private static final int SEND_CORE_SIZE = 2;

    public static final class IPCClientRejectPolicy implements RejectedExecutionHandler {
        private final String poolName;

        public IPCClientRejectPolicy(String str) {
            this.poolName = str;
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            Locale locale = Locale.US;
            RejectedExecutionException rejectedExecutionException = new RejectedExecutionException(this.poolName + " thread pool exhausted, queue size: " + threadPoolExecutor.getQueue().size() + ", active threads: " + threadPoolExecutor.getActiveCount());
            IErrorHandler errorHandler = IPCClient.getErrorHandler();
            if (errorHandler == null) {
                throw rejectedExecutionException;
            }
            errorHandler.handleError(rejectedExecutionException);
            throw rejectedExecutionException;
        }
    }

    public static final class IPCClientThreadFactory implements ThreadFactory {
        private final String namePrefix;
        private final AtomicInteger threadId = new AtomicInteger(1);

        public IPCClientThreadFactory(String str) {
            this.namePrefix = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable runnable) {
            Locale locale = Locale.US;
            Thread thread = new Thread(new Runnable() { // from class: com.heytap.msp.okipc.client.IPCClientExecutorFactory.IPCClientThreadFactory.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Process.setThreadPriority(10);
                    } catch (Throwable unused) {
                    }
                    runnable.run();
                }
            }, this.namePrefix + "-" + this.threadId.getAndIncrement());
            thread.setDaemon(false);
            return thread;
        }
    }

    private IPCClientExecutorFactory() {
    }

    public static Executor createDefaultReceiveExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, KEEP_ALIVE_SECONDS, TimeUnit.SECONDS, new LinkedBlockingQueue(), new IPCClientThreadFactory("DRS-IPCC-Recv"), new IPCClientRejectPolicy("DRS-IPCC-Recv"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public static Executor createDefaultSendExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, KEEP_ALIVE_SECONDS, TimeUnit.SECONDS, new LinkedBlockingQueue(), new IPCClientThreadFactory("DRS-IPCC-Send"), new IPCClientRejectPolicy("DRS-IPCC-Send"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public static Executor createExecutor(String str, int i9, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i9, i10, KEEP_ALIVE_SECONDS, TimeUnit.SECONDS, new LinkedBlockingQueue(i11), new IPCClientThreadFactory(str), new IPCClientRejectPolicy(str));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
