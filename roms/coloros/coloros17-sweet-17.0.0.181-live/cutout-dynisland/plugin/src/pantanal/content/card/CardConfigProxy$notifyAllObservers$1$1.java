package pantanal.content.card;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Oh;
import java.util.List;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import pantanal.app.bean.CardConfigInfo;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "pantanal.content.card.CardConfigProxy$notifyAllObservers$1$1", f = "CardConfigProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CardConfigProxy$notifyAllObservers$1$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<List<CardConfigInfo>, Unit> $cb;
    final /* synthetic */ List<CardConfigInfo> $list;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardConfigProxy$notifyAllObservers$1$1(Function1 function1, a aVar, List list, Continuation continuation) {
        super(2, continuation);
        this.$cb = function1;
        this.this$0 = aVar;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CardConfigProxy$notifyAllObservers$1$1(this.$cb, this.this$0, this.$list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((CardConfigProxy$notifyAllObservers$1$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        ILog.DefaultImpls.i$default(Oh.b, "CardConfigProxy", "dispatchCardChangeEvent,Call CardConfigChangeCallback v1 " + this.$cb + " for " + this.this$0.a + ", config size:" + this.$list.size(), false, null, false, 0, false, null, 252, null);
        AbstractC0212gk.a("panta:sdk:CardConfigProxy.callback.invoke v1");
        this.$cb.invoke(this.$list);
        AbstractC0212gk.b();
        return Unit.a;
    }
}
