package kotlinx.coroutines.flow.internal;

import com.oplus.systemui.plugins.r8.AbstractC0170f6;
import com.oplus.systemui.plugins.r8.C0436ol;
import com.oplus.systemui.plugins.r8.Ki;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", f = "ChannelFlow.kt", i = {}, l = {EntranceTypeKt.ENTRANCE_HOST_ID_SECONDARY_LOCKSCREEN}, m = "invokeSuspend", n = {}, s = {})
final class ChannelFlow$collectToFun$1 extends SuspendLambda implements Function2<Ki, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC0170f6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelFlow$collectToFun$1(AbstractC0170f6 abstractC0170f6, Continuation continuation) {
        super(2, continuation);
        this.this$0 = abstractC0170f6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ChannelFlow$collectToFun$1 channelFlow$collectToFun$1 = new ChannelFlow$collectToFun$1(this.this$0, continuation);
        channelFlow$collectToFun$1.L$0 = obj;
        return channelFlow$collectToFun$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Ki ki, Continuation<? super Unit> continuation) {
        return ((ChannelFlow$collectToFun$1) create(ki, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            Ki ki = (Ki) this.L$0;
            AbstractC0170f6 abstractC0170f6 = this.this$0;
            this.label = 1;
            a aVar = (a) abstractC0170f6;
            aVar.getClass();
            Object objC = aVar.c(new C0436ol(ki), this);
            if (objC != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objC = Unit.a;
            }
            if (objC == coroutine_suspended) {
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
