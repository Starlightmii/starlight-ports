package com.oplus.nearx.cloudconfig.datasource;

import com.oplus.nearx.cloudconfig.bean.f;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/oplus/nearx/cloudconfig/bean/f;", "configs", "Lkotlin/n;", "invoke", "(Ljava/util/concurrent/CopyOnWriteArrayList;)V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class DataSourceManager$validateLocalConfigs$1 extends Lambda implements sf.b {
    final /* synthetic */ sf.c $callback;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataSourceManager$validateLocalConfigs$1(b bVar, sf.c cVar) {
        super(1);
        this.$callback = cVar;
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((CopyOnWriteArrayList<f>) obj);
        return n.f10928a;
    }

    public final void invoke(CopyOnWriteArrayList<f> configs) {
        j.h(configs, "configs");
        throw null;
    }
}
