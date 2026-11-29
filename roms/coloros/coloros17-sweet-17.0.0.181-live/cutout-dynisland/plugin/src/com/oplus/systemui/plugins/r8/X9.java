package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public abstract class X9 implements Runnable, Comparable, V8 {
    private volatile Object _heap;
    public long b;
    public int c = -1;

    public X9(long j) {
        this.b = j;
    }

    public final int a(long j, Y9 y9, kotlinx.coroutines.e eVar) {
        synchronized (this) {
            if (this._heap == AbstractC0324kl.f) {
                return 2;
            }
            synchronized (y9) {
                try {
                    X9[] x9Arr = y9.a;
                    X9 x9 = x9Arr != null ? x9Arr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.e.g;
                    eVar.getClass();
                    if (kotlinx.coroutines.e.i.get(eVar) != 0) {
                        return 1;
                    }
                    if (x9 == null) {
                        y9.c = j;
                    } else {
                        long j2 = x9.b;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - y9.c > 0) {
                            y9.c = j;
                        }
                    }
                    long j3 = this.b;
                    long j4 = y9.c;
                    if (j3 - j4 < 0) {
                        this.b = j4;
                    }
                    y9.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void c(Y9 y9) {
        if (this._heap == AbstractC0324kl.f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = y9;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.b - ((X9) obj).b;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    @Override // com.oplus.systemui.plugins.r8.V8
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                C0248i0 c0248i0 = AbstractC0324kl.f;
                if (obj == c0248i0) {
                    return;
                }
                Y9 y9 = obj instanceof Y9 ? (Y9) obj : null;
                if (y9 != null) {
                    synchronized (y9) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof An ? (An) obj2 : null) != null) {
                            y9.b(this.c);
                        }
                    }
                }
                this._heap = c0248i0;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.b + ']';
    }
}
