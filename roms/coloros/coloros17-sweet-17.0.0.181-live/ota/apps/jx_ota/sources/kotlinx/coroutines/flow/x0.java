package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes2.dex */
public final class x0 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f11137a;

    public x0(Ref$ObjectRef ref$ObjectRef) {
        this.f11137a = ref$ObjectRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1;
        if (cVar instanceof FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1) {
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 = (FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1) cVar;
            int i9 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.label = i9 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1(this, cVar);
            }
        } else {
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1(this, cVar);
        }
        Object obj2 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.label;
        if (i10 == 0) {
            kotlin.d.b(obj2);
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.L$0 = this;
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.L$1 = obj;
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.label = 1;
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ?? r6 = flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.L$1;
        x0 x0Var = (x0) flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1.L$0;
        kotlin.d.b(obj2);
        if (!((Boolean) obj2).booleanValue()) {
            return kotlin.n.f10928a;
        }
        x0Var.f11137a.element = r6;
        throw new AbortFlowException(x0Var);
    }
}
