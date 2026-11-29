package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.y;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f11095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f11096b;
    public final /* synthetic */ i c;
    public final /* synthetic */ kotlinx.coroutines.flow.g d;

    public h(Ref$ObjectRef ref$ObjectRef, y yVar, i iVar, kotlinx.coroutines.flow.g gVar) {
        this.f11095a = ref$ObjectRef;
        this.f11096b = yVar;
        this.c = iVar;
        this.d = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v3, types: [T, kotlinx.coroutines.k1] */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        ChannelFlowTransformLatest$flowCollect$3$1$emit$1 channelFlowTransformLatest$flowCollect$3$1$emit$1;
        if (cVar instanceof ChannelFlowTransformLatest$flowCollect$3$1$emit$1) {
            channelFlowTransformLatest$flowCollect$3$1$emit$1 = (ChannelFlowTransformLatest$flowCollect$3$1$emit$1) cVar;
            int i9 = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                channelFlowTransformLatest$flowCollect$3$1$emit$1.label = i9 - Integer.MIN_VALUE;
            } else {
                channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, cVar);
            }
        } else {
            channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, cVar);
        }
        Object obj2 = channelFlowTransformLatest$flowCollect$3$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
        if (i10 == 0) {
            kotlin.d.b(obj2);
            w0 w0Var = (w0) this.f11095a.element;
            if (w0Var != null) {
                w0Var.b(new ChildCancelledException());
                channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0 = this;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1 = obj;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.L$2 = w0Var;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.label = 1;
                if (w0Var.i(channelFlowTransformLatest$flowCollect$3$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1;
            this = (h) channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0;
            kotlin.d.b(obj2);
        }
        this.f11095a.element = a0.p(this.f11096b, null, CoroutineStart.UNDISPATCHED, new ChannelFlowTransformLatest$flowCollect$3$1$2(this.c, this.d, obj, null), 1);
        return kotlin.n.f10928a;
    }
}
