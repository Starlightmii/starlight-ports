package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.lang.invoke.VarHandle;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class qd {
    public Object a;
    public HandlerThread b;
    public Handler c;
    public nd d;
    public int e;
    public int f;
    public String g;

    public final void a(Runnable runnable) {
        synchronized (this.a) {
            try {
                if (this.b == null) {
                    HandlerThread handlerThread = new HandlerThread(this.g, this.f);
                    this.b = handlerThread;
                    handlerThread.start();
                    this.c = new Handler(this.b.getLooper(), this.d);
                }
                this.c.removeMessages(0);
                Handler handler = this.c;
                handler.sendMessage(handler.obtainMessage(1, runnable));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object b(i7 i7Var, int i) {
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition conditionNewCondition = reentrantLock.newCondition();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        pd pdVar = new pd();
        pdVar.a = atomicReference;
        pdVar.b = i7Var;
        pdVar.c = reentrantLock;
        pdVar.d = atomicBoolean;
        pdVar.e = conditionNewCondition;
        VarHandle.storeStoreFence();
        a(pdVar);
        reentrantLock.lock();
        try {
            if (!atomicBoolean.get()) {
                Object obj = atomicReference.get();
                reentrantLock.unlock();
                return obj;
            }
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            do {
                try {
                    nanos = conditionNewCondition.awaitNanos(nanos);
                } catch (InterruptedException unused) {
                }
                if (!atomicBoolean.get()) {
                    Object obj2 = atomicReference.get();
                    reentrantLock.unlock();
                    return obj2;
                }
            } while (nanos > 0);
            throw new InterruptedException("timeout");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
