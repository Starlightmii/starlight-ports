package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "firstOrNull")
final class FlowKt__ReduceKt$firstOrNull$3<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public FlowKt__ReduceKt$firstOrNull$3(kotlin.coroutines.c<? super FlowKt__ReduceKt$firstOrNull$3> cVar) {
        super(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        AbortFlowException e3;
        Ref$ObjectRef ref$ObjectRef;
        this.result = obj;
        int i9 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i9;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (x0) this.L$1;
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            try {
                kotlin.d.b(obj);
            } catch (AbortFlowException e10) {
                e3 = e10;
                if (e3.owner != x0Var) {
                    throw e3;
                }
            }
            return ref$ObjectRef.element;
        }
        kotlin.d.b(obj);
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        x0Var = new x0(ref$ObjectRef2);
        try {
            this.L$0 = ref$ObjectRef2;
            this.L$1 = x0Var;
            this.label = 1;
            throw null;
        } catch (AbortFlowException e11) {
            e3 = e11;
            ref$ObjectRef = ref$ObjectRef2;
        }
        if (e3.owner != x0Var) {
            throw e3;
        }
        return ref$ObjectRef.element;
    }
}
