package com.oplus.drs.track.init;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        com.oplus.drs.rom.sdk.comm.log.c.c("SdkInitExecutor", "uncaught throwable on " + thread, th, new Object[0]);
    }
}
