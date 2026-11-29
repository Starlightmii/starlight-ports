package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/y;", "Lkotlinx/coroutines/flow/g;", "downstream", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;Lkotlinx/coroutines/flow/g;)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", l = {412}, m = "invokeSuspend")
final class FlowKt__DelayKt$sample$2 extends SuspendLambda implements sf.d {
    final /* synthetic */ long $periodMillis;
    final /* synthetic */ f $this_sample;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$sample$2(long j2, f fVar, kotlin.coroutines.c<? super FlowKt__DelayKt$sample$2> cVar) {
        super(3, cVar);
        this.$periodMillis = j2;
        this.$this_sample = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        g gVar;
        kotlinx.coroutines.channels.u uVarF;
        kotlinx.coroutines.channels.u uVar;
        Ref$ObjectRef ref$ObjectRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        if (i9 == 0) {
            kotlin.d.b(obj);
            kotlinx.coroutines.y yVar = (kotlinx.coroutines.y) this.L$0;
            g gVar2 = (g) this.L$1;
            kotlinx.coroutines.channels.r rVarF = kotlinx.coroutines.channels.n.f(yVar, -1, new FlowKt__DelayKt$sample$2$values$1(this.$this_sample, null), 1);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            gVar = gVar2;
            uVarF = kotlinx.coroutines.channels.n.f(yVar, 0, new FlowKt__DelayKt$fixedPeriodTicker$1(this.$periodMillis, null), 1);
            uVar = rVarF;
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uVarF = (kotlinx.coroutines.channels.u) this.L$3;
            ref$ObjectRef = (Ref$ObjectRef) this.L$2;
            uVar = (kotlinx.coroutines.channels.u) this.L$1;
            gVar = (g) this.L$0;
            kotlin.d.b(obj);
        }
        while (ref$ObjectRef.element != kotlinx.coroutines.flow.internal.b.d) {
            kotlinx.coroutines.selects.e eVar = new kotlinx.coroutines.selects.e(getContext());
            eVar.j(uVar.m(), new FlowKt__DelayKt$sample$2$1$1(ref$ObjectRef, uVarF, null));
            eVar.j(uVarF.j(), new FlowKt__DelayKt$sample$2$1$2(ref$ObjectRef, gVar, null));
            this.L$0 = gVar;
            this.L$1 = uVar;
            this.L$2 = ref$ObjectRef;
            this.L$3 = uVarF;
            this.label = 1;
            if (eVar.g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return kotlin.n.f10928a;
    }

    @Override // sf.d
    public final Object invoke(kotlinx.coroutines.y yVar, g gVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        FlowKt__DelayKt$sample$2 flowKt__DelayKt$sample$2 = new FlowKt__DelayKt$sample$2(this.$periodMillis, this.$this_sample, cVar);
        flowKt__DelayKt$sample$2.L$0 = yVar;
        flowKt__DelayKt$sample$2.L$1 = gVar;
        return flowKt__DelayKt$sample$2.invokeSuspend(kotlin.n.f10928a);
    }
}
