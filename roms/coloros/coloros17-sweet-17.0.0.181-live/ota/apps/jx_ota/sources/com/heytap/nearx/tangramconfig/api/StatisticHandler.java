package com.heytap.nearx.tangramconfig.api;

import android.content.Context;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JC\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/nearx/tangramconfig/api/StatisticHandler;", "", "Landroid/content/Context;", "context", "", "appId", "", "categoryId", DcsCompatEventConverter.EVT_EVENT_ID, "", "map", "Lkotlin/n;", "recordCustomEvent", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface StatisticHandler {
    void recordCustomEvent(Context context, int appId, String categoryId, String eventId, Map<String, String> map);
}
