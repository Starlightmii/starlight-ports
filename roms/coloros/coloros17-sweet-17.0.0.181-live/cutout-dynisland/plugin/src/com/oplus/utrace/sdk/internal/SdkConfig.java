package com.oplus.utrace.sdk.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.utrace.lib.SdkConfigConst;
import com.oplus.utrace.lib.SdkConfigData;
import com.oplus.utrace.sdk.UTraceApp;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.Providers;
import com.oplus.utrace.utils.SafeHandlerThread;
import com.oplus.utrace.utils.SharedPreferencesUtil;
import com.oplus.utrace.utils.TraceUtil;
import com.oplus.utrace.utils.UtilsKt;
import java.util.Date;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class SdkConfig {
    private static final float DELAY_IF_LOCKED = 0.16666667f;
    public static final SdkConfig INSTANCE;
    private static final String KEY_SDK_CONFIG_DATA = "key_sdk_config_data";
    private static final String TAG = "UTrace.Sdk.SdkConfig";
    private static volatile SdkConfigData configData;
    private static ContentObserver coreObserver;
    private static final InterfaceC0206ge ioThread$delegate;
    private static ISdkConfigListener listener;

    static {
        SdkConfig sdkConfig = new SdkConfig();
        INSTANCE = sdkConfig;
        ioThread$delegate = a.b(new Function0<SafeHandlerThread>() { // from class: com.oplus.utrace.sdk.internal.SdkConfig$ioThread$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SafeHandlerThread invoke() {
                return TraceUtil.newHandlerThread$utrace_sdk_log_logRelease("UTrace.Sdk.IO");
            }
        });
        configData = sdkConfig.initFromSp();
        sdkConfig.observeCoreProvider(UTraceApp.mContext);
    }

    private SdkConfig() {
    }

    private final void configDataChanged() {
        Logs.INSTANCE.setDebuggable(configData.getLogsDebuggable());
        ISdkConfigListener iSdkConfigListener = listener;
        if (iSdkConfigListener != null) {
            iSdkConfigListener.onSdkConfigChange();
        }
    }

    public static /* synthetic */ void dispatch$default(SdkConfig sdkConfig, Bundle bundle, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        sdkConfig.dispatch(bundle, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean dispatchSdkConfig(Bundle bundle, String str) {
        SdkConfigData sdkConfigDataCreateFromBundle;
        SdkConfigData sdkConfigData = null;
        if (bundle != null) {
            if (bundle.isEmpty()) {
                bundle = null;
            }
            if (bundle != null) {
                if (bundle.containsKey(SdkConfigConst.KEY_IS_VALID) && !bundle.getBoolean(SdkConfigConst.KEY_IS_VALID, false)) {
                    bundle = null;
                }
                if (bundle != null && (sdkConfigDataCreateFromBundle = SdkConfigData.Companion.createFromBundle(bundle)) != null) {
                    INSTANCE.dispatchSdkConfig(sdkConfigDataCreateFromBundle, str, true);
                    sdkConfigData = sdkConfigDataCreateFromBundle;
                }
            }
        }
        return sdkConfigData != null;
    }

    public static /* synthetic */ boolean dispatchSdkConfig$default(SdkConfig sdkConfig, Bundle bundle, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return sdkConfig.dispatchSdkConfig(bundle, str);
    }

    public static /* synthetic */ void getConfigData$utrace_sdk_log_logRelease$annotations() {
    }

    private final SafeHandlerThread getIoThread() {
        return (SafeHandlerThread) ioThread$delegate.getValue();
    }

    private final SdkConfigData initFromSp() {
        SdkConfigData sdkConfigDataLoadFromSpImpl = loadFromSpImpl();
        if (sdkConfigDataLoadFromSpImpl != null) {
            Context context = UTraceApp.mContext;
            if (context == null || !UtilsKt.isCoreProcess(context)) {
                Logs.INSTANCE.setDebuggable(sdkConfigDataLoadFromSpImpl.getLogsDebuggable());
            }
        } else {
            sdkConfigDataLoadFromSpImpl = new SdkConfigData(false, null, null, false, null, null, null, 0L, 0L, 255, null);
        }
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.d(TAG, "initFromSp() result=" + sdkConfigDataLoadFromSpImpl + " expireTime=(" + new Date(sdkConfigDataLoadFromSpImpl.getExpireTime()) + ')');
        }
        return sdkConfigDataLoadFromSpImpl;
    }

    private final SdkConfigData loadFromSpImpl() {
        String string = SharedPreferencesUtil.getString(KEY_SDK_CONFIG_DATA);
        if (string != null) {
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            if (string != null) {
                return SdkConfigData.Companion.createFromJSONString(string);
            }
        }
        return null;
    }

    private final void observeCoreProvider(final Context context) {
        Object objA;
        Handler handler;
        if (context == null) {
            return;
        }
        Uri uriResolveCoreUri = Providers.INSTANCE.resolveCoreUri(context);
        if (uriResolveCoreUri == null) {
            Logs.INSTANCE.i(TAG, "observeCoreProvider() can't resolve core uri. context=" + context);
            return;
        }
        if (coreObserver == null) {
            SafeHandlerThread ioThread = getIoThread();
            if (ioThread == null || (handler = ioThread.getHandler()) == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            coreObserver = new ContentObserver(handler) { // from class: com.oplus.utrace.sdk.internal.SdkConfig.observeCoreProvider.2
                @Override // android.database.ContentObserver
                public void onChange(boolean z) {
                    Logs.INSTANCE.d(SdkConfig.TAG, "onChange() invoked");
                    SdkConfig sdkConfig = SdkConfig.INSTANCE;
                    sdkConfig.dispatchSdkConfig(sdkConfig.querySdkConfig(context), "onChange");
                }
            };
        }
        try {
            ContentResolver contentResolver = context.getContentResolver();
            ContentObserver contentObserver = coreObserver;
            if (contentObserver == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coreObserver");
                contentObserver = null;
            }
            contentResolver.registerContentObserver(uriResolveCoreUri, true, contentObserver);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.i(TAG, "observeCoreProvider() can't observe core provider. uri=" + uriResolveCoreUri + " exception=" + thA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle querySdkConfig(Context context) {
        Object objA;
        try {
            Bundle bundleCallCoreProvider$default = Providers.callCoreProvider$default(Providers.INSTANCE, context, SdkConfigConst.METHOD_QUERY_SDK_CONFIG, null, 4, null);
            Logs logs = Logs.INSTANCE;
            objA = bundleCallCoreProvider$default;
            if (logs.getDebuggable()) {
                StringBuilder sb = new StringBuilder("querySdkConfig() result=(");
                sb.append(bundleCallCoreProvider$default != null ? Integer.valueOf(bundleCallCoreProvider$default.size()) : null);
                sb.append(')');
                sb.append(bundleCallCoreProvider$default);
                logs.d(TAG, sb.toString());
                objA = bundleCallCoreProvider$default;
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w(TAG, "querySdkConfig() exception=" + thA.getMessage(), thA);
        }
        return (Bundle) (objA instanceof Result.Failure ? null : objA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SdkConfigData reloadFromSp() {
        SharedPreferencesUtil.reload();
        return loadFromSpImpl();
    }

    private final void unobserveCoreProvider(Context context) {
        Object objA;
        if (context == null) {
            return;
        }
        try {
            if (coreObserver == null) {
                return;
            }
            ContentResolver contentResolver = context.getContentResolver();
            ContentObserver contentObserver = coreObserver;
            if (contentObserver == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coreObserver");
                contentObserver = null;
            }
            contentResolver.unregisterContentObserver(contentObserver);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        if (Result.a(objA) != null) {
            Logs.INSTANCE.i(TAG, "unobserveCoreProvider");
        }
    }

    public final void dispatch(Bundle bundle, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder("dispatch() bundle=");
        sb.append(bundle != null ? Integer.valueOf(bundle.size()) : null);
        sb.append('|');
        sb.append(bundle);
        logs.d(TAG, sb.toString());
        dispatchSdkConfig(bundle, "dispatch/" + from);
    }

    public final SdkConfigData getConfigData$utrace_sdk_log_logRelease() {
        return configData;
    }

    public final SdkConfigData.HLogCtrl getHLogCtrl() {
        queryIfExpired();
        return configData.getHLogCtrl();
    }

    public final ISdkConfigListener getListener() {
        return listener;
    }

    public final void queryIfExpired() {
        final Context context = UTraceApp.mContext;
        if (context == null) {
            Logs.INSTANCE.d(TAG, "queryIfExpired() context==null ==> coreState=false");
        } else if (configData.isExpired()) {
            TraceUtil.runSafeThread$utrace_sdk_log_logRelease(new Function0<Unit>() { // from class: com.oplus.utrace.sdk.internal.SdkConfig.queryIfExpired.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    SdkConfig sdkConfig = SdkConfig.INSTANCE;
                    if (sdkConfig.getConfigData$utrace_sdk_log_logRelease().isExpired()) {
                        SdkConfigData sdkConfigDataReloadFromSp = sdkConfig.reloadFromSp();
                        if (sdkConfigDataReloadFromSp != null && !sdkConfigDataReloadFromSp.isExpired()) {
                            sdkConfig.dispatchSdkConfig(sdkConfigDataReloadFromSp, "queryIfExpired/reload", false);
                            return;
                        }
                        if (sdkConfig.dispatchSdkConfig(sdkConfig.querySdkConfig(context), "queryIfExpired/query")) {
                            return;
                        }
                        boolean zIsUserUnlocked = UtilsKt.isUserUnlocked();
                        sdkConfig.setConfigData$utrace_sdk_log_logRelease(SdkConfigData.copy$default(sdkConfig.getConfigData$utrace_sdk_log_logRelease(), false, null, null, false, null, null, null, 0L, SdkConfigData.Companion.expireTime(zIsUserUnlocked ? null : Float.valueOf(SdkConfig.DELAY_IF_LOCKED)), 255, null));
                        Logs.INSTANCE.i(SdkConfig.TAG, "queryIfExpired() unchanged configData=" + sdkConfig.getConfigData$utrace_sdk_log_logRelease() + " unlocked=" + zIsUserUnlocked + " expireTime=(" + new Date(sdkConfig.getConfigData$utrace_sdk_log_logRelease().getExpireTime()) + ')');
                    }
                }
            });
        }
    }

    public final void setConfigData$utrace_sdk_log_logRelease(SdkConfigData sdkConfigData) {
        Intrinsics.checkNotNullParameter(sdkConfigData, "<set-?>");
        configData = sdkConfigData;
    }

    public final void setListener(ISdkConfigListener iSdkConfigListener) {
        listener = iSdkConfigListener;
    }

    public final void uninit() {
        unobserveCoreProvider(UTraceApp.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatchSdkConfig(SdkConfigData sdkConfigData, String str, boolean z) {
        boolean zDiverse = sdkConfigData.diverse(configData);
        Logs logs = Logs.INSTANCE;
        StringBuilder sbN = AbstractC0517rj.n("dispatchSdkConfig() diverse=", zDiverse, " canSave=", z, " from=");
        sbN.append(str);
        sbN.append(" expireTime=(");
        sbN.append(new Date(sdkConfigData.getExpireTime()));
        sbN.append(") receive=");
        sbN.append(sdkConfigData);
        logs.i(TAG, sbN.toString());
        configData = sdkConfigData;
        if (z) {
            SharedPreferencesUtil.putString(KEY_SDK_CONFIG_DATA, sdkConfigData.toJSONString(), true);
        }
        configDataChanged();
    }
}
