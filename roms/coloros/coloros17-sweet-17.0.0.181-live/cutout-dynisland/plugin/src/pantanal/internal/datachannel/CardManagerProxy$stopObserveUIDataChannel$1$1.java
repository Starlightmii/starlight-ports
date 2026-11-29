package pantanal.internal.datachannel;

import com.oplus.channel.server.ClientProxy;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Oh;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.nano.UIDataProto;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "pantanal.internal.datachannel.CardManagerProxy$stopObserveUIDataChannel$1$1", f = "CardManagerProxy.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
final class CardManagerProxy$stopObserveUIDataChannel$1$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $callbackId;
    final /* synthetic */ String $cardUniqueKey;
    final /* synthetic */ CardViewInfo $cardViewInfo;
    final /* synthetic */ Function1<UIDataProto, Unit> $it;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardManagerProxy$stopObserveUIDataChannel$1$1(String str, String str2, Continuation continuation, Function1 function1, CardViewInfo cardViewInfo, a aVar) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$callbackId = str;
        this.$cardViewInfo = cardViewInfo;
        this.$it = function1;
        this.$cardUniqueKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        a aVar = this.this$0;
        String str = this.$callbackId;
        CardViewInfo cardViewInfo = this.$cardViewInfo;
        return new CardManagerProxy$stopObserveUIDataChannel$1$1(str, this.$cardUniqueKey, continuation, this.$it, cardViewInfo, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((CardManagerProxy$stopObserveUIDataChannel$1$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            ServiceManagerProxy serviceManagerProxy = this.this$0.a;
            String str = this.$callbackId;
            CardViewInfo cardViewInfo = this.$cardViewInfo;
            String str2 = this.$cardUniqueKey;
            this.label = 1;
            serviceManagerProxy.getClass();
            String strF = AbstractC0510rc.f(str);
            LinkedHashMap linkedHashMap = serviceManagerProxy.d;
            if (linkedHashMap.containsKey(strF)) {
                Function1 function1 = (Function1) linkedHashMap.remove(strF);
                if (function1 != null) {
                    b bVarA = serviceManagerProxy.a();
                    ClientProxy clientProxyD = bVarA != null ? bVarA.d(cardViewInfo.getEntrance()) : null;
                    ILog.DefaultImpls.i$default(Oh.b, "ServiceManagerProxy", str2 + ",stopObserveWithCallbackId: callbackId = " + str + ",clientProxy = " + clientProxyD + ",cardViewInfo = " + cardViewInfo, false, null, false, 0, false, null, 252, null);
                    if (clientProxyD != null) {
                        ClientProxy.DefaultImpls.stopObserve$default(clientProxyD, function1, true, null, 4, null);
                    }
                }
            } else {
                ILog.DefaultImpls.w$default(Oh.b, "ServiceManagerProxy", str2 + ",stopObserveWithCallbackId: callbackId = " + str + " failed,map not contains key.", false, null, false, 0, false, null, 252, null);
            }
            if (Unit.a == coroutine_suspended) {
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
