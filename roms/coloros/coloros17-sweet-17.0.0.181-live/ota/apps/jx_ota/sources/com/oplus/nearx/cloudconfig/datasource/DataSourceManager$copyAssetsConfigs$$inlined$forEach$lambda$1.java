package com.oplus.nearx.cloudconfig.datasource;

import com.oplus.nearx.cloudconfig.bean.g;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"L;", "configId", "Lcom/oplus/nearx/cloudconfig/bean/g;", "kotlin.jvm.PlatformType", "invoke", "(L;)Lcom/oplus/nearx/cloudconfig/bean/ConfigTrace;", "kotlin/String", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class DataSourceManager$copyAssetsConfigs$$inlined$forEach$lambda$1 extends Lambda implements sf.b {
    final /* synthetic */ sf.b $callback$inlined;
    final /* synthetic */ CopyOnWriteArrayList $successConfigs$inlined;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataSourceManager$copyAssetsConfigs$$inlined$forEach$lambda$1(b bVar, CopyOnWriteArrayList copyOnWriteArrayList, sf.b bVar2) {
        super(1);
        this.$successConfigs$inlined = copyOnWriteArrayList;
        this.$callback$inlined = bVar2;
    }

    public final g invoke(String configId) {
        j.h(configId, "configId");
        throw null;
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return null;
    }
}
