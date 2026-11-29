package com.heytap.nearx.tangramconfig.impl;

import com.heytap.nearx.tangramconfig.bean.ConfigVersionInfo;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InnerConfigUpdateListener f7131b;
    public final /* synthetic */ ConfigVersionInfo c;

    public /* synthetic */ a(InnerConfigUpdateListener innerConfigUpdateListener, ConfigVersionInfo configVersionInfo, int i9) {
        this.f7130a = i9;
        this.f7131b = innerConfigUpdateListener;
        this.c = configVersionInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7130a) {
            case 0:
                InnerConfigUpdateListener.onConfigUpdateAfter$lambda$5(this.f7131b, this.c);
                break;
            default:
                InnerConfigUpdateListener.onConfigUpdateFailed$lambda$7(this.f7131b, this.c);
                break;
        }
    }
}
