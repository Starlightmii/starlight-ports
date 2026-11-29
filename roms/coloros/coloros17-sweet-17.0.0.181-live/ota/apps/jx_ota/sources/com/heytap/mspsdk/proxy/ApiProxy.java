package com.heytap.mspsdk.proxy;

import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.msp.ipc.client.CompatServiceClient;
import com.heytap.msp.ipc.client.IPCClient;
import com.heytap.mspsdk.event.EventListenerFactory;
import com.heytap.mspsdk.exception.MspUnHandledException;
import com.heytap.mspsdk.log.MspLog;
import com.opos.process.bridge.client.BaseServiceClient;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public class ApiProxy {
    protected static final String TAG = "ApiProxy";
    private final Map<Object, InnerInvocationHandler> mClientMap;
    private final ConcurrentHashMap<Long, CountDownLatch> mCountDownLatchMap;
    private final Object mLock;

    public static class ApiProxyHolder {
        private static final ApiProxy INSTANCE = new ApiProxy();

        private ApiProxyHolder() {
        }
    }

    public static ApiProxy getInstance() {
        return ApiProxyHolder.INSTANCE;
    }

    private <T> T getProxyerByClass(Class<T> cls, EventListenerFactory eventListenerFactory, Parcelable parcelable, Bundle bundle) {
        return (T) getProxyer(null, cls, eventListenerFactory, parcelable, bundle);
    }

    public ConcurrentHashMap<Long, CountDownLatch> countDownLatchMap() {
        return this.mCountDownLatchMap;
    }

    public <T> T getProxyer(Class<T> cls, EventListenerFactory eventListenerFactory) {
        return (T) getProxyerByClass(cls, null, null, null);
    }

    public Object lock() {
        return this.mLock;
    }

    public void shutdown(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof BaseServiceClient) {
                ((BaseServiceClient) obj).destroyClient();
                return;
            }
            if (obj instanceof CompatServiceClient) {
                ((CompatServiceClient) obj).destroyClient();
                return;
            }
            InnerInvocationHandler innerInvocationHandlerRemove = this.mClientMap.remove(obj);
            if (innerInvocationHandlerRemove != null) {
                IPCClient client = innerInvocationHandlerRemove.getClient();
                if (client instanceof CompatServiceClient) {
                    ((CompatServiceClient) client).destroyClient();
                }
            }
        } catch (Throwable th) {
            MspLog.w(TAG, th.getMessage());
        }
    }

    private ApiProxy() {
        this.mCountDownLatchMap = new ConcurrentHashMap<>();
        this.mClientMap = Collections.synchronizedMap(new WeakHashMap());
        this.mLock = new Object();
    }

    public <T> T getProxyer(T t4) {
        return (T) getProxyer(t4, (EventListenerFactory) null);
    }

    public <T> T getProxyer(T t4, EventListenerFactory eventListenerFactory) {
        return (T) getProxyer(t4, null, eventListenerFactory, null, null);
    }

    public <T> T getProxyer(Class<T> cls, Parcelable parcelable, Bundle bundle) {
        return (T) getProxyerByClass(cls, null, parcelable, bundle);
    }

    public <T> T getProxyer(Object obj, Class<T> cls, EventListenerFactory eventListenerFactory, Parcelable parcelable, Bundle bundle) {
        Class cls2;
        Class cls3;
        InnerInvocationHandler innerInvocationHandler;
        if (obj == null && cls == null) {
            throw new RuntimeException("The instance of 'target' and 'class' is null");
        }
        try {
            if (cls != null) {
                innerInvocationHandler = new InnerInvocationHandler(this, cls, parcelable, bundle, eventListenerFactory);
                cls3 = cls;
                cls2 = cls3;
            } else {
                cls2 = obj.getClass();
                Class[] interfaces = obj.getClass().getInterfaces();
                if (interfaces != null && interfaces.length > 0) {
                    MspLog.iIgnore(TAG, "interfaces length " + interfaces.length);
                    int length = interfaces.length;
                    for (int i9 = 0; i9 < length; i9++) {
                        MspLog.iIgnore(TAG, "interfaces clazz name is " + interfaces[i9].getSimpleName());
                    }
                    cls3 = interfaces[0];
                    innerInvocationHandler = new InnerInvocationHandler(this, obj, parcelable, bundle, eventListenerFactory);
                } else {
                    throw new RuntimeException("The instance of 'target' doesn't implement an interface, please add 'makeInterface=true' at your moudle's BridgeTarget annotation");
                }
            }
            T t4 = (T) Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls3}, innerInvocationHandler);
            if (cls != null) {
                this.mClientMap.put(t4, innerInvocationHandler);
            }
            return t4;
        } catch (Throwable th) {
            throw new MspUnHandledException(th);
        }
    }
}
