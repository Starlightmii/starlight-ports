package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Ra {
    public final /* synthetic */ Function2 b;
    public final /* synthetic */ Ref.ObjectRef c;

    public g(Function2 function2, Ref.ObjectRef objectRef) {
        this.b = function2;
        this.c = objectRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        FlowKt__ReduceKt$first$$inlined$collectWhile$2$1 flowKt__ReduceKt$first$$inlined$collectWhile$2$1;
        T t;
        if (continuation instanceof FlowKt__ReduceKt$first$$inlined$collectWhile$2$1) {
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = (FlowKt__ReduceKt$first$$inlined$collectWhile$2$1) continuation;
            int i = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2$1(this, continuation);
            }
        } else {
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2$1(this, continuation);
        }
        Object objInvoke = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(objInvoke);
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$0 = this;
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$1 = obj;
            flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label = 1;
            InlineMarker.mark(6);
            objInvoke = ((FlowKt__ShareKt$launchSharing$1.AnonymousClass1) this.b).invoke(obj, flowKt__ReduceKt$first$$inlined$collectWhile$2$1);
            InlineMarker.mark(7);
            if (objInvoke == coroutine_suspended) {
                t = obj;
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$1;
            this = (g) flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$0;
            kotlin.b.b(objInvoke);
            t = obj2;
        }
        t = obj;
        if (!((Boolean) objInvoke).booleanValue()) {
            return Unit.a;
        }
        this.c.element = t;
        throw new AbortFlowException(this);
    }
}
