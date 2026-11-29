package pantanal.internal.datachannel;

import com.google.protobuf.nano.MessageNano;
import com.oplus.channel.server.ClientProxy;
import com.oplus.channel.server.IServerBusiness;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Oh;
import java.lang.reflect.Constructor;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import pantanal.app.SuperChannelManager;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.bean.CardViewInfoKt;
import pantanal.app.bean.SuperChannelInfo;
import pantanal.app.nano.UIDataProto;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "pantanal.internal.datachannel.CardManagerProxy$createUIDataChannel$1", f = "CardManagerProxy.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
final class CardManagerProxy$createUIDataChannel$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $callbackId;
    final /* synthetic */ String $cardUniqueKey;
    final /* synthetic */ CardViewInfo $cardViewInfo;
    final /* synthetic */ JSONObject $params;
    final /* synthetic */ ServiceManagerProxy $proxy;
    final /* synthetic */ Function1<UIDataProto, Unit> $uiDataCallback;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardManagerProxy$createUIDataChannel$1(a aVar, String str, Function1 function1, JSONObject jSONObject, CardViewInfo cardViewInfo, ServiceManagerProxy serviceManagerProxy, String str2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$callbackId = str;
        this.$uiDataCallback = function1;
        this.$params = jSONObject;
        this.$cardViewInfo = cardViewInfo;
        this.$proxy = serviceManagerProxy;
        this.$cardUniqueKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CardManagerProxy$createUIDataChannel$1(this.this$0, this.$callbackId, this.$uiDataCallback, this.$params, this.$cardViewInfo, this.$proxy, this.$cardUniqueKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((CardManagerProxy$createUIDataChannel$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            final ServiceManagerProxy serviceManagerProxy = this.this$0.a;
            String str = this.$callbackId;
            final Class<UIDataProto> cls = UIDataProto.class;
            final Function1<UIDataProto, Unit> function1 = this.$uiDataCallback;
            JSONObject jSONObject = this.$params;
            CardViewInfo cardViewInfo = this.$cardViewInfo;
            ServiceManagerProxy serviceManagerProxy2 = this.$proxy;
            final String str2 = this.$cardUniqueKey;
            this.label = 1;
            serviceManagerProxy.getClass();
            Oh oh = Oh.b;
            ILog.DefaultImpls.v$default(oh, "ServiceManagerProxy", com.heytap.log.a.g(str2, ",observeWithCallbackId ==== ", str), false, null, false, 0, false, null, 252, null);
            CardViewInfoKt.getLoadEvent(cardViewInfo).l(1);
            final String strF = AbstractC0510rc.f(str);
            final Function1<byte[], Unit> function2 = new Function1<byte[], Unit>() { // from class: pantanal.internal.datachannel.ServiceManagerProxy$observeWithCallbackId$callback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
                    invoke2(bArr);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(byte[] it) {
                    Object objA;
                    Intrinsics.checkNotNullParameter(it, "it");
                    ServiceManagerProxy serviceManagerProxy3 = serviceManagerProxy;
                    Class<MessageNano> clazz = cls;
                    String str3 = str2;
                    Function1<MessageNano, Unit> function3 = function1;
                    try {
                        serviceManagerProxy3.getClass();
                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                        Constructor<MessageNano> declaredConstructor = clazz.getDeclaredConstructor(null);
                        declaredConstructor.setAccessible(true);
                        MessageNano messageNanoMergeFrom = MessageNano.mergeFrom(declaredConstructor.newInstance(null), it);
                        Intrinsics.checkNotNull(messageNanoMergeFrom, "null cannot be cast to non-null type T of pantanal.internal.datachannel.ServiceManagerProxy.observeWithCallbackId.<no name provided>.invoke$lambda$0");
                        String string = messageNanoMergeFrom.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "data.toString()");
                        ILog.DefaultImpls.v$default(Oh.b, "ServiceManagerProxy", str3 + ", receive data  from UIDateChannel", false, string, false, 0, false, null, 244, null);
                        function3.invoke(messageNanoMergeFrom);
                        objA = Unit.a;
                    } catch (Throwable th) {
                        objA = kotlin.b.a(th);
                    }
                    String str4 = str2;
                    Throwable thA = Result.a(objA);
                    if (thA != null) {
                        ILog.DefaultImpls.e$default(Oh.b, "ServiceManagerProxy", com.heytap.log.a.g(str4, ",observeWithCallbackId parse data error: ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
                    }
                }
            };
            String strValueOf = String.valueOf(jSONObject);
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = strValueOf.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            Function1<byte[], Unit> function3 = new Function1<byte[], Unit>() { // from class: pantanal.internal.datachannel.ServiceManagerProxy$observeByByteWithObserverKey$callback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(byte[] bArr) {
                    byte[] it = bArr;
                    Intrinsics.checkNotNullParameter(it, "it");
                    ILog.DefaultImpls.v$default(Oh.b, "ServiceManagerProxy", str2 + ",ObserverKey: " + strF + " new data come by normal channel ,byte size =" + it.length, false, null, false, 0, false, null, 252, null);
                    function2.invoke(it);
                    return Unit.a;
                }
            };
            serviceManagerProxy.d.put(strF, function3);
            b bVarA = serviceManagerProxy.a();
            IServerBusiness iServerBusiness = null;
            ClientProxy clientProxyD = bVarA != null ? bVarA.d(cardViewInfo.getEntrance()) : null;
            if (clientProxyD == null) {
                ILog.DefaultImpls.i$default(oh, "ServiceManagerProxy", com.heytap.log.a.f(str2, ",observeByByteWithObserverKey failed,clientProxy is null"), false, null, false, 0, false, null, 252, null);
                CardViewInfoKt.getLoadEvent(cardViewInfo).o(serviceManagerProxy.a.b, str2 + ", observeByByteWithObserverKey failed,clientProxy is null");
            }
            ILog.DefaultImpls.i$default(oh, "ServiceManagerProxy", str2 + ",observeByByteWithObserverKey: callbackId = " + str + ",clientProxy = " + clientProxyD, false, null, false, 0, false, null, 252, null);
            if (clientProxyD != null) {
                AbstractC0212gk.a("panta:sdk:ServiceManagerProxy.observe ".concat(str));
                clientProxyD.observe(str, bytes, function3, true, str2);
                AbstractC0212gk.b();
                CardViewInfoKt.getLoadEvent(cardViewInfo).l(2);
            }
            ILog.DefaultImpls.v$default(oh, "ServiceManagerProxy", str2 + ",observeByByteWithObserverKey done. callbackId,observeResStr = " + str + ",clientProxy = " + clientProxyD, false, null, false, 0, false, null, 252, null);
            b bVarA2 = serviceManagerProxy.a();
            if (bVarA2 != null) {
                IServerBusiness iServerBusiness2 = bVarA2.g;
                if (iServerBusiness2 == null) {
                    ILog.DefaultImpls.e$default(oh, "ClientProxyManager", "server business is not init,get null", false, null, false, 0, false, null, 252, null);
                } else {
                    iServerBusiness = iServerBusiness2;
                }
            }
            Object objObserveBySuperChannel = SuperChannelManager.INSTANCE.observeBySuperChannel(str, strF, function1, new SuperChannelInfo(cardViewInfo, serviceManagerProxy2, jSONObject, iServerBusiness), str2, this);
            if (objObserveBySuperChannel != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objObserveBySuperChannel = Unit.a;
            }
            if (objObserveBySuperChannel == coroutine_suspended) {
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
