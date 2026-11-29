package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class pd implements Runnable {
    public /* synthetic */ AtomicReference a;
    public /* synthetic */ i7 b;
    public /* synthetic */ ReentrantLock c;
    public /* synthetic */ AtomicBoolean d;
    public /* synthetic */ Condition e;

    @Override // java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock = this.c;
        try {
            this.a.set(this.b.call());
        } catch (Exception unused) {
        }
        reentrantLock.lock();
        try {
            this.d.set(false);
            this.e.signal();
        } finally {
            reentrantLock.unlock();
        }
    }
}
