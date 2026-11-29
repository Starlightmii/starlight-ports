package com.heytap.msp.okipc.client;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.msp.okipc.IErrorHandler;
import com.heytap.msp.okipc.aidl.IChannel;

/* JADX INFO: loaded from: classes.dex */
public class BinderManager {
    private Intent bindIntent;
    private ServiceConnection bindServiceConnection;
    private volatile IChannel channel;

    public static class Holder {
        private static final BinderManager instance = new BinderManager();

        private Holder() {
        }
    }

    public static BinderManager getInstance() {
        return Holder.instance;
    }

    public IChannel cacheBinder(IBinder iBinder) {
        return cacheBinder(null, null, iBinder);
    }

    public synchronized IChannel channel() {
        return this.channel;
    }

    public synchronized void reset() {
        this.channel = null;
        this.bindServiceConnection = null;
        this.bindIntent = null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0014  */
    public synchronized int unbind(Context context) {
        int i9;
        if (context != null) {
            ServiceConnection serviceConnection = this.bindServiceConnection;
            if (serviceConnection == null || this.bindIntent == null) {
                i9 = 2;
            } else {
                try {
                    context.unbindService(serviceConnection);
                    i9 = 0;
                } catch (Exception unused) {
                    i9 = 1;
                }
            }
            reset();
        } else {
            i9 = 2;
            reset();
        }
        throw th;
        return i9;
    }

    private BinderManager() {
    }

    public synchronized IChannel cacheBinder(Intent intent, ServiceConnection serviceConnection, IBinder iBinder) {
        final IChannel iChannelAsInterface;
        iChannelAsInterface = IChannel.Stub.asInterface(iBinder);
        try {
            iChannelAsInterface.asBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: com.heytap.msp.okipc.client.BinderManager.1
                @Override // android.os.IBinder.DeathRecipient
                public void binderDied() {
                    synchronized (BinderManager.class) {
                        try {
                            if (BinderManager.this.channel == iChannelAsInterface) {
                                BinderManager.this.reset();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, 0);
            this.channel = iChannelAsInterface;
            this.bindServiceConnection = serviceConnection;
            this.bindIntent = intent;
        } catch (RemoteException e3) {
            IErrorHandler errorHandler = IPCClient.getErrorHandler();
            if (errorHandler == null) {
                return null;
            }
            errorHandler.handleError(e3);
            return null;
        }
        return iChannelAsInterface;
    }
}
