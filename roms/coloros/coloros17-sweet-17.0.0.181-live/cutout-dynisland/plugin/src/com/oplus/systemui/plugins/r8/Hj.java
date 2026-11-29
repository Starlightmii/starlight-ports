package com.oplus.systemui.plugins.r8;

import android.os.Process;

/* JADX INFO: loaded from: classes2.dex */
public final class Hj extends Thread {
    public final int b;

    public Hj(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.b = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.b);
        super.run();
    }
}
