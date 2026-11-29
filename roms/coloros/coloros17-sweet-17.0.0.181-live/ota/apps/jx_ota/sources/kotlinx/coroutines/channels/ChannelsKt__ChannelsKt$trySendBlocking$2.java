package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.y;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/y;", "Lkotlinx/coroutines/channels/l;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;)Lkotlinx/coroutines/channels/l;"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", l = {39}, m = "invokeSuspend")
final class ChannelsKt__ChannelsKt$trySendBlocking$2 extends SuspendLambda implements sf.c {
    final /* synthetic */ Object $element;
    final /* synthetic */ v $this_trySendBlocking;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__ChannelsKt$trySendBlocking$2(v vVar, Object obj, kotlin.coroutines.c<? super ChannelsKt__ChannelsKt$trySendBlocking$2> cVar) {
        super(2, cVar);
        this.$this_trySendBlocking = vVar;
        this.$element = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        ChannelsKt__ChannelsKt$trySendBlocking$2 channelsKt__ChannelsKt$trySendBlocking$2 = new ChannelsKt__ChannelsKt$trySendBlocking$2(this.$this_trySendBlocking, this.$element, cVar);
        channelsKt__ChannelsKt$trySendBlocking$2.L$0 = obj;
        return channelsKt__ChannelsKt$trySendBlocking$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM48constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        Object jVar = kotlin.n.f10928a;
        try {
            if (i9 == 0) {
                kotlin.d.b(obj);
                v vVar = this.$this_trySendBlocking;
                Object obj2 = this.$element;
                this.label = 1;
                if (vVar.v(obj2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
            objM48constructorimpl = Result.m48constructorimpl(jVar);
        } catch (Throwable th) {
            objM48constructorimpl = Result.m48constructorimpl(kotlin.d.a(th));
        }
        if (!Result.m54isSuccessimpl(objM48constructorimpl)) {
            jVar = new j(Result.m51exceptionOrNullimpl(objM48constructorimpl));
        }
        return new l(jVar);
    }

    @Override // sf.c
    public final Object invoke(y yVar, kotlin.coroutines.c<? super l> cVar) {
        return ((ChannelsKt__ChannelsKt$trySendBlocking$2) create(yVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
