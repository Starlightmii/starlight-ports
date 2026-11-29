package com.heytap.nearx.tangramconfig.kit;

import android.content.Context;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.kit.bean.ConfigIpcResponse;
import com.heytap.nearx.tangramconfig.kit.bean.GatewayIpcInfo;
import com.heytap.nearx.tangramconfig.kit.bean.InitIpcParamsBean;
import com.heytap.nearx.tangramconfig.kit.callback.IpcCallback;
import com.heytap.nearx.tangramconfig.kit.client.KitProxy;
import com.heytap.nearx.tangramconfig.kit.config.ConfigDataHelper;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.heytap.nearx.tangramconfig.strategy.StrategyEntity;
import com.heytap.nearx.tangramconfig.strategy.StrategyHelper;
import com.heytap.nearx.tangramconfig.util.AppInfoUtil;
import com.heytap.nearx.tangramconfig.util.PrintUtilsKt;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\t¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00160\t¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t¢\u0006\u0004\b\u001d\u0010\u0018R\u0014\u0010\u001e\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/nearx/tangramconfig/kit/KitSdk;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isMspSupportCloudCtrl", "(Landroid/content/Context;)Z", "Lcom/heytap/nearx/tangramconfig/kit/DataCallback;", "", "callback", "Lkotlin/n;", "changeSdkModeWithMspCrash", "(Landroid/content/Context;Lcom/heytap/nearx/tangramconfig/kit/DataCallback;)V", "", Fields.PRODUCT_ID, "host", "Lcom/heytap/nearx/tangramconfig/strategy/StrategyEntity;", "getDynamicCondition", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/kit/DataCallback;)V", "requestDeanJson", "Lcom/heytap/nearx/tangramconfig/kit/bean/ConfigIpcResponse;", "getConfigData", "(Landroid/content/Context;Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/kit/DataCallback;)V", "Lcom/heytap/nearx/tangramconfig/kit/bean/GatewayIpcInfo;", "requestInfo", "gatewayUpdate", "(Landroid/content/Context;Lcom/heytap/nearx/tangramconfig/kit/bean/GatewayIpcInfo;Lcom/heytap/nearx/tangramconfig/kit/DataCallback;)V", "checkUpdateConfig", "TAG", "Ljava/lang/String;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class KitSdk {
    public static final KitSdk INSTANCE = new KitSdk();
    public static final String TAG = "KitSdk";

    private KitSdk() {
    }

    public final void changeSdkModeWithMspCrash(Context context, final DataCallback<Integer> callback) {
        j.g(context, "context");
        j.g(callback, "callback");
        new KitProxy().addMspCrashListener(context, new IpcCallback<String>() { // from class: com.heytap.nearx.tangramconfig.kit.KitSdk.changeSdkModeWithMspCrash.1
            @Override // com.heytap.nearx.tangramconfig.kit.callback.IpcCallback
            public void onFailed(Exception e3) {
                j.g(e3, "e");
                callback.callback(0);
            }

            @Override // com.heytap.nearx.tangramconfig.kit.callback.IpcCallback
            public void callback(String result) {
                callback.callback(1);
            }
        });
    }

    public final void checkUpdateConfig(Context context, String requestDeanJson, final DataCallback<Boolean> callback) {
        j.g(context, "context");
        new KitProxy().checkUpdateConfig(context, requestDeanJson, new IpcCallback<Boolean>() { // from class: com.heytap.nearx.tangramconfig.kit.KitSdk.checkUpdateConfig.1
            @Override // com.heytap.nearx.tangramconfig.kit.callback.IpcCallback
            public void onFailed(Exception e3) {
                j.g(e3, "e");
                DataCallback<Boolean> dataCallback = callback;
                if (dataCallback != null) {
                    dataCallback.callback(Boolean.FALSE);
                }
            }

            @Override // com.heytap.nearx.tangramconfig.kit.callback.IpcCallback
            public void callback(Boolean result) {
                DataCallback<Boolean> dataCallback = callback;
                if (dataCallback != null) {
                    dataCallback.callback(result);
                }
            }
        });
    }

    public final void gatewayUpdate(Context context, GatewayIpcInfo requestInfo, final DataCallback<String> callback) throws JSONException {
        j.g(context, "context");
        j.g(requestInfo, "requestInfo");
        new KitProxy().gatewayUpdate(context, ConfigDataHelper.INSTANCE.parseGatewayInfoToJson(requestInfo), new IpcCallback<String>() { // from class: com.heytap.nearx.tangramconfig.kit.KitSdk.gatewayUpdate.1
            @Override // com.heytap.nearx.tangramconfig.kit.callback.IpcCallback
            public void onFailed(Exception e3) {
                j.g(e3, "e");
                DataCallback<String> dataCallback = callback;
                if (dataCallback != null) {
                    dataCallback.callback(null);
                }
            }

            @Override // com.heytap.nearx.tangramconfig.kit.callback.IpcCallback
            public void callback(String result) {
                DataCallback<String> dataCallback = callback;
                if (dataCallback != null) {
                    dataCallback.callback(result);
                }
            }
        });
    }

    public final void getConfigData(Context context, String requestDeanJson, final DataCallback<ConfigIpcResponse> callback) {
        j.g(context, "context");
        j.g(requestDeanJson, "requestDeanJson");
        j.g(callback, "callback");
        new KitProxy().getConfigData(context, requestDeanJson, new IpcCallback<ConfigIpcResponse>() { // from class: com.heytap.nearx.tangramconfig.kit.KitSdk.getConfigData.1
            @Override // com.heytap.nearx.tangramconfig.kit.callback.IpcCallback
            public void onFailed(Exception e3) {
                j.g(e3, "e");
                DataCallback<ConfigIpcResponse> dataCallback = callback;
                if (dataCallback != null) {
                    dataCallback.callback(null);
                }
            }

            @Override // com.heytap.nearx.tangramconfig.kit.callback.IpcCallback
            public void callback(ConfigIpcResponse result) {
                DataCallback<ConfigIpcResponse> dataCallback = callback;
                if (dataCallback != null) {
                    dataCallback.callback(result);
                }
            }
        });
    }

    public final void getDynamicCondition(Context context, String productId, String host, final DataCallback<StrategyEntity> callback) throws JSONException {
        j.g(context, "context");
        j.g(productId, "productId");
        j.g(host, "host");
        j.g(callback, "callback");
        InitIpcParamsBean initIpcParamsBean = new InitIpcParamsBean();
        initIpcParamsBean.productId = productId;
        initIpcParamsBean.sdkVersion = "1217";
        initIpcParamsBean.hostAppPkg = AppInfoUtil.INSTANCE.getPackageName(context);
        Pattern patternCompile = Pattern.compile("https?://([^/:]*)");
        j.f(patternCompile, "compile(\"https?://([^/:]*)\")");
        Matcher matcher = patternCompile.matcher(host);
        j.f(matcher, "pattern.matcher(host)");
        if (matcher.find()) {
            initIpcParamsBean.extraParmaMap.put(Fields.HOST_URL_FIELD, matcher.group(0));
        }
        initIpcParamsBean.extraParmaMap.put(Fields.SDK_VERSION_CODE_FIELD, "1217");
        String initParamBeanToJson = ConfigDataHelper.INSTANCE.parseInitParamBeanToJson(initIpcParamsBean);
        MspLog.d(StrategyHelper.TAG, "getDynamicCondition :  " + PrintUtilsKt.printHostDesensitize$default(initParamBeanToJson, null, 1, null));
        new KitProxy().getDynamicCondition(context, initParamBeanToJson, new IpcCallback<StrategyEntity>() { // from class: com.heytap.nearx.tangramconfig.kit.KitSdk.getDynamicCondition.1
            @Override // com.heytap.nearx.tangramconfig.kit.callback.IpcCallback
            public void onFailed(Exception e3) {
                j.g(e3, "e");
            }

            @Override // com.heytap.nearx.tangramconfig.kit.callback.IpcCallback
            public void callback(StrategyEntity result) {
                DataCallback<StrategyEntity> dataCallback = callback;
                if (dataCallback != null) {
                    dataCallback.callback(result);
                }
            }
        });
    }

    public final boolean isMspSupportCloudCtrl(Context context) {
        j.g(context, "context");
        return new KitProxy().isSupportCloudCtrlKit(context);
    }
}
