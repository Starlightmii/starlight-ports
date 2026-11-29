package com.heytap.nearx.tangramconfig.kit.client;

import android.content.Context;
import com.heytap.nearx.tangramconfig.kit.callback.IpcCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KitProxy f7133b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IpcCallback f7134e;

    public /* synthetic */ a(KitProxy kitProxy, Context context, String str, IpcCallback ipcCallback, int i9) {
        this.f7132a = i9;
        this.f7133b = kitProxy;
        this.c = context;
        this.d = str;
        this.f7134e = ipcCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7132a) {
            case 0:
                KitProxy.gatewayUpdate$lambda$2(this.f7133b, this.c, this.d, this.f7134e);
                break;
            case 1:
                KitProxy.getDynamicCondition$lambda$0(this.f7133b, this.c, this.d, this.f7134e);
                break;
            case 2:
                KitProxy.getConfigData$lambda$1(this.f7133b, this.c, this.d, this.f7134e);
                break;
            case 3:
                KitProxy.registerCallback$lambda$5(this.f7133b, this.c, this.d, this.f7134e);
                break;
            default:
                KitProxy.checkUpdateConfig$lambda$3(this.f7133b, this.c, this.d, this.f7134e);
                break;
        }
    }
}
