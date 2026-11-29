package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlinx/coroutines/channels/l;", "value", "", "<anonymous>", "(Lkotlinx/coroutines/channels/l;)Z"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1", f = "Delay.kt", l = {395}, m = "invokeSuspend")
public final class FlowKt__DelayKt$timeoutInternal$1$1$1 extends SuspendLambda implements sf.c {
    final /* synthetic */ g $downStream;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$timeoutInternal$1$1$1(g gVar, kotlin.coroutines.c<? super FlowKt__DelayKt$timeoutInternal$1$1$1> cVar) {
        super(2, cVar);
        this.$downStream = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        FlowKt__DelayKt$timeoutInternal$1$1$1 flowKt__DelayKt$timeoutInternal$1$1$1 = new FlowKt__DelayKt$timeoutInternal$1$1$1(this.$downStream, cVar);
        flowKt__DelayKt$timeoutInternal$1$1$1.L$0 = obj;
        return flowKt__DelayKt$timeoutInternal$1$1$1;
    }

    @Override // sf.c
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m63invokeWpGqRn0(((kotlinx.coroutines.channels.l) obj).f11049a, (kotlin.coroutines.c) obj2);
    }

    /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m63invokeWpGqRn0(Object obj, kotlin.coroutines.c<? super Boolean> cVar) {
        return ((FlowKt__DelayKt$timeoutInternal$1$1$1) create(new kotlinx.coroutines.channels.l(obj), cVar)).invokeSuspend(kotlin.n.f10928a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    /* JADX WARN: Code duplicated, block: B:22:0x0041  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        Throwable thA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        if (i9 == 0) {
            kotlin.d.b(obj);
            obj2 = ((kotlinx.coroutines.channels.l) this.L$0).f11049a;
            g gVar = this.$downStream;
            if (!(obj2 instanceof kotlinx.coroutines.channels.k)) {
                this.L$0 = obj2;
                this.label = 1;
                if (gVar.emit(obj2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj3 = obj2;
            }
            if (obj2 instanceof kotlinx.coroutines.channels.j) {
                return Boolean.TRUE;
            }
            thA = kotlinx.coroutines.channels.l.a(obj2);
            if (thA == null) {
                return Boolean.FALSE;
            }
            throw thA;
        }
        if (i9 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj3 = this.L$0;
        kotlin.d.b(obj);
        obj2 = obj3;
        if (obj2 instanceof kotlinx.coroutines.channels.j) {
            return Boolean.TRUE;
        }
        thA = kotlinx.coroutines.channels.l.a(obj2);
        if (thA == null) {
            return Boolean.FALSE;
        }
        throw thA;
    }
}
