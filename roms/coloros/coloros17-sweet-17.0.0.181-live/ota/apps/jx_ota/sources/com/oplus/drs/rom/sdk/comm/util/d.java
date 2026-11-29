package com.oplus.drs.rom.sdk.comm.util;

import com.google.common.util.concurrent.l0;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f7738b;

    public d(int i9) {
        this.f7737a = i9;
        switch (i9) {
            case 1:
                this.f7738b = new AtomicInteger(0);
                break;
            case 2:
                this.f7738b = new AtomicInteger(1);
                break;
            default:
                this.f7738b = new AtomicInteger(1);
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f7737a) {
            case 0:
                return new Thread(new l0(runnable, 1), "DRS-OBus-" + this.f7738b.getAndIncrement());
            case 1:
                Thread thread = new Thread(runnable);
                thread.setName(String.format("arch_disk_io_%d", Integer.valueOf(this.f7738b.getAndIncrement())));
                return thread;
            default:
                Locale locale = Locale.US;
                Thread thread2 = new Thread(new l0(runnable, 4), androidx.view.e.f(this.f7738b.getAndIncrement(), "DRS-IPC-"));
                thread2.setDaemon(false);
                return thread2;
        }
    }
}
