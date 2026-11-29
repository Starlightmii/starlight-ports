package com.heytap.nearx.tangramconfig;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.nearx.tangramconfig.kit.callback.IpcCallback;
import com.heytap.nearx.tangramconfig.kit.client.KitProxy;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CallbackManager {
    private static final String TAG = "CloudConfig_CallbackManager";
    private final ConcurrentHashMap<TangramConfigCtrl, String> cacheMap;

    public static class Holder {
        public static final CallbackManager INSTANCE = new CallbackManager();

        private Holder() {
        }
    }

    public static CallbackManager getInstance() {
        return Holder.INSTANCE;
    }

    public void dispatch(String str) {
        MspLog.d(TAG, "dispatch productId: " + str);
        for (Map.Entry<TangramConfigCtrl, String> entry : this.cacheMap.entrySet()) {
            if (entry == null) {
                MspLog.d(TAG, "dispatch syncKitConfigs entry is null");
            } else {
                String value = entry.getValue();
                MspLog.d(TAG, "dispatch key: " + value);
                if (value == null || TextUtils.isEmpty(value)) {
                    MspLog.d(TAG, "dispatch key is null or empty");
                } else if (value.equals(str)) {
                    TangramConfigCtrl key = entry.getKey();
                    if (key == null) {
                        MspLog.d(TAG, "dispatch tangramConfigCtrl is null");
                    } else {
                        try {
                            MspLog.d(TAG, "dispatch prepare exec syncKitConfigs");
                            key.syncKitConfigs(Collections.emptyList());
                        } catch (Exception e3) {
                            MspLog.d(TAG, "dispatch syncKitConfigs error: " + e3.getMessage());
                        }
                    }
                } else {
                    MspLog.d(TAG, "dispatch productId 不匹配");
                }
            }
        }
    }

    public void register(Context context, String str, TangramConfigCtrl tangramConfigCtrl) {
        if (tangramConfigCtrl == null || str == null || TextUtils.isEmpty(str)) {
            return;
        }
        MspLog.d(TAG, "register pId : ".concat(str));
        this.cacheMap.put(tangramConfigCtrl, str);
        registerCallbackToKit(context, str);
    }

    public void registerCallbackToKit(Context context, String str) {
        try {
            KitProxy kitProxy = new KitProxy();
            if (!kitProxy.isSupportCloudCtrlKit(context)) {
                MspLog.d(TAG, "registerCallbackToKit not support kit mode");
                return;
            }
            HashMap map = new HashMap();
            map.put("productIds", str);
            JSONObject jSONObject = new JSONObject(map);
            MspLog.d(TAG, "registerCallbackToKit pids: " + jSONObject.toString());
            kitProxy.registerCallback(context, jSONObject.toString(), new IpcCallback<String>() { // from class: com.heytap.nearx.tangramconfig.CallbackManager.1
                @Override // com.heytap.nearx.tangramconfig.kit.callback.IpcCallback
                public void onFailed(Exception exc) {
                    MspLog.d(CallbackManager.TAG, "registerCallbackToKit callback onFailed: " + exc.getMessage());
                }

                @Override // com.heytap.nearx.tangramconfig.kit.callback.IpcCallback
                public void callback(String str2) {
                    MspLog.d(CallbackManager.TAG, "registerCallbackToKit callback result: " + str2);
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    CallbackManager.this.dispatch(str2);
                }
            });
        } catch (Throwable th) {
            MspLog.e(TAG, "registerCallbackToKit error: " + th.getMessage());
        }
    }

    private CallbackManager() {
        this.cacheMap = new ConcurrentHashMap<>();
    }
}
