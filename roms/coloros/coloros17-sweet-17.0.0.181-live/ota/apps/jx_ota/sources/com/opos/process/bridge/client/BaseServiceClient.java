package com.opos.process.bridge.client;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.view.e;
import com.heytap.msp.ipc.Constants;
import com.opos.process.bridge.IBridgeInterface;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.BridgeDispatchException;
import com.opos.process.bridge.provider.BridgeExecuteException;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import com.opos.process.bridge.provider.StringUtil;
import com.opos.process.bridge.provider.ThreadLocalUtil;
import fe.a;
import ge.b;
import ge.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class BaseServiceClient extends BaseClient {
    private static final String TAG = "BaseServiceClient";
    protected IBinder baseBinder;
    private ServiceListener binderListener;
    protected String[] defaultActions;
    protected String mAction;
    protected List<String> mActions;
    protected AtomicInteger mMultiProcess;
    protected String mPackage;
    private ServiceListener serviceListener;

    public interface ServiceListener {
        void onServiceConnected(ComponentName componentName);

        void onServiceDisconnected(ComponentName componentName);
    }

    public BaseServiceClient(Context context, IBridgeTargetIdentify iBridgeTargetIdentify) {
        this(context, iBridgeTargetIdentify, null);
    }

    private Bundle callFromRemote(b bVar, Object[] objArr) throws BridgeExecuteException {
        IBinder iBinder = this.baseBinder;
        if (iBinder == null) {
            ProcessBridgeLog.e(TAG, "baseBinder is NULL");
            return BundleUtil.makeBundle(101005, "connect error");
        }
        IBridgeInterface iBridgeInterfaceAsInterface = IBridgeInterface.Stub.asInterface(iBinder);
        Bundle bundleEncodeParams = BundleUtil.encodeParams(bVar.c, bVar.d, bVar.f9230e, objArr);
        Bundle bundle = this.mData;
        if (bundle != null) {
            bundleEncodeParams.putBundle("extras", bundle);
        }
        try {
            ProcessBridgeLog.v(TAG, "bundle:" + bundleEncodeParams);
            return iBridgeInterfaceAsInterface.executeSync(bundleEncodeParams);
        } catch (RemoteException e3) {
            ProcessBridgeLog.e(TAG, "executeSync", e3);
            throw new BridgeExecuteException(e3, 101007);
        }
    }

    private Bundle callInSameProcess(b bVar, Object[] objArr) {
        ProcessBridgeLog.d(TAG, "same process --- call direct dispatch");
        HashMap map = new HashMap();
        Context context = bVar.f9228a;
        ProcessBridgeLog.v(TAG, "call serverInterceptors");
        he.b bVar2 = he.b.f9711g;
        bVar2.getClass();
        ProcessBridgeLog.d("ProcessBridgeServer", "getServerInterceptors:");
        Iterator it = bVar2.f9713b.iterator();
        if (it.hasNext()) {
            throw e.e(it);
        }
        ProcessBridgeLog.v(TAG, "ServerInterceptor savedMap:" + map);
        ProcessBridgeLog.v(TAG, "call serverMethodInterceptors");
        ProcessBridgeLog.d("ProcessBridgeServer", "getServerMethodInterceptors:");
        Iterator it2 = bVar2.c.iterator();
        if (it2.hasNext()) {
            throw e.e(it2);
        }
        ProcessBridgeLog.d(TAG, "save map and call Dispatch");
        ThreadLocalUtil.put(map);
        Bundle bundleD = a.f8937a.d(bVar.f9228a, bVar.f9229b, bVar.c, bVar.d, bVar.f9230e, objArr);
        ThreadLocalUtil.remove((Set<String>) map.keySet());
        return bundleD;
    }

    private void getBinder(Context context) throws BridgeExecuteException {
        if (this.baseBinder != null) {
            ProcessBridgeLog.d(TAG, "get Binder");
            return;
        }
        ProcessBridgeLog.d(TAG, "use package:" + this.mPackage + ", action:" + this.mAction);
        this.baseBinder = BinderManager.getInstance().getBinderSync(context, getServiceIntent(this.mPackage, getTargetClass(), this.mAction, this.mData), this.defaultTimeOut, this.binderListener);
    }

    private void getPackageAndAction(Context context) throws BridgeExecuteException {
        if (this.mAction == null || this.mPackage == null) {
            PackageManager packageManager = this.mContext.getPackageManager();
            this.mActions.clear();
            this.mTargets.clear();
            String[] strArr = this.defaultActions;
            if (strArr != null) {
                this.mActions.addAll(Arrays.asList(strArr));
            }
            ProcessBridgeLog.v(TAG, "query actions:" + StringUtil.listToString(this.mActions));
            for (String strReplace : this.mActions) {
                if (!TextUtils.isEmpty(strReplace)) {
                    if (strReplace.contains(Constants.APPLICATION_ID)) {
                        strReplace = strReplace.replace(Constants.APPLICATION_ID, context.getPackageName());
                    }
                    for (ResolveInfo resolveInfo : packageManager.queryIntentServices(getServiceIntent(this.mPackage, getTargetClass(), strReplace, null), 128)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        if (serviceInfo != null && !TextUtils.isEmpty(serviceInfo.packageName)) {
                            List<TargetInfo> list = this.mTargets;
                            ServiceInfo serviceInfo2 = resolveInfo.serviceInfo;
                            list.add(TargetInfo.targetInfoAction(serviceInfo2.packageName, strReplace, serviceInfo2.name));
                        }
                    }
                }
            }
            ProcessBridgeLog.v(TAG, "get targets:" + StringUtil.listToString(this.mTargets));
            if (this.mTargets.size() < 1) {
                ProcessBridgeLog.e(TAG, "No target found for all actions");
                throw new BridgeExecuteException("No target found for all actions", 101001);
            }
            this.mPackage = this.mTargets.get(0).packageName;
            this.mAction = this.mTargets.get(0).action;
            ProcessBridgeLog.v(TAG, "select first package:" + this.mPackage + ", action:" + this.mAction);
        }
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void addClientMethodInterceptor(ge.a aVar) {
        super.addClientMethodInterceptor(aVar);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public void call(Context context, String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i9, Object... objArr) throws BridgeExecuteException, BridgeDispatchException {
        ProcessBridgeLog.d(TAG, "call method call");
        super.call(context, str, iBridgeTargetIdentify, i9, objArr);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public Object callForResult(Context context, String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i9, Object... objArr) throws BridgeExecuteException, BridgeDispatchException {
        ProcessBridgeLog.d(TAG, "callForResult method call");
        return super.callForResult(context, str, iBridgeTargetIdentify, i9, objArr);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public Bundle callRemote(Context context, String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i9, Object... objArr) throws BridgeExecuteException, BridgeDispatchException {
        ProcessBridgeLog.d(TAG, "callRemote");
        if (!BundleUtil.checkParams(objArr)) {
            return BundleUtil.makeBundle(101006, "Invalid params");
        }
        String packageName = context.getPackageName();
        b bVar = new b();
        bVar.f9228a = context;
        bVar.f9229b = packageName;
        bVar.c = str;
        bVar.d = iBridgeTargetIdentify;
        bVar.f9230e = i9;
        ProcessBridgeLog.v(TAG, "call clientMethodInterceptors");
        Iterator<ge.a> it = this.clientMethodInterceptors.iterator();
        if (it.hasNext()) {
            e.y(it.next());
            throw null;
        }
        if (this.baseBinder == null) {
            if (this.mAction == null || this.mPackage == null) {
                try {
                    ProcessBridgeLog.d(TAG, "try to lock");
                    if (this.lock.tryLock() || this.lock.tryLock(this.defaultTimeOut, TimeUnit.MILLISECONDS)) {
                        getPackageAndAction(context);
                        this.lock.unlock();
                    } else {
                        ProcessBridgeLog.d(TAG, "lock fail");
                    }
                } catch (InterruptedException e3) {
                    ProcessBridgeLog.e(TAG, "lock", e3);
                    try {
                        this.lock.unlock();
                    } catch (Exception e10) {
                        ProcessBridgeLog.e(TAG, "unlock", e10);
                    }
                }
                if (checkMultiProcess(context)) {
                    ProcessBridgeLog.d(TAG, "getBinder");
                    getBinder(context);
                }
            } else if (checkMultiProcess(context)) {
                ProcessBridgeLog.d(TAG, "getBinder use exist package & action");
                getBinder(context);
            }
        }
        int i10 = this.mMultiProcess.get();
        if (i10 > 0) {
            return callFromRemote(bVar, objArr);
        }
        if (i10 == 0) {
            return callInSameProcess(bVar, objArr);
        }
        throw new BridgeExecuteException("not init", -1);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public void checkMainThread() throws BridgeExecuteException {
        ProcessBridgeLog.d(TAG, "ServiceClient checkMainThread");
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new BridgeExecuteException("MainThread call not allowed", 101000);
        }
    }

    public boolean checkMultiProcess(Context context) {
        ProcessBridgeLog.d(TAG, "checkMultiProcess");
        int i9 = this.mMultiProcess.get();
        if (i9 >= 0) {
            return i9 == 1;
        }
        try {
            String myProcessName = ProcessUtil.getMyProcessName(context.getApplicationContext());
            ResolveInfo resolveInfoResolveService = context.getApplicationContext().getPackageManager().resolveService(getServiceIntent(this.mPackage, getTargetClass(), this.mAction, null), 128);
            if (resolveInfoResolveService != null && !TextUtils.isEmpty(resolveInfoResolveService.serviceInfo.processName) && resolveInfoResolveService.serviceInfo.processName.equals(myProcessName)) {
                this.mMultiProcess.compareAndSet(-1, 0);
                return false;
            }
        } catch (Exception unused) {
        }
        this.mMultiProcess.compareAndSet(-1, 1);
        return true;
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void checkNullResultType(Object obj, Class cls) throws BridgeExecuteException {
        super.checkNullResultType(obj, cls);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void clearClientMethodInterceptor() {
        super.clearClientMethodInterceptor();
    }

    public final void destroyClient() {
        this.serviceListener = null;
        this.baseBinder = null;
        BinderManager.getInstance().freeBinder(this.mContext, getServiceIntent(this.mPackage, getTargetClass(), this.mAction, this.mData), this.binderListener);
        this.mTargets.clear();
        this.mPackage = "";
        this.mAction = "";
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ Bundle getData() {
        return super.getData();
    }

    public Intent getServiceIntent(String str, String str2, String str3, Bundle bundle) {
        StringBuilder sbL = dc.a.l("getServiceIntent --- packageName:", str, ", targetClass:", str2, ", action");
        sbL.append(str3);
        sbL.append(", bundle:");
        sbL.append(bundle);
        ProcessBridgeLog.d(TAG, sbL.toString());
        Intent intent = new Intent();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            intent.setComponent(new ComponentName(str, str2));
        }
        intent.setPackage(str);
        intent.setAction(str3);
        intent.putExtra("callingPackage", this.mContext.getPackageName());
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        return intent;
    }

    public String getTargetClass() {
        return null;
    }

    public void preLink() throws BridgeExecuteException {
        if (this.mAction == null || this.mPackage == null) {
            getPackageAndAction(this.mContext);
        }
        ProcessBridgeLog.d(TAG, "preLink package:" + this.mPackage + ", action:" + this.mAction);
        if (this.baseBinder == null) {
            BinderManager.getInstance().getBinderAsync(this.mContext, getServiceIntent(this.mPackage, getTargetClass(), this.mAction, this.mData), this.serviceListener);
        }
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ boolean removeClientMethodInterceptor(ge.a aVar) {
        return super.removeClientMethodInterceptor(aVar);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void setDefaultTimeOut(int i9) {
        super.setDefaultTimeOut(i9);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void setServerFilter(c cVar) {
        super.setServerFilter(cVar);
    }

    public void setServiceListener(ServiceListener serviceListener) {
        this.serviceListener = serviceListener;
    }

    public BaseServiceClient(Context context, IBridgeTargetIdentify iBridgeTargetIdentify, Bundle bundle) {
        this.defaultActions = null;
        this.mMultiProcess = new AtomicInteger(-1);
        this.mPackage = null;
        this.mAction = null;
        this.mActions = new ArrayList();
        this.serviceListener = null;
        this.binderListener = new ServiceListener() { // from class: com.opos.process.bridge.client.BaseServiceClient.1
            @Override // com.opos.process.bridge.client.BaseServiceClient.ServiceListener
            public void onServiceConnected(ComponentName componentName) {
                ProcessBridgeLog.d(BaseServiceClient.TAG, "onServiceConnected:" + componentName);
                if (BaseServiceClient.this.serviceListener != null) {
                    BaseServiceClient.this.serviceListener.onServiceConnected(componentName);
                }
            }

            @Override // com.opos.process.bridge.client.BaseServiceClient.ServiceListener
            public void onServiceDisconnected(ComponentName componentName) {
                ProcessBridgeLog.d(BaseServiceClient.TAG, "onServiceDisconnected:" + componentName);
                ProcessBridgeLog.d(BaseServiceClient.TAG, "mPackage:" + BaseServiceClient.this.mPackage + ", targetClass:" + BaseServiceClient.this.getTargetClass());
                ProcessBridgeLog.d(BaseServiceClient.TAG, "reset baseBinder to null");
                BaseServiceClient baseServiceClient = BaseServiceClient.this;
                baseServiceClient.baseBinder = null;
                if (baseServiceClient.serviceListener != null) {
                    BaseServiceClient.this.serviceListener.onServiceDisconnected(componentName);
                }
            }
        };
        this.mContext = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.mTargetIdentify = iBridgeTargetIdentify;
        this.mData = bundle;
    }

    public Intent getServiceIntent() throws BridgeExecuteException {
        if (TextUtils.isEmpty(this.mPackage) || TextUtils.isEmpty(this.mAction)) {
            getPackageAndAction(this.mContext);
        }
        return getServiceIntent(this.mPackage, getTargetClass(), this.mAction, this.mData);
    }
}
