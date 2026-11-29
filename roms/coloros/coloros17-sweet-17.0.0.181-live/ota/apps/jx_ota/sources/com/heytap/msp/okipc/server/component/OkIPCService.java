package com.heytap.msp.okipc.server.component;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.heytap.msp.okipc.server.IPCServer;
import com.heytap.msp.okipc.server.core.ChannelServer;

/* JADX INFO: loaded from: classes.dex */
public class OkIPCService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IPCServer.getInstance().getEventListener().onServiceBind();
        return new ChannelServer();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        IPCServer.getInstance().getEventListener().onServiceCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        IPCServer.getInstance().getEventListener().onServiceDestroy();
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i9, int i10) {
        IPCServer.getInstance().getEventListener().onServiceStart();
        return super.onStartCommand(intent, i9, i10);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        IPCServer.getInstance().getEventListener().onServiceUnbind();
        return super.onUnbind(intent);
    }
}
