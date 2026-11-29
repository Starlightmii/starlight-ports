package com.heytap.nearx.tangramconfig.datasource.task;

import com.oplus.drs.track.init.i;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7127a;

    public /* synthetic */ a(int i9) {
        this.f7127a = i9;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f7127a) {
            case 0:
                return LogicDispatcher.Companion.executorService$lambda$1(runnable);
            case 1:
                Thread thread = new Thread(runnable, "drs-sdk-rt-watchdog");
                thread.setDaemon(true);
                return thread;
            case 2:
                Thread thread2 = new Thread(runnable, "obus-sdk-init");
                thread2.setPriority(6);
                thread2.setDaemon(true);
                thread2.setUncaughtExceptionHandler(new i());
                return thread2;
            case 3:
                return OtaAmapiOemClientHooks.lambda$static$0(runnable);
            default:
                Thread thread3 = new Thread(runnable, "ota-serial-bg");
                thread3.setPriority(5);
                return thread3;
        }
    }
}
