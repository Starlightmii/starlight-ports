package com.heytap.nearx.tangramconfig.api;

import android.content.Context;
import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JC\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/nearx/tangramconfig/api/DefaultStatisticHandler;", "Lcom/heytap/nearx/tangramconfig/api/StatisticHandler;", "Landroid/content/Context;", "context", "Lcom/heytap/common/Logger;", "logger", "<init>", "(Landroid/content/Context;Lcom/heytap/common/Logger;)V", "", "appId", "", "categoryId", DcsCompatEventConverter.EVT_EVENT_ID, "", "map", "Lkotlin/n;", "recordCustomEvent", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/heytap/common/Logger;", "", "isV1Enable", "Z", "isV2Enable", "isV3Enable", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasRemind", "Ljava/util/concurrent/atomic/AtomicBoolean;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultStatisticHandler implements StatisticHandler {
    private AtomicBoolean hasRemind;
    private boolean isV1Enable;
    private boolean isV2Enable;
    private boolean isV3Enable;
    private final Logger logger;

    public DefaultStatisticHandler(Context context, Logger logger) {
        j.g(context, "context");
        j.g(logger, "logger");
        this.logger = logger;
        this.isV1Enable = true;
        this.isV2Enable = true;
        this.isV3Enable = true;
        this.hasRemind = new AtomicBoolean(false);
    }

    @Override // com.heytap.nearx.tangramconfig.api.StatisticHandler
    public void recordCustomEvent(Context context, int appId, String categoryId, String eventId, Map<String, String> map) {
        j.g(context, "context");
        j.g(categoryId, "categoryId");
        j.g(eventId, "eventId");
        j.g(map, "map");
    }
}
