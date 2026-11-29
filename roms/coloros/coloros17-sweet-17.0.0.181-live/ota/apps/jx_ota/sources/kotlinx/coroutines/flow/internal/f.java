package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends d {
    public final kotlinx.coroutines.flow.f d;

    public f(kotlinx.coroutines.flow.f fVar, kotlin.coroutines.i iVar, int i9, BufferOverflow bufferOverflow) {
        super(iVar, i9, bufferOverflow);
        this.d = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // kotlinx.coroutines.flow.internal.d, kotlinx.coroutines.flow.f
    public final Object collect(kotlinx.coroutines.flow.g gVar, kotlin.coroutines.c cVar) throws Throwable {
        Object objCollect;
        kotlin.n nVar = kotlin.n.f10928a;
        if (this.f11094b == -3) {
            kotlin.coroutines.i context = cVar.getContext();
            Boolean bool = Boolean.FALSE;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(0);
            kotlin.coroutines.i iVar = this.f11093a;
            kotlin.coroutines.i iVarPlus = !((Boolean) iVar.fold(bool, rVar)).booleanValue() ? context.plus(iVar) : a0.h(context, iVar, false);
            if (kotlin.jvm.internal.j.b(iVarPlus, context)) {
                objCollect = g(gVar, cVar);
                if (objCollect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return nVar;
                }
            } else {
                kotlin.coroutines.d dVar = kotlin.coroutines.d.f10886a;
                if (kotlin.jvm.internal.j.b(iVarPlus.get(dVar), context.get(dVar))) {
                    kotlin.coroutines.i context2 = cVar.getContext();
                    if (!(gVar instanceof u) && !(gVar instanceof q)) {
                        gVar = new x(gVar, context2);
                    }
                    objCollect = b.c(iVarPlus, gVar, kotlinx.coroutines.internal.a.m(iVarPlus), new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), cVar);
                    if (objCollect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        return nVar;
                    }
                } else {
                    objCollect = super.collect(gVar, cVar);
                    if (objCollect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        return nVar;
                    }
                }
            }
        } else {
            objCollect = super.collect(gVar, cVar);
            if (objCollect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                return nVar;
            }
        }
        return objCollect;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final Object d(kotlinx.coroutines.channels.s sVar, kotlin.coroutines.c cVar) {
        Object objG = g(new u(sVar), cVar);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : kotlin.n.f10928a;
    }

    public abstract Object g(kotlinx.coroutines.flow.g gVar, kotlin.coroutines.c cVar);

    @Override // kotlinx.coroutines.flow.internal.d
    public final String toString() {
        return this.d + " -> " + super.toString();
    }
}
