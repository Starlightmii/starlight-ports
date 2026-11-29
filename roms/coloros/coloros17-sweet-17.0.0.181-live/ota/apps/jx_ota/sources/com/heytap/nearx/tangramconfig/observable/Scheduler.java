package com.heytap.nearx.tangramconfig.observable;

import android.os.Handler;
import android.os.Looper;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.util.LogUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0004\r\u000e\u000f\u0010B\u0011\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\fR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/heytap/nearx/tangramconfig/observable/Scheduler;", "", "onMain", "", "(Z)V", "mainWorker", "Lcom/heytap/nearx/tangramconfig/observable/Scheduler$MainWorker;", "getMainWorker", "()Lcom/heytap/nearx/tangramconfig/observable/Scheduler$MainWorker;", "mainWorker$delegate", "Lkotlin/Lazy;", "createWorker", "Lcom/heytap/nearx/tangramconfig/observable/Scheduler$Worker;", "Companion", "IOWorker", "MainWorker", "Worker", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Scheduler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static ExecutorService ioExecutor;
    private static final Scheduler ioScheduler;
    private static final Scheduler mainScheduler;
    private static ThreadFactory threadFactory;

    /* JADX INFO: renamed from: mainWorker$delegate, reason: from kotlin metadata */
    private final Lazy mainWorker;
    private final boolean onMain;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001e\u0010\r\u001a\n \u0012*\u0004\u0018\u00010\b0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/nearx/tangramconfig/observable/Scheduler$Companion;", "", "<init>", "()V", "Lcom/heytap/nearx/tangramconfig/observable/Scheduler;", "io", "()Lcom/heytap/nearx/tangramconfig/observable/Scheduler;", "main", "Ljava/util/concurrent/ExecutorService;", "executor", "Lkotlin/n;", "ioExecutor$com_heytap_nearx_tangramconfig", "(Ljava/util/concurrent/ExecutorService;)V", "ioExecutor", "Ljava/lang/Runnable;", "task", "executeIO", "(Ljava/lang/Runnable;)V", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "ioScheduler", "Lcom/heytap/nearx/tangramconfig/observable/Scheduler;", "mainScheduler", "Ljava/util/concurrent/ThreadFactory;", "threadFactory", "Ljava/util/concurrent/ThreadFactory;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void executeIO(Runnable task) {
            j.g(task, "task");
            Scheduler.ioExecutor.execute(task);
        }

        public final Scheduler io() {
            return Scheduler.ioScheduler;
        }

        public final void ioExecutor$com_heytap_nearx_tangramconfig(ExecutorService executor) {
            j.g(executor, "executor");
            Scheduler.ioExecutor = executor;
        }

        public final Scheduler main() {
            return Scheduler.mainScheduler;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/tangramconfig/observable/Scheduler$IOWorker;", "Lcom/heytap/nearx/tangramconfig/observable/Scheduler$Worker;", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "Ljava/lang/Runnable;", "action", "Lkotlin/n;", "schedule", "(Ljava/lang/Runnable;)V", "Ljava/util/concurrent/Executor;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class IOWorker implements Worker {
        private final Executor executor;

        public IOWorker(Executor executor) {
            j.g(executor, "executor");
            this.executor = executor;
        }

        @Override // com.heytap.nearx.tangramconfig.observable.Scheduler.Worker
        public void schedule(Runnable action) {
            j.g(action, "action");
            this.executor.execute(action);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/tangramconfig/observable/Scheduler$MainWorker;", "Lcom/heytap/nearx/tangramconfig/observable/Scheduler$Worker;", "<init>", "()V", "Ljava/lang/Runnable;", "action", "Lkotlin/n;", "schedule", "(Ljava/lang/Runnable;)V", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class MainWorker implements Worker {
        private final Handler mainHandler = new Handler(Looper.getMainLooper());

        /* JADX INFO: Access modifiers changed from: private */
        public static final void schedule$lambda$0(Runnable action) {
            j.g(action, "$action");
            action.run();
        }

        @Override // com.heytap.nearx.tangramconfig.observable.Scheduler.Worker
        public void schedule(Runnable action) {
            j.g(action, "action");
            if (j.b(Looper.myLooper(), Looper.getMainLooper())) {
                action.run();
            } else {
                this.mainHandler.post(new b(action, 0));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/tangramconfig/observable/Scheduler$Worker;", "", "Ljava/lang/Runnable;", "action", "Lkotlin/n;", "schedule", "(Ljava/lang/Runnable;)V", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface Worker {
        void schedule(Runnable action);
    }

    static {
        f fVar = null;
        INSTANCE = new Companion(fVar);
        ThreadFactory threadFactory2 = new ThreadFactory() { // from class: com.heytap.nearx.tangramconfig.observable.Scheduler$Companion$threadFactory$1
            private int counter;

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable r6) {
                Thread thread = new Thread(r6);
                StringBuilder sb2 = new StringBuilder("CC-Scheduler-");
                int i9 = this.counter;
                this.counter = i9 + 1;
                sb2.append(i9);
                sb2.append("-thread");
                thread.setName(sb2.toString());
                LogUtils.d$default(LogUtils.INSTANCE, "Scheduler", "create Scheduler thread : " + thread.getName(), null, new Object[0], 4, null);
                return thread;
            }
        };
        threadFactory = threadFactory2;
        ioExecutor = Executors.newFixedThreadPool(5, threadFactory2);
        ioScheduler = new Scheduler(false, 1, fVar);
        mainScheduler = new Scheduler(true);
    }

    private Scheduler(boolean z10) {
        this.onMain = z10;
        this.mainWorker = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.observable.Scheduler$mainWorker$2
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Scheduler.MainWorker mo43invoke() {
                return new Scheduler.MainWorker();
            }
        });
    }

    private final MainWorker getMainWorker() {
        return (MainWorker) this.mainWorker.getValue();
    }

    public static final Scheduler io() {
        return INSTANCE.io();
    }

    public static final Scheduler main() {
        return INSTANCE.main();
    }

    public final Worker createWorker() {
        if (this.onMain) {
            return getMainWorker();
        }
        ExecutorService ioExecutor2 = ioExecutor;
        j.f(ioExecutor2, "ioExecutor");
        return new IOWorker(ioExecutor2);
    }

    public /* synthetic */ Scheduler(boolean z10, int i9, f fVar) {
        this((i9 & 1) != 0 ? false : z10);
    }
}
