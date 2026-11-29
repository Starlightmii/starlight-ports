package com.heytap.mspsdk.core;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.msp.IMspCallback;
import com.heytap.msp.IMspCoreBinder;
import com.heytap.msp.MspResponse;
import com.heytap.msp.ipc.annotation.IPCModule;
import com.heytap.msp.ipc.client.CompatProviderClient;
import com.heytap.mspsdk.common.ActivityLifeCallBack;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.heytap.mspsdk.guide.OnDownloadInstallListener;
import com.heytap.mspsdk.listener.OnResultListener;
import com.heytap.mspsdk.listener.Result;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.mspsdk.proxy.IPCPackageModifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class SdkRunTime {
    private static final String TAG = "SdkRunTime";
    private static Context sContext;
    private static AtomicBoolean sInitialized = new AtomicBoolean(false);
    private volatile IMspCoreBinder mCoreBinder;
    private IBinder.DeathRecipient mDeathRecipient;
    private volatile OnDownloadInstallListener mDownloadInstallListener;

    public static class SdkRunTimeHolder {
        private static final SdkRunTime INSTANCE = new SdkRunTime();

        private SdkRunTimeHolder() {
        }
    }

    private void destroy() {
        sInitialized.set(false);
    }

    public static SdkRunTime getInstance() {
        return SdkRunTimeHolder.INSTANCE;
    }

    private synchronized IMspCoreBinder getMspCoreBinderByProvider(ArrayList<String> arrayList) {
        try {
            IPCModule iPCModule = (IPCModule) IMspCoreModule.class.getAnnotation(IPCModule.class);
            if (iPCModule == null) {
                return null;
            }
            MspCoreState mspCoreStateOf = MspCoreState.of(getContext());
            CompatProviderClient compatProviderClient = new CompatProviderClient(getContext(), iPCModule, null, new Bundle());
            compatProviderClient.setTargetModifier(new IPCPackageModifier(mspCoreStateOf));
            Object objCall = compatProviderClient.call(0, new Object[0]);
            if (objCall instanceof IBinder) {
                MspLog.iIgnore(TAG, "start connect");
                IMspCoreBinder iMspCoreBinderAsInterface = IMspCoreBinder.Stub.asInterface((IBinder) objCall);
                setCoreBinderIfAbsent(iMspCoreBinderAsInterface);
                iMspCoreBinderAsInterface.call("getMspCoreBinder", null, null);
                MspLog.iIgnore(TAG, "connect success by provider");
                return iMspCoreBinderAsInterface;
            }
        } catch (Exception e3) {
            if (arrayList != null) {
                arrayList.add(e3.getMessage());
            }
            e3.printStackTrace();
            MspLog.w(TAG, e3);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        MspLog.iIgnore(TAG, "binderDied");
        this.mCoreBinder = null;
        RelativeConnect.onCoreBinderDied();
    }

    public Context getContext() {
        return sContext;
    }

    public synchronized IMspCoreBinder getCoreBinder() {
        return this.mCoreBinder;
    }

    public void getKitVersion(Context context, String str, final OnResultListener onResultListener) {
        if (!isSupportKitIntentService(context, Constants.MSP_CORE_KIT_INFO_SERVICE_COMPONENT)) {
            MspLog.e(TAG, "getKitVersion: not support kit info service");
            if (onResultListener != null) {
                Result result = new Result();
                result.setCode(MspSdkCode.CODE_NOT_SUPPORT_KITINFP_SERVICE);
                result.setMessage(MspSdkCode.MSP_NOT_SUPPORT_KITINFP_SERVICE);
                onResultListener.onResult(result);
                return;
            }
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString(Constants.BUNDLE_KEY_MSP_SDK_KIT_NAME, str);
            this.mCoreBinder.exec("get_kit_version", bundle, new IMspCallback.Stub() { // from class: com.heytap.mspsdk.core.SdkRunTime.1
                @Override // com.heytap.msp.IMspCallback
                public void callback(MspResponse mspResponse) throws RemoteException {
                    Result result2 = new Result();
                    result2.setCode(mspResponse.getCode());
                    result2.setMessage(mspResponse.getMessage());
                    if (mspResponse.getData() != null) {
                        result2.setItem((HashMap) mspResponse.getData().getSerializable("result_map"));
                    }
                    OnResultListener onResultListener2 = onResultListener;
                    if (onResultListener2 != null) {
                        onResultListener2.onResult(result2);
                    }
                }
            });
        } catch (Exception e3) {
            MspLog.e(TAG, "getKitVersion: " + e3.getMessage());
            if (onResultListener != null) {
                Result result2 = new Result();
                result2.setCode(MspSdkCode.CODE_METHOD_CALL_EXCEPTION);
                result2.setMessage(e3.getMessage());
                onResultListener.onResult(result2);
            }
        }
    }

    public OnDownloadInstallListener getOnDownloadInstallListener() {
        return this.mDownloadInstallListener;
    }

    public void init(Context context) {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        sContext = context;
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(ActivityLifeCallBack.getInstance());
        } else {
            MspLog.e(TAG, "context is not Application");
        }
        sInitialized.set(true);
    }

    public boolean isCoreBinderExist() {
        return this.mCoreBinder != null;
    }

    public synchronized boolean isIpcEnabledAndGet(ArrayList<String> arrayList) {
        if (this.mCoreBinder == null || !this.mCoreBinder.asBinder().pingBinder()) {
            return getMspCoreBinderByProvider(arrayList) != null;
        }
        MspLog.iIgnore(TAG, "ping OK");
        return true;
    }

    public boolean isSupportKitIntentService(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.htms", str));
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        return listQueryIntentServices != null && listQueryIntentServices.size() > 0;
    }

    public void removeOnDownloadInstallListener() {
        this.mDownloadInstallListener = null;
    }

    public synchronized void setCoreBinderIfAbsent(IMspCoreBinder iMspCoreBinder) {
        if (this.mCoreBinder == null) {
            this.mCoreBinder = iMspCoreBinder;
            try {
                this.mCoreBinder.asBinder().linkToDeath(this.mDeathRecipient, 0);
            } catch (RemoteException e3) {
                e3.printStackTrace();
            }
        }
    }

    public void setOnDownloadInstallListener(OnDownloadInstallListener onDownloadInstallListener) {
        if (!sInitialized.get()) {
            throw new RuntimeException("MspSdk.init() must be invoked at first!");
        }
        this.mDownloadInstallListener = onDownloadInstallListener;
    }

    private SdkRunTime() {
        this.mCoreBinder = null;
        this.mDownloadInstallListener = null;
        this.mDeathRecipient = new b(this, 0);
    }
}
