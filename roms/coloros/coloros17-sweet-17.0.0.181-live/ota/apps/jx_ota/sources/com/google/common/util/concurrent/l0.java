package com.google.common.util.concurrent;

import android.os.Process;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f6759b;

    public /* synthetic */ l0(Runnable runnable, int i9) {
        this.f6758a = i9;
        this.f6759b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6758a) {
            case 0:
                this.f6759b.run();
                return;
            case 1:
                try {
                    this.f6759b.run();
                    return;
                } catch (Throwable th) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ThreadPoolUtil", "error", th, new Object[0]);
                    return;
                }
            case 2:
                Runnable runnable = this.f6759b;
                if (runnable != null) {
                    runnable.run();
                    return;
                } else {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ThreadPoolUtil", "Cannot run null Runnable", null, new Object[0]);
                    return;
                }
            case 3:
                synchronized (aa.a.f180a) {
                    this.f6759b.run();
                    break;
                }
                return;
            case 4:
                try {
                    Process.setThreadPriority(-2);
                    break;
                } catch (Throwable unused) {
                }
                this.f6759b.run();
                return;
            case 5:
                try {
                    this.f6759b.run();
                    return;
                } catch (Exception e3) {
                    Log.e("TransportRuntime.".concat("Executor"), "Background execution failure.", e3);
                    return;
                }
            default:
                try {
                    this.f6759b.run();
                    return;
                } finally {
                    r8.e.f12791o.decrementAndGet();
                }
        }
    }

    public String toString() {
        switch (this.f6758a) {
            case 0:
                return this.f6759b.toString();
            default:
                return super.toString();
        }
    }

    public l0(Runnable runnable) {
        this.f6758a = 2;
        if (runnable == null) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ThreadPoolUtil", "Runnable cannot be null in SafeRunnable", null, new Object[0]);
        }
        this.f6759b = runnable;
    }
}
