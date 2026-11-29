package com.heytap.nearx.tangramconfig.datasource.task;

import com.heytap.msp.okipc.Constants;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.api.Callback;
import com.heytap.nearx.tangramconfig.api.ICloudStepTask;
import com.heytap.nearx.tangramconfig.api.IExecutor;
import com.heytap.nearx.tangramconfig.observable.NamedRunnable;
import com.heytap.nearx.tangramconfig.util.LogUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001\u001eB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\rR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/task/RealExecutor;", "In", "Out", "Lcom/heytap/nearx/tangramconfig/api/IExecutor;", "Lcom/heytap/nearx/tangramconfig/api/ICloudStepTask;", "stepTask", "<init>", "(Lcom/heytap/nearx/tangramconfig/api/ICloudStepTask;)V", "Lcom/heytap/nearx/tangramconfig/datasource/task/LogicDispatcher;", "dispatcher", "()Lcom/heytap/nearx/tangramconfig/datasource/task/LogicDispatcher;", "Lkotlin/n;", "requireNotExecuted", "()V", "execute", "()Ljava/lang/Object;", "Lcom/heytap/nearx/tangramconfig/api/Callback;", "callback", "enqueue", "(Lcom/heytap/nearx/tangramconfig/api/Callback;)V", "", "isExecuted", "()Z", "cancel", "Lcom/heytap/nearx/tangramconfig/api/ICloudStepTask;", "getStepTask", "()Lcom/heytap/nearx/tangramconfig/api/ICloudStepTask;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "executedFlag", "Ljava/util/concurrent/atomic/AtomicBoolean;", "AsyncLogic", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class RealExecutor<In, Out> implements IExecutor<In, Out> {
    private AtomicBoolean executedFlag;
    private final ICloudStepTask<In, Out> stepTask;

    public RealExecutor(ICloudStepTask<In, Out> stepTask) {
        j.g(stepTask, "stepTask");
        this.stepTask = stepTask;
        this.executedFlag = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LogicDispatcher dispatcher() {
        return LogicDispatcher.INSTANCE.getInstance();
    }

    private final void requireNotExecuted() {
        if (!this.executedFlag.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
    }

    @Override // com.heytap.nearx.tangramconfig.api.IExecutor
    public void cancel() {
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }

    @Override // com.heytap.nearx.tangramconfig.api.IExecutor
    public void enqueue(Callback<Out> callback) {
        j.g(callback, "callback");
        requireNotExecuted();
        dispatcher().enqueue(new AsyncLogic(this, this.stepTask.configId(), callback));
    }

    @Override // com.heytap.nearx.tangramconfig.api.IExecutor
    public Out execute() {
        requireNotExecuted();
        try {
            dispatcher().executed(this);
            return this.stepTask.process();
        } finally {
            dispatcher().finished((RealExecutor<?, ?>) this);
        }
    }

    public final ICloudStepTask<In, Out> getStepTask() {
        return this.stepTask;
    }

    @Override // com.heytap.nearx.tangramconfig.api.IExecutor
    public boolean isExecuted() {
        return this.executedFlag.get();
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u000e2\u0012\u0010\r\u001a\u000e0\u0000R\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010 ¨\u0006!"}, d2 = {"Lcom/heytap/nearx/tangramconfig/datasource/task/RealExecutor$AsyncLogic;", "Lcom/heytap/nearx/tangramconfig/observable/NamedRunnable;", "", Constants.ID, "Lcom/heytap/nearx/tangramconfig/api/Callback;", "responseCallback", "<init>", "(Lcom/heytap/nearx/tangramconfig/datasource/task/RealExecutor;Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/api/Callback;)V", "Ljava/util/concurrent/atomic/AtomicInteger;", "logicPerModule$com_heytap_nearx_tangramconfig", "()Ljava/util/concurrent/atomic/AtomicInteger;", "logicPerModule", "Lcom/heytap/nearx/tangramconfig/datasource/task/RealExecutor;", "other", "Lkotlin/n;", "reuseLogicModuleFrom$com_heytap_nearx_tangramconfig", "(Lcom/heytap/nearx/tangramconfig/datasource/task/RealExecutor$AsyncLogic;)V", "reuseLogicModuleFrom", "get$com_heytap_nearx_tangramconfig", "()Lcom/heytap/nearx/tangramconfig/datasource/task/RealExecutor;", "get", "moduleId", "()Ljava/lang/String;", "Ljava/util/concurrent/ExecutorService;", "executorService", "executeOn$com_heytap_nearx_tangramconfig", "(Ljava/util/concurrent/ExecutorService;)V", "executeOn", "execute", "()V", "Ljava/lang/String;", "Lcom/heytap/nearx/tangramconfig/api/Callback;", "Ljava/util/concurrent/atomic/AtomicInteger;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class AsyncLogic extends NamedRunnable {
        private final String id;
        private volatile AtomicInteger logicPerModule;
        private final Callback<Out> responseCallback;
        final /* synthetic */ RealExecutor<In, Out> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AsyncLogic(RealExecutor realExecutor, String id2, Callback<Out> responseCallback) {
            super("Logic %s", responseCallback);
            j.g(id2, "id");
            j.g(responseCallback, "responseCallback");
            this.this$0 = realExecutor;
            this.id = id2;
            this.responseCallback = responseCallback;
            this.logicPerModule = new AtomicInteger(0);
        }

        @Override // com.heytap.nearx.tangramconfig.observable.NamedRunnable
        public void execute() {
            boolean z10;
            try {
                try {
                    z10 = true;
                    try {
                        this.responseCallback.onResult(this.this$0.getStepTask().process());
                    } catch (IOException e3) {
                        e = e3;
                        if (z10) {
                            LogUtils logUtils = LogUtils.INSTANCE;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "executeError";
                            }
                            logUtils.w("RealExecutor", message, e, new Object[0]);
                        } else {
                            this.responseCallback.onFailure(e);
                        }
                    }
                } catch (IOException e10) {
                    e = e10;
                    z10 = false;
                }
            } finally {
                this.this$0.dispatcher().finished((RealExecutor<?, ?>.AsyncLogic) this);
            }
        }

        public final void executeOn$com_heytap_nearx_tangramconfig(ExecutorService executorService) {
            j.g(executorService, "executorService");
            Thread.holdsLock(this.this$0.dispatcher());
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e3) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e3);
                    this.responseCallback.onFailure(interruptedIOException);
                    this.this$0.dispatcher().finished((RealExecutor<?, ?>.AsyncLogic) this);
                }
            } catch (Throwable th) {
                this.this$0.dispatcher().finished((RealExecutor<?, ?>.AsyncLogic) this);
                throw th;
            }
        }

        public final RealExecutor<In, Out> get$com_heytap_nearx_tangramconfig() {
            return this.this$0;
        }

        /* JADX INFO: renamed from: logicPerModule$com_heytap_nearx_tangramconfig, reason: from getter */
        public final AtomicInteger getLogicPerModule() {
            return this.logicPerModule;
        }

        /* JADX INFO: renamed from: moduleId, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final void reuseLogicModuleFrom$com_heytap_nearx_tangramconfig(RealExecutor<?, ?>.AsyncLogic other) {
            j.g(other, "other");
            this.logicPerModule = other.logicPerModule;
        }

        public /* synthetic */ AsyncLogic(RealExecutor realExecutor, String str, Callback callback, int i9, f fVar) {
            this(realExecutor, (i9 & 1) != 0 ? "" : str, callback);
        }
    }
}
