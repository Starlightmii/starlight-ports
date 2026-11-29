package com.heytap.nearx.tangramconfig.impl;

import androidx.view.e;
import com.heytap.common.Logger;
import com.heytap.mcssdk.mode.Message;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.bean.ConfigTrace;
import com.heytap.nearx.tangramconfig.bean.ConfigTraceKt;
import com.heytap.nearx.tangramconfig.bean.EntityQueryParams;
import com.heytap.nearx.tangramconfig.observable.Observable;
import com.heytap.nearx.tangramconfig.observable.OnErrorSubscriber;
import com.heytap.nearx.tangramconfig.observable.OnSubscribe;
import com.heytap.nearx.tangramconfig.observable.Scheduler;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u00020\u0006B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0018\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/ObservableQueryExecutor;", "T", "Lcom/heytap/nearx/tangramconfig/impl/QueryExecutor;", "Lkotlin/Function1;", "", "Lkotlin/n;", "Lcom/heytap/nearx/tangramconfig/observable/OnErrorSubscriber;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfig", "", Fields.CONFIG_CODE, "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Ljava/lang/String;)V", Message.MESSAGE, "invokeAndSet", "(Ljava/lang/String;)V", "state", "invoke", "(I)V", "R", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "queryParams", "Lcom/heytap/nearx/tangramconfig/impl/IDataWrapper;", "adapter", "queryEntities", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;Lcom/heytap/nearx/tangramconfig/impl/IDataWrapper;)Ljava/lang/Object;", "", "e", "onError", "(Ljava/lang/Throwable;)V", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "firedEvent", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "trace", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "Lcom/heytap/nearx/tangramconfig/observable/Observable;", "observable", "Lcom/heytap/nearx/tangramconfig/observable/Observable;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
final class ObservableQueryExecutor<T> extends QueryExecutor<T> implements b, OnErrorSubscriber {
    private final TangramConfigCtrl cloudConfig;
    private final AtomicBoolean firedEvent;
    private final Observable<String> observable;
    private final ConfigTrace trace;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObservableQueryExecutor(TangramConfigCtrl cloudConfig, String configCode) {
        super(cloudConfig, configCode);
        j.g(cloudConfig, "cloudConfig");
        j.g(configCode, "configCode");
        this.cloudConfig = cloudConfig;
        this.firedEvent = new AtomicBoolean(false);
        this.trace = cloudConfig.trace(configCode);
        this.observable = Observable.INSTANCE.create(new OnSubscribe<String>(this) { // from class: com.heytap.nearx.tangramconfig.impl.ObservableQueryExecutor$observable$1
            final /* synthetic */ ObservableQueryExecutor<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.heytap.nearx.tangramconfig.observable.OnSubscribe
            public void call(b subscriber) {
                j.g(subscriber, "subscriber");
                int state = ((ObservableQueryExecutor) this.this$0).trace.getState();
                ObservableQueryExecutor<T> observableQueryExecutor = this.this$0;
                if (!((ObservableQueryExecutor) observableQueryExecutor).cloudConfig.isInitialized$com_heytap_nearx_tangramconfig()) {
                    if (ConfigTraceKt.isSuccess(state) || ConfigTraceKt.isFailed(state)) {
                        observableQueryExecutor.invokeAndSet(e.f(state, "onConfigSubscribed, fireEvent with netResult "));
                        return;
                    } else {
                        Logger.v$default(((ObservableQueryExecutor) observableQueryExecutor).cloudConfig.getLogger(), observableQueryExecutor.getTAG(), "onConfigSubscribed, wait for Init ...", null, null, 12, null);
                        return;
                    }
                }
                if (ConfigTraceKt.isExist(state) || ConfigTraceKt.isFailed(state)) {
                    observableQueryExecutor.invokeAndSet("onConfigSubscribed, fireEvent user localResult " + ConfigTrace.errorInfo$default(((ObservableQueryExecutor) observableQueryExecutor).trace, false, 1, null));
                }
            }
        }, new sf.a(this) { // from class: com.heytap.nearx.tangramconfig.impl.ObservableQueryExecutor$observable$2
            final /* synthetic */ ObservableQueryExecutor<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Object mo43invoke() {
                m19invoke();
                return n.f10928a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m19invoke() {
                ((ObservableQueryExecutor) this.this$0).trace.unregisterObserver(this.this$0);
                Logger.v$default(((ObservableQueryExecutor) this.this$0).cloudConfig.getLogger(), this.this$0.getTAG(), "onDisposed, unregister current observable ... ", null, null, 12, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeAndSet(String message) {
        this.observable.invoke$com_heytap_nearx_tangramconfig(getConfigCode());
        this.firedEvent.set(true);
        Logger.v$default(this.cloudConfig.getLogger(), getTAG(), message, null, null, 12, null);
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return n.f10928a;
    }

    @Override // com.heytap.nearx.tangramconfig.observable.OnErrorSubscriber
    public void onError(Throwable e3) {
        j.g(e3, "e");
        this.observable.onError$com_heytap_nearx_tangramconfig(e3);
    }

    @Override // com.heytap.nearx.tangramconfig.impl.QueryExecutor
    public <R> R queryEntities(final EntityQueryParams queryParams, final IDataWrapper adapter) {
        j.g(queryParams, "queryParams");
        j.g(adapter, "adapter");
        this.trace.registerObserver(this);
        return this.observable.observeOn(Scheduler.INSTANCE.io()).map(new b(this) { // from class: com.heytap.nearx.tangramconfig.impl.ObservableQueryExecutor.queryEntities.1
            final /* synthetic */ ObservableQueryExecutor<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // sf.b
            public final Object invoke(String it) {
                j.g(it, "it");
                Object objRealQuery = this.this$0.realQuery(queryParams, adapter);
                ObservableQueryExecutor<T> observableQueryExecutor = this.this$0;
                if (objRealQuery == null) {
                    observableQueryExecutor.onError(new IllegalStateException("未匹配到符合条件的数据"));
                } else {
                    if (!(objRealQuery instanceof File)) {
                        return objRealQuery;
                    }
                    File file = (File) objRealQuery;
                    String name = file.getName();
                    if (name != null && name.length() != 0) {
                        return file;
                    }
                    observableQueryExecutor.onError(new IllegalStateException("未匹配到符合条件的文件"));
                }
                return null;
            }
        });
    }

    public void invoke(int state) {
        if (ConfigTraceKt.isSuccess(state) || this.trace.isException(state)) {
            invokeAndSet(e.p(new StringBuilder("onConfigChanged, fireEvent with state: "), ConfigTrace.errorInfo$default(this.trace, false, 1, null), "..."));
            return;
        }
        if (!this.cloudConfig.isInitialized$com_heytap_nearx_tangramconfig() || this.firedEvent.get()) {
            Logger.v$default(this.cloudConfig.getLogger(), getTAG(), "onConfigStateChanged,  needn't fireEvent, state: " + ConfigTrace.errorInfo$default(this.trace, false, 1, null), null, null, 12, null);
            return;
        }
        if (ConfigTraceKt.isExist(state) && !this.cloudConfig.getFireUntilFetched()) {
            invokeAndSet("onConfigLoaded, fireEvent for first time, state: " + ConfigTrace.errorInfo$default(this.trace, false, 1, null));
        } else if (ConfigTraceKt.isFailed(state)) {
            invokeAndSet("onConfigFailed, fireEvent for first time, state: " + this.trace.errorInfo(true));
        } else {
            Logger.v$default(this.cloudConfig.getLogger(), getTAG(), "onConfigStateChanged,  need not fireEvent, state: " + ConfigTrace.errorInfo$default(this.trace, false, 1, null), null, null, 12, null);
        }
    }
}
