package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements f {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.coroutines.jvm.internal.SuspendLambda, sf.c] */
    @Override // kotlinx.coroutines.flow.f
    public final Object collect(g gVar, kotlin.coroutines.c cVar) throws Throwable {
        AbstractFlow$collect$1 abstractFlow$collect$1;
        SafeCollector safeCollector;
        if (cVar instanceof AbstractFlow$collect$1) {
            abstractFlow$collect$1 = (AbstractFlow$collect$1) cVar;
            int i9 = abstractFlow$collect$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                abstractFlow$collect$1.label = i9 - Integer.MIN_VALUE;
            } else {
                abstractFlow$collect$1 = new AbstractFlow$collect$1(this, cVar);
            }
        } else {
            abstractFlow$collect$1 = new AbstractFlow$collect$1(this, cVar);
        }
        Object obj = abstractFlow$collect$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = abstractFlow$collect$1.label;
        kotlin.n nVar = kotlin.n.f10928a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            safeCollector = (SafeCollector) abstractFlow$collect$1.L$0;
            try {
                kotlin.d.b(obj);
                safeCollector.releaseIntercepted();
                return nVar;
            } catch (Throwable th) {
                th = th;
                safeCollector.releaseIntercepted();
                throw th;
            }
        }
        kotlin.d.b(obj);
        SafeCollector safeCollector2 = new SafeCollector(gVar, abstractFlow$collect$1.getContext());
        try {
            abstractFlow$collect$1.L$0 = safeCollector2;
            abstractFlow$collect$1.label = 1;
            try {
                Object objInvoke = ((e2) this).f11076a.invoke(safeCollector2, abstractFlow$collect$1);
                if (objInvoke != coroutineSingletons) {
                    objInvoke = nVar;
                }
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                safeCollector = safeCollector2;
                safeCollector.releaseIntercepted();
                return nVar;
            } catch (Throwable th2) {
                th = th2;
                safeCollector = safeCollector2;
                safeCollector.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
