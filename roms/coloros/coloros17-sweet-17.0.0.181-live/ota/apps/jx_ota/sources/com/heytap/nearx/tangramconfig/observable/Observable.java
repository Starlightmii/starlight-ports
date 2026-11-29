package com.heytap.nearx.tangramconfig.observable;

import com.heytap.nearx.tangramconfig.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\u0004\u0018\u0000 2*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00012B)\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ-\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\u0004\b\u0001\u0010\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J!\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u000b2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b¢\u0006\u0004\b\u0016\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00152\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u001b\u0010\u0017J9\u0010\u001b\u001a\u00020\u00152\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u000b2\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b¢\u0006\u0004\b\u001b\u0010\u001aJ%\u0010\u001b\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001b\u0010\u001fJ\u000f\u0010\"\u001a\u00020\u0006H\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010&\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0002H\u0000¢\u0006\u0004\b$\u0010%J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0018H\u0000¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R \u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/nearx/tangramconfig/observable/Observable;", "T", "", "Lcom/heytap/nearx/tangramconfig/observable/OnSubscribe;", "onSubscribe", "Lkotlin/Function0;", "Lkotlin/n;", "onDispose", "<init>", "(Lcom/heytap/nearx/tangramconfig/observable/OnSubscribe;Lsf/a;)V", "R", "Lkotlin/Function1;", "transformer", "map", "(Lsf/b;)Lcom/heytap/nearx/tangramconfig/observable/Observable;", "Lcom/heytap/nearx/tangramconfig/observable/Scheduler;", "scheduler", "observeOn", "(Lcom/heytap/nearx/tangramconfig/observable/Scheduler;)Lcom/heytap/nearx/tangramconfig/observable/Observable;", "subscribeOn", "subscriber", "Lcom/heytap/nearx/tangramconfig/observable/Disposable;", "subscribeOnce", "(Lsf/b;)Lcom/heytap/nearx/tangramconfig/observable/Disposable;", "", "error", "(Lsf/b;Lsf/b;)Lcom/heytap/nearx/tangramconfig/observable/Disposable;", "subscribe", "Lcom/heytap/nearx/tangramconfig/observable/Subscriber;", "", "once", "(Lcom/heytap/nearx/tangramconfig/observable/Subscriber;Z)Lcom/heytap/nearx/tangramconfig/observable/Disposable;", "dispose$com_heytap_nearx_tangramconfig", "()V", "dispose", "result", "invoke$com_heytap_nearx_tangramconfig", "(Ljava/lang/Object;)Z", "invoke", "e", "onError$com_heytap_nearx_tangramconfig", "(Ljava/lang/Throwable;)V", "onError", "Lcom/heytap/nearx/tangramconfig/observable/OnSubscribe;", "Lsf/a;", "subscriberScheduler", "Lcom/heytap/nearx/tangramconfig/observable/Scheduler;", "", "innerSubscribers", "Ljava/util/List;", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Observable<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<Subscriber<T>> innerSubscribers;
    private final sf.a onDispose;
    private final OnSubscribe<T> onSubscribe;
    private Scheduler subscriberScheduler;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\b\u001a\u00020\u0006\"\u0004\b\u0001\u0010\u0004*\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ;\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e\"\u0004\b\u0001\u0010\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e\"\u0004\b\u0001\u0010\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e\"\u0004\b\u0001\u0010\u0004¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/nearx/tangramconfig/observable/Observable$Companion;", "", "<init>", "()V", "T", "Lkotlin/Function1;", "Lkotlin/n;", "result", "safeInvoke", "(Lsf/b;Ljava/lang/Object;)V", "Lcom/heytap/nearx/tangramconfig/observable/OnSubscribe;", "onSubscribe", "Lkotlin/Function0;", "onDispose", "Lcom/heytap/nearx/tangramconfig/observable/Observable;", "create", "(Lcom/heytap/nearx/tangramconfig/observable/OnSubscribe;Lsf/a;)Lcom/heytap/nearx/tangramconfig/observable/Observable;", "action", "just", "(Lsf/a;)Lcom/heytap/nearx/tangramconfig/observable/Observable;", "empty", "()Lcom/heytap/nearx/tangramconfig/observable/Observable;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public static /* synthetic */ Observable create$default(Companion companion, OnSubscribe onSubscribe, sf.a aVar, int i9, Object obj) {
            if ((i9 & 2) != 0) {
                aVar = null;
            }
            return companion.create(onSubscribe, aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <T> void safeInvoke(sf.b bVar, T t4) {
            if (t4 == null || bVar == null) {
                return;
            }
            try {
                bVar.invoke(t4);
            } catch (Throwable unused) {
            }
        }

        public final <T> Observable<T> create(OnSubscribe<T> onSubscribe) {
            j.g(onSubscribe, "onSubscribe");
            return create$default(this, onSubscribe, null, 2, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <T> Observable<T> empty() {
            return new Observable<>(new OnSubscribe<T>() { // from class: com.heytap.nearx.tangramconfig.observable.Observable$Companion$empty$1
                @Override // com.heytap.nearx.tangramconfig.observable.OnSubscribe
                public void call(sf.b subscriber) {
                    j.g(subscriber, "subscriber");
                }
            }, null, 2, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <T> Observable<T> just(final sf.a action) {
            j.g(action, "action");
            return new Observable<>(new OnSubscribe<T>() { // from class: com.heytap.nearx.tangramconfig.observable.Observable$Companion$just$1
                @Override // com.heytap.nearx.tangramconfig.observable.OnSubscribe
                public void call(sf.b subscriber) {
                    j.g(subscriber, "subscriber");
                    Observable.INSTANCE.safeInvoke(subscriber, action.mo43invoke());
                }
            }, null, 2, 0 == true ? 1 : 0);
        }

        private Companion() {
        }

        public final <T> Observable<T> create(OnSubscribe<T> onSubscribe, sf.a onDispose) {
            j.g(onSubscribe, "onSubscribe");
            return new Observable<>(onSubscribe, onDispose, null);
        }
    }

    public /* synthetic */ Observable(OnSubscribe onSubscribe, sf.a aVar, f fVar) {
        this(onSubscribe, aVar);
    }

    public static /* synthetic */ Disposable subscribe$default(Observable observable, sf.b bVar, sf.b bVar2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            bVar2 = null;
        }
        return observable.subscribe(bVar, bVar2);
    }

    public static /* synthetic */ Disposable subscribeOnce$default(Observable observable, sf.b bVar, sf.b bVar2, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            bVar2 = null;
        }
        return observable.subscribeOnce(bVar, bVar2);
    }

    public final void dispose$com_heytap_nearx_tangramconfig() {
        this.innerSubscribers.clear();
        sf.a aVar = this.onDispose;
        if (aVar != null) {
            aVar.mo43invoke();
        }
    }

    public final boolean invoke$com_heytap_nearx_tangramconfig(Object result) {
        j.g(result, "result");
        List<Subscriber<T>> list = this.innerSubscribers;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            INSTANCE.safeInvoke((Subscriber) it.next(), result);
        }
        return !list.isEmpty();
    }

    public final <R> Observable<R> map(final sf.b transformer) {
        j.g(transformer, "transformer");
        Observable<R> observableCreate = INSTANCE.create(new OnSubscribe<R>(this) { // from class: com.heytap.nearx.tangramconfig.observable.Observable.map.1
            final /* synthetic */ Observable<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.heytap.nearx.tangramconfig.observable.OnSubscribe
            public void call(final sf.b subscriber) {
                j.g(subscriber, "subscriber");
                Observable<T> observable = this.this$0;
                final sf.b bVar = transformer;
                observable.subscribe(new sf.b() { // from class: com.heytap.nearx.tangramconfig.observable.Observable$map$1$call$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m20invoke(obj);
                        return n.f10928a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m20invoke(T t4) {
                        Observable.INSTANCE.safeInvoke(subscriber, bVar.invoke(t4));
                    }
                }, new sf.b() { // from class: com.heytap.nearx.tangramconfig.observable.Observable$map$1$call$2
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return n.f10928a;
                    }

                    public final void invoke(Throwable it) {
                        j.g(it, "it");
                        sf.b bVar2 = subscriber;
                        if (bVar2 instanceof OnErrorSubscriber) {
                            ((OnErrorSubscriber) bVar2).onError(it);
                        }
                    }
                });
            }
        }, new sf.a(this) { // from class: com.heytap.nearx.tangramconfig.observable.Observable.map.2
            final /* synthetic */ Observable<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Object mo43invoke() {
                m21invoke();
                return n.f10928a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m21invoke() {
                this.this$0.dispose$com_heytap_nearx_tangramconfig();
            }
        });
        Scheduler scheduler = this.subscriberScheduler;
        if (scheduler != null) {
            j.d(scheduler);
            observableCreate.subscribeOn(scheduler);
        }
        return observableCreate;
    }

    public final Observable<T> observeOn(final Scheduler scheduler) {
        j.g(scheduler, "scheduler");
        Observable<T> observableCreate = INSTANCE.create(new OnSubscribe<T>(this) { // from class: com.heytap.nearx.tangramconfig.observable.Observable.observeOn.1
            final /* synthetic */ Observable<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.heytap.nearx.tangramconfig.observable.OnSubscribe
            public void call(final sf.b subscriber) {
                j.g(subscriber, "subscriber");
                this.this$0.subscribe(new Observable$observeOn$1$call$1(scheduler, subscriber), new sf.b() { // from class: com.heytap.nearx.tangramconfig.observable.Observable$observeOn$1$call$2
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return n.f10928a;
                    }

                    public final void invoke(Throwable it) {
                        j.g(it, "it");
                        sf.b bVar = subscriber;
                        if (bVar instanceof OnErrorSubscriber) {
                            ((OnErrorSubscriber) bVar).onError(it);
                        }
                    }
                });
            }
        }, new sf.a(this) { // from class: com.heytap.nearx.tangramconfig.observable.Observable.observeOn.2
            final /* synthetic */ Observable<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Object mo43invoke() {
                m23invoke();
                return n.f10928a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m23invoke() {
                this.this$0.dispose$com_heytap_nearx_tangramconfig();
            }
        });
        Scheduler scheduler2 = this.subscriberScheduler;
        if (scheduler2 != null) {
            j.d(scheduler2);
            observableCreate.subscribeOn(scheduler2);
        }
        return observableCreate;
    }

    public final void onError$com_heytap_nearx_tangramconfig(Throwable e3) {
        j.g(e3, "e");
        Iterator<T> it = this.innerSubscribers.iterator();
        while (it.hasNext()) {
            ((Subscriber) it.next()).onError(e3);
        }
    }

    public final Disposable subscribe(sf.b subscriber) {
        j.g(subscriber, "subscriber");
        return subscribe$default((Observable) this, (Subscriber) new RealSubscriber(subscriber, null), false, 2, (Object) null);
    }

    public final Observable<T> subscribeOn(Scheduler scheduler) {
        j.g(scheduler, "scheduler");
        if (this.subscriberScheduler != null) {
            throw new IllegalArgumentException("you already had set target scheduler for subscriber!!");
        }
        this.subscriberScheduler = scheduler;
        return INSTANCE.create(new OnSubscribe<T>(this) { // from class: com.heytap.nearx.tangramconfig.observable.Observable.subscribeOn.2
            final /* synthetic */ Observable<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.heytap.nearx.tangramconfig.observable.OnSubscribe
            public void call(final sf.b subscriber) {
                j.g(subscriber, "subscriber");
                Observable<T> observable = this.this$0;
                observable.subscribe(new Observable$subscribeOn$2$call$1(observable, subscriber), new sf.b() { // from class: com.heytap.nearx.tangramconfig.observable.Observable$subscribeOn$2$call$2
                    {
                        super(1);
                    }

                    @Override // sf.b
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return n.f10928a;
                    }

                    public final void invoke(Throwable it) {
                        j.g(it, "it");
                        sf.b bVar = subscriber;
                        if (bVar instanceof OnErrorSubscriber) {
                            ((OnErrorSubscriber) bVar).onError(it);
                        }
                    }
                });
            }
        }, new sf.a(this) { // from class: com.heytap.nearx.tangramconfig.observable.Observable.subscribeOn.3
            final /* synthetic */ Observable<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Object mo43invoke() {
                m25invoke();
                return n.f10928a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m25invoke() {
                this.this$0.dispose$com_heytap_nearx_tangramconfig();
            }
        });
    }

    public final Disposable subscribeOnce(sf.b subscriber) {
        j.g(subscriber, "subscriber");
        return subscribe((Subscriber) new RealSubscriber(subscriber, null), true);
    }

    private Observable(OnSubscribe<T> onSubscribe, sf.a aVar) {
        this.onSubscribe = onSubscribe;
        this.onDispose = aVar;
        this.innerSubscribers = new CopyOnWriteArrayList();
    }

    public static /* synthetic */ Disposable subscribe$default(Observable observable, Subscriber subscriber, boolean z10, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z10 = false;
        }
        return observable.subscribe(subscriber, z10);
    }

    public final Disposable subscribe(sf.b subscriber, sf.b error) {
        j.g(subscriber, "subscriber");
        return subscribe$default((Observable) this, (Subscriber) new RealSubscriber(subscriber, error), false, 2, (Object) null);
    }

    public final Disposable subscribeOnce(sf.b subscriber, sf.b error) {
        j.g(subscriber, "subscriber");
        return subscribe((Subscriber) new RealSubscriber(subscriber, error), true);
    }

    public final Disposable subscribe(final Subscriber<T> subscriber, boolean once) {
        j.g(subscriber, "subscriber");
        if (!this.innerSubscribers.contains(subscriber)) {
            this.innerSubscribers.add(subscriber);
        }
        try {
            this.onSubscribe.call(subscriber);
        } catch (Exception e3) {
            onError$com_heytap_nearx_tangramconfig(e3);
        }
        Disposable disposable = new Disposable(this) { // from class: com.heytap.nearx.tangramconfig.observable.Observable$subscribe$1$1
            final /* synthetic */ Observable<T> $it;

            {
                this.$it = this;
            }

            @Override // com.heytap.nearx.tangramconfig.observable.Disposable
            public void dispose() {
                sf.a aVar;
                List list = ((Observable) this.$it).innerSubscribers;
                Observable<T> observable = this.$it;
                Object obj = subscriber;
                synchronized (list) {
                    if (list.contains(obj)) {
                        list.remove(obj);
                    }
                }
                if (!list.isEmpty() || (aVar = ((Observable) observable).onDispose) == null) {
                    return;
                }
                aVar.mo43invoke();
            }
        };
        if (once) {
            if (subscriber instanceof RealSubscriber) {
                ((RealSubscriber) subscriber).bind(disposable);
            } else {
                disposable.dispose();
            }
        }
        return disposable;
    }

    public /* synthetic */ Observable(OnSubscribe onSubscribe, sf.a aVar, int i9, f fVar) {
        this(onSubscribe, (i9 & 2) != 0 ? null : aVar);
    }
}
