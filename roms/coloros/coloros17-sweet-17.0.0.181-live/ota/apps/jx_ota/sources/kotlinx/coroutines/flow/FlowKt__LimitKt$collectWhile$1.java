package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
@nf.c(c = "kotlinx.coroutines.flow.FlowKt__LimitKt", f = "Limit.kt", l = {133}, m = "collectWhile")
final class FlowKt__LimitKt$collectWhile$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public FlowKt__LimitKt$collectWhile$1(kotlin.coroutines.c<? super FlowKt__LimitKt$collectWhile$1> cVar) {
        super(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AbortFlowException e3;
        i0 i0Var;
        this.result = obj;
        int i9 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i9;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i0Var = (i0) this.L$0;
            try {
                kotlin.d.b(obj);
            } catch (AbortFlowException e10) {
                e3 = e10;
                if (e3.owner != i0Var) {
                    throw e3;
                }
            }
            return kotlin.n.f10928a;
        }
        kotlin.d.b(obj);
        i0 i0Var2 = new i0();
        try {
            this.L$0 = i0Var2;
            this.label = 1;
            throw null;
        } catch (AbortFlowException e11) {
            e3 = e11;
            i0Var = i0Var2;
        }
        if (e3.owner != i0Var) {
            throw e3;
        }
        return kotlin.n.f10928a;
    }
}
