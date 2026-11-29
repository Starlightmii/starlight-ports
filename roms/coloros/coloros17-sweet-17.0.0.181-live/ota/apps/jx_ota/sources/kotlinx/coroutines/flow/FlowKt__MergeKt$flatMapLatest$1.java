package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/g;", "it", "Lkotlin/n;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapLatest$1", f = "Merge.kt", l = {189, 189}, m = "invokeSuspend")
public final class FlowKt__MergeKt$flatMapLatest$1 extends SuspendLambda implements sf.d {
    final /* synthetic */ sf.c $transform;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__MergeKt$flatMapLatest$1(sf.c cVar, kotlin.coroutines.c<? super FlowKt__MergeKt$flatMapLatest$1> cVar2) {
        super(3, cVar2);
        this.$transform = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        g gVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        kotlin.n nVar = kotlin.n.f10928a;
        if (i9 != 0) {
            if (i9 == 1) {
                gVar = (g) this.L$0;
                kotlin.d.b(obj);
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
        }
        kotlin.d.b(obj);
        gVar = (g) this.L$0;
        Object obj2 = this.L$1;
        sf.c cVar = this.$transform;
        this.L$0 = gVar;
        this.label = 1;
        obj = cVar.invoke(obj2, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        this.L$0 = null;
        this.label = 2;
        Object objCollect = ((f) obj).collect(gVar, this);
        if (objCollect != coroutineSingletons) {
            objCollect = nVar;
        }
        return objCollect == coroutineSingletons ? coroutineSingletons : nVar;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        ((f) this.$transform.invoke(this.L$1, this)).collect((g) this.L$0, this);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return kotlin.n.f10928a;
    }

    @Override // sf.d
    public final Object invoke(g gVar, Object obj, kotlin.coroutines.c<? super kotlin.n> cVar) {
        FlowKt__MergeKt$flatMapLatest$1 flowKt__MergeKt$flatMapLatest$1 = new FlowKt__MergeKt$flatMapLatest$1(this.$transform, cVar);
        flowKt__MergeKt$flatMapLatest$1.L$0 = gVar;
        flowKt__MergeKt$flatMapLatest$1.L$1 = obj;
        return flowKt__MergeKt$flatMapLatest$1.invokeSuspend(kotlin.n.f10928a);
    }
}
