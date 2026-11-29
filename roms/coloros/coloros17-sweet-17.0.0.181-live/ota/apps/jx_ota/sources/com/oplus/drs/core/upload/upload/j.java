package com.oplus.drs.core.upload.upload;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f7651a = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f7652b = new ArrayDeque();
    public final ExecutorService c;
    public Runnable d;

    public j(ExecutorService executorService) {
        this.c = executorService;
    }

    public final synchronized void a(Runnable runnable) {
        this.f7651a.offer(new a5.e(10, this, runnable));
        if (this.d == null) {
            b();
        }
    }

    public final synchronized void b() {
        try {
            Runnable runnable = (Runnable) this.f7651a.poll();
            this.d = runnable;
            if (runnable == null) {
                this.d = (Runnable) this.f7652b.poll();
            }
            Runnable runnable2 = this.d;
            if (runnable2 != null) {
                this.c.execute(runnable2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        a(runnable);
    }
}
