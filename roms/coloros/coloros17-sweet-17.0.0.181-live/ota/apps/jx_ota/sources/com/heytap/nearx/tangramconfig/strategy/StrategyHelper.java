package com.heytap.nearx.tangramconfig.strategy;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.allawn.cryptography.security.attestation.AttestationProperties;
import com.heytap.backup.sdk.common.plugin.BRPluginConfigParser;
import com.heytap.mspsdk.core.MspCoreState;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.kit.DataCallback;
import com.heytap.nearx.tangramconfig.kit.KitSdk;
import com.heytap.nearx.tangramconfig.util.AppInfoUtil;
import com.heytap.nearx.tangramconfig.util.KitSPUtils;
import com.heytap.nearx.tangramconfig.util.ProcessProperties;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u0017J\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0015¢\u0006\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010+¨\u0006/"}, d2 = {"Lcom/heytap/nearx/tangramconfig/strategy/StrategyHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "getKitMinSupportVersion", "(Landroid/content/Context;)J", "getSdkVersion", "()J", "", Fields.PRODUCT_ID, "host", "Lkotlin/n;", "initKitMode", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "syncKitModeWithAppStatus", "(Landroid/content/Context;)V", "syncStrategyConfig", BRPluginConfigParser.JSON_ENCODE, "Lcom/heytap/nearx/tangramconfig/strategy/StrategyEntity;", "parseStrategyEntity", "(Ljava/lang/String;)Lcom/heytap/nearx/tangramconfig/strategy/StrategyEntity;", "", "mspVersionCanSupport", "(Landroid/content/Context;)Z", "getSupportKitMode", "isForceKitMode", Fields.SP_STRATEGY_FIELD, "convJsonToStrategy", "convStrategyToJson", "()Ljava/lang/String;", AttestationProperties.SIGNING_CERT_ENTITY, "convEntityToStrategy", "(Lcom/heytap/nearx/tangramconfig/strategy/StrategyEntity;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "strategyEntity", "Lcom/heytap/nearx/tangramconfig/strategy/StrategyEntity;", "canUseKitMode", "Z", "lastSyncStrategyTime", "J", "MIN_SUPPORT_MSP_VERSION_CODE_DOMESTIC", "MIN_SUPPORT_MSP_VERSION_CODE_FOREIGN", "MIN_SUPPORT_MSP_VERSION_CODE_MCS", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StrategyHelper {
    public static final String TAG = "CloudConfig_stgyHelper";
    private static long lastSyncStrategyTime;
    public static final StrategyHelper INSTANCE = new StrategyHelper();
    private static StrategyEntity strategyEntity = new StrategyEntity();
    private static boolean canUseKitMode = true;
    private static final long MIN_SUPPORT_MSP_VERSION_CODE_DOMESTIC = 2013520;
    private static final long MIN_SUPPORT_MSP_VERSION_CODE_FOREIGN = 2020612;
    private static final long MIN_SUPPORT_MSP_VERSION_CODE_MCS = 51710;

    private StrategyHelper() {
    }

    private final long getKitMinSupportVersion(Context context) {
        if (AppInfoUtil.INSTANCE.isMcsKitAvailable(context)) {
            return MIN_SUPPORT_MSP_VERSION_CODE_MCS;
        }
        return ProcessProperties.isForeign(context) ? MIN_SUPPORT_MSP_VERSION_CODE_FOREIGN : MIN_SUPPORT_MSP_VERSION_CODE_DOMESTIC;
    }

    public final String convEntityToStrategy(StrategyEntity entity) throws JSONException {
        j.g(entity, "entity");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Fields.SYNC_SDK_CFG_INTERVAL_FIELD, Long.valueOf(entity.getSdkInterval()));
        jSONObject.put(Fields.MIN_SDK_VERSION_FIELD, Long.valueOf(entity.getMinSDKVersion()));
        jSONObject.put(Fields.STRATEGY_MODE_FIELD, Integer.valueOf(entity.getStrategyMode()));
        jSONObject.put(Fields.MIN_KIT_VERSION_FIELD, Long.valueOf(entity.getMinKitVersion()));
        jSONObject.put(Fields.VALID_REQ_PERIOD_FIELD, Long.valueOf(entity.getValidReqPeriod()));
        jSONObject.put(Fields.MAX_REQ_PRODUCT_FIELD, Long.valueOf(entity.getMaxReqProduct()));
        jSONObject.put(Fields.FORCE_KIT_IF_KIT_FIELD, Boolean.valueOf(entity.getForceKitIfKit()));
        jSONObject.put(Fields.BACKOFF_FIELD, Long.valueOf(entity.getBackoff()));
        MspLog.d(TAG, "current strategy info : " + jSONObject);
        strategyEntity = entity;
        String string = jSONObject.toString();
        j.f(string, "jsonObject.toString()");
        return string;
    }

    public final StrategyEntity convJsonToStrategy(String strategy) {
        j.g(strategy, "strategy");
        if (TextUtils.isEmpty(strategy)) {
            return new StrategyEntity();
        }
        JSONObject jSONObject = new JSONObject(strategy);
        StrategyEntity strategyEntity2 = new StrategyEntity();
        strategyEntity2.setSdkInterval(jSONObject.optLong(Fields.SYNC_SDK_CFG_INTERVAL_FIELD));
        strategyEntity2.setMinSDKVersion(jSONObject.optLong(Fields.MIN_SDK_VERSION_FIELD));
        strategyEntity2.setStrategyMode(jSONObject.optInt(Fields.STRATEGY_MODE_FIELD));
        strategyEntity2.setMinKitVersion(jSONObject.optLong(Fields.MIN_KIT_VERSION_FIELD));
        if (jSONObject.has(Fields.VALID_REQ_PERIOD_FIELD)) {
            strategyEntity2.setValidReqPeriod(jSONObject.optLong(Fields.VALID_REQ_PERIOD_FIELD));
        }
        if (jSONObject.has(Fields.MAX_REQ_PRODUCT_FIELD)) {
            strategyEntity2.setMaxReqProduct(jSONObject.optLong(Fields.MAX_REQ_PRODUCT_FIELD));
        }
        if (jSONObject.has(Fields.FORCE_KIT_IF_KIT_FIELD)) {
            strategyEntity2.setForceKitIfKit(jSONObject.optBoolean(Fields.FORCE_KIT_IF_KIT_FIELD));
        }
        if (jSONObject.has(Fields.BACKOFF_FIELD)) {
            strategyEntity2.setBackoff(jSONObject.optLong(Fields.BACKOFF_FIELD));
        }
        return strategyEntity2;
    }

    public final String convStrategyToJson() throws JSONException {
        if (strategyEntity == null) {
            strategyEntity = new StrategyEntity();
        }
        JSONObject jSONObject = new JSONObject();
        StrategyEntity strategyEntity2 = strategyEntity;
        jSONObject.put(Fields.SYNC_SDK_CFG_INTERVAL_FIELD, strategyEntity2 != null ? Long.valueOf(strategyEntity2.getSdkInterval()) : null);
        StrategyEntity strategyEntity3 = strategyEntity;
        jSONObject.put(Fields.MIN_SDK_VERSION_FIELD, strategyEntity3 != null ? Long.valueOf(strategyEntity3.getMinSDKVersion()) : null);
        StrategyEntity strategyEntity4 = strategyEntity;
        jSONObject.put(Fields.STRATEGY_MODE_FIELD, strategyEntity4 != null ? Integer.valueOf(strategyEntity4.getStrategyMode()) : null);
        StrategyEntity strategyEntity5 = strategyEntity;
        jSONObject.put(Fields.MIN_KIT_VERSION_FIELD, strategyEntity5 != null ? Long.valueOf(strategyEntity5.getMinKitVersion()) : null);
        StrategyEntity strategyEntity6 = strategyEntity;
        jSONObject.put(Fields.VALID_REQ_PERIOD_FIELD, strategyEntity6 != null ? Long.valueOf(strategyEntity6.getValidReqPeriod()) : null);
        StrategyEntity strategyEntity7 = strategyEntity;
        jSONObject.put(Fields.MAX_REQ_PRODUCT_FIELD, strategyEntity7 != null ? Long.valueOf(strategyEntity7.getMaxReqProduct()) : null);
        StrategyEntity strategyEntity8 = strategyEntity;
        jSONObject.put(Fields.FORCE_KIT_IF_KIT_FIELD, strategyEntity8 != null ? Boolean.valueOf(strategyEntity8.getForceKitIfKit()) : null);
        StrategyEntity strategyEntity9 = strategyEntity;
        jSONObject.put(Fields.BACKOFF_FIELD, strategyEntity9 != null ? Long.valueOf(strategyEntity9.getBackoff()) : null);
        MspLog.d(TAG, "current strategy info : " + jSONObject);
        String string = jSONObject.toString();
        j.f(string, "jsonObject.toString()");
        return string;
    }

    public final long getSdkVersion() {
        return BuildConfig.SDK_VERSION_CODE;
    }

    public final boolean getSupportKitMode(Context context) {
        StrategyEntity strategyEntity2;
        j.g(context, "context");
        try {
            if (!KitSdk.INSTANCE.isMspSupportCloudCtrl(context) || !mspVersionCanSupport(context) || !canUseKitMode) {
                return false;
            }
            String spString = KitSPUtils.INSTANCE.getSpString(Fields.SP_STRATEGY_FIELD);
            if (!TextUtils.isEmpty(spString) && spString != null) {
                strategyEntity = INSTANCE.convJsonToStrategy(spString);
            }
            if (strategyEntity == null) {
                strategyEntity = new StrategyEntity();
            }
            MspLog.d(TAG, "getSupportKitMode strategyEntity : " + strategyEntity);
            int iVersionCode = MspCoreState.of(context).versionCode();
            MspLog.d(TAG, "getSupportKitMode localSdkVersion : 1217");
            Log.d(TAG, "getSupportKitMode strategyEntity : " + strategyEntity);
            Log.d(TAG, "getSupportKitMode localSdkVersion : 1217");
            StrategyEntity strategyEntity3 = strategyEntity;
            Long lValueOf = strategyEntity3 != null ? Long.valueOf(strategyEntity3.getMinSDKVersion()) : null;
            j.d(lValueOf);
            if (BuildConfig.SDK_VERSION_CODE >= lValueOf.longValue()) {
                long j2 = iVersionCode;
                StrategyEntity strategyEntity4 = strategyEntity;
                Long lValueOf2 = strategyEntity4 != null ? Long.valueOf(strategyEntity4.getMinKitVersion()) : null;
                j.d(lValueOf2);
                if (j2 >= lValueOf2.longValue() && (strategyEntity2 = strategyEntity) != null && strategyEntity2.getStrategyMode() == 1) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final void initKitMode(Context context, String productId, String host) {
        j.g(context, "context");
        j.g(productId, "productId");
        j.g(host, "host");
        try {
            syncKitModeWithAppStatus(context);
            syncStrategyConfig(context, productId, host);
        } catch (Exception e3) {
            MspLog.e(TAG, e3);
        }
    }

    public final boolean isForceKitMode(Context context) {
        StrategyEntity strategyEntity2;
        j.g(context, "context");
        return getSupportKitMode(context) && (strategyEntity2 = strategyEntity) != null && strategyEntity2.getForceKitIfKit();
    }

    public final boolean mspVersionCanSupport(Context context) {
        j.g(context, "context");
        try {
            int mspAppVersionCode = AppInfoUtil.INSTANCE.getMspAppVersionCode(context);
            Log.d(TAG, "mspVersionCanSupport mspKitVersion : " + mspAppVersionCode);
            return ((long) mspAppVersionCode) > getKitMinSupportVersion(context);
        } catch (Throwable unused) {
        }
    }

    public final StrategyEntity parseStrategyEntity(String json) {
        j.g(json, "json");
        if (TextUtils.isEmpty(json)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(json);
        StrategyEntity strategyEntity2 = new StrategyEntity();
        strategyEntity2.setSdkInterval(jSONObject.optLong(Fields.SYNC_SDK_CFG_INTERVAL_FIELD));
        strategyEntity2.setMinSDKVersion(jSONObject.optLong(Fields.MIN_SDK_VERSION_FIELD));
        strategyEntity2.setStrategyMode(jSONObject.optInt(Fields.STRATEGY_MODE_FIELD));
        strategyEntity2.setMinKitVersion(jSONObject.optLong(Fields.MIN_KIT_VERSION_FIELD));
        if (jSONObject.has(Fields.VALID_REQ_PERIOD_FIELD)) {
            strategyEntity2.setValidReqPeriod(jSONObject.optLong(Fields.VALID_REQ_PERIOD_FIELD));
        }
        if (jSONObject.has(Fields.MAX_REQ_PRODUCT_FIELD)) {
            strategyEntity2.setMaxReqProduct(jSONObject.optLong(Fields.MAX_REQ_PRODUCT_FIELD));
        }
        if (jSONObject.has(Fields.FORCE_KIT_IF_KIT_FIELD)) {
            strategyEntity2.setForceKitIfKit(jSONObject.optBoolean(Fields.FORCE_KIT_IF_KIT_FIELD));
        }
        if (jSONObject.has(Fields.BACKOFF_FIELD)) {
            strategyEntity2.setBackoff(jSONObject.optLong(Fields.BACKOFF_FIELD));
        }
        return strategyEntity2;
    }

    public final void syncKitModeWithAppStatus(Context context) {
        j.g(context, "context");
        MspLog.d(TAG, "syncKitModeWithAppStatus ... ...");
        KitSdk.INSTANCE.changeSdkModeWithMspCrash(context, new DataCallback<Integer>() { // from class: com.heytap.nearx.tangramconfig.strategy.StrategyHelper.syncKitModeWithAppStatus.1
            /* JADX WARN: Code duplicated, block: B:8:0x000d  */
            @Override // com.heytap.nearx.tangramconfig.kit.DataCallback
            public void callback(Integer mode) {
                boolean z10;
                StrategyHelper strategyHelper = StrategyHelper.INSTANCE;
                if (mode != null) {
                    z10 = mode.intValue() == 1;
                }
                StrategyHelper.canUseKitMode = z10;
            }
        });
    }

    public final void syncStrategyConfig(Context context, String productId, String host) throws JSONException {
        j.g(context, "context");
        j.g(productId, "productId");
        j.g(host, "host");
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sbK = a.k("syncStrategyConfig inner, curTime:", jCurrentTimeMillis, ", lastSyncStrategyTime:");
        sbK.append(lastSyncStrategyTime);
        MspLog.d(TAG, sbK.toString());
        if (Math.abs(jCurrentTimeMillis - lastSyncStrategyTime) < strategyEntity.getSdkInterval()) {
            return;
        }
        lastSyncStrategyTime = System.currentTimeMillis();
        KitSdk.INSTANCE.getDynamicCondition(context, productId, host, new DataCallback<StrategyEntity>() { // from class: com.heytap.nearx.tangramconfig.strategy.StrategyHelper.syncStrategyConfig.1
            @Override // com.heytap.nearx.tangramconfig.kit.DataCallback
            public void callback(StrategyEntity result) {
                MspLog.d(StrategyHelper.TAG, "syncStrategyConfig result : " + result);
                String strConvEntityToStrategy = result != null ? StrategyHelper.INSTANCE.convEntityToStrategy(result) : null;
                Log.d(StrategyHelper.TAG, "syncStrategyConfig strategy info : " + strConvEntityToStrategy);
                if (strConvEntityToStrategy == null || strConvEntityToStrategy.length() == 0) {
                    return;
                }
                KitSPUtils.INSTANCE.updateSpString(Fields.SP_STRATEGY_FIELD, strConvEntityToStrategy);
            }
        });
    }
}
