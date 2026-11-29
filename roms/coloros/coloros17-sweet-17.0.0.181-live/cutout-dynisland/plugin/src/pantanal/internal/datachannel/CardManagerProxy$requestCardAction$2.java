package pantanal.internal.datachannel;

import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import pantanal.app.bean.CardViewInfo;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "pantanal.internal.datachannel.CardManagerProxy$requestCardAction$2", f = "CardManagerProxy.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {})
final class CardManagerProxy$requestCardAction$2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ CardAction $action;
    final /* synthetic */ String $cardUniqueKeyWithSubKey;
    final /* synthetic */ CardViewInfo $cardViewInfo;
    final /* synthetic */ long $start;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardManagerProxy$requestCardAction$2(a aVar, CardAction cardAction, CardViewInfo cardViewInfo, String str, long j, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$action = cardAction;
        this.$cardViewInfo = cardViewInfo;
        this.$cardUniqueKeyWithSubKey = str;
        this.$start = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CardManagerProxy$requestCardAction$2(this.this$0, this.$action, this.$cardViewInfo, this.$cardUniqueKeyWithSubKey, this.$start, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((CardManagerProxy$requestCardAction$2) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            ServiceManagerProxy serviceManagerProxy = this.this$0.a;
            CardAction cardAction = this.$action;
            CardViewInfo cardViewInfo = this.$cardViewInfo;
            String str = this.$cardUniqueKeyWithSubKey;
            long j = this.$start;
            this.label = 1;
            if (serviceManagerProxy.b(cardAction, cardViewInfo, str, j) == coroutine_suspended) {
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
