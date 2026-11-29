package com.heytap.nearx.tangramconfig.statistic;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.mcssdk.mode.Message;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.bean.ConfigTrace;
import com.heytap.nearx.tangramconfig.datasource.DirConfig;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.heytap.nearx.tangramconfig.util.LogUtils;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.TrackApiHelper;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u000bJ1\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0014\u0010$\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0014\u0010%\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010&\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001fR\"\u0010+\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0006\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/heytap/nearx/tangramconfig/statistic/Statistics;", "", "<init>", "()V", "", "checkAccessClass", "()Z", "Landroid/content/Context;", "context", "Lkotlin/n;", "initTrackApi", "(Landroid/content/Context;)V", "", Fields.PRODUCT_ID, "configcode", "getEventId", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "ctx", "init", "categoryId", DcsCompatEventConverter.EVT_EVENT_ID, "", "map", "recordStatistic", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;", "configTrace", "result", "recordQueryStatistic", "(Lcom/heytap/nearx/tangramconfig/bean/ConfigTrace;Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "", "OBUS_APPID", "J", "OBUS_APPK", "OBUS_APPS", "QUERY_CONFIG_RESULT", "GROUP_ID", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "packageName", "statEnable", "Z", "getStatEnable", "setStatEnable", "(Z)V", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Statistics {
    private static final String GROUP_ID = "tanggram_sdk";
    private static final long OBUS_APPID = 136101;
    private static final String OBUS_APPK = "2220";
    private static final String OBUS_APPS = "PUNT4UrlQhKUrdZUvXON0kVEsg3ydScG";
    private static final String QUERY_CONFIG_RESULT = "query_";
    private static String packageName;
    private static boolean statEnable;
    public static final Statistics INSTANCE = new Statistics();
    private static final String TAG = "CloudConfig_EntityDB";
    private static final AtomicBoolean isInitialized = new AtomicBoolean(false);

    private Statistics() {
    }

    private final boolean checkAccessClass() {
        try {
            Class.forName("com.oplus.nearx.track.TrackApiHelper");
            return true;
        } catch (ClassNotFoundException unused) {
            Log.e(TAG, "当前业务没有集成埋点SDK,请集成com.oplus.nearx:track:3.4.29.1或更新版本!");
            return false;
        }
    }

    private final String getEventId(String productId, String configcode) {
        if (TextUtils.isEmpty(packageName) || TextUtils.isEmpty(productId) || TextUtils.isEmpty(configcode)) {
            return "";
        }
        String str = packageName;
        packageName = str != null ? v.S(str, ".", "_") : null;
        return QUERY_CONFIG_RESULT + packageName + '_' + productId + '_' + configcode;
    }

    private final void initTrackApi(Context context) {
        try {
            if (!(context instanceof Application)) {
                Log.e(TAG, "init TrackApi context error");
                return;
            }
            isInitialized.compareAndSet(false, true);
            try {
                packageName = ((Application) context).getPackageName();
                TrackApi.Companion.staticInitIfUninitialized((Application) context, new TrackApi.StaticConfig.Builder(TrackApiHelper.INSTANCE.getRegion()).enableLog(false).build());
                TrackApi.Companion.getInstance(OBUS_APPID).init(new TrackApi.Config.Builder(OBUS_APPK, OBUS_APPS).build());
            } catch (Throwable th) {
                Log.e(TAG, "init TrackApi error", th);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean getStatEnable() {
        return statEnable;
    }

    public final void init(Context ctx) {
        j.g(ctx, "ctx");
    }

    public final void recordQueryStatistic(ConfigTrace configTrace, String result) {
        j.g(configTrace, "configTrace");
        j.g(result, "result");
        try {
            if (isInitialized.get() && configTrace.getDirConfig() != null) {
                String productId = configTrace.getDirConfig().getProductId();
                Log.d(TAG, "recordQueryStatistic productId : " + productId);
                String configId = configTrace.getConfigId();
                if (TextUtils.isEmpty(getEventId(productId, configId))) {
                    return;
                }
                HashMap map = new HashMap();
                map.put("sdk_version", "1217");
                map.put("product_id", productId);
                map.put("product_version", String.valueOf(configTrace.getDirConfig().productVersion()));
                map.put("configcode", configId);
                map.put("config_version", String.valueOf(configTrace.getConfigVersion()));
                map.put("config_max_version", String.valueOf(DirConfig.configMaxVersion$default(configTrace.getDirConfig(), configId, 0, 2, null)));
                map.put(Message.TYPE, String.valueOf(configTrace.getConfigType()));
                map.put("query_result", result);
            }
        } catch (Throwable th) {
            LogUtils.INSTANCE.e(TAG, "recordQueryStatistic error", th, new Object[0]);
        }
    }

    public final void recordStatistic(String categoryId, String eventId, Map<String, String> map) {
        j.g(categoryId, "categoryId");
        j.g(eventId, "eventId");
        j.g(map, "map");
        try {
            isInitialized.get();
        } catch (Throwable unused) {
        }
    }

    public final void setStatEnable(boolean z10) {
        statEnable = z10;
    }
}
