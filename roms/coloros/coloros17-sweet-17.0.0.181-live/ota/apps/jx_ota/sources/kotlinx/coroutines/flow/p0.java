package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes2.dex */
public final class p0 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sf.d f11123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f11124b;

    public p0(sf.d dVar, g gVar) {
        this.f11123a = dVar;
        this.f11124b = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1 flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1;
        if (cVar instanceof FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1) {
            flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1 = (FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1) cVar;
            int i9 = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.label = i9 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1 = new FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1(this, cVar);
            }
        } else {
            flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1 = new FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1(this, cVar);
        }
        Object objInvoke = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.label;
        if (i10 == 0) {
            kotlin.d.b(objInvoke);
            flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.L$0 = this;
            flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.label = 1;
            objInvoke = this.f11123a.invoke(this.f11124b, obj, flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (p0) flowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1.L$0;
            kotlin.d.b(objInvoke);
        }
        if (((Boolean) objInvoke).booleanValue()) {
            return kotlin.n.f10928a;
        }
        throw new AbortFlowException(this);
    }
}
