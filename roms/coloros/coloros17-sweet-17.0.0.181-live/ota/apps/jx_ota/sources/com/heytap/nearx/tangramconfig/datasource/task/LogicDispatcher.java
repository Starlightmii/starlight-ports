package com.heytap.nearx.tangramconfig.datasource.task;

import androidx.view.e;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.IExecutor;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.collections.t;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0013\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u0010\u0018\u00010\bR\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0014\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u000f\u0010\u001f\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010\"\u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010 H\u0000¢\u0006\u0004\b$\u0010#J!\u0010&\u001a\u00020\u00132\u0012\u0010\u0012\u001a\u000e0\bR\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0013¢\u0006\u0004\b*\u0010+J%\u0010-\u001a\u00020\u0013\"\u0004\b\u0000\u0010,2\u0010\u0010\u0012\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b-\u0010.J!\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0012\u001a\u000e0\bR\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t¢\u0006\u0004\b\u0014\u0010'J\u001d\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t¢\u0006\u0004\b\u0014\u0010.J\u001b\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u0003000/¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u0003000/¢\u0006\u0004\b3\u00102J\r\u00104\u001a\u00020\u0016¢\u0006\u0004\b4\u0010\u001bJ\r\u00105\u001a\u00020\u0016¢\u0006\u0004\b5\u0010\u001bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00107R\u0016\u00108\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00107R\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00109R&\u0010;\u001a\u0014\u0012\u0010\u0012\u000e0\bR\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R&\u0010=\u001a\u0014\u0012\u0010\u0012\u000e0\bR\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010<R\"\u0010>\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<¨\u0006@"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/task/LogicDispatcher;", "", "Ljava/util/concurrent/ExecutorService;", "executorService", "<init>", "(Ljava/util/concurrent/ExecutorService;)V", "", "moduleId", "Lcom/heytap/nearx/tangramconfig/datasource/task/RealExecutor$AsyncLogic;", "Lcom/heytap/nearx/tangramconfig/datasource/task/RealExecutor;", "findExistingLogicWithModuleId", "(Ljava/lang/String;)Lcom/heytap/nearx/tangramconfig/datasource/task/RealExecutor$AsyncLogic;", "", "promoteAndExecute", "()Z", "T", "Ljava/util/Deque;", "calls", "call", "Lkotlin/n;", "finished", "(Ljava/util/Deque;Ljava/lang/Object;)V", "", "maxRequests", "setMaxRequests", "(I)V", "getMaxRequests", "()I", "maxRequestsPerHost", "setMaxRequestsPerModule", "getMaxLogicPerModule$com_heytap_nearx_tangramconfig", "getMaxLogicPerModule", "Ljava/lang/Runnable;", "idleCallback", "setIdleCallback", "(Ljava/lang/Runnable;)V", "removeCallback$com_heytap_nearx_tangramconfig", "removeCallback", "enqueue", "(Lcom/heytap/nearx/tangramconfig/datasource/task/RealExecutor$AsyncLogic;)V", "existRunningLogic", "(Ljava/lang/String;)Z", "cancelAll", "()V", "Out", "executed", "(Lcom/heytap/nearx/tangramconfig/datasource/task/RealExecutor;)V", "", "Lcom/heytap/nearx/tangramconfig/api/IExecutor;", "queuedLogic", "()Ljava/util/List;", "runningLogic", "queuedLogicCount", "runningCallsCount", "Ljava/util/concurrent/ExecutorService;", "I", "maxRequestsPerModule", "Ljava/lang/Runnable;", "Ljava/util/ArrayDeque;", "readyAsyncLogics", "Ljava/util/ArrayDeque;", "runningAsyncLogics", "runningSyncCalls", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LogicDispatcher {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<LogicDispatcher> instance$delegate = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.datasource.task.LogicDispatcher$Companion$instance$2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final LogicDispatcher mo43invoke() {
            return new LogicDispatcher(null, 1, 0 == true ? 1 : 0);
        }
    });
    private ExecutorService executorService;
    private Runnable idleCallback;
    private int maxRequests;
    private int maxRequestsPerModule;
    private final ArrayDeque<RealExecutor<?, ?>.AsyncLogic> readyAsyncLogics;
    private final ArrayDeque<RealExecutor<?, ?>.AsyncLogic> runningAsyncLogics;
    private final ArrayDeque<RealExecutor<?, ?>> runningSyncCalls;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nR\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/task/LogicDispatcher$Companion;", "", "()V", "instance", "Lcom/heytap/nearx/tangramconfig/datasource/task/LogicDispatcher;", "getInstance", "()Lcom/heytap/nearx/tangramconfig/datasource/task/LogicDispatcher;", "instance$delegate", "Lkotlin/Lazy;", "executorService", "Ljava/util/concurrent/ExecutorService;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Thread executorService$lambda$1(Runnable runnable) {
            Thread thread = new Thread(runnable, "Config Logic");
            thread.setDaemon(true);
            return thread;
        }

        public final ExecutorService executorService() {
            return new ThreadPoolExecutor(0, CborTagType.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new a(0));
        }

        public final LogicDispatcher getInstance() {
            return (LogicDispatcher) LogicDispatcher.instance$delegate.getValue();
        }

        private Companion() {
        }
    }

    private LogicDispatcher(ExecutorService executorService) {
        this.executorService = executorService;
        this.maxRequests = 64;
        this.maxRequestsPerModule = 5;
        this.readyAsyncLogics = new ArrayDeque<>();
        this.runningAsyncLogics = new ArrayDeque<>();
        this.runningSyncCalls = new ArrayDeque<>();
    }

    private final RealExecutor<?, ?>.AsyncLogic findExistingLogicWithModuleId(String moduleId) {
        for (RealExecutor<?, ?>.AsyncLogic asyncLogic : this.runningAsyncLogics) {
            if (j.b(asyncLogic.getId(), moduleId)) {
                return asyncLogic;
            }
        }
        for (RealExecutor<?, ?>.AsyncLogic asyncLogic2 : this.readyAsyncLogics) {
            if (j.b(asyncLogic2.getId(), moduleId)) {
                return asyncLogic2;
            }
        }
        return null;
    }

    private final boolean promoteAndExecute() {
        int i9;
        boolean z10;
        Thread.holdsLock(this);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        synchronized (this) {
            try {
                Iterator<RealExecutor<?, ?>.AsyncLogic> it = this.readyAsyncLogics.iterator();
                j.f(it, "this.readyAsyncLogics.iterator()");
                while (it.hasNext()) {
                    RealExecutor<?, ?>.AsyncLogic next = it.next();
                    j.e(next, "null cannot be cast to non-null type com.heytap.nearx.tangramconfig.datasource.task.RealExecutor.AsyncLogic<*, *>");
                    RealExecutor<?, ?>.AsyncLogic asyncLogic = next;
                    if (this.runningAsyncLogics.size() >= this.maxRequests) {
                        break;
                    }
                    if (asyncLogic.getLogicPerModule().get() < this.maxRequestsPerModule) {
                        it.remove();
                        asyncLogic.getLogicPerModule().incrementAndGet();
                        copyOnWriteArrayList.add(asyncLogic);
                        this.runningAsyncLogics.add(asyncLogic);
                    }
                }
                z10 = runningCallsCount() > 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = copyOnWriteArrayList.size();
        for (i9 = 0; i9 < size; i9++) {
            Object obj = copyOnWriteArrayList.get(i9);
            j.f(obj, "executableCalls.get(i)");
            ((RealExecutor.AsyncLogic) obj).executeOn$com_heytap_nearx_tangramconfig(this.executorService);
        }
        return z10;
    }

    public final synchronized void cancelAll() {
        try {
            Iterator<T> it = this.readyAsyncLogics.iterator();
            while (it.hasNext()) {
                RealExecutor.AsyncLogic asyncLogic = (RealExecutor.AsyncLogic) it.next();
                j.e(asyncLogic, "null cannot be cast to non-null type com.heytap.nearx.tangramconfig.datasource.task.RealExecutor.AsyncLogic<*, *>");
                asyncLogic.get$com_heytap_nearx_tangramconfig().cancel();
            }
            Iterator<T> it2 = this.runningAsyncLogics.iterator();
            while (it2.hasNext()) {
                RealExecutor.AsyncLogic asyncLogic2 = (RealExecutor.AsyncLogic) it2.next();
                j.e(asyncLogic2, "null cannot be cast to non-null type com.heytap.nearx.tangramconfig.datasource.task.RealExecutor.AsyncLogic<*, *>");
                asyncLogic2.get$com_heytap_nearx_tangramconfig().cancel();
            }
            Iterator<T> it3 = this.runningSyncCalls.iterator();
            while (it3.hasNext()) {
                ((RealExecutor) it3.next()).cancel();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void enqueue(RealExecutor<?, ?>.AsyncLogic call) {
        j.g(call, "call");
        synchronized (this) {
            this.readyAsyncLogics.add(call);
            RealExecutor<?, ?>.AsyncLogic asyncLogicFindExistingLogicWithModuleId = findExistingLogicWithModuleId(call.getId());
            if (asyncLogicFindExistingLogicWithModuleId != null) {
                call.reuseLogicModuleFrom$com_heytap_nearx_tangramconfig(asyncLogicFindExistingLogicWithModuleId);
            }
        }
        promoteAndExecute();
    }

    public final synchronized <Out> void executed(RealExecutor<?, Out> call) {
        j.g(call, "call");
        this.runningSyncCalls.add(call);
    }

    public final boolean existRunningLogic(String moduleId) {
        j.g(moduleId, "moduleId");
        return findExistingLogicWithModuleId(moduleId) != null;
    }

    public final void finished(RealExecutor<?, ?>.AsyncLogic call) {
        j.g(call, "call");
        call.getLogicPerModule().decrementAndGet();
        finished(this.runningAsyncLogics, call);
    }

    public final synchronized int getMaxLogicPerModule$com_heytap_nearx_tangramconfig() {
        return this.maxRequestsPerModule;
    }

    public final synchronized int getMaxRequests() {
        return this.maxRequests;
    }

    public final synchronized List<IExecutor<?, ?>> queuedLogic() {
        ArrayList arrayList;
        ArrayDeque<RealExecutor<?, ?>.AsyncLogic> arrayDeque = this.readyAsyncLogics;
        arrayList = new ArrayList(p.u0(arrayDeque));
        Iterator<T> it = arrayDeque.iterator();
        while (it.hasNext()) {
            arrayList.add(((RealExecutor.AsyncLogic) it.next()).get$com_heytap_nearx_tangramconfig());
        }
        return arrayList;
    }

    public final synchronized int queuedLogicCount() {
        return this.readyAsyncLogics.size();
    }

    public final void removeCallback$com_heytap_nearx_tangramconfig(Runnable idleCallback) {
        if (this.idleCallback == idleCallback) {
            this.idleCallback = null;
        }
    }

    public final synchronized int runningCallsCount() {
        return this.runningAsyncLogics.size() + this.runningSyncCalls.size();
    }

    public final synchronized List<IExecutor<?, ?>> runningLogic() {
        List<IExecutor<?, ?>> listUnmodifiableList;
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            t.w0(copyOnWriteArrayList, this.runningSyncCalls);
            Iterator<T> it = this.runningAsyncLogics.iterator();
            while (it.hasNext()) {
                copyOnWriteArrayList.add(((RealExecutor.AsyncLogic) it.next()).get$com_heytap_nearx_tangramconfig());
            }
            listUnmodifiableList = Collections.unmodifiableList(copyOnWriteArrayList);
            j.f(listUnmodifiableList, "unmodifiableList(result)");
        } catch (Throwable th) {
            throw th;
        }
        return listUnmodifiableList;
    }

    public final synchronized void setIdleCallback(Runnable idleCallback) {
        if (!j.b(this.idleCallback, idleCallback)) {
            this.idleCallback = idleCallback;
        }
    }

    public final void setMaxRequests(int maxRequests) {
        if (maxRequests < 1) {
            throw new IllegalArgumentException(e.f(maxRequests, "max < 1: "));
        }
        synchronized (this) {
            this.maxRequests = maxRequests;
        }
        promoteAndExecute();
    }

    public final void setMaxRequestsPerModule(int maxRequestsPerHost) {
        if (maxRequestsPerHost < 1) {
            throw new IllegalArgumentException(e.f(maxRequestsPerHost, "max < 1: "));
        }
        synchronized (this) {
            this.maxRequestsPerModule = maxRequestsPerHost;
        }
        promoteAndExecute();
    }

    public final void finished(RealExecutor<?, ?> call) {
        j.g(call, "call");
        finished(this.runningSyncCalls, call);
    }

    private final <T> void finished(Deque<T> calls, T call) {
        Runnable runnable;
        synchronized (this) {
            if (calls.remove(call)) {
                runnable = this.idleCallback;
            } else {
                throw new AssertionError("ILogic wasn't in-flight!");
            }
        }
        if (promoteAndExecute() || runnable == null) {
            return;
        }
        runnable.run();
    }

    public /* synthetic */ LogicDispatcher(ExecutorService executorService, int i9, f fVar) {
        this((i9 & 1) != 0 ? INSTANCE.executorService() : executorService);
    }
}
