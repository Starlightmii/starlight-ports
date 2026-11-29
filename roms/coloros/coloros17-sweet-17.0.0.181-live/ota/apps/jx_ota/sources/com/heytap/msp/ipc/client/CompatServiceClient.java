package com.heytap.msp.ipc.client;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcelable;
import android.os.RemoteException;
import com.heytap.msp.ipc.annotation.IPCModule;
import com.heytap.msp.ipc.annotation.IPCType;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import com.heytap.msp.ipc.interceptor.ClientMethodInterceptor;
import com.heytap.msp.ipc.interceptor.InterceptResult;
import com.heytap.msp.ipc.interceptor.MethodInterceptorContext;
import com.heytap.msp.ipc.server.ServerFilter;
import com.opos.process.bridge.IBridgeInterface;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class CompatServiceClient extends BaseServiceOrProviderClient {
    private static final String TAG = "BaseServiceClient";
    protected IBinder baseBinder;
    private final ServiceListener binderListener;
    protected TargetInfo connectTarget;
    private ServiceListener serviceListener;

    public interface ServiceListener {
        void onServiceConnected(ComponentName componentName);

        void onServiceDisconnected(ComponentName componentName);
    }

    public CompatServiceClient(Context context, IPCModule iPCModule, Parcelable parcelable, Bundle bundle) {
        this(context, IPCModuleUtil.of(iPCModule), iPCModule.targetComponentClass(), iPCModule.targetModuleClass(), parcelable, bundle);
    }

    private Bundle callFromRemote(MethodInterceptorContext methodInterceptorContext, Object[] objArr) throws IPCBridgeException {
        IBinder iBinder = this.baseBinder;
        if (iBinder == null) {
            MspIPCLog.e(TAG, "baseBinder is NULL");
            return BundleUtil.makeBundle(101005, "connect error");
        }
        IBridgeInterface iBridgeInterfaceAsInterface = IBridgeInterface.Stub.asInterface(iBinder);
        Bundle bundleEncodeParams = BundleUtil.encodeParams(methodInterceptorContext.getTargetClassName(), methodInterceptorContext.getTargetIdentify(), methodInterceptorContext.getMethodId(), objArr);
        Bundle bundle = this.mData;
        if (bundle != null) {
            bundleEncodeParams.putBundle("extras", bundle);
        }
        try {
            MspIPCLog.v(TAG, "bundle:" + bundleEncodeParams);
            return iBridgeInterfaceAsInterface.executeSync(bundleEncodeParams);
        } catch (RemoteException e3) {
            MspIPCLog.e(TAG, "executeSync", e3);
            throw new IPCBridgeException(e3, 101007);
        }
    }

    private void getBinder(Context context, TargetInfo targetInfo) throws IPCBridgeException {
        if (this.baseBinder != null) {
            MspIPCLog.d(TAG, "get Binder");
            return;
        }
        MspIPCLog.d(TAG, "use package:" + targetInfo);
        this.baseBinder = BinderManager.getInstance().getBinderSync(context, getServiceIntent(targetInfo.packageName, getTargetComponentClass(), targetInfo.action, this.mData), this.defaultTimeOut, this.binderListener);
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public /* bridge */ /* synthetic */ void addClientMethodInterceptor(ClientMethodInterceptor clientMethodInterceptor) {
        super.addClientMethodInterceptor(clientMethodInterceptor);
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public /* bridge */ /* synthetic */ Object call(int i9, Object[] objArr) throws IPCBridgeException {
        return super.call(i9, objArr);
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public Object callForResult(Context context, String str, Parcelable parcelable, int i9, Object... objArr) throws IPCBridgeException {
        MspIPCLog.d(TAG, "callForResult method call");
        return super.callForResult(context, str, parcelable, i9, objArr);
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public Bundle callRemote(Context context, String str, Parcelable parcelable, int i9, Object... objArr) throws IPCBridgeException {
        MspIPCLog.d(TAG, "callRemote");
        if (!BundleUtil.checkParams(objArr)) {
            return BundleUtil.makeBundle(101006, "Invalid params");
        }
        MethodInterceptorContext methodInterceptorContextBuild = new MethodInterceptorContext.Builder().context(context).callingPackage(context.getPackageName()).inBundle(this.mData).targetClassName(str).targetIdentify(parcelable).methodId(i9).build();
        MspIPCLog.v(TAG, "call clientMethodInterceptors");
        for (ClientMethodInterceptor clientMethodInterceptor : this.clientMethodInterceptors) {
            InterceptResult interceptResultIntercept = clientMethodInterceptor.intercept(methodInterceptorContextBuild);
            MspIPCLog.v(TAG, "clientMethodInterceptor --- interceptor:" + clientMethodInterceptor.getClass().getName() + ", result:" + interceptResultIntercept.toString());
            if (interceptResultIntercept.isIntercepted()) {
                throw new IPCBridgeException(interceptResultIntercept.getMessage(), interceptResultIntercept.getCode());
            }
        }
        if (this.baseBinder == null) {
            if (this.connectTarget == null) {
                try {
                    MspIPCLog.d(TAG, "try to lock");
                    if (this.lock.tryLock() || this.lock.tryLock(this.defaultTimeOut, TimeUnit.MILLISECONDS)) {
                        this.connectTarget = resolveAndroidComponent(context);
                        this.lock.unlock();
                    } else {
                        MspIPCLog.d(TAG, "lock fail");
                    }
                } catch (InterruptedException e3) {
                    MspIPCLog.e(TAG, "lock", e3);
                    try {
                        this.lock.unlock();
                    } catch (Exception e10) {
                        MspIPCLog.e(TAG, "unlock", e10);
                    }
                }
                if (this.connectTarget == null) {
                    throw new IPCBridgeException("No target found for all targets", 101001);
                }
                MspIPCLog.d(TAG, "getBinder");
            } else {
                MspIPCLog.d(TAG, "getBinder use exist package & action");
            }
            getBinder(context, this.connectTarget);
        }
        return callFromRemote(methodInterceptorContextBuild, objArr);
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public void checkMainThread() throws IPCBridgeException {
        MspIPCLog.d(TAG, "ServiceClient checkMainThread");
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IPCBridgeException("MainThread call not allowed", 101000);
        }
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public /* bridge */ /* synthetic */ void checkNullResultType(Object obj, Class cls) throws IPCBridgeException {
        super.checkNullResultType(obj, cls);
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public /* bridge */ /* synthetic */ void clearClientMethodInterceptor() {
        super.clearClientMethodInterceptor();
    }

    public final void destroyClient() {
        BinderManager.getInstance().freeBinder(this.mContext, getServiceIntent(this.connectTarget.packageName, getTargetComponentClass(), this.connectTarget.getAction(), this.mData), this.binderListener);
        this.serviceListener = null;
        this.baseBinder = null;
        this.connectTarget = null;
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public /* bridge */ /* synthetic */ Bundle getData() {
        return super.getData();
    }

    @Override // com.heytap.msp.ipc.client.IPCClient
    public IPCType getIPCType() {
        return IPCType.SERVICE;
    }

    public void preLink() throws IPCBridgeException {
        if (this.baseBinder != null) {
            return;
        }
        TargetInfo targetInfoResolveAndroidComponent = this.connectTarget;
        if (!(targetInfoResolveAndroidComponent == null && (targetInfoResolveAndroidComponent = resolveAndroidComponent(this.mContext)) == null) && this.baseBinder == null) {
            MspIPCLog.d(TAG, "preLink package:" + targetInfoResolveAndroidComponent);
            BinderManager.getInstance().getBinderAsync(this.mContext, getServiceIntent(targetInfoResolveAndroidComponent.packageName, getTargetComponentClass(), targetInfoResolveAndroidComponent.action, this.mData), this.serviceListener);
        }
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public /* bridge */ /* synthetic */ boolean removeClientMethodInterceptor(ClientMethodInterceptor clientMethodInterceptor) {
        return super.removeClientMethodInterceptor(clientMethodInterceptor);
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public /* bridge */ /* synthetic */ void setDefaultTimeOut(int i9) {
        super.setDefaultTimeOut(i9);
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public /* bridge */ /* synthetic */ void setServerFilter(ServerFilter serverFilter) {
        super.setServerFilter(serverFilter);
    }

    public void setServiceListener(ServiceListener serviceListener) {
        this.serviceListener = serviceListener;
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public void call(Context context, String str, Parcelable parcelable, int i9, Object... objArr) throws IPCBridgeException {
        MspIPCLog.d(TAG, "call method call");
        super.call(context, str, parcelable, i9, objArr);
    }

    public CompatServiceClient(Context context, List<TargetInfo> list, String str, String str2, Parcelable parcelable, Bundle bundle) {
        super(list, str, str2, parcelable, bundle);
        this.serviceListener = null;
        this.binderListener = new ServiceListener() { // from class: com.heytap.msp.ipc.client.CompatServiceClient.1
            @Override // com.heytap.msp.ipc.client.CompatServiceClient.ServiceListener
            public void onServiceConnected(ComponentName componentName) {
                MspIPCLog.d(CompatServiceClient.TAG, "onServiceConnected:" + componentName);
                if (CompatServiceClient.this.serviceListener != null) {
                    CompatServiceClient.this.serviceListener.onServiceConnected(componentName);
                }
            }

            @Override // com.heytap.msp.ipc.client.CompatServiceClient.ServiceListener
            public void onServiceDisconnected(ComponentName componentName) {
                MspIPCLog.d(CompatServiceClient.TAG, "onServiceDisconnected:" + componentName);
                MspIPCLog.d(CompatServiceClient.TAG, "reset baseBinder to null");
                CompatServiceClient compatServiceClient = CompatServiceClient.this;
                compatServiceClient.baseBinder = null;
                if (compatServiceClient.serviceListener != null) {
                    CompatServiceClient.this.serviceListener.onServiceDisconnected(componentName);
                }
                CompatServiceClient.this.connectTarget = null;
            }
        };
        this.mContext = context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }
}
