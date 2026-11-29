package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends FutureTask implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f6749a;

    public e0(com.oplus.anim.u uVar) {
        super(uVar);
        this.f6749a = new q();
    }

    @Override // com.google.common.util.concurrent.d0
    public final void addListener(Runnable runnable, Executor executor) {
        q qVar = this.f6749a;
        qVar.getClass();
        com.google.common.base.y.l(executor, "Executor was null.");
        synchronized (qVar) {
            try {
                if (qVar.f6769b) {
                    q.a(runnable, executor);
                } else {
                    qVar.f6768a = new sd.a(runnable, executor, qVar.f6768a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        q qVar = this.f6749a;
        synchronized (qVar) {
            try {
                if (qVar.f6769b) {
                    return;
                }
                qVar.f6769b = true;
                sd.a aVar = qVar.f6768a;
                sd.a aVar2 = null;
                qVar.f6768a = null;
                while (aVar != null) {
                    sd.a aVar3 = (sd.a) aVar.c;
                    aVar.c = aVar2;
                    aVar2 = aVar;
                    aVar = aVar3;
                }
                while (aVar2 != null) {
                    q.a((Runnable) aVar2.f13067a, (Executor) aVar2.f13068b);
                    aVar2 = (sd.a) aVar2.c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j2);
        return nanos <= 2147483647999999999L ? super.get(j2, timeUnit) : super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
