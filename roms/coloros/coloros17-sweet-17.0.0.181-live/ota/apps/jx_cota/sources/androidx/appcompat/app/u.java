package androidx.appcompat.app;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f418a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f419b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f420c;
    public Runnable d;

    public u(v vVar) {
        this.f420c = vVar;
    }

    public final void a() {
        synchronized (this.f418a) {
            try {
                Runnable runnable = (Runnable) this.f419b.poll();
                this.d = runnable;
                if (runnable != null) {
                    this.f420c.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f418a) {
            try {
                this.f419b.add(new t(0, this, runnable));
                if (this.d == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
