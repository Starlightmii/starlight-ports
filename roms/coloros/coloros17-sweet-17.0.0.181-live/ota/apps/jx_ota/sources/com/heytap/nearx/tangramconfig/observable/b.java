package com.heytap.nearx.tangramconfig.observable;

import com.oplus.drs.rom.sdk.comm.log.c;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f7138b;

    public /* synthetic */ b(Runnable runnable, int i9) {
        this.f7137a = i9;
        this.f7138b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7137a) {
            case 0:
                Scheduler.MainWorker.schedule$lambda$0(this.f7138b);
                return;
            default:
                Runnable task = this.f7138b;
                j.g(task, "$task");
                ThreadLocal threadLocal = com.oplus.drs.track.init.j.f7836a;
                threadLocal.set(Boolean.TRUE);
                try {
                    task.run();
                    break;
                } catch (Throwable th) {
                    try {
                        c.c("SdkInitExecutor", "init task error", th, new Object[0]);
                    } finally {
                        threadLocal.remove();
                    }
                    break;
                }
                return;
        }
    }
}
