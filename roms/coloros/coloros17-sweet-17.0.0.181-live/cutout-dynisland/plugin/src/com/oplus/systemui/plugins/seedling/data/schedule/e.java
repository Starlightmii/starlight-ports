package com.oplus.systemui.plugins.seedling.data.schedule;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class e implements ThreadFactory {
    public final /* synthetic */ com.heytap.log.config.a a;

    public e(com.heytap.log.config.a aVar) {
        this.a = aVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        com.oplus.systemui.plugins.seedling.data.interactor.a aVar = new com.oplus.systemui.plugins.seedling.data.interactor.a(2, runnable);
        this.a.getClass();
        return new Thread(aVar, "LiveAlertInflater");
    }
}
