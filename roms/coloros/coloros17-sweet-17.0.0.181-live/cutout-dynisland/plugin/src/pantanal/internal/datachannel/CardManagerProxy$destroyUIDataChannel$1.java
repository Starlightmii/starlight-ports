package pantanal.internal.datachannel;

import com.oplus.channel.server.ClientProxy;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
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
import pantanal.app.SuperChannelManager;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.nano.UIDataProto;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "pantanal.internal.datachannel.CardManagerProxy$destroyUIDataChannel$1", f = "CardManagerProxy.kt", i = {}, l = {211}, m = "invokeSuspend", n = {}, s = {})
final class CardManagerProxy$destroyUIDataChannel$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $callbackId;
    final /* synthetic */ String $cardUniqueKey;
    final /* synthetic */ CardViewInfo $cardViewInfo;
    final /* synthetic */ Function1<UIDataProto, Unit> $uiDataCallback;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardManagerProxy$destroyUIDataChannel$1(String str, String str2, Continuation continuation, Function1 function1, CardViewInfo cardViewInfo, a aVar) {
        super(2, continuation);
        this.$uiDataCallback = function1;
        this.this$0 = aVar;
        this.$callbackId = str;
        this.$cardViewInfo = cardViewInfo;
        this.$cardUniqueKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Function1<UIDataProto, Unit> function1 = this.$uiDataCallback;
        a aVar = this.this$0;
        return new CardManagerProxy$destroyUIDataChannel$1(this.$callbackId, this.$cardUniqueKey, continuation, function1, this.$cardViewInfo, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((CardManagerProxy$destroyUIDataChannel$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            if (this.$uiDataCallback != null) {
                a aVar = this.this$0;
                String str = this.$callbackId;
                CardViewInfo cardViewInfo = this.$cardViewInfo;
                String str2 = this.$cardUniqueKey;
                ServiceManagerProxy serviceManagerProxy = aVar.a;
                this.label = 1;
                serviceManagerProxy.getClass();
                int entranceType = cardViewInfo.getEntrance().getEntranceType();
                String componentName = cardViewInfo.getComponentName();
                Oh oh = Oh.b;
                ILog.DefaultImpls.i$default(oh, "ServiceManagerProxy", str2 + ",unObserveWithCallbackId for super and normal channel,callbackId = " + str + "componentName:  " + componentName, false, null, false, 0, false, null, 252, null);
                String strF = AbstractC0510rc.f(str);
                LinkedHashMap linkedHashMap = serviceManagerProxy.d;
                if (linkedHashMap.containsKey(strF)) {
                    Function1<? super byte[], Unit> function1 = (Function1) linkedHashMap.remove(strF);
                    if (function1 != null) {
                        b bVarA = serviceManagerProxy.a();
                        ClientProxy clientProxyD = bVarA != null ? bVarA.d(cardViewInfo.getEntrance()) : null;
                        if (clientProxyD == null) {
                            ILog.DefaultImpls.i$default(oh, "ServiceManagerProxy", str2 + ",unObserveWithObserverKey failed,key = " + strF + ",clientProxy is null.", false, null, false, 0, false, null, 252, null);
                        }
                        AbstractC0212gk.a("panta:sdk:ServiceManagerProxy.observe " + strF);
                        if (clientProxyD != null) {
                            clientProxyD.unObserve(function1, true);
                        }
                        AbstractC0212gk.b();
                        ILog.DefaultImpls.i$default(oh, "ServiceManagerProxy", str2 + ",unObserveWithObserverKey done,key = " + strF + ",clientProxy = " + clientProxyD + ".", false, null, false, 0, false, null, 252, null);
                    }
                } else {
                    ILog.DefaultImpls.w$default(oh, "ServiceManagerProxy", str2 + ",unObserveWithObserverKey failed,key = " + strF + ",observeMap not contains key.", false, null, false, 0, false, null, 252, null);
                }
                if (componentName != null) {
                    SuperChannelManager.INSTANCE.unObserveBySuperChannel(componentName, strF, entranceType, cardViewInfo, str2);
                }
                Unit unit = Unit.a;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (unit == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
