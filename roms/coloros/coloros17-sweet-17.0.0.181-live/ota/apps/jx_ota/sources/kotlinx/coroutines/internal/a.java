package kotlinx.coroutines.internal;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.n1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r1;
import kotlinx.coroutines.v;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.gson.internal.b f11150a = new com.google.gson.internal.b("CLOSED", 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.internal.b f11151b = new com.google.gson.internal.b("UNDEFINED", 2);
    public static final com.google.gson.internal.b c = new com.google.gson.internal.b("REUSABLE_CLAIMED", 2);
    public static final com.google.gson.internal.b d = new com.google.gson.internal.b("NO_THREAD_ELEMENTS", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final kotlinx.coroutines.r f11152e = new kotlinx.coroutines.r(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final kotlinx.coroutines.r f11153f = new kotlinx.coroutines.r(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final kotlinx.coroutines.r f11154g = new kotlinx.coroutines.r(6);

    public static final void a(sf.b bVar, Object obj, kotlin.coroutines.i iVar) throws IllegalAccessException, InvocationTargetException {
        UndeliveredElementException undeliveredElementExceptionB = b(bVar, obj, null);
        if (undeliveredElementExceptionB != null) {
            a0.m(iVar, undeliveredElementExceptionB);
        }
    }

    public static final UndeliveredElementException b(sf.b bVar, Object obj, UndeliveredElementException undeliveredElementException) throws IllegalAccessException, InvocationTargetException {
        try {
            bVar.invoke(obj);
        } catch (Throwable th) {
            if (undeliveredElementException == null || undeliveredElementException.getCause() == th) {
                return new UndeliveredElementException("Exception in undelivered element handler for " + obj, th);
            }
            hg.c.a(undeliveredElementException, th);
        }
        return undeliveredElementException;
    }

    public static final void c(int i9) {
        if (i9 < 1) {
            throw new IllegalArgumentException(androidx.view.e.f(i9, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final Object d(q qVar, long j2, sf.c cVar) {
        while (true) {
            if (qVar.c >= j2 && !qVar.c()) {
                return qVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f11155a;
            Object obj = atomicReferenceFieldUpdater.get(qVar);
            com.google.gson.internal.b bVar = f11150a;
            if (obj == bVar) {
                return bVar;
            }
            q qVar2 = (q) ((b) obj);
            if (qVar2 == null) {
                qVar2 = (q) cVar.invoke(Long.valueOf(qVar.c + 1), qVar);
                if (atomicReferenceFieldUpdater.compareAndSet(qVar, null, qVar2)) {
                    if (qVar.c()) {
                        qVar.e();
                    }
                }
            }
            qVar = qVar2;
        }
    }

    public static final q e(Object obj) {
        if (obj != f11150a) {
            return (q) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void f(kotlin.coroutines.i iVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        Throwable runtimeException;
        Iterator it = d.f11158a.iterator();
        while (it.hasNext()) {
            try {
                ((xf.b) it.next()).g(iVar, th);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    hg.c.a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            hg.c.a(th, new DiagnosticCoroutineContextException(iVar));
        } catch (Throwable unused2) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean g(Object obj) {
        return obj == f11150a;
    }

    public static final Object h(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void i(kotlin.coroutines.i iVar, Object obj) {
        if (obj == d) {
            return;
        }
        if (!(obj instanceof u)) {
            Object objFold = iVar.fold(null, f11153f);
            kotlin.jvm.internal.j.e(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((m1) objFold).restoreThreadContext(iVar, obj);
            return;
        }
        u uVar = (u) obj;
        m1[] m1VarArr = uVar.c;
        int length = m1VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i9 = length - 1;
            m1 m1Var = m1VarArr[length];
            kotlin.jvm.internal.j.d(m1Var);
            m1Var.restoreThreadContext(iVar, uVar.f11185b[length]);
            if (i9 < 0) {
                return;
            } else {
                length = i9;
            }
        }
    }

    public static final void j(Object obj, kotlin.coroutines.c cVar) {
        if (!(cVar instanceof e)) {
            cVar.resumeWith(obj);
            return;
        }
        e eVar = (e) cVar;
        Throwable thM51exceptionOrNullimpl = Result.m51exceptionOrNullimpl(obj);
        Object qVar = thM51exceptionOrNullimpl == null ? obj : new kotlinx.coroutines.q(thM51exceptionOrNullimpl, false);
        kotlinx.coroutines.u uVar = eVar.d;
        ContinuationImpl continuationImpl = eVar.f11160e;
        if (uVar.k(continuationImpl.getContext())) {
            eVar.f11161f = qVar;
            eVar.c = 1;
            uVar.g(continuationImpl.getContext(), eVar);
            return;
        }
        p0 p0VarA = n1.a();
        if (p0VarA.u()) {
            eVar.f11161f = qVar;
            eVar.c = 1;
            p0VarA.n(eVar);
            return;
        }
        p0VarA.r(true);
        try {
            w0 w0Var = (w0) continuationImpl.getContext().get(v.f11258b);
            if (w0Var == null || w0Var.a()) {
                Object obj2 = eVar.f11162g;
                kotlin.coroutines.i context = continuationImpl.getContext();
                Object objN = n(context, obj2);
                r1 r1VarW = objN != d ? a0.w(continuationImpl, context, objN) : null;
                try {
                    continuationImpl.resumeWith(obj);
                    if (r1VarW == null || r1VarW.e0()) {
                        i(context, objN);
                    }
                } catch (Throwable th) {
                    if (r1VarW == null || r1VarW.e0()) {
                        i(context, objN);
                    }
                    throw th;
                }
            } else {
                eVar.resumeWith(Result.m48constructorimpl(kotlin.d.a(w0Var.q())));
            }
            while (p0VarA.w()) {
            }
        } catch (Throwable th2) {
            try {
                eVar.i(th2);
            } finally {
                p0VarA.m(true);
            }
        }
    }

    public static final long k(String str, long j2, long j3, long j4) {
        String property;
        int i9 = s.f11181a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j2;
        }
        Long lX = kotlin.text.v.X(property);
        if (lX == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lX.longValue();
        if (j3 <= jLongValue && jLongValue <= j4) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j3 + ".." + j4 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int l(String str, int i9, int i10, int i11, int i12) {
        if ((i12 & 4) != 0) {
            i10 = 1;
        }
        if ((i12 & 8) != 0) {
            i11 = CborTagType.MAX_VALUE;
        }
        return (int) k(str, i9, i10, i11);
    }

    public static final Object m(kotlin.coroutines.i iVar) {
        Object objFold = iVar.fold(0, f11152e);
        kotlin.jvm.internal.j.d(objFold);
        return objFold;
    }

    public static final Object n(kotlin.coroutines.i iVar, Object obj) {
        if (obj == null) {
            obj = m(iVar);
        }
        if (obj == 0) {
            return d;
        }
        return obj instanceof Integer ? iVar.fold(new u(((Number) obj).intValue(), iVar), f11154g) : ((m1) obj).updateThreadContext(iVar);
    }
}
