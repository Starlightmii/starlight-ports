package com.oplus.nearx.cloudconfig.observable;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"R", "T", "", "it", "Lkotlin/n;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class Observable$map$1$call$2 extends Lambda implements sf.b {
    final /* synthetic */ sf.b $subscriber;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Observable$map$1$call$2(sf.b bVar) {
        super(1);
        this.$subscriber = bVar;
    }

    public final void invoke(Throwable it) {
        j.h(it, "it");
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return n.f10928a;
    }
}
