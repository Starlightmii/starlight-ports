package com.heytap.mcssdk;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.heytap.mcssdk.utils.LogUtil;
import com.mcs.aidl.IMcsSdkService;

/* JADX INFO: loaded from: classes.dex */
final class d implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f7104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ PushManager f7105b;

    public d(PushManager pushManager, Intent intent) {
        this.f7105b = pushManager;
        this.f7104a = intent;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Bundle bundle = new Bundle();
        bundle.putAll(this.f7104a.getExtras());
        try {
            IMcsSdkService.Stub.asInterface(iBinder).process(bundle);
        } catch (Exception e3) {
            LogUtil.d("bindMcsService exception:" + e3);
        }
        this.f7105b.mContext.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
