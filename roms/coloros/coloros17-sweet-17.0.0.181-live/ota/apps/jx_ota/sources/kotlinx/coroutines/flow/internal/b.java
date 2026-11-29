package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.flow.a2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.coroutines.c[] f11091a = new kotlin.coroutines.c[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.internal.b f11092b = new com.google.gson.internal.b("NULL", 2);
    public static final com.google.gson.internal.b c = new com.google.gson.internal.b("UNINITIALIZED", 2);
    public static final com.google.gson.internal.b d = new com.google.gson.internal.b("DONE", 2);

    public static final Object a(kotlinx.coroutines.flow.g gVar, kotlinx.coroutines.flow.f[] fVarArr, sf.d dVar, SuspendLambda suspendLambda) throws Throwable {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(fVarArr, a2.f11065a, dVar, gVar, null);
        n nVar = new n(suspendLambda, suspendLambda.getContext());
        Object objP = a.a.P(nVar, nVar, combineKt$combineInternal$2);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : kotlin.n.f10928a;
    }

    public static /* synthetic */ kotlinx.coroutines.flow.f b(o oVar, e1 e1Var, int i9, BufferOverflow bufferOverflow, int i10) {
        kotlin.coroutines.i iVar = e1Var;
        if ((i10 & 1) != 0) {
            iVar = EmptyCoroutineContext.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            i9 = -3;
        }
        if ((i10 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return oVar.a(iVar, i9, bufferOverflow);
    }

    public static final Object c(kotlin.coroutines.i iVar, Object obj, Object obj2, sf.c cVar, kotlin.coroutines.c frame) {
        Object objInvoke;
        Object objN = kotlinx.coroutines.internal.a.n(iVar, obj2);
        try {
            v vVar = new v(frame, iVar);
            if (cVar instanceof BaseContinuationImpl) {
                kotlin.jvm.internal.n.a(2, cVar);
                objInvoke = cVar.invoke(obj, vVar);
            } else {
                objInvoke = v6.a.g0(cVar, obj, vVar);
            }
            kotlinx.coroutines.internal.a.i(iVar, objN);
            if (objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED) {
                kotlin.jvm.internal.j.g(frame, "frame");
            }
            return objInvoke;
        } catch (Throwable th) {
            kotlinx.coroutines.internal.a.i(iVar, objN);
            throw th;
        }
    }
}
