package com.heytap.mspsdk.proxy;

import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.msp.ipc.client.IPCClient;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.heytap.mspsdk.core.MspCoreState;
import com.heytap.mspsdk.core.ProxyAdapter;
import com.heytap.mspsdk.core.SdkRunTime;
import com.heytap.mspsdk.event.EventListener;
import com.heytap.mspsdk.event.EventListenerFactory;
import com.heytap.mspsdk.exception.MspBridgeWrapException;
import com.heytap.mspsdk.exception.MspProxyException;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.exception.MspUnHandledException;
import com.heytap.mspsdk.interceptor.StandardListChain;
import com.heytap.mspsdk.log.MspLog;
import com.opos.process.bridge.provider.BridgeException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
class InnerInvocationHandler implements InvocationHandler {
    private final ApiProxy apiProxy;
    private final Bundle bundle;
    private IPCClient ipcClient;
    private final EventListenerFactory mCallListenerFactory;
    private final Object target;
    private final Parcelable targetIdentity;

    public InnerInvocationHandler(ApiProxy apiProxy, Object obj) {
        this(apiProxy, obj, null, null, null);
    }

    public IPCClient getClient() {
        return this.ipcClient;
    }

    public IPCClient getOrInitClient(MspCoreState mspCoreState, Bundle bundle) {
        IPCClient iPCClient = this.ipcClient;
        if (iPCClient != null) {
            return iPCClient;
        }
        Object obj = this.target;
        Class cls = obj instanceof Class ? (Class) obj : null;
        if (cls == null || !cls.isInterface()) {
            throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2007_NO_VALID_ANNOTATION, MspSdkCode.EXCEPTION_MSG_2007_INTERFACE_ERROR);
        }
        IPCClient iPCClientAdapt = ProxyAdapter.adapt(SdkRunTime.getInstance().getContext(), cls, getTargetIdentity(), bundle);
        this.ipcClient = iPCClientAdapt;
        iPCClientAdapt.setTargetModifier(new IPCPackageModifier(mspCoreState));
        return this.ipcClient;
    }

    public Parcelable getTargetIdentity() {
        return this.targetIdentity;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Throwable cause;
        boolean z10 = false;
        if (method.getDeclaringClass() == Object.class) {
            if ("hashCode".equals(method.getName())) {
                return Integer.valueOf(hashCode());
            }
            if ("equals".equals(method.getName())) {
                if (objArr.length > 0 && objArr[0] != null && hashCode() == objArr[0].hashCode()) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            }
        }
        try {
            EventListenerFactory eventListenerFactory = this.mCallListenerFactory;
            EventListener eventListenerCreateListener = eventListenerFactory != null ? eventListenerFactory.createListener() : new EventListenerFactory.DefaultEventListener();
            eventListenerCreateListener.onCallStart();
            MspCoreState mspCoreStateOf = MspCoreState.of(SdkRunTime.getInstance().getContext());
            InvokeRequest invokeRequest = new InvokeRequest(this.target, method, objArr, mspCoreStateOf, this.bundle, eventListenerCreateListener);
            invokeRequest.putTimeRecorder("invokeStart");
            LinkedList linkedList = new LinkedList();
            linkedList.add(new CompatCheckInterceptor());
            if (mspCoreStateOf.isMspAPK() && MspCoreState.needRelativeConnectCheck()) {
                linkedList.add(new RelativeConnectInterceptor());
                linkedList.add(new PreConnectCoreInterceptor(this.apiProxy));
            }
            if (!mspCoreStateOf.isMspAPK() || (this.target instanceof Class)) {
                linkedList.add(new PackageReplaceIPCInterceptor(this));
            } else {
                linkedList.add(new RealIPCInterceptor());
            }
            StandardListChain standardListChain = new StandardListChain(linkedList, 0, invokeRequest);
            invokeRequest.putTimeRecorder("chainProceedStart");
            RESPONSE responseProceed = standardListChain.proceed(invokeRequest);
            invokeRequest.putTimeRecorder("chainProceedEnd");
            return responseProceed;
        } catch (Throwable th) {
            MspLog.e(th);
            if (!(th instanceof MspProxyException) || (cause = th.getCause()) == null) {
                if (th instanceof MspSdkException) {
                    throw th;
                }
                throw new MspUnHandledException(th);
            }
            if (cause instanceof BridgeException) {
                throw new MspBridgeWrapException(cause.getMessage(), cause, ((BridgeException) cause).getCode());
            }
            if (cause instanceof MspSdkException) {
                throw cause;
            }
            throw new MspUnHandledException(cause);
        }
    }

    public InnerInvocationHandler(ApiProxy apiProxy, Object obj, Parcelable parcelable, Bundle bundle, EventListenerFactory eventListenerFactory) {
        this.apiProxy = apiProxy;
        this.target = obj;
        this.mCallListenerFactory = eventListenerFactory;
        this.targetIdentity = parcelable;
        this.bundle = bundle;
    }
}
