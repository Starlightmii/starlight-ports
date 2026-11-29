package com.heytap.mspsdk;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.view.z;
import com.heytap.msp.ipc.Constants;
import com.heytap.msp.ipc.client.MspIPCLog;
import com.heytap.mspsdk.core.SdkRunTime;
import com.heytap.mspsdk.core.crash.AppCrashManager;
import com.heytap.mspsdk.core.crash.MspCrashListener;
import com.heytap.mspsdk.event.EventListenerFactory;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.guide.OnDownloadInstallListener;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.mspsdk.proxy.ApiProxy;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class MspSdk {
    private static final String TAG = "MspSdk";
    private static final AtomicBoolean sInitialized = new AtomicBoolean(false);

    public static void addMspProcessCrashListener(Context context, String str, MspCrashListener mspCrashListener) {
        try {
            MspLog.d(TAG, "addMspProcessCrashListener:" + str);
            if (context != null && context.getApplicationContext() != null) {
                String strResetMspCorePkgName = AppCrashManager.resetMspCorePkgName(context, str);
                AppCrashManager.getInstance().registerCrashReceiver(context);
                AppCrashManager.getInstance().addMspProcessCrashListener(context, strResetMspCorePkgName, mspCrashListener);
            }
        } catch (Exception e3) {
            MspLog.e(TAG, e3);
        }
    }

    public static <T, R extends T> T apiProxy(R r6) throws MspSdkException {
        return (T) apiProxy(r6, (EventListenerFactory) null);
    }

    public static synchronized void init(Context context) {
        AtomicBoolean atomicBoolean = sInitialized;
        if (atomicBoolean.get()) {
            MspLog.iIgnore(TAG, "Sdk has initialized! version:2.0.1.13");
            return;
        }
        MspLog.iIgnore(TAG, "Sdk init start");
        SdkRunTime.getInstance().init(context);
        atomicBoolean.set(true);
        MspLog.iIgnore(TAG, "Sdk init finish, version:2.0.1.13");
        MspIPCLog.setLog(new z(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$init$0(int i9, String str, String str2) {
        if (Constants.TAG_COMPONENT.equals(str)) {
            MspLog.i(str, str2);
        }
        return i9;
    }

    public static boolean preConnectToMspCore() {
        return SdkRunTime.getInstance().isIpcEnabledAndGet(null);
    }

    public static void removeOnDownloadInstallListener() {
        SdkRunTime.getInstance().removeOnDownloadInstallListener();
    }

    public static void setOnDownloadInstallListener(OnDownloadInstallListener onDownloadInstallListener) {
        SdkRunTime.getInstance().setOnDownloadInstallListener(onDownloadInstallListener);
    }

    public static void unbind(Object obj) {
        ApiProxy.getInstance().shutdown(obj);
    }

    public static <T, R extends T> T apiProxy(R r6, EventListenerFactory eventListenerFactory) throws MspSdkException {
        return (T) ApiProxy.getInstance().getProxyer(r6, eventListenerFactory);
    }

    public static <T> T apiProxy(Class<T> cls, Bundle bundle) throws MspSdkException {
        return (T) ApiProxy.getInstance().getProxyer(cls, null, bundle);
    }

    public static <T> T apiProxy(Class<T> cls, Parcelable parcelable, Bundle bundle) throws MspSdkException {
        return (T) ApiProxy.getInstance().getProxyer(cls, parcelable, bundle);
    }
}
