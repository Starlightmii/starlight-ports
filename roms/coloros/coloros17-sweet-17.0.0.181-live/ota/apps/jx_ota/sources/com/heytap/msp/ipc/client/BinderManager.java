package com.heytap.msp.ipc.client;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.msp.ipc.Constants;
import com.heytap.msp.ipc.common.exception.IPCBridgeExecuteException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class BinderManager {
    private static final String TAG = "BinderManager";
    private static final BinderManager ourInstance = new BinderManager();
    private final Map<String, IBinderInfo> cachedIBinders = new ConcurrentHashMap();

    public static class IBinderInfo {
        ServiceConnection connection;
        IBinder iBinder;
        List<CompatServiceClient.ServiceListener> listeners = new CopyOnWriteArrayList();

        public IBinderInfo(IBinder iBinder, ServiceConnection serviceConnection) {
            this.iBinder = iBinder;
            this.connection = serviceConnection;
        }

        public boolean hasListener() {
            return this.listeners.size() > 0;
        }

        public void notifyListenerServiceConnected(ComponentName componentName) {
            for (CompatServiceClient.ServiceListener serviceListener : this.listeners) {
                if (serviceListener != null) {
                    serviceListener.onServiceConnected(componentName);
                }
            }
        }

        public void notifyListenerServiceDisconnected(ComponentName componentName) {
            for (CompatServiceClient.ServiceListener serviceListener : this.listeners) {
                if (serviceListener != null) {
                    serviceListener.onServiceDisconnected(componentName);
                }
            }
        }

        public void registerListener(CompatServiceClient.ServiceListener serviceListener) {
            this.listeners.add(serviceListener);
        }

        public void unregisterListener(CompatServiceClient.ServiceListener serviceListener) {
            this.listeners.remove(serviceListener);
        }
    }

    private BinderManager() {
    }

    public static BinderManager getInstance() {
        return ourInstance;
    }

    public synchronized void freeBinder(Context context, Intent intent, CompatServiceClient.ServiceListener serviceListener) {
        try {
            String str = intent.getPackage() + "/" + intent.getAction();
            MspIPCLog.d(TAG, "freeBinder, key = " + str);
            IBinderInfo iBinderInfo = this.cachedIBinders.get(str);
            if (iBinderInfo != null) {
                iBinderInfo.unregisterListener(serviceListener);
                if (!iBinderInfo.hasListener()) {
                    if (this.cachedIBinders.containsValue(iBinderInfo)) {
                        this.cachedIBinders.remove(str);
                    }
                    MspIPCLog.i(Constants.TAG_COMPONENT, "service unbind, src = " + context.getPackageName() + ", dst = " + str);
                    context.unbindService(iBinderInfo.connection);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void getBinderAsync(Context context, Intent intent, final CompatServiceClient.ServiceListener serviceListener) {
        MspIPCLog.d(TAG, "getBinderAsync");
        final String str = intent.getPackage() + "/" + intent.getAction();
        MspIPCLog.v(TAG, "key:" + str);
        if (!this.cachedIBinders.containsKey(str) || this.cachedIBinders.get(str) == null) {
            context.bindService(intent, new ServiceConnection() { // from class: com.heytap.msp.ipc.client.BinderManager.1
                @Override // android.content.ServiceConnection
                public void onServiceConnected(final ComponentName componentName, IBinder iBinder) {
                    MspIPCLog.v(BinderManager.TAG, "onServiceConnected");
                    try {
                        iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.heytap.msp.ipc.client.BinderManager.1.1
                            @Override // android.os.IBinder.DeathRecipient
                            public void binderDied() {
                                MspIPCLog.v(BinderManager.TAG, "binderDied");
                                IBinderInfo iBinderInfo = (IBinderInfo) BinderManager.this.cachedIBinders.remove(str);
                                if (iBinderInfo != null) {
                                    iBinderInfo.notifyListenerServiceDisconnected(componentName);
                                }
                            }
                        }, 0);
                    } catch (RemoteException unused) {
                    }
                    IBinderInfo iBinderInfo = new IBinderInfo(iBinder, this);
                    iBinderInfo.registerListener(serviceListener);
                    if (BinderManager.this.cachedIBinders.put(str, iBinderInfo) != null) {
                        iBinderInfo.notifyListenerServiceConnected(componentName);
                    }
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    MspIPCLog.v(BinderManager.TAG, "onServiceDisconnected");
                    IBinderInfo iBinderInfo = (IBinderInfo) BinderManager.this.cachedIBinders.remove(str);
                    if (iBinderInfo != null) {
                        iBinderInfo.notifyListenerServiceDisconnected(componentName);
                    }
                }
            }, 1);
        }
    }

    public synchronized IBinder getBinderSync(Context context, Intent intent, int i9, final CompatServiceClient.ServiceListener serviceListener) throws IPCBridgeExecuteException {
        IBinderInfo iBinderInfo;
        try {
            MspIPCLog.d(TAG, "getBinderSync");
            final String str = intent.getPackage() + "/" + intent.getAction();
            MspIPCLog.v(TAG, "key:" + str);
            iBinderInfo = this.cachedIBinders.get(str);
            if (iBinderInfo == null || iBinderInfo.iBinder == null) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                MspIPCLog.v(Constants.TAG_COMPONENT, "service bind, src = " + context.getPackageName() + ", dest = " + str);
                if (!context.bindService(intent, new ServiceConnection() { // from class: com.heytap.msp.ipc.client.BinderManager.2
                    @Override // android.content.ServiceConnection
                    public void onNullBinding(ComponentName componentName) {
                        MspIPCLog.v(BinderManager.TAG, "onNullBinding:" + componentName);
                        countDownLatch.countDown();
                    }

                    @Override // android.content.ServiceConnection
                    public void onServiceConnected(final ComponentName componentName, IBinder iBinder) {
                        MspIPCLog.v(Constants.TAG_COMPONENT, "service connected, component = " + componentName.toString());
                        try {
                            iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.heytap.msp.ipc.client.BinderManager.2.1
                                @Override // android.os.IBinder.DeathRecipient
                                public void binderDied() {
                                    MspIPCLog.v(BinderManager.TAG, "binderDied");
                                    IBinderInfo iBinderInfo2 = (IBinderInfo) BinderManager.this.cachedIBinders.remove(str);
                                    if (iBinderInfo2 != null) {
                                        iBinderInfo2.notifyListenerServiceDisconnected(componentName);
                                    }
                                }
                            }, 0);
                        } catch (RemoteException unused) {
                        }
                        IBinderInfo iBinderInfo2 = new IBinderInfo(iBinder, this);
                        iBinderInfo2.registerListener(serviceListener);
                        if (BinderManager.this.cachedIBinders.put(str, iBinderInfo2) != null) {
                            iBinderInfo2.notifyListenerServiceConnected(componentName);
                        }
                        countDownLatch.countDown();
                    }

                    @Override // android.content.ServiceConnection
                    public void onServiceDisconnected(ComponentName componentName) {
                        MspIPCLog.v(BinderManager.TAG, "onServiceDisconnected");
                        IBinderInfo iBinderInfo2 = (IBinderInfo) BinderManager.this.cachedIBinders.remove(str);
                        if (iBinderInfo2 != null) {
                            iBinderInfo2.notifyListenerServiceDisconnected(componentName);
                        }
                    }
                }, 1)) {
                    MspIPCLog.e(TAG, "bindService failed");
                    throw new IPCBridgeExecuteException("bindService failed", 101005);
                }
                try {
                    MspIPCLog.v(TAG, "wait to connect");
                    boolean zAwait = countDownLatch.await(i9, TimeUnit.MILLISECONDS);
                    MspIPCLog.v(TAG, "get iBinder from saved map");
                    iBinderInfo = this.cachedIBinders.get(str);
                    if (iBinderInfo == null && !zAwait) {
                        MspIPCLog.e(TAG, "service refused");
                        throw new IPCBridgeExecuteException("service refused", 101004);
                    }
                } catch (InterruptedException e3) {
                    MspIPCLog.e(TAG, "wait time out");
                    throw new IPCBridgeExecuteException(e3, 101005);
                }
            } else {
                iBinderInfo.listeners.add(serviceListener);
            }
        } catch (Throwable th) {
            throw th;
        }
        return iBinderInfo != null ? iBinderInfo.iBinder : null;
    }
}
