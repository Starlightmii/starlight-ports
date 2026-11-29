package com.oplus.systemui.plugins.r8;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC0389n2 implements Executor {
    public final /* synthetic */ int b;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.b) {
            case 0:
                C0417o2.L().d.e.execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
