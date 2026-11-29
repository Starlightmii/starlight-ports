package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m0 implements Runnable, Comparable, h0 {
    private volatile Object _heap;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11191b = -1;

    public m0(long j2) {
        this.f11190a = j2;
    }

    public final int a(long j2, n0 n0Var, o0 o0Var) {
        synchronized (this) {
            if (this._heap == a0.f10987b) {
                return 2;
            }
            synchronized (n0Var) {
                try {
                    m0[] m0VarArr = n0Var.f11183a;
                    m0 m0Var = m0VarArr != null ? m0VarArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o0.f11193g;
                    o0Var.getClass();
                    if (o0.f11195i.get(o0Var) != 0) {
                        return 1;
                    }
                    if (m0Var == null) {
                        n0Var.c = j2;
                    } else {
                        long j3 = m0Var.f11190a;
                        if (j3 - j2 < 0) {
                            j2 = j3;
                        }
                        if (j2 - n0Var.c > 0) {
                            n0Var.c = j2;
                        }
                    }
                    long j4 = this.f11190a;
                    long j10 = n0Var.c;
                    if (j4 - j10 < 0) {
                        this.f11190a = j10;
                    }
                    n0Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void c(n0 n0Var) {
        if (this._heap == a0.f10987b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = n0Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j2 = this.f11190a - ((m0) obj).f11190a;
        if (j2 > 0) {
            return 1;
        }
        return j2 < 0 ? -1 : 0;
    }

    @Override // kotlinx.coroutines.h0
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                com.google.gson.internal.b bVar = a0.f10987b;
                if (obj == bVar) {
                    return;
                }
                n0 n0Var = obj instanceof n0 ? (n0) obj : null;
                if (n0Var != null) {
                    synchronized (n0Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof kotlinx.coroutines.internal.t ? (kotlinx.coroutines.internal.t) obj2 : null) != null) {
                            n0Var.b(this.f11191b);
                        }
                    }
                }
                this._heap = bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.f11190a + ']';
    }
}
