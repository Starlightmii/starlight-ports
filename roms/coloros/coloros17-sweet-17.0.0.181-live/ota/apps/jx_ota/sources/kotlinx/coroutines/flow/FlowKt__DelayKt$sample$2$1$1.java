package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.ChildCancelledException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/channels/l;", "", "result", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/channels/l;)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", f = "Delay.kt", l = {}, m = "invokeSuspend")
public final class FlowKt__DelayKt$sample$2$1$1 extends SuspendLambda implements sf.c {
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    final /* synthetic */ kotlinx.coroutines.channels.u $ticker;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$sample$2$1$1(Ref$ObjectRef<Object> ref$ObjectRef, kotlinx.coroutines.channels.u uVar, kotlin.coroutines.c<? super FlowKt__DelayKt$sample$2$1$1> cVar) {
        super(2, cVar);
        this.$lastValue = ref$ObjectRef;
        this.$ticker = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        FlowKt__DelayKt$sample$2$1$1 flowKt__DelayKt$sample$2$1$1 = new FlowKt__DelayKt$sample$2$1$1(this.$lastValue, this.$ticker, cVar);
        flowKt__DelayKt$sample$2$1$1.L$0 = obj;
        return flowKt__DelayKt$sample$2$1$1;
    }

    @Override // sf.c
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m62invokeWpGqRn0(((kotlinx.coroutines.channels.l) obj).f11049a, (kotlin.coroutines.c) obj2);
    }

    /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m62invokeWpGqRn0(Object obj, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((FlowKt__DelayKt$sample$2$1$1) create(new kotlinx.coroutines.channels.l(obj), cVar)).invokeSuspend(kotlin.n.f10928a);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [T, com.google.gson.internal.b] */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.d.b(obj);
        ?? r6 = ((kotlinx.coroutines.channels.l) this.L$0).f11049a;
        Ref$ObjectRef<Object> ref$ObjectRef = this.$lastValue;
        boolean z10 = r6 instanceof kotlinx.coroutines.channels.k;
        if (!z10) {
            ref$ObjectRef.element = r6;
        }
        kotlinx.coroutines.channels.u uVar = this.$ticker;
        if (z10) {
            Throwable thA = kotlinx.coroutines.channels.l.a(r6);
            if (thA != null) {
                throw thA;
            }
            uVar.b(new ChildCancelledException());
            ref$ObjectRef.element = kotlinx.coroutines.flow.internal.b.d;
        }
        return kotlin.n.f10928a;
    }
}
