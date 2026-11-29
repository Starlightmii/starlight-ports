package kotlinx.coroutines.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.n0;

/* JADX INFO: loaded from: classes2.dex */
public class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11182b = AtomicIntegerFieldUpdater.newUpdater(t.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0[] f11183a;

    public final void a(m0 m0Var) {
        m0Var.c((n0) this);
        m0[] m0VarArr = this.f11183a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f11182b;
        if (m0VarArr == null) {
            m0VarArr = new m0[4];
            this.f11183a = m0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= m0VarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(m0VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            kotlin.jvm.internal.j.f(objArrCopyOf, "copyOf(...)");
            m0VarArr = (m0[]) objArrCopyOf;
            this.f11183a = m0VarArr;
        }
        int i9 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i9 + 1);
        m0VarArr[i9] = m0Var;
        m0Var.f11191b = i9;
        c(i9);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final m0 b(int i9) {
        int i10;
        int i11;
        Object[] objArr;
        int i12;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f11183a;
        kotlin.jvm.internal.j.d(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f11182b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i9 < atomicIntegerFieldUpdater.get(this)) {
            d(i9, atomicIntegerFieldUpdater.get(this));
            int i13 = (i9 - 1) / 2;
            if (i9 > 0) {
                m0 m0Var = objArr2[i9];
                kotlin.jvm.internal.j.d(m0Var);
                Object obj2 = objArr2[i13];
                kotlin.jvm.internal.j.d(obj2);
                if (m0Var.compareTo(obj2) < 0) {
                    d(i9, i13);
                    c(i13);
                } else {
                    while (true) {
                        i10 = i9 * 2;
                        i11 = i10 + 1;
                        if (i11 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f11183a;
                        kotlin.jvm.internal.j.d(objArr);
                        i12 = i10 + 2;
                        if (i12 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i12];
                            kotlin.jvm.internal.j.d(comparable3);
                            obj = objArr[i11];
                            kotlin.jvm.internal.j.d(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i12 = i11;
                            }
                        } else {
                            i12 = i11;
                        }
                        comparable = objArr[i9];
                        kotlin.jvm.internal.j.d(comparable);
                        comparable2 = objArr[i12];
                        kotlin.jvm.internal.j.d(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i9, i12);
                        i9 = i12;
                    }
                }
            } else {
                while (true) {
                    i10 = i9 * 2;
                    i11 = i10 + 1;
                    if (i11 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f11183a;
                    kotlin.jvm.internal.j.d(objArr);
                    i12 = i10 + 2;
                    if (i12 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i12];
                        kotlin.jvm.internal.j.d(comparable3);
                        obj = objArr[i11];
                        kotlin.jvm.internal.j.d(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i12 = i11;
                        }
                    } else {
                        i12 = i11;
                    }
                    comparable = objArr[i9];
                    kotlin.jvm.internal.j.d(comparable);
                    comparable2 = objArr[i12];
                    kotlin.jvm.internal.j.d(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i9, i12);
                    i9 = i12;
                }
            }
        }
        m0 m0Var2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        kotlin.jvm.internal.j.d(m0Var2);
        m0Var2.c(null);
        m0Var2.f11191b = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return m0Var2;
    }

    public final void c(int i9) {
        while (i9 > 0) {
            m0[] m0VarArr = this.f11183a;
            kotlin.jvm.internal.j.d(m0VarArr);
            int i10 = (i9 - 1) / 2;
            m0 m0Var = m0VarArr[i10];
            kotlin.jvm.internal.j.d(m0Var);
            m0 m0Var2 = m0VarArr[i9];
            kotlin.jvm.internal.j.d(m0Var2);
            if (m0Var.compareTo(m0Var2) <= 0) {
                return;
            }
            d(i9, i10);
            i9 = i10;
        }
    }

    public final void d(int i9, int i10) {
        m0[] m0VarArr = this.f11183a;
        kotlin.jvm.internal.j.d(m0VarArr);
        m0 m0Var = m0VarArr[i10];
        kotlin.jvm.internal.j.d(m0Var);
        m0 m0Var2 = m0VarArr[i9];
        kotlin.jvm.internal.j.d(m0Var2);
        m0VarArr[i9] = m0Var;
        m0VarArr[i10] = m0Var2;
        m0Var.f11191b = i9;
        m0Var2.f11191b = i10;
    }
}
