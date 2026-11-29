package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.s f11136a;

    public x(kotlinx.coroutines.channels.s sVar) {
        this.f11136a = sVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        FlowKt__DelayKt$sample$2$values$1$1$emit$1 flowKt__DelayKt$sample$2$values$1$1$emit$1;
        if (cVar instanceof FlowKt__DelayKt$sample$2$values$1$1$emit$1) {
            flowKt__DelayKt$sample$2$values$1$1$emit$1 = (FlowKt__DelayKt$sample$2$values$1$1$emit$1) cVar;
            int i9 = flowKt__DelayKt$sample$2$values$1$1$emit$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                flowKt__DelayKt$sample$2$values$1$1$emit$1.label = i9 - Integer.MIN_VALUE;
            } else {
                flowKt__DelayKt$sample$2$values$1$1$emit$1 = new FlowKt__DelayKt$sample$2$values$1$1$emit$1(this, cVar);
            }
        } else {
            flowKt__DelayKt$sample$2$values$1$1$emit$1 = new FlowKt__DelayKt$sample$2$values$1$1$emit$1(this, cVar);
        }
        Object obj2 = flowKt__DelayKt$sample$2$values$1$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__DelayKt$sample$2$values$1$1$emit$1.label;
        if (i10 == 0) {
            kotlin.d.b(obj2);
            if (obj == null) {
                obj = kotlinx.coroutines.flow.internal.b.f11092b;
            }
            flowKt__DelayKt$sample$2$values$1$1$emit$1.label = 1;
            if (((kotlinx.coroutines.channels.i) this.f11136a).d.v(obj, flowKt__DelayKt$sample$2$values$1$1$emit$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj2);
        }
        return kotlin.n.f10928a;
    }
}
