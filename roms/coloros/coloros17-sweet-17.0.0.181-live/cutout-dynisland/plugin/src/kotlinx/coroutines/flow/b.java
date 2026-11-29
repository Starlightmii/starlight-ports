package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.r8.X8;
import com.oplus.systemui.plugins.r8.fr;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Ra {
    public final /* synthetic */ X8 b;
    public final /* synthetic */ Ref.ObjectRef c;
    public final /* synthetic */ Ra d;

    public b(X8 x8, Ref.ObjectRef objectRef, Ra ra) {
        this.b = x8;
        this.c = objectRef;
        this.d = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        DistinctFlowImpl$collect$2$emit$1 distinctFlowImpl$collect$2$emit$1;
        if (continuation instanceof DistinctFlowImpl$collect$2$emit$1) {
            distinctFlowImpl$collect$2$emit$1 = (DistinctFlowImpl$collect$2$emit$1) continuation;
            int i = distinctFlowImpl$collect$2$emit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                distinctFlowImpl$collect$2$emit$1.label = i - Integer.MIN_VALUE;
            } else {
                distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, continuation);
            }
        } else {
            distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, continuation);
        }
        Object obj2 = distinctFlowImpl$collect$2$emit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = distinctFlowImpl$collect$2$emit$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            X8 x8 = this.b;
            ?? Invoke = x8.c.invoke(obj);
            Ref.ObjectRef objectRef = this.c;
            T t = objectRef.element;
            if (t != fr.p && ((Boolean) x8.d.invoke(t, Invoke)).booleanValue()) {
                return Unit.a;
            }
            objectRef.element = Invoke;
            distinctFlowImpl$collect$2$emit$1.label = 1;
            if (this.d.a(obj, distinctFlowImpl$collect$2$emit$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj2);
        }
        return Unit.a;
    }
}
