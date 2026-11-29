package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.gson.internal.b f10986a = new com.google.gson.internal.b("RESUME_TOKEN", 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.internal.b f10987b = new com.google.gson.internal.b("REMOVED_TASK", 2);
    public static final com.google.gson.internal.b c = new com.google.gson.internal.b("CLOSED_EMPTY", 2);
    public static final com.google.gson.internal.b d = new com.google.gson.internal.b("COMPLETING_ALREADY", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.gson.internal.b f10988e = new com.google.gson.internal.b("COMPLETING_WAITING_CHILDREN", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.gson.internal.b f10989f = new com.google.gson.internal.b("COMPLETING_RETRY", 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.gson.internal.b f10990g = new com.google.gson.internal.b("TOO_LATE_TO_CANCEL", 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.gson.internal.b f10991h = new com.google.gson.internal.b("SEALED", 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j0 f10992i = new j0(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final j0 f10993j = new j0(true);

    public static final kotlinx.coroutines.internal.c a(kotlin.coroutines.i iVar) {
        if (iVar.get(v.f11258b) == null) {
            iVar = iVar.plus(new x0(null));
        }
        return new kotlinx.coroutines.internal.c(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final CoroutineSingletons b(ContinuationImpl continuationImpl) {
        DelayKt$awaitCancellation$1 delayKt$awaitCancellation$1;
        if (continuationImpl instanceof DelayKt$awaitCancellation$1) {
            delayKt$awaitCancellation$1 = (DelayKt$awaitCancellation$1) continuationImpl;
            int i9 = delayKt$awaitCancellation$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                delayKt$awaitCancellation$1.label = i9 - Integer.MIN_VALUE;
            } else {
                delayKt$awaitCancellation$1 = new DelayKt$awaitCancellation$1(continuationImpl);
            }
        } else {
            delayKt$awaitCancellation$1 = new DelayKt$awaitCancellation$1(continuationImpl);
        }
        Object obj = delayKt$awaitCancellation$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = delayKt$awaitCancellation$1.label;
        if (i10 == 0) {
            kotlin.d.b(obj);
            delayKt$awaitCancellation$1.label = 1;
            i iVar = new i(1, v6.a.A(delayKt$awaitCancellation$1));
            iVar.v();
            if (iVar.u() == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    public static final void c(kotlin.coroutines.i iVar, CancellationException cancellationException) {
        w0 w0Var = (w0) iVar.get(v.f11258b);
        if (w0Var != null) {
            w0Var.b(cancellationException);
        }
    }

    public static final Object d(sf.c cVar, kotlin.coroutines.c cVar2) throws Throwable {
        kotlinx.coroutines.internal.p pVar = new kotlinx.coroutines.internal.p(cVar2, cVar2.getContext());
        Object objP = a.a.P(pVar, pVar, cVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objP;
    }

    public static final Object e(long j2, ContinuationImpl continuationImpl) {
        kotlin.n nVar = kotlin.n.f10928a;
        if (j2 <= 0) {
            return nVar;
        }
        i iVar = new i(1, v6.a.A(continuationImpl));
        iVar.v();
        if (j2 < Long.MAX_VALUE) {
            i(iVar.f11146e).f(j2, iVar);
        }
        Object objU = iVar.u();
        return objU == CoroutineSingletons.COROUTINE_SUSPENDED ? objU : nVar;
    }

    public static final long f(long j2) {
        if (j2 <= 0) {
            return 0L;
        }
        if (j2 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return 1000000 * j2;
    }

    public static final void g(kotlin.coroutines.i iVar) {
        w0 w0Var = (w0) iVar.get(v.f11258b);
        if (w0Var != null && !w0Var.a()) {
            throw w0Var.q();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    public static final kotlin.coroutines.i h(kotlin.coroutines.i iVar, kotlin.coroutines.i iVar2, boolean z10) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) iVar.fold(bool, new r(0))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) iVar2.fold(bool, new r(0))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return iVar.plus(iVar2);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = iVar2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        kotlin.coroutines.i iVar3 = (kotlin.coroutines.i) iVar.fold(emptyCoroutineContext, new r(1));
        if (zBooleanValue2) {
            ref$ObjectRef.element = ((kotlin.coroutines.i) ref$ObjectRef.element).fold(emptyCoroutineContext, new r(2));
        }
        return iVar3.plus((kotlin.coroutines.i) ref$ObjectRef.element);
    }

    public static final d0 i(kotlin.coroutines.i iVar) {
        kotlin.coroutines.g gVar = iVar.get(kotlin.coroutines.d.f10886a);
        d0 d0Var = gVar instanceof d0 ? (d0) gVar : null;
        return d0Var == null ? c0.f11003a : d0Var;
    }

    public static final String j(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final w0 k(kotlin.coroutines.i iVar) {
        w0 w0Var = (w0) iVar.get(v.f11258b);
        if (w0Var != null) {
            return w0Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + iVar).toString());
    }

    public static final i l(kotlin.coroutines.c cVar) {
        i iVar;
        i iVar2;
        if (!(cVar instanceof kotlinx.coroutines.internal.e)) {
            return new i(1, cVar);
        }
        kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) cVar;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.e.f11159h;
            Object obj = atomicReferenceFieldUpdater.get(eVar);
            com.google.gson.internal.b bVar = kotlinx.coroutines.internal.a.c;
            iVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(eVar, bVar);
                iVar2 = null;
                break;
            }
            if (obj instanceof i) {
                if (atomicReferenceFieldUpdater.compareAndSet(eVar, obj, bVar)) {
                    iVar2 = (i) obj;
                    break;
                }
            } else if (obj != bVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (iVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i.f11144g;
            Object obj2 = atomicReferenceFieldUpdater2.get(iVar2);
            if (!(obj2 instanceof p) || ((p) obj2).d == null) {
                i.f11143f.set(iVar2, 536870911);
                atomicReferenceFieldUpdater2.set(iVar2, b.f10996a);
                iVar = iVar2;
            } else {
                iVar2.s();
            }
            if (iVar != null) {
                return iVar;
            }
        }
        return new i(2, cVar);
    }

    public static final void m(kotlin.coroutines.i iVar, Throwable th) {
        try {
            xf.b bVar = (xf.b) iVar.get(v.f11257a);
            if (bVar != null) {
                bVar.g(iVar, th);
            } else {
                kotlinx.coroutines.internal.a.f(iVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                hg.c.a(runtimeException, th);
                th = runtimeException;
            }
            kotlinx.coroutines.internal.a.f(iVar, th);
        }
    }

    public static h0 n(w0 w0Var, y0 y0Var) {
        return w0Var instanceof c1 ? ((c1) w0Var).P(true, y0Var) : w0Var.c(y0Var.j(), true, new JobKt__JobKt$invokeOnCompletion$1(y0Var));
    }

    public static final boolean o(int i9) {
        return i9 == 1 || i9 == 2;
    }

    public static k1 p(y yVar, kotlin.coroutines.a aVar, CoroutineStart coroutineStart, sf.c cVar, int i9) {
        kotlin.coroutines.i iVar = aVar;
        if ((i9 & 1) != 0) {
            iVar = EmptyCoroutineContext.INSTANCE;
        }
        if ((i9 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        kotlin.coroutines.i iVarQ = q(yVar, iVar);
        k1 d1Var = coroutineStart.isLazy() ? new d1(iVarQ, cVar) : new k1(iVarQ, true);
        coroutineStart.invoke(cVar, d1Var, d1Var);
        return d1Var;
    }

    public static final kotlin.coroutines.i q(y yVar, kotlin.coroutines.i iVar) {
        kotlin.coroutines.i iVarH = h(yVar.g(), iVar, true);
        ag.e eVar = g0.f11138a;
        return (iVarH == eVar || iVarH.get(kotlin.coroutines.d.f10886a) != null) ? iVarH : iVarH.plus(eVar);
    }

    public static final Object r(Object obj) {
        return obj instanceof q ? Result.m48constructorimpl(kotlin.d.a(((q) obj).f11206a)) : Result.m48constructorimpl(obj);
    }

    public static final void s(i iVar, kotlin.coroutines.c cVar, boolean z10) {
        Object obj = i.f11144g.get(iVar);
        Throwable thF = iVar.f(obj);
        Object objM48constructorimpl = Result.m48constructorimpl(thF != null ? kotlin.d.a(thF) : iVar.g(obj));
        if (!z10) {
            cVar.resumeWith(objM48constructorimpl);
            return;
        }
        kotlin.jvm.internal.j.e(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) cVar;
        ContinuationImpl continuationImpl = eVar.f11160e;
        kotlin.coroutines.i context = continuationImpl.getContext();
        Object objN = kotlinx.coroutines.internal.a.n(context, eVar.f11162g);
        r1 r1VarW = objN != kotlinx.coroutines.internal.a.d ? w(continuationImpl, context, objN) : null;
        try {
            continuationImpl.resumeWith(objM48constructorimpl);
        } finally {
            if (r1VarW == null || r1VarW.e0()) {
                kotlinx.coroutines.internal.a.i(context, objN);
            }
        }
    }

    public static final String t(kotlin.coroutines.c cVar) {
        Object objM48constructorimpl;
        if (cVar instanceof kotlinx.coroutines.internal.e) {
            return ((kotlinx.coroutines.internal.e) cVar).toString();
        }
        try {
            objM48constructorimpl = Result.m48constructorimpl(cVar + '@' + j(cVar));
        } catch (Throwable th) {
            objM48constructorimpl = Result.m48constructorimpl(kotlin.d.a(th));
        }
        if (Result.m51exceptionOrNullimpl(objM48constructorimpl) != null) {
            objM48constructorimpl = cVar.getClass().getName() + '@' + j(cVar);
        }
        return (String) objM48constructorimpl;
    }

    public static final long u(long j2) {
        int i9 = kotlin.time.b.c;
        boolean z10 = j2 > 0;
        if (!z10) {
            if (z10) {
                throw new NoWhenBranchMatchedException();
            }
            return 0L;
        }
        long jN0 = o9.e.n0(999999L, DurationUnit.NANOSECONDS);
        if (kotlin.time.b.c(j2)) {
            if (kotlin.time.b.c(jN0) && (j2 ^ jN0) < 0) {
                throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
            }
        } else if (kotlin.time.b.c(jN0)) {
            j2 = jN0;
        } else {
            int i10 = ((int) j2) & 1;
            if (i10 == (((int) jN0) & 1)) {
                long j3 = (j2 >> 1) + (jN0 >> 1);
                if (i10 == 0) {
                    if (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) {
                        j2 = o9.e.m(j3 / ((long) 1000000));
                    } else {
                        j2 = j3 << 1;
                        int i11 = kotlin.time.c.f10981a;
                    }
                } else if (-4611686018426L > j3 || j3 >= 4611686018427L) {
                    j2 = o9.e.m(hg.c.j(j3));
                } else {
                    j2 = (j3 * ((long) 1000000)) << 1;
                    int i12 = kotlin.time.c.f10981a;
                }
            } else {
                j2 = i10 == 1 ? kotlin.time.b.a(j2 >> 1, jN0 >> 1) : kotlin.time.b.a(jN0 >> 1, j2 >> 1);
            }
        }
        return ((((int) j2) & 1) != 1 || kotlin.time.b.c(j2)) ? kotlin.time.b.d(j2, DurationUnit.MILLISECONDS) : j2 >> 1;
    }

    public static final Object v(Object obj) {
        t0 t0Var;
        u0 u0Var = obj instanceof u0 ? (u0) obj : null;
        return (u0Var == null || (t0Var = u0Var.f11255a) == null) ? obj : t0Var;
    }

    public static final r1 w(kotlin.coroutines.c cVar, kotlin.coroutines.i iVar, Object obj) {
        r1 r1Var = null;
        if (!(cVar instanceof nf.b)) {
            return null;
        }
        if (iVar.get(s1.f11211a) != null) {
            nf.b callerFrame = (nf.b) cVar;
            while (!(callerFrame instanceof e0) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof r1) {
                    r1Var = (r1) callerFrame;
                    break;
                }
            }
            if (r1Var != null) {
                r1Var.f0(iVar, obj);
            }
        }
        return r1Var;
    }

    public static final Object x(kotlin.coroutines.a aVar, sf.c cVar, SuspendLambda suspendLambda) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        Object objV;
        kotlin.coroutines.i context = suspendLambda.getContext();
        kotlin.coroutines.i iVarPlus = !((Boolean) aVar.fold(Boolean.FALSE, new r(0))).booleanValue() ? context.plus(aVar) : h(context, aVar, false);
        g(iVarPlus);
        if (iVarPlus == context) {
            kotlinx.coroutines.internal.p pVar = new kotlinx.coroutines.internal.p(suspendLambda, iVarPlus);
            objV = a.a.P(pVar, pVar, cVar);
        } else {
            kotlin.coroutines.d dVar = kotlin.coroutines.d.f10886a;
            if (kotlin.jvm.internal.j.b(iVarPlus.get(dVar), context.get(dVar))) {
                r1 r1Var = new r1(iVarPlus, suspendLambda);
                kotlin.coroutines.i iVar = r1Var.c;
                Object objN = kotlinx.coroutines.internal.a.n(iVar, null);
                try {
                    Object objP = a.a.P(r1Var, r1Var, cVar);
                    kotlinx.coroutines.internal.a.i(iVar, objN);
                    objV = objP;
                } catch (Throwable th) {
                    kotlinx.coroutines.internal.a.i(iVar, objN);
                    throw th;
                }
            } else {
                e0 e0Var = new e0(suspendLambda, iVarPlus);
                v6.a.d0(cVar, e0Var, e0Var);
                do {
                    atomicIntegerFieldUpdater = e0.f11061e;
                    int i9 = atomicIntegerFieldUpdater.get(e0Var);
                    if (i9 != 0) {
                        if (i9 != 2) {
                            throw new IllegalStateException("Already suspended");
                        }
                        objV = v(c1.f11004a.get(e0Var));
                        if (objV instanceof q) {
                            throw ((q) objV).f11206a;
                        }
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(e0Var, 0, 1));
                objV = CoroutineSingletons.COROUTINE_SUSPENDED;
            }
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objV;
    }
}
