package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.C0226h6;
import com.oplus.systemui.plugins.r8.C0254i6;
import com.oplus.systemui.plugins.r8.C0281j6;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.r8.fr;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", i = {0}, l = {242}, m = "invokeSuspend", n = {"$this$onFailure_u2dWpGqRn0$iv"}, s = {"L$0"})
final class FlowKt__DelayKt$debounceInternal$1$3$2 extends SuspendLambda implements Function2<C0281j6, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ra $downstream;
    final /* synthetic */ Ref.ObjectRef<Object> $lastValue;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1$3$2(Ra ra, Continuation continuation, Ref.ObjectRef objectRef) {
        super(2, continuation);
        this.$lastValue = objectRef;
        this.$downstream = ra;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowKt__DelayKt$debounceInternal$1$3$2 flowKt__DelayKt$debounceInternal$1$3$2 = new FlowKt__DelayKt$debounceInternal$1$3$2(this.$downstream, continuation, this.$lastValue);
        flowKt__DelayKt$debounceInternal$1$3$2.L$0 = obj;
        return flowKt__DelayKt$debounceInternal$1$3$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0281j6 c0281j6, Continuation<? super Unit> continuation) {
        return ((FlowKt__DelayKt$debounceInternal$1$3$2) create(new C0281j6(c0281j6.a), continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [T, com.oplus.systemui.plugins.r8.i0] */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref.ObjectRef<Object> objectRef;
        Ref.ObjectRef<Object> objectRef2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            ?? r8 = ((C0281j6) this.L$0).a;
            objectRef = this.$lastValue;
            boolean z = r8 instanceof C0254i6;
            if (!z) {
                objectRef.element = r8;
            }
            Ra ra = this.$downstream;
            if (z) {
                C0226h6 c0226h6 = r8 instanceof C0226h6 ? (C0226h6) r8 : null;
                Throwable th = c0226h6 != null ? c0226h6.a : null;
                if (th != null) {
                    throw th;
                }
                Object obj2 = objectRef.element;
                if (obj2 != null) {
                    Object obj3 = obj2 != fr.p ? obj2 : null;
                    this.L$0 = r8;
                    this.L$1 = objectRef;
                    this.label = 1;
                    if (ra.a(obj3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef;
                }
                objectRef.element = fr.r;
            }
            return Unit.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        objectRef2 = (Ref.ObjectRef) this.L$1;
        kotlin.b.b(obj);
        objectRef = objectRef2;
        objectRef.element = fr.r;
        return Unit.a;
    }
}
