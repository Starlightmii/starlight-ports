package com.heytap.msp.ipc.client;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.msp.ipc.common.exception.IPCBridgeDispatchException;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import com.heytap.msp.ipc.common.exception.IPCBridgeExecuteException;
import com.heytap.msp.ipc.interceptor.ClientMethodInterceptor;
import com.heytap.msp.ipc.server.ServerFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
abstract class BaseServiceOrProviderClient extends IPCClient {
    private static final String TAG = "BaseClient";
    int defaultTimeOut;
    final ReentrantLock lock;
    protected String mModuleClass;
    protected String mTargetComponentClass;
    protected Parcelable mTargetIdentify;

    public BaseServiceOrProviderClient(List<TargetInfo> list, String str, String str2, Parcelable parcelable, Bundle bundle) {
        super(list);
        this.lock = new ReentrantLock(true);
        this.defaultTimeOut = 5000;
        this.mTargetComponentClass = str;
        this.mModuleClass = str2;
        this.mTargetIdentify = parcelable;
        this.mData = bundle;
    }

    public void addClientMethodInterceptor(ClientMethodInterceptor clientMethodInterceptor) {
        MspIPCLog.d(TAG, "addClientMethodInterceptor:".concat(clientMethodInterceptor.getClass().getName()));
        this.clientMethodInterceptors.add(clientMethodInterceptor);
    }

    public Object call(int i9, Object... objArr) throws IPCBridgeException {
        return callForResult(this.mContext, getModuleClass(), this.mTargetIdentify, i9, objArr);
    }

    public Object callForResult(Context context, String str, Parcelable parcelable, int i9, Object... objArr) throws IPCBridgeException {
        MspIPCLog.d(TAG, "callForResult");
        Bundle bundleCallRemote = callRemote(context, str, parcelable, i9, objArr);
        MspIPCLog.v(TAG, "callRemote --- resultBundle:" + bundleCallRemote);
        if (bundleCallRemote == null) {
            MspIPCLog.e(TAG, "remote response is NULL");
            throw new IPCBridgeException("remote response is NULL", 102004);
        }
        bundleCallRemote.setClassLoader(getClass().getClassLoader());
        int i10 = bundleCallRemote.getInt("resultCode");
        if (i10 == 0) {
            return bundleCallRemote.get("resultData");
        }
        String string = bundleCallRemote.getString("resultMsg");
        MspIPCLog.e(TAG, "error code:" + i10 + ", message:" + string);
        if (i10 == 101008) {
            Exception exc = (Exception) bundleCallRemote.getSerializable("resultException");
            MspIPCLog.e(TAG, "code:" + i10, exc);
            throw new IPCBridgeException(exc, i10);
        }
        if (i10 < 102000) {
            throw new IPCBridgeException(string, i10);
        }
        if (i10 < 103000) {
            throw new IPCBridgeDispatchException(string, i10);
        }
        if (i10 != 103000) {
            throw new IPCBridgeException(string, i10);
        }
        int i11 = bundleCallRemote.getInt("interceptorCode");
        String string2 = bundleCallRemote.getString("interceptorMsg");
        MspIPCLog.e(TAG, "interceptor error code:" + i10 + ", message:" + string);
        throw new IPCBridgeExecuteException(string2, i11);
    }

    public abstract Bundle callRemote(Context context, String str, Parcelable parcelable, int i9, Object... objArr) throws IPCBridgeException;

    public abstract void checkMainThread() throws IPCBridgeException;

    public void checkNullResultType(Object obj, Class<?> cls) throws IPCBridgeException {
        if (cls.isPrimitive() && obj == null) {
            throw new IPCBridgeException("Primitive not allow return null", 101009);
        }
    }

    public void clearClientMethodInterceptor() {
        MspIPCLog.d(TAG, "clearClientMethodInterceptor");
        this.clientMethodInterceptors.clear();
    }

    public Bundle getData() {
        return this.mData;
    }

    @Override // com.heytap.msp.ipc.client.IPCClient
    public String getModuleClass() {
        return this.mModuleClass;
    }

    @Override // com.heytap.msp.ipc.client.IPCClient
    public String getTargetComponentClass() {
        return this.mTargetComponentClass;
    }

    @Override // com.heytap.msp.ipc.client.IPCClient
    public List<TargetInfo> getTargetsClone(List<TargetInfo> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<TargetInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TargetInfo(it.next()));
        }
        return arrayList;
    }

    public boolean removeClientMethodInterceptor(ClientMethodInterceptor clientMethodInterceptor) {
        MspIPCLog.d(TAG, "removeClientMethodInterceptor:".concat(clientMethodInterceptor.getClass().getName()));
        return this.clientMethodInterceptors.remove(clientMethodInterceptor);
    }

    public void setDefaultTimeOut(int i9) {
        this.defaultTimeOut = i9;
    }

    public void setServerFilter(ServerFilter serverFilter) {
        MspIPCLog.d(TAG, "setServerFilter:".concat(serverFilter.getClass().getName()));
        this.serverFilter = serverFilter;
    }

    public void call(Context context, String str, Parcelable parcelable, int i9, Object... objArr) throws IPCBridgeException {
        MspIPCLog.d(TAG, "call --- moduleClass:" + str + ", methodId:" + i9);
        callForResult(context, str, parcelable, i9, objArr);
    }
}
