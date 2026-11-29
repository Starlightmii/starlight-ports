package com.heytap.msp.ipc.client;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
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

/* JADX INFO: loaded from: classes.dex */
public class CompatProviderClient extends BaseServiceOrProviderClient {
    private static final String TAG = "BaseProviderClient";

    public CompatProviderClient(Context context, IPCModule iPCModule, Parcelable parcelable, Bundle bundle) {
        this(context, IPCModuleUtil.of(iPCModule), iPCModule.targetComponentClass(), iPCModule.targetModuleClass(), parcelable, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0085 A[EXC_TOP_SPLITTER, PHI: r1 r5
      0x0085: PHI (r1v10 ??) = (r1v9 ??), (r1v12 ??) binds: [B:22:0x0094, B:14:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r5v9 android.os.Bundle) = (r5v8 android.os.Bundle), (r5v13 android.os.Bundle) binds: [B:22:0x0094, B:14:0x0083] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r1v12, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.content.ContentProviderClient] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    private Bundle callFromRemote(MethodInterceptorContext methodInterceptorContext, TargetInfo targetInfo, Object[] objArr) throws Throwable {
        ?? r1;
        Throwable th;
        MspIPCLog.d(TAG, "multi process --- call remote");
        Bundle bundleEncodeParams = BundleUtil.encodeParams(methodInterceptorContext.getTargetClassName(), methodInterceptorContext.getTargetIdentify(), methodInterceptorContext.getMethodId(), objArr);
        Bundle bundle = this.mData;
        if (bundle != null) {
            bundleEncodeParams.putBundle("extras", bundle);
        }
        StringBuilder sb2 = new StringBuilder("auth:");
        sb2.append(targetInfo.authority);
        ?? AcquireUnstableContentProviderClient = ",bundle:";
        sb2.append(",bundle:");
        sb2.append(bundleEncodeParams);
        MspIPCLog.d(TAG, sb2.toString());
        Bundle bundleCall = null;
        try {
            try {
                Context context = methodInterceptorContext.getContext();
                AcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(targetInfo.authority);
                try {
                    if (AcquireUnstableContentProviderClient == 0) {
                        bundleCall = BundleUtil.makeBundle(101010, "acquireUnstableContentProviderClient error");
                    } else {
                        MspIPCLog.i(Constants.TAG_COMPONENT, "provider call, src = " + context.getPackageName() + " dst = auth:" + targetInfo.authority);
                        bundleCall = AcquireUnstableContentProviderClient.call("dispatch", "", bundleEncodeParams);
                    }
                    if (AcquireUnstableContentProviderClient != 0) {
                        try {
                            AcquireUnstableContentProviderClient.release();
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    AcquireUnstableContentProviderClient = AcquireUnstableContentProviderClient;
                    MspIPCLog.e(TAG, "resolve error", e);
                    if (AcquireUnstableContentProviderClient != 0) {
                        AcquireUnstableContentProviderClient.release();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = AcquireUnstableContentProviderClient;
                if (r1 != 0) {
                    try {
                        r1.release();
                    } catch (Throwable unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            AcquireUnstableContentProviderClient = 0;
        } catch (Throwable th3) {
            r1 = 0;
            th = th3;
            if (r1 != 0) {
                r1.release();
            }
            throw th;
        }
        return bundleCall;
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
        TargetInfo targetInfoResolveAndroidComponent = null;
        try {
            if (this.lock.tryLock() || this.lock.tryLock(this.defaultTimeOut, TimeUnit.MILLISECONDS)) {
                targetInfoResolveAndroidComponent = resolveAndroidComponent(context);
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
        if (targetInfoResolveAndroidComponent != null) {
            return callFromRemote(methodInterceptorContextBuild, targetInfoResolveAndroidComponent, objArr);
        }
        throw new IPCBridgeException("No target found for all authority", 101001);
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public void checkMainThread() throws IPCBridgeException {
        MspIPCLog.d(TAG, "ProviderClient checkMainThread");
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public /* bridge */ /* synthetic */ void checkNullResultType(Object obj, Class cls) throws IPCBridgeException {
        super.checkNullResultType(obj, cls);
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public /* bridge */ /* synthetic */ void clearClientMethodInterceptor() {
        super.clearClientMethodInterceptor();
    }

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public /* bridge */ /* synthetic */ Bundle getData() {
        return super.getData();
    }

    @Override // com.heytap.msp.ipc.client.IPCClient
    public IPCType getIPCType() {
        return IPCType.PROVIDER;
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

    @Override // com.heytap.msp.ipc.client.BaseServiceOrProviderClient
    public void call(Context context, String str, Parcelable parcelable, int i9, Object... objArr) throws IPCBridgeException {
        MspIPCLog.d(TAG, "call method call");
        super.call(context, str, parcelable, i9, objArr);
    }

    public CompatProviderClient(Context context, List<TargetInfo> list, String str, String str2, Parcelable parcelable, Bundle bundle) {
        super(list, str, str2, parcelable, bundle);
        this.mContext = context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }
}
