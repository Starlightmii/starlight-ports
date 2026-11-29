package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes2.dex */
public final class v0 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sf.c f11132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f11133b;

    public v0(sf.c cVar, Ref$ObjectRef ref$ObjectRef) {
        this.f11132a = cVar;
        this.f11133b = ref$ObjectRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        FlowKt__ReduceKt$first$$inlined$collectWhile$2$1 flowKt__ReduceKt$first$$inlined$collectWhile$2$1;
        T t4;
        if (cVar instanceof FlowKt__ReduceKt$first$$inlined$collectWhile$2$1) {
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = (FlowKt__ReduceKt$first$$inlined$collectWhile$2$1) cVar;
            int i9 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label = i9 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2$1(this, cVar);
            }
        } else {
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2$1(this, cVar);
        }
        Object objInvoke = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label;
        if (i10 == 0) {
            kotlin.d.b(objInvoke);
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$0 = this;
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$1 = obj;
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label = 1;
            objInvoke = this.f11132a.invoke(obj, flowKt__ReduceKt$first$$inlined$collectWhile$2$1);
            if (objInvoke == coroutineSingletons) {
                t4 = obj;
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$1;
            this = (v0) flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$0;
            kotlin.d.b(objInvoke);
            t4 = obj2;
        }
        t4 = obj;
        if (!((Boolean) objInvoke).booleanValue()) {
            return kotlin.n.f10928a;
        }
        this.f11133b.element = t4;
        throw new AbortFlowException(this);
    }
}
