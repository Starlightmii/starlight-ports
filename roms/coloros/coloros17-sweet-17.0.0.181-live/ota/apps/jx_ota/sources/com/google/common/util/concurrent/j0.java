package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends AbstractFuture.e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f6755a;

    public j0(Runnable runnable) {
        runnable.getClass();
        this.f6755a = runnable;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String pendingToString() {
        return "task=[" + this.f6755a + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f6755a.run();
        } catch (Throwable th) {
            setException(th);
            throw th;
        }
    }
}
