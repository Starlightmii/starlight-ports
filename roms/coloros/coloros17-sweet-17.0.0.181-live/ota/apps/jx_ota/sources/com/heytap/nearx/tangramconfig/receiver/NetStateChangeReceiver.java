package com.heytap.nearx.tangramconfig.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import androidx.view.b;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.api.IConfigStateListenerKt;
import com.heytap.nearx.tangramconfig.datasource.DirConfig;
import com.heytap.nearx.tangramconfig.device.DeviceInfo;
import dc.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/heytap/nearx/tangramconfig/receiver/NetStateChangeReceiver;", "Landroid/content/BroadcastReceiver;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfigCtrl", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "dirConfig", "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;)V", "", "networkType", "Lkotlin/n;", "checkNetWorkChangeState", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", Constants.MessagerConstants.INTENT_KEY, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Lcom/heytap/nearx/tangramconfig/datasource/DirConfig;", "currNetworkType", "Ljava/lang/String;", "", "ignoreFirst", "Z", "Ljava/lang/Runnable;", "checkRunnable", "Ljava/lang/Runnable;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NetStateChangeReceiver extends BroadcastReceiver {
    private final Runnable checkRunnable;
    private final TangramConfigCtrl cloudConfigCtrl;
    private String currNetworkType;
    private final DirConfig dirConfig;
    private boolean ignoreFirst;

    public NetStateChangeReceiver(TangramConfigCtrl cloudConfigCtrl, DirConfig dirConfig) {
        j.g(cloudConfigCtrl, "cloudConfigCtrl");
        j.g(dirConfig, "dirConfig");
        this.cloudConfigCtrl = cloudConfigCtrl;
        this.dirConfig = dirConfig;
        this.currNetworkType = IConfigStateListenerKt.getNETWORK_UNKNOWN();
        this.checkRunnable = new b(this, 29);
    }

    private final void checkNetWorkChangeState(String networkType) {
        if (this.dirConfig.productVersion() == 0) {
            Logger.d$default(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "本地没有配置,现在开始拉取... ...", null, null, 12, null);
            this.cloudConfigCtrl.checkUpdate$com_heytap_nearx_tangramconfig(true);
            return;
        }
        int networkChangeState = this.dirConfig.getNetworkChangeState();
        if (networkChangeState == 0) {
            if (j.b(networkType, "UNKNOWN")) {
                return;
            }
            Logger.d$default(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", a.u("配置项设置全网络状态下载.....切换[", networkType, "]...开始更新"), null, null, 12, null);
            this.cloudConfigCtrl.checkUpdate$com_heytap_nearx_tangramconfig(true);
            return;
        }
        if (networkChangeState != 1) {
            Logger.d$default(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "当前网络更新类型：" + this.dirConfig.getNetworkChangeState(), null, null, 12, null);
            return;
        }
        if (j.b(networkType, "WIFI")) {
            Logger.d$default(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", a.u("配置项设置仅WIFI状态下载.....切换[", networkType, "]...开始更新"), null, null, 12, null);
            this.cloudConfigCtrl.checkUpdate$com_heytap_nearx_tangramconfig(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkRunnable$lambda$0(NetStateChangeReceiver this$0) {
        j.g(this$0, "this$0");
        DeviceInfo.Companion companion = DeviceInfo.INSTANCE;
        Context context = this$0.cloudConfigCtrl.getContext();
        j.d(context);
        String networkType = companion.getNetworkType(context);
        if (j.b(this$0.currNetworkType, networkType)) {
            Logger.d$default(this$0.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "延时过后判断当前网络状态", null, null, 12, null);
            this$0.checkNetWorkChangeState(networkType);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        j.g(intent, "intent");
        if (!this.ignoreFirst) {
            this.ignoreFirst = true;
            return;
        }
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            Logger.d$default(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "监听到网络变化", null, null, 12, null);
            DeviceInfo.Companion companion = DeviceInfo.INSTANCE;
            j.d(context);
            String networkType = companion.getNetworkType(context);
            this.cloudConfigCtrl.configStateListener().onNetStateChanged(networkType);
            if (j.b(this.currNetworkType, networkType)) {
                return;
            }
            this.currNetworkType = networkType;
            if (this.dirConfig.productVersion() == 0) {
                Handler handler = new Handler();
                handler.removeCallbacks(this.checkRunnable);
                handler.postDelayed(this.checkRunnable, 1L);
            } else if (this.cloudConfigCtrl.getNetworkChangeUpdateSwitch()) {
                Handler handler2 = new Handler();
                handler2.removeCallbacks(this.checkRunnable);
                handler2.postDelayed(this.checkRunnable, 10000L);
            }
        }
    }
}
