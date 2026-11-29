package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.y;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/y;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", l = {30}, m = "invokeSuspend")
final class ChannelFlowTransformLatest$flowCollect$3$1$2 extends SuspendLambda implements sf.c {
    final /* synthetic */ kotlinx.coroutines.flow.g $collector;
    final /* synthetic */ Object $value;
    int label;
    final /* synthetic */ i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelFlowTransformLatest$flowCollect$3$1$2(i iVar, kotlinx.coroutines.flow.g gVar, Object obj, kotlin.coroutines.c<? super ChannelFlowTransformLatest$flowCollect$3$1$2> cVar) {
        super(2, cVar);
        this.this$0 = iVar;
        this.$collector = gVar;
        this.$value = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ChannelFlowTransformLatest$flowCollect$3$1$2(this.this$0, this.$collector, this.$value, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        if (i9 == 0) {
            kotlin.d.b(obj);
            sf.d dVar = this.this$0.f11097e;
            kotlinx.coroutines.flow.g gVar = this.$collector;
            Object obj2 = this.$value;
            this.label = 1;
            if (dVar.invoke(gVar, obj2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
        }
        return kotlin.n.f10928a;
    }

    @Override // sf.c
    public final Object invoke(y yVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((ChannelFlowTransformLatest$flowCollect$3$1$2) create(yVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
