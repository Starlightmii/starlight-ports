package com.heytap.mspsdk.proxy;

import com.heytap.mspsdk.constants.MspSdkCode;
import com.heytap.mspsdk.event.EventListener;
import com.heytap.mspsdk.exception.MspProxyException;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.interceptor.Chain;
import com.heytap.mspsdk.interceptor.Interceptor;
import com.heytap.mspsdk.log.MspLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class RealIPCInterceptor implements Interceptor<InvokeRequest, Object> {
    public static final String TAG = "RealIPCInterceptor";

    private Object realCall(InvokeRequest invokeRequest) {
        invokeRequest.putTimeRecorder("realCallStart");
        return realCall(invokeRequest.target, invokeRequest.method, invokeRequest.args, invokeRequest.listener);
    }

    private static <T extends Throwable> T sneakyThrow(Throwable th) throws Throwable {
        throw th;
    }

    @Override // com.heytap.mspsdk.interceptor.Interceptor
    public Object intercept(Chain<InvokeRequest, Object> chain) {
        return realCall(chain.request());
    }

    private Object realCall(Object obj, Method method, Object[] objArr, EventListener eventListener) {
        int length;
        if (objArr == null) {
            length = -1;
        } else {
            try {
                length = objArr.length;
            } catch (IllegalAccessException e3) {
                throw new MspSdkException(MspSdkCode.CODE_REFLECT_EXCEPTION, "reflect exception:" + e3.getMessage());
            } catch (InvocationTargetException e10) {
                Throwable cause = e10.getCause();
                eventListener.onCallException();
                if (cause != null) {
                    throw new MspProxyException(cause);
                }
                throw ((RuntimeException) sneakyThrow(e10));
            }
        }
        MspLog.iIgnore(TAG, "before invoke [" + obj.getClass().getSimpleName() + "#" + method.getName() + "], len(args) = " + length + ", thread name = " + Thread.currentThread().getName());
        eventListener.onCallInvoke();
        Object objInvoke = method.invoke(obj, objArr);
        eventListener.onCallInvokeEnd();
        eventListener.onCallEnd();
        MspLog.iIgnore(TAG, "after invoke [" + obj.getClass().getSimpleName() + "#" + method.getName() + "]");
        return objInvoke;
    }
}
