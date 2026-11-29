package com.oplus.ota.enterprise.download;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8021a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f8021a) {
            case 0:
                return new Thread(runnable, "EnterpriseTaskProcessor");
            case 1:
                Thread thread = new Thread(runnable, "drs-sdk-rule-sync");
                thread.setDaemon(true);
                return thread;
            case 2:
                return new Thread(runnable, "TaskProcessor");
            case 3:
                Thread thread2 = new Thread(runnable, "drs-ipc-idle-unbind");
                thread2.setDaemon(true);
                return thread2;
            default:
                Thread thread3 = new Thread(runnable, "drs-sdk-rule-sync");
                thread3.setDaemon(true);
                return thread3;
        }
    }
}
