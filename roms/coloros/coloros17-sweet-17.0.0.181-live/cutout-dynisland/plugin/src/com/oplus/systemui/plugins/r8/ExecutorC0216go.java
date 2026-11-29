package com.oplus.systemui.plugins.r8;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.go, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0216go implements Executor {
    public final ExecutorC0389n2 b;
    public final ArrayDeque c;
    public Runnable d;

    public ExecutorC0216go() {
        ExecutorC0389n2 executorC0389n2 = C0417o2.f;
        this.c = new ArrayDeque();
        this.b = executorC0389n2;
    }

    public final synchronized void a() {
        Runnable runnable = (Runnable) this.c.poll();
        this.d = runnable;
        if (runnable != null) {
            this.b.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        this.c.offer(new RunnableC0192g0(10, this, runnable));
        if (this.d == null) {
            a();
        }
    }
}
