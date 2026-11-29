package com.oplus.channel.server.factory;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import com.oplus.channel.server.utils.LogUtil;
import com.oplus.systemui.plugins.r8.RunnableC0666x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AlwaysPuller$connection$1 implements ServiceConnection {
    final /* synthetic */ AlwaysPuller this$0;

    public AlwaysPuller$connection$1(AlwaysPuller alwaysPuller) {
        this.this$0 = alwaysPuller;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onServiceDisconnected$lambda-0, reason: not valid java name */
    public static final void m10onServiceDisconnected$lambda0(AlwaysPuller this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isDestroyed || !this$0.getClientConfig().getNeedKeepAlive()) {
            return;
        }
        this$0.rebindClient();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        LogUtil.i(AlwaysPuller.TAG, "onServiceConnected name=[" + componentName + "], clientName=" + this.this$0.getClientName() + ", service=[" + iBinder + "], rebindCount=" + this.this$0.rebindCount);
        this.this$0.rebindCount = 0;
        this.this$0.checkRebindCount = 0;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        LogUtil.i(AlwaysPuller.TAG, "onServiceDisconnected name=[" + componentName + "], clientName=" + this.this$0.getClientName() + ", rebindCount=" + this.this$0.rebindCount);
        if (this.this$0.rebindCount > 5) {
            LogUtil.d(AlwaysPuller.TAG, "onServiceDisconnected: reach the max rebind count, return");
            return;
        }
        Handler handler = this.this$0.handler;
        if (handler != null) {
            AlwaysPuller alwaysPuller = this.this$0;
            handler.postDelayed(new RunnableC0666x0(alwaysPuller, 1), ((long) alwaysPuller.rebindCount) * AlwaysPuller.INTERVAL_REBIND);
        }
        this.this$0.rebindCount++;
        this.this$0.checkRebindCount = 0;
        this.this$0.checkRebindClient();
    }
}
