package androidx.appcompat.app;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f486a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f487b = new ArrayDeque();
    public final n0 c;
    public Runnable d;

    public m0(n0 n0Var) {
        this.c = n0Var;
    }

    public final void a() {
        synchronized (this.f486a) {
            try {
                Runnable runnable = (Runnable) this.f487b.poll();
                this.d = runnable;
                if (runnable != null) {
                    this.c.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f486a) {
            try {
                this.f487b.add(new l0(0, this, runnable));
                if (this.d == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
