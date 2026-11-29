package com.oplus.systemui.plugins.r8;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class Ij implements ThreadFactory {
    public final /* synthetic */ int a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                return new Hj(runnable);
            default:
                Thread thread = new Thread(runnable, "drs-sdk-rule-sync");
                thread.setDaemon(true);
                return thread;
        }
    }
}
