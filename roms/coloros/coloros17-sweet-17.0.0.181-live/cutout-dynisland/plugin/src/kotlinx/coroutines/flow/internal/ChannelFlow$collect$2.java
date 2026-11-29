package kotlinx.coroutines.flow.internal;

import com.oplus.systemui.plugins.r8.A8;
import com.oplus.systemui.plugins.r8.AbstractC0170f6;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Ji;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
final class ChannelFlow$collect$2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ra $collector;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC0170f6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelFlow$collect$2(Ra ra, AbstractC0170f6 abstractC0170f6, Continuation continuation) {
        super(2, continuation);
        this.$collector = ra;
        this.this$0 = abstractC0170f6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ChannelFlow$collect$2 channelFlow$collect$2 = new ChannelFlow$collect$2(this.$collector, this.this$0, continuation);
        channelFlow$collect$2.L$0 = obj;
        return channelFlow$collect$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((ChannelFlow$collect$2) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            InterfaceC0172f8 interfaceC0172f8 = (InterfaceC0172f8) this.L$0;
            Ra ra = this.$collector;
            AbstractC0170f6 abstractC0170f6 = this.this$0;
            int i2 = abstractC0170f6.c;
            if (i2 == -3) {
                i2 = -2;
            }
            CoroutineStart coroutineStart = CoroutineStart.d;
            Function2 channelFlow$collectToFun$1 = new ChannelFlow$collectToFun$1(abstractC0170f6, null);
            kotlinx.coroutines.channels.a aVarA = AbstractC0324kl.a(i2, abstractC0170f6.d, 4);
            CoroutineContext coroutineContextA = kotlinx.coroutines.b.a(interfaceC0172f8.d(), abstractC0170f6.b, true);
            A8 a8 = R8.b;
            if (coroutineContextA != a8 && coroutineContextA.get(ContinuationInterceptor.Key) == null) {
                coroutineContextA = coroutineContextA.plus(a8);
            }
            Ji ji = new Ji(coroutineContextA, aVarA);
            ji.R(coroutineStart, ji, channelFlow$collectToFun$1);
            this.label = 1;
            Object objD = kotlinx.coroutines.flow.c.d(ra, ji, true, this);
            if (objD != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objD = Unit.a;
            }
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
