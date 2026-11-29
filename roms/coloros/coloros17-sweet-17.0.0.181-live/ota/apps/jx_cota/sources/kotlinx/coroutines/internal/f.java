package kotlinx.coroutines.internal;

import java.lang.reflect.InvocationTargetException;
import ta.v;
import ta.w;

/* JADX INFO: loaded from: classes.dex */
public final class f extends ta.o implements Runnable, w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.scheduling.l f6761c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f6762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f6763f;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public f(kotlinx.coroutines.scheduling.l lVar, int i7) {
        this.f6761c = lVar;
        this.d = i7;
        if ((lVar instanceof w ? (w) lVar : null) == null) {
            int i10 = v.f9485a;
        }
        this.f6762e = new k();
        this.f6763f = new Object();
    }

    @Override // ta.o
    public final void E(aa.k kVar, Runnable runnable) {
        this.f6762e.a(runnable);
        if (this.runningWorkers >= this.d) {
            return;
        }
        synchronized (this.f6763f) {
            if (this.runningWorkers >= this.d) {
                return;
            }
            this.runningWorkers++;
            this.f6761c.E(this, this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        while (true) {
            int i7 = 0;
            while (true) {
                Runnable runnable = (Runnable) this.f6762e.d();
                if (runnable != null) {
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        ta.t.g(aa.l.f198a, th);
                    }
                    i7++;
                    if (i7 >= 16) {
                        this.f6761c.getClass();
                        this.f6761c.E(this, this);
                        return;
                    }
                }
            }
            synchronized (this.f6763f) {
                this.runningWorkers--;
                if (this.f6762e.c() == 0) {
                    return;
                } else {
                    this.runningWorkers++;
                }
            }
        }
    }
}
