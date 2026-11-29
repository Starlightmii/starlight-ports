package kotlinx.coroutines.flow.internal;

import com.oplus.systemui.plugins.r8.C0261id;
import com.oplus.systemui.plugins.r8.C0727z5;
import com.oplus.systemui.plugins.r8.C5;
import com.oplus.systemui.plugins.r8.Cc;
import com.oplus.systemui.plugins.r8.InterfaceC0066bd;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.r8.W8;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Ra {
    public final /* synthetic */ Ref.ObjectRef b;
    public final /* synthetic */ InterfaceC0172f8 c;
    public final /* synthetic */ c d;
    public final /* synthetic */ Ra e;

    public b(Ref.ObjectRef objectRef, InterfaceC0172f8 interfaceC0172f8, c cVar, Ra ra) {
        this.b = objectRef;
        this.c = interfaceC0172f8;
        this.d = cVar;
        this.e = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v3, types: [T, com.oplus.systemui.plugins.r8.Cm] */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        ChannelFlowTransformLatest$flowCollect$3$1$emit$1 channelFlowTransformLatest$flowCollect$3$1$emit$1;
        Object objN;
        if (continuation instanceof ChannelFlowTransformLatest$flowCollect$3$1$emit$1) {
            channelFlowTransformLatest$flowCollect$3$1$emit$1 = (ChannelFlowTransformLatest$flowCollect$3$1$emit$1) continuation;
            int i = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelFlowTransformLatest$flowCollect$3$1$emit$1.label = i - Integer.MIN_VALUE;
            } else {
                channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, continuation);
            }
        } else {
            channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, continuation);
        }
        Object obj2 = channelFlowTransformLatest$flowCollect$3$1$emit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            InterfaceC0066bd interfaceC0066bd = (InterfaceC0066bd) this.b.element;
            if (interfaceC0066bd != null) {
                interfaceC0066bd.b(new ChildCancelledException());
                channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0 = this;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1 = obj;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.L$2 = interfaceC0066bd;
                channelFlowTransformLatest$flowCollect$3$1$emit$1.label = 1;
                C0261id c0261id = (C0261id) interfaceC0066bd;
                while (true) {
                    Object objZ = c0261id.z();
                    if (!(objZ instanceof Cc)) {
                        kotlinx.coroutines.a.c(channelFlowTransformLatest$flowCollect$3$1$emit$1.getContext());
                        objN = Unit.a;
                        break;
                    }
                    if (c0261id.M(objZ) >= 0) {
                        C5 c5 = new C5(1, IntrinsicsKt.intercepted(channelFlowTransformLatest$flowCollect$3$1$emit$1));
                        c5.o();
                        c5.q(new C0727z5(1, c0261id.D(false, true, new W8(2, c5))));
                        objN = c5.n();
                        if (objN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(channelFlowTransformLatest$flowCollect$3$1$emit$1);
                        }
                        if (objN != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objN = Unit.a;
                        }
                        if (objN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            break;
                        }
                        objN = Unit.a;
                        break;
                    }
                }
                if (objN == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1;
            this = (b) channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0;
            kotlin.b.b(obj2);
        }
        this.b.element = kotlinx.coroutines.a.d(this.c, null, new ChannelFlowTransformLatest$flowCollect$3$1$2(this.d, this.e, obj, null), 1);
        return Unit.a;
    }
}
