package com.heytap.mspsdk.proxy;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.msp.ipc.annotation.IPCBridgeMethod;
import com.heytap.msp.ipc.client.CompatActivityClient;
import com.heytap.msp.ipc.client.CompatProviderClient;
import com.heytap.msp.ipc.client.CompatServiceClient;
import com.heytap.msp.ipc.client.IPCClient;
import com.heytap.msp.ipc.client.TargetInfo;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import com.heytap.msp.ipc.server.ServerFilter;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.heytap.mspsdk.core.MspCoreState;
import com.heytap.mspsdk.exception.MspProxyException;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.interceptor.Chain;
import com.heytap.mspsdk.interceptor.Interceptor;
import com.heytap.mspsdk.log.MspLog;
import com.heytap.mspsdk.util.PrimitiveUtil;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class PackageReplaceIPCInterceptor implements Interceptor<InvokeRequest, Object>, ServerFilter {
    private static final String TAG = "PackageReplace";
    private MspCoreState apkState;
    private final InnerInvocationHandler handler;

    public PackageReplaceIPCInterceptor(InnerInvocationHandler innerInvocationHandler) {
        this.handler = innerInvocationHandler;
    }

    @Override // com.heytap.msp.ipc.server.ServerFilter
    public TargetInfo filter(Context context, List<TargetInfo> list) {
        if (list != null && !list.isEmpty()) {
            for (TargetInfo targetInfo : list) {
                if (TextUtils.equals(targetInfo.getPackageName(), this.apkState.packageName())) {
                    MspLog.iIgnore(TAG, "filter target = " + targetInfo);
                    return targetInfo;
                }
            }
        }
        return null;
    }

    @Override // com.heytap.mspsdk.interceptor.Interceptor
    public Object intercept(Chain<InvokeRequest, Object> chain) {
        Object objCall;
        Object objGenPrimitiveValueByType;
        InvokeRequest invokeRequestRequest = chain.request();
        this.apkState = invokeRequestRequest.mspCoreState;
        Object obj = invokeRequestRequest.target;
        Class cls = obj instanceof Class ? (Class) obj : null;
        if (cls == null || !cls.isInterface()) {
            throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2007_NO_VALID_ANNOTATION, MspSdkCode.EXCEPTION_MSG_2007_INTERFACE_ERROR);
        }
        IPCBridgeMethod iPCBridgeMethod = (IPCBridgeMethod) invokeRequestRequest.method.getAnnotation(IPCBridgeMethod.class);
        if (iPCBridgeMethod == null) {
            throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2008_METHOD_ERROR_TYPE, MspSdkCode.EXCEPTION_MSG_2008_METHOD_NO_ANNOTATION);
        }
        IPCClient orInitClient = this.handler.getOrInitClient(this.apkState, invokeRequestRequest.getBundle());
        try {
            if (orInitClient instanceof CompatActivityClient) {
                ((CompatActivityClient) orInitClient).call(iPCBridgeMethod.methodId(), invokeRequestRequest.args);
                return null;
            }
            Class<?> returnType = invokeRequestRequest.method.getReturnType();
            if (orInitClient instanceof CompatProviderClient) {
                CompatProviderClient compatProviderClient = (CompatProviderClient) orInitClient;
                compatProviderClient.setServerFilter(this);
                objCall = compatProviderClient.call(iPCBridgeMethod.methodId(), invokeRequestRequest.args);
            } else if (orInitClient instanceof CompatServiceClient) {
                CompatServiceClient compatServiceClient = (CompatServiceClient) orInitClient;
                compatServiceClient.setServerFilter(this);
                objCall = compatServiceClient.call(iPCBridgeMethod.methodId(), invokeRequestRequest.args);
            } else {
                objCall = null;
            }
            if (returnType == Void.TYPE) {
                return null;
            }
            return (returnType.isPrimitive() && objCall == null && (objGenPrimitiveValueByType = PrimitiveUtil.genPrimitiveValueByType(returnType)) != null) ? objGenPrimitiveValueByType : objCall;
        } catch (IPCBridgeException e3) {
            throw new MspProxyException(e3);
        }
    }
}
