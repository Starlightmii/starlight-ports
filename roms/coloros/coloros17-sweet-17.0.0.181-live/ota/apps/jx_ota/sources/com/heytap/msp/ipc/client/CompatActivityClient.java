package com.heytap.msp.ipc.client;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.heytap.msp.ipc.Constants;
import com.heytap.msp.ipc.annotation.IPCModule;
import com.heytap.msp.ipc.annotation.IPCType;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import com.heytap.msp.ipc.interceptor.ClientMethodInterceptor;
import com.heytap.msp.ipc.interceptor.InterceptResult;
import com.heytap.msp.ipc.interceptor.MethodInterceptorContext;
import com.heytap.msp.ipc.server.ServerFilter;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class CompatActivityClient extends IPCClient {
    private static final String TAG = "BaseActivityClient";
    int defaultRequestCode;
    int defaultTimeOut;
    final ReentrantLock lock;
    private String mTargetComponentClass;

    public CompatActivityClient(Context context, IPCModule iPCModule, Bundle bundle) {
        this(context, IPCModuleUtil.of(iPCModule), iPCModule.targetComponentClass(), bundle);
    }

    public void call(int i9, Object... objArr) throws IPCBridgeException {
        Object[] objArr2;
        Activity activity = null;
        Object[] objArr3 = null;
        if (objArr == null || objArr.length <= 0) {
            objArr2 = null;
        } else {
            Object obj = objArr[0];
            Activity activity2 = obj instanceof Activity ? (Activity) obj : null;
            if (objArr.length > 1) {
                objArr3 = new Object[objArr.length - 1];
                System.arraycopy(objArr, 1, objArr3, 0, objArr.length - 1);
            }
            objArr2 = objArr3;
            activity = activity2;
        }
        call(activity, getTargetComponentClass(), i9, objArr2);
    }

    public Bundle getData() {
        return this.mData;
    }

    @Override // com.heytap.msp.ipc.client.IPCClient
    public IPCType getIPCType() {
        return IPCType.ACTIVITY;
    }

    @Override // com.heytap.msp.ipc.client.IPCClient
    public String getModuleClass() {
        return this.mTargetComponentClass;
    }

    @Override // com.heytap.msp.ipc.client.IPCClient
    public String getTargetComponentClass() {
        return this.mTargetComponentClass;
    }

    public void setRequestCode(int i9) {
        this.defaultRequestCode = i9;
    }

    public void setServerFilter(ServerFilter serverFilter) {
        this.serverFilter = serverFilter;
    }

    public CompatActivityClient(Context context, List<TargetInfo> list, String str, Bundle bundle) {
        super(list);
        this.lock = new ReentrantLock(true);
        this.defaultTimeOut = 5000;
        this.defaultRequestCode = 65244;
        this.mContext = context;
        this.mData = bundle;
        this.mTargetComponentClass = str;
    }

    public void call(Activity activity, String str, int i9, Object... objArr) throws IPCBridgeException {
        TargetInfo targetInfo;
        TargetInfo targetInfoResolveAndroidComponent;
        MspIPCLog.d(TAG, "call --- activity:" + activity.getClass().getName() + ", targetClass:" + str + ", methodId:" + i9);
        if (BundleUtil.checkParams(objArr)) {
            MethodInterceptorContext methodInterceptorContextBuild = new MethodInterceptorContext.Builder().context(activity).callingPackage(activity.getPackageName()).inBundle(this.mData).targetClassName(str).methodId(i9).build();
            MspIPCLog.v(TAG, "call clientMethodInterceptors");
            for (ClientMethodInterceptor clientMethodInterceptor : this.clientMethodInterceptors) {
                InterceptResult interceptResultIntercept = clientMethodInterceptor.intercept(methodInterceptorContextBuild);
                MspIPCLog.v(TAG, "clientMethodInterceptor --- interceptor:" + clientMethodInterceptor.getClass().getName() + ", result:" + interceptResultIntercept.toString());
                if (interceptResultIntercept.isIntercepted()) {
                    throw new IPCBridgeException(interceptResultIntercept.getMessage(), interceptResultIntercept.getCode());
                }
            }
            try {
                if (!this.lock.tryLock() && !this.lock.tryLock(this.defaultTimeOut, TimeUnit.MILLISECONDS)) {
                    MspIPCLog.d(TAG, "lock fail");
                    targetInfoResolveAndroidComponent = null;
                } else {
                    targetInfoResolveAndroidComponent = resolveAndroidComponent(activity);
                    try {
                        this.lock.unlock();
                    } catch (InterruptedException e3) {
                        targetInfo = targetInfoResolveAndroidComponent;
                        e = e3;
                        MspIPCLog.e(TAG, "lock", e);
                        try {
                            this.lock.unlock();
                        } catch (Exception e10) {
                            MspIPCLog.e(TAG, "unlock", e10);
                        }
                        targetInfoResolveAndroidComponent = targetInfo;
                    }
                }
            } catch (InterruptedException e11) {
                e = e11;
                targetInfo = null;
            }
            if (targetInfoResolveAndroidComponent != null) {
                MspIPCLog.d(TAG, "use package:" + targetInfoResolveAndroidComponent);
                Bundle bundleEncodeParams = BundleUtil.encodeParams(str, null, i9, objArr);
                Bundle bundle = this.mData;
                if (bundle != null) {
                    bundleEncodeParams.putBundle("extras", bundle);
                }
                MspIPCLog.i(Constants.TAG_COMPONENT, "activity start src = " + activity.getPackageName() + " , dst = " + targetInfoResolveAndroidComponent.packageName + ", cmp = " + getTargetComponentClass() + ", act = " + targetInfoResolveAndroidComponent.action);
                activity.startActivityForResult(getActivityIntent(targetInfoResolveAndroidComponent.packageName, getTargetComponentClass(), targetInfoResolveAndroidComponent.action, bundleEncodeParams), this.defaultRequestCode);
                return;
            }
            throw new IPCBridgeException("No target found", 101001);
        }
        throw new IPCBridgeException("Invalid params", 101006);
    }
}
