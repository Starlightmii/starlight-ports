package com.heytap.nearx.tangramconfig.kit.client;

import android.content.Context;
import android.os.Bundle;
import com.heytap.backup.sdk.common.plugin.BRPluginConfigParser;
import com.heytap.msp.IMspCallback;
import com.heytap.msp.MspResponse;
import com.heytap.mspsdk.MspSdk;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.core.crash.KitProcessName;
import com.heytap.mspsdk.core.crash.MspCrashListener;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.kit.bean.ConfigIpcResponse;
import com.heytap.nearx.tangramconfig.kit.callback.IpcCallback;
import com.heytap.nearx.tangramconfig.kit.config.ConfigDataHelper;
import com.heytap.nearx.tangramconfig.kit.config.ConfigFileManager;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.heytap.nearx.tangramconfig.strategy.StrategyEntity;
import com.heytap.nearx.tangramconfig.strategy.StrategyHelper;
import com.heytap.nearx.tangramconfig.util.AppInfoUtil;
import com.heytap.nearx.tangramconfig.util.KitSPUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010!\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0016¢\u0006\u0004\b!\u0010\u001eJ/\u0010\"\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b\"\u0010\u001eJ/\u0010#\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0016¢\u0006\u0004\b#\u0010\u001eJ/\u0010%\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b%\u0010\u001e¨\u0006'"}, d2 = {"Lcom/heytap/nearx/tangramconfig/kit/client/KitProxy;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/nearx/tangramconfig/kit/client/ICloudCtrlServiceModule;", "getCloudCtrlKitProxyer", "(Landroid/content/Context;)Lcom/heytap/nearx/tangramconfig/kit/client/ICloudCtrlServiceModule;", "Lkotlin/n;", "initMsp", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "bundle", "assembleBundle", "(Landroid/os/Bundle;)V", "proxy", "destoryClient", "(Lcom/heytap/nearx/tangramconfig/kit/client/ICloudCtrlServiceModule;)V", "", "isSupportCloudCtrlKit", "(Landroid/content/Context;)Z", "Lcom/heytap/nearx/tangramconfig/kit/callback/IpcCallback;", "", "callback", "addMspCrashListener", "(Landroid/content/Context;Lcom/heytap/nearx/tangramconfig/kit/callback/IpcCallback;)V", BRPluginConfigParser.JSON_ENCODE, "Lcom/heytap/nearx/tangramconfig/strategy/StrategyEntity;", "getDynamicCondition", "(Landroid/content/Context;Ljava/lang/String;Lcom/heytap/nearx/tangramconfig/kit/callback/IpcCallback;)V", "requestDeanJson", "Lcom/heytap/nearx/tangramconfig/kit/bean/ConfigIpcResponse;", "getConfigData", "gatewayUpdate", "checkUpdateConfig", "requestPids", "registerCallback", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class KitProxy {
    public static final String TAG = "KitProxy";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static ThreadFactory threadFactory = new ThreadFactory() { // from class: com.heytap.nearx.tangramconfig.kit.client.KitProxy$Companion$threadFactory$1
        private int counter;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r6) {
            Thread thread = new Thread(r6);
            StringBuilder sb2 = new StringBuilder("KitProxy-");
            int i9 = this.counter;
            this.counter = i9 + 1;
            sb2.append(i9);
            sb2.append("-thread");
            thread.setName(sb2.toString());
            MspLog.d(KitProxy.TAG, "create KitProxy thread : " + thread.getName());
            return thread;
        }
    };
    private static final Lazy<ExecutorService> executors$delegate = LazyKt.lazy(new sf.a() { // from class: com.heytap.nearx.tangramconfig.kit.client.KitProxy$Companion$executors$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final ExecutorService mo43invoke() {
            return Executors.newFixedThreadPool(5, KitProxy.INSTANCE.getThreadFactory());
        }
    });

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R#\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/nearx/tangramconfig/kit/client/KitProxy$Companion;", "", "()V", "TAG", "", "executors", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getExecutors", "()Ljava/util/concurrent/ExecutorService;", "executors$delegate", "Lkotlin/Lazy;", "threadFactory", "Ljava/util/concurrent/ThreadFactory;", "getThreadFactory", "()Ljava/util/concurrent/ThreadFactory;", "setThreadFactory", "(Ljava/util/concurrent/ThreadFactory;)V", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ExecutorService getExecutors() {
            return (ExecutorService) KitProxy.executors$delegate.getValue();
        }

        public final ThreadFactory getThreadFactory() {
            return KitProxy.threadFactory;
        }

        public final void setThreadFactory(ThreadFactory threadFactory) {
            j.g(threadFactory, "<set-?>");
            KitProxy.threadFactory = threadFactory;
        }

        private Companion() {
        }
    }

    private final void assembleBundle(Bundle bundle) {
        bundle.putInt(Constants.BUNDLE_KEY_APP_MIN_VERSIONCODE, 2011400);
        bundle.putString(Constants.BUNDLE_KEY_MSP_SDK_KIT_NAME, "cloudctrl");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkUpdateConfig$lambda$3(final KitProxy this$0, Context context, String str, final IpcCallback ipcCallback) {
        j.g(this$0, "this$0");
        j.g(context, "$context");
        try {
            final ICloudCtrlServiceModule cloudCtrlKitProxyer = this$0.getCloudCtrlKitProxyer(context);
            cloudCtrlKitProxyer.checkUpdateConfig(str, new IMspCallback.Stub() { // from class: com.heytap.nearx.tangramconfig.kit.client.KitProxy$checkUpdateConfig$1$1
                @Override // com.heytap.msp.IMspCallback
                public void callback(MspResponse response) {
                    Bundle data;
                    this.this$0.destoryClient(cloudCtrlKitProxyer);
                    if (response == null || response.getCode() != 0) {
                        IpcCallback<Boolean> ipcCallback2 = ipcCallback;
                        if (ipcCallback2 != null) {
                            ipcCallback2.onFailed(new Exception(response != null ? response.getMessage() : null));
                            return;
                        }
                        return;
                    }
                    if (response == null || (data = response.getData()) == null) {
                        return;
                    }
                    IpcCallback<Boolean> ipcCallback3 = ipcCallback;
                    try {
                        boolean z10 = data.getBoolean("result");
                        long j2 = data.getLong("lastTaskTime");
                        long j3 = data.getLong("nextTaskTime");
                        MspLog.d(KitProxy.TAG, "checkUpdateConfig: callback lastTaskTime : " + j2);
                        MspLog.d(KitProxy.TAG, "checkUpdateConfig: callback nextTaskTime : " + j3);
                        if (ipcCallback3 != null) {
                            ipcCallback3.callback(Boolean.valueOf(z10));
                        }
                    } catch (Exception e3) {
                        if (ipcCallback3 != null) {
                            ipcCallback3.onFailed(e3);
                        }
                    }
                }
            });
        } catch (Exception e3) {
            if (ipcCallback != null) {
                ipcCallback.onFailed(e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void destoryClient(ICloudCtrlServiceModule proxy) {
        MspLog.d(TAG, "destoryClient exec");
        if (proxy != null) {
            try {
                MspLog.d(TAG, "exec unbind");
                MspSdk.unbind(proxy);
            } catch (Throwable th) {
                MspLog.d(TAG, "exec unbind error: " + th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gatewayUpdate$lambda$2(final KitProxy this$0, Context context, String str, final IpcCallback ipcCallback) {
        j.g(this$0, "this$0");
        j.g(context, "$context");
        try {
            final ICloudCtrlServiceModule cloudCtrlKitProxyer = this$0.getCloudCtrlKitProxyer(context);
            cloudCtrlKitProxyer.gatewayUpdate(str, new IMspCallback.Stub() { // from class: com.heytap.nearx.tangramconfig.kit.client.KitProxy$gatewayUpdate$1$1
                @Override // com.heytap.msp.IMspCallback
                public void callback(MspResponse response) {
                    Bundle data;
                    this.this$0.destoryClient(cloudCtrlKitProxyer);
                    if (response == null || response.getCode() != 0) {
                        IpcCallback<String> ipcCallback2 = ipcCallback;
                        if (ipcCallback2 != null) {
                            ipcCallback2.onFailed(new Exception(response != null ? response.getMessage() : null));
                            return;
                        }
                        return;
                    }
                    if (response == null || (data = response.getData()) == null) {
                        return;
                    }
                    IpcCallback<String> ipcCallback3 = ipcCallback;
                    try {
                        String string = data.getString("result");
                        long j2 = data.getLong("lastTaskTime");
                        long j3 = data.getLong("nextTaskTime");
                        MspLog.d(KitProxy.TAG, "gatewayUpdate: callback lastTaskTime : " + j2);
                        MspLog.d(KitProxy.TAG, "gatewayUpdate: callback nextTaskTime : " + j3);
                        if (ipcCallback3 != null) {
                            ipcCallback3.callback(string);
                        }
                    } catch (Exception e3) {
                        if (ipcCallback3 != null) {
                            ipcCallback3.onFailed(e3);
                        }
                    }
                }
            });
        } catch (Exception e3) {
            if (ipcCallback != null) {
                ipcCallback.onFailed(e3);
            }
        }
    }

    private final ICloudCtrlServiceModule getCloudCtrlKitProxyer(Context context) throws MspSdkException {
        initMsp(context);
        Bundle bundle = new Bundle();
        assembleBundle(bundle);
        Object objApiProxy = MspSdk.apiProxy((Class<Object>) ICloudCtrlServiceModule.class, bundle);
        j.f(objApiProxy, "apiProxy(ICloudCtrlServi…dule::class.java, bundle)");
        return (ICloudCtrlServiceModule) objApiProxy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getConfigData$lambda$1(final KitProxy this$0, final Context context, String requestDeanJson, final IpcCallback ipcCallback) {
        j.g(this$0, "this$0");
        j.g(context, "$context");
        j.g(requestDeanJson, "$requestDeanJson");
        try {
            final ICloudCtrlServiceModule cloudCtrlKitProxyer = this$0.getCloudCtrlKitProxyer(context);
            cloudCtrlKitProxyer.getConfigData(requestDeanJson, context.getPackageName(), new IMspCallback.Stub() { // from class: com.heytap.nearx.tangramconfig.kit.client.KitProxy$getConfigData$1$1
                @Override // com.heytap.msp.IMspCallback
                public void callback(MspResponse response) {
                    Bundle data;
                    this.this$0.destoryClient(cloudCtrlKitProxyer);
                    StringBuilder sb2 = new StringBuilder("getConfigData code : ");
                    sb2.append(response != null ? Integer.valueOf(response.getCode()) : null);
                    sb2.append(" : ");
                    MspLog.d(KitProxy.TAG, sb2.toString());
                    if (response == null || response.getCode() != 0) {
                        IpcCallback<ConfigIpcResponse> ipcCallback2 = ipcCallback;
                        if (ipcCallback2 != null) {
                            ipcCallback2.onFailed(new Exception(response != null ? response.getMessage() : null));
                            return;
                        }
                        return;
                    }
                    if (response == null || (data = response.getData()) == null) {
                        return;
                    }
                    Context context2 = context;
                    IpcCallback<ConfigIpcResponse> ipcCallback3 = ipcCallback;
                    try {
                        String string = data.getString("result");
                        MspLog.d(KitProxy.TAG, "getConfigData: callback result : " + string);
                        ConfigIpcResponse configFile = ConfigFileManager.getConfigFile(context2, data.getString("server_package_name"), ConfigDataHelper.INSTANCE.parseConfigResponse(string));
                        if (ipcCallback3 != null) {
                            ipcCallback3.callback(configFile);
                        }
                    } catch (Exception e3) {
                        if (ipcCallback3 != null) {
                            ipcCallback3.onFailed(e3);
                        }
                    }
                }
            });
        } catch (Exception e3) {
            if (ipcCallback != null) {
                ipcCallback.onFailed(e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDynamicCondition$lambda$0(final KitProxy this$0, Context context, String json, final IpcCallback ipcCallback) {
        j.g(this$0, "this$0");
        j.g(context, "$context");
        j.g(json, "$json");
        try {
            final ICloudCtrlServiceModule cloudCtrlKitProxyer = this$0.getCloudCtrlKitProxyer(context);
            cloudCtrlKitProxyer.getDynamicCondition(json, new IMspCallback.Stub() { // from class: com.heytap.nearx.tangramconfig.kit.client.KitProxy$getDynamicCondition$1$1
                @Override // com.heytap.msp.IMspCallback
                public void callback(MspResponse response) {
                    Bundle data;
                    this.this$0.destoryClient(cloudCtrlKitProxyer);
                    if (response == null || response.getCode() != 0) {
                        IpcCallback<StrategyEntity> ipcCallback2 = ipcCallback;
                        if (ipcCallback2 != null) {
                            ipcCallback2.onFailed(new Exception(response != null ? response.getMessage() : null));
                            return;
                        }
                        return;
                    }
                    if (response == null || (data = response.getData()) == null) {
                        return;
                    }
                    IpcCallback<StrategyEntity> ipcCallback3 = ipcCallback;
                    try {
                        String string = data.getString("result");
                        if (string != null) {
                            MspLog.d(KitProxy.TAG, "getDynamicCondition result:".concat(string));
                            StrategyEntity strategyEntity = StrategyHelper.INSTANCE.parseStrategyEntity(string);
                            if (ipcCallback3 != null) {
                                ipcCallback3.callback(strategyEntity);
                            }
                        }
                    } catch (Exception e3) {
                        if (ipcCallback3 != null) {
                            ipcCallback3.onFailed(e3);
                        }
                    }
                }
            });
        } catch (Exception e3) {
            if (ipcCallback != null) {
                ipcCallback.onFailed(e3);
            }
        }
    }

    private final void initMsp(Context context) {
        if (context != null) {
            MspSdk.init(context);
            KitSPUtils.INSTANCE.init(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerCallback$lambda$5(KitProxy this$0, Context context, String str, final IpcCallback ipcCallback) {
        j.g(this$0, "this$0");
        j.g(context, "$context");
        MspLog.d(TAG, "registerCallback task run...");
        try {
            ICloudCtrlServiceModule cloudCtrlKitProxyer = this$0.getCloudCtrlKitProxyer(context);
            if (cloudCtrlKitProxyer != null) {
                MspLog.d(TAG, "registerCallback exec call registerCallbacks");
                cloudCtrlKitProxyer.registerCallbacks(str, new IMspCallback.Stub() { // from class: com.heytap.nearx.tangramconfig.kit.client.KitProxy$registerCallback$1$1
                    @Override // com.heytap.msp.IMspCallback
                    public void callback(MspResponse response) {
                        Bundle data;
                        if (response == null || response.getCode() != 0) {
                            IpcCallback<String> ipcCallback2 = ipcCallback;
                            if (ipcCallback2 != null) {
                                ipcCallback2.onFailed(new Exception(response != null ? response.getMessage() : null));
                                return;
                            }
                            return;
                        }
                        if (response == null || (data = response.getData()) == null) {
                            return;
                        }
                        IpcCallback<String> ipcCallback3 = ipcCallback;
                        try {
                            String string = data.getString(Fields.PRODUCT_ID, "");
                            MspLog.d(KitProxy.TAG, "callback result: " + string);
                            if (ipcCallback3 != null) {
                                ipcCallback3.callback(string);
                            }
                        } catch (Exception e3) {
                            if (ipcCallback3 != null) {
                                ipcCallback3.onFailed(e3);
                            }
                        }
                    }
                });
                this$0.destoryClient(cloudCtrlKitProxyer);
            }
        } catch (Exception e3) {
            MspLog.d(TAG, "registerCallback err: " + e3.getMessage());
            if (ipcCallback != null) {
                ipcCallback.onFailed(e3);
            }
        }
    }

    public final void addMspCrashListener(Context context, final IpcCallback<String> callback) {
        j.g(context, "context");
        MspSdk.addMspProcessCrashListener(context, KitProcessName.KIT_CLOUD_CTRL_PROCESS_NAME, new MspCrashListener() { // from class: com.heytap.nearx.tangramconfig.kit.client.KitProxy.addMspCrashListener.1
            @Override // com.heytap.mspsdk.core.crash.MspCrashListener
            public void onMspProcessCrash(int launchCount, int errorCount, String processName, int versionCode, String versionName) {
                String str = processName + " launchCount:" + launchCount + ";errorCount:" + errorCount + ";versionCode:" + versionCode + ";versionName:" + versionName + ';';
                MspLog.d(KitProxy.TAG, "onMspProcessCrash:" + str);
                IpcCallback<String> ipcCallback = callback;
                if (ipcCallback != null) {
                    ipcCallback.onFailed(new Exception(str));
                }
            }

            @Override // com.heytap.mspsdk.core.crash.MspCrashListener
            public void onMspProcessRecover(String processName, int versionCode, String versionName) {
                String str = processName + " versionCode:" + versionCode + ";versionName:" + versionName + ';';
                MspLog.d(KitProxy.TAG, "onMspProcessRecover:" + str);
                IpcCallback<String> ipcCallback = callback;
                if (ipcCallback != null) {
                    ipcCallback.callback(str);
                }
            }
        });
    }

    public final void checkUpdateConfig(Context context, String requestDeanJson, IpcCallback<Boolean> callback) {
        j.g(context, "context");
        INSTANCE.getExecutors().execute(new a(this, context, requestDeanJson, callback, 4));
    }

    public final void gatewayUpdate(Context context, String requestDeanJson, IpcCallback<String> callback) {
        j.g(context, "context");
        INSTANCE.getExecutors().execute(new a(this, context, requestDeanJson, callback, 0));
    }

    public final void getConfigData(Context context, String requestDeanJson, IpcCallback<ConfigIpcResponse> callback) {
        j.g(context, "context");
        j.g(requestDeanJson, "requestDeanJson");
        INSTANCE.getExecutors().execute(new a(this, context, requestDeanJson, callback, 2));
    }

    public final void getDynamicCondition(Context context, String json, IpcCallback<StrategyEntity> callback) {
        j.g(context, "context");
        j.g(json, "json");
        INSTANCE.getExecutors().execute(new a(this, context, json, callback, 1));
    }

    public final boolean isSupportCloudCtrlKit(Context context) {
        j.g(context, "context");
        AppInfoUtil appInfoUtil = AppInfoUtil.INSTANCE;
        if (appInfoUtil.isServiceAvailable(context, "com.heytap.htms")) {
            return true;
        }
        return appInfoUtil.isServiceAvailable(context, Constants.MCS_APP_PACK_NAME);
    }

    public final void registerCallback(Context context, String requestPids, IpcCallback<String> callback) {
        j.g(context, "context");
        MspLog.d(TAG, "registerCallback requestPids: " + requestPids);
        INSTANCE.getExecutors().execute(new a(this, context, requestPids, callback, 3));
    }
}
