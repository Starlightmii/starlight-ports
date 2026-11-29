package com.heytap.nearx.tangramconfig.observable;

import com.heytap.nearx.tangramconfig.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B1\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/nearx/tangramconfig/observable/RealSubscriber;", "T", "Lcom/heytap/nearx/tangramconfig/observable/Subscriber;", "Lkotlin/Function1;", "Lkotlin/n;", "subscriber", "", "error", "<init>", "(Lsf/b;Lsf/b;)V", "e", "onError", "(Ljava/lang/Throwable;)V", "result", "invoke", "(Ljava/lang/Object;)V", "Lcom/heytap/nearx/tangramconfig/observable/Disposable;", "disposable", "bind", "(Lcom/heytap/nearx/tangramconfig/observable/Disposable;)V", "Lsf/b;", "Lcom/heytap/nearx/tangramconfig/observable/Disposable;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RealSubscriber<T> implements Subscriber<T> {
    private Disposable disposable;
    private final sf.b error;
    private final sf.b subscriber;

    public RealSubscriber(sf.b subscriber, sf.b bVar) {
        j.g(subscriber, "subscriber");
        this.subscriber = subscriber;
        this.error = bVar;
    }

    public final void bind(Disposable disposable) {
        j.g(disposable, "disposable");
        this.disposable = disposable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.nearx.tangramconfig.observable.Subscriber, sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m26invoke(obj);
        return n.f10928a;
    }

    @Override // com.heytap.nearx.tangramconfig.observable.OnErrorSubscriber
    public void onError(Throwable e3) {
        j.g(e3, "e");
        sf.b bVar = this.error;
        if (bVar != null) {
            bVar.invoke(e3);
        }
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public void m26invoke(T result) {
        this.subscriber.invoke(result);
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
