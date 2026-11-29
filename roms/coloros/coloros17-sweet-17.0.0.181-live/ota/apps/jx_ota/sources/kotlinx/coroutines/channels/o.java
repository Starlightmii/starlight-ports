package kotlinx.coroutines.channels;

import java.lang.reflect.InvocationTargetException;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.t1;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final BufferOverflow f11052s;

    public o(int i9, BufferOverflow bufferOverflow, sf.b bVar) {
        super(i9, bVar);
        this.f11052s = bufferOverflow;
        if (bufferOverflow != BufferOverflow.SUSPEND) {
            if (i9 < 1) {
                throw new IllegalArgumentException(androidx.view.e.h(i9, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + kotlin.jvm.internal.l.a(e.class).b() + " instead").toString());
        }
    }

    @Override // kotlinx.coroutines.channels.e
    public final boolean D() {
        return this.f11052s == BufferOverflow.DROP_OLDEST;
    }

    @Override // kotlinx.coroutines.channels.e
    public final void J(kotlinx.coroutines.selects.f fVar, Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objQ = Q(obj, false);
        if (!(objQ instanceof k)) {
            fVar.e(kotlin.n.f10928a);
        } else {
            if (!(objQ instanceof j)) {
                throw new IllegalStateException("unreachable");
            }
            l.a(objQ);
            fVar.e(f.f11036l);
        }
    }

    public final Object Q(Object obj, boolean z10) throws IllegalAccessException, InvocationTargetException {
        m mVar;
        sf.b bVar;
        UndeliveredElementException undeliveredElementExceptionB;
        BufferOverflow bufferOverflow = BufferOverflow.DROP_LATEST;
        kotlin.n nVar = kotlin.n.f10928a;
        if (this.f11052s == bufferOverflow) {
            Object objU = super.u(obj);
            if (!(objU instanceof k) || (objU instanceof j)) {
                return objU;
            }
            if (!z10 || (bVar = this.f11026b) == null || (undeliveredElementExceptionB = kotlinx.coroutines.internal.a.b(bVar, obj, null)) == null) {
                return nVar;
            }
            throw undeliveredElementExceptionB;
        }
        Object obj2 = f.d;
        m mVar2 = (m) e.f11020h.get(this);
        while (true) {
            long andIncrement = e.d.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zA = A(andIncrement, false);
            long j3 = f.f11028b;
            long j4 = j2 / j3;
            int i9 = (int) (j2 % j3);
            if (mVar2.c != j4) {
                m mVarA = e.a(this, j4, mVar2);
                if (mVarA != null) {
                    mVar = mVarA;
                } else if (zA) {
                    return new j(x());
                }
            } else {
                mVar = mVar2;
            }
            int iH = e.h(this, mVar, i9, obj, j2, obj2, zA);
            if (iH == 0) {
                mVar.a();
                return nVar;
            }
            if (iH == 1) {
                return nVar;
            }
            if (iH == 2) {
                if (zA) {
                    mVar.i();
                    return new j(x());
                }
                t1 t1Var = obj2 instanceof t1 ? (t1) obj2 : null;
                if (t1Var != null) {
                    e.d(this, t1Var, mVar, i9);
                }
                o((mVar.c * j3) + ((long) i9));
                return nVar;
            }
            if (iH == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iH == 4) {
                if (j2 < e.f11017e.get(this)) {
                    mVar.a();
                }
                return new j(x());
            }
            if (iH == 5) {
                mVar.a();
            }
            mVar2 = mVar;
        }
    }

    @Override // kotlinx.coroutines.channels.e, kotlinx.coroutines.channels.v
    public final Object u(Object obj) {
        return Q(obj, false);
    }

    @Override // kotlinx.coroutines.channels.e, kotlinx.coroutines.channels.v
    public final Object v(Object obj, kotlin.coroutines.c cVar) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionB;
        Object objQ = Q(obj, true);
        if (!(objQ instanceof j)) {
            return kotlin.n.f10928a;
        }
        l.a(objQ);
        sf.b bVar = this.f11026b;
        if (bVar == null || (undeliveredElementExceptionB = kotlinx.coroutines.internal.a.b(bVar, obj, null)) == null) {
            throw x();
        }
        hg.c.a(undeliveredElementExceptionB, x());
        throw undeliveredElementExceptionB;
    }
}
