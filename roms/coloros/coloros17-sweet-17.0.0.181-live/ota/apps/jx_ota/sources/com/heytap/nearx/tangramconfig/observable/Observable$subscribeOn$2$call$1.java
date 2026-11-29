package com.heytap.nearx.tangramconfig.observable;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "it", "Lkotlin/n;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class Observable$subscribeOn$2$call$1 extends Lambda implements sf.b {
    final /* synthetic */ sf.b $subscriber;
    final /* synthetic */ Observable<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Observable$subscribeOn$2$call$1(Observable<T> observable, sf.b bVar) {
        super(1);
        this.this$0 = observable;
        this.$subscriber = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(sf.b subscriber, Object obj) {
        j.g(subscriber, "$subscriber");
        Observable.INSTANCE.safeInvoke(subscriber, obj);
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m24invoke(obj);
        return n.f10928a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m24invoke(T t4) {
        Scheduler scheduler = ((Observable) this.this$0).subscriberScheduler;
        j.d(scheduler);
        scheduler.createWorker().schedule(new a(this.$subscriber, t4, 1));
    }
}
