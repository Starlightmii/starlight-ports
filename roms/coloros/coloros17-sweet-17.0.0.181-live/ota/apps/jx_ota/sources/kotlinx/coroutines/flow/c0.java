package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sf.d f11068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f11069b;

    public c0(sf.d dVar, g gVar) {
        this.f11068a = dVar;
        this.f11069b = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        FlowKt__EmittersKt$transform$1$1$emit$1 flowKt__EmittersKt$transform$1$1$emit$1;
        if (cVar instanceof FlowKt__EmittersKt$transform$1$1$emit$1) {
            flowKt__EmittersKt$transform$1$1$emit$1 = (FlowKt__EmittersKt$transform$1$1$emit$1) cVar;
            int i9 = flowKt__EmittersKt$transform$1$1$emit$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$transform$1$1$emit$1.label = i9 - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$transform$1$1$emit$1 = new FlowKt__EmittersKt$transform$1$1$emit$1(this, cVar);
            }
        } else {
            flowKt__EmittersKt$transform$1$1$emit$1 = new FlowKt__EmittersKt$transform$1$1$emit$1(this, cVar);
        }
        Object obj2 = flowKt__EmittersKt$transform$1$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__EmittersKt$transform$1$1$emit$1.label;
        if (i10 == 0) {
            kotlin.d.b(obj2);
            flowKt__EmittersKt$transform$1$1$emit$1.label = 1;
            if (this.f11068a.invoke(this.f11069b, obj, flowKt__EmittersKt$transform$1$1$emit$1) == coroutineSingletons) {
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
