package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "singleOrNull")
final class FlowKt__ReduceKt$singleOrNull$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public FlowKt__ReduceKt$singleOrNull$1(kotlin.coroutines.c<? super FlowKt__ReduceKt$singleOrNull$1> cVar) {
        super(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        b1 b1Var;
        AbortFlowException e3;
        Ref$ObjectRef ref$ObjectRef;
        T t4;
        this.result = obj;
        int i9 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i9;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        T t6 = (T) kotlinx.coroutines.flow.internal.b.f11092b;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b1Var = (b1) this.L$1;
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            try {
                kotlin.d.b(obj);
            } catch (AbortFlowException e10) {
                e3 = e10;
                if (e3.owner != b1Var) {
                    throw e3;
                }
            }
            t4 = ref$ObjectRef.element;
            if (t4 == t6) {
                return null;
            }
            return t4;
        }
        kotlin.d.b(obj);
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.element = t6;
        b1Var = new b1(ref$ObjectRef2);
        try {
            this.L$0 = ref$ObjectRef2;
            this.L$1 = b1Var;
            this.label = 1;
            throw null;
        } catch (AbortFlowException e11) {
            e3 = e11;
            ref$ObjectRef = ref$ObjectRef2;
        }
        if (e3.owner != b1Var) {
            throw e3;
        }
        t4 = ref$ObjectRef.element;
        if (t4 == t6) {
            return null;
        }
        return t4;
    }
}
