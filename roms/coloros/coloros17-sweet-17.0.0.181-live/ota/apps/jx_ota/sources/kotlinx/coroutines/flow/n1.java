package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class n1 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f11122a;

    public n1(g gVar) {
        this.f11122a = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1 flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1;
        if (cVar instanceof FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1) {
            flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1 = (FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1) cVar;
            int i9 = flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1.label = i9 - Integer.MIN_VALUE;
            } else {
                flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1 = new FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1(this, cVar);
            }
        } else {
            flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1 = new FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1(this, cVar);
        }
        Object obj2 = flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1.label;
        if (i10 == 0) {
            kotlin.d.b(obj2);
            if (obj != null) {
                flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1.label = 1;
                if (this.f11122a.emit(obj, flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
