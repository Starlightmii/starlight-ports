package pantanal.internal.datachannel;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.google.protobuf.nano.MessageNano;
import com.oplus.channel.server.ClientProxy;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.M5;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.P5;
import com.oplus.systemui.plugins.r8.R8;
import java.lang.reflect.Constructor;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.nano.UIDataProto;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "pantanal.internal.datachannel.CardManagerProxy$replaceUIDataChannel$1", f = "CardManagerProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CardManagerProxy$replaceUIDataChannel$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $callbackId;
    final /* synthetic */ String $cardUniqueKey;
    final /* synthetic */ CardViewInfo $cardViewInfo;
    final /* synthetic */ JSONObject $params;
    final /* synthetic */ Function1<UIDataProto, Unit> $uiDataCallback;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardManagerProxy$replaceUIDataChannel$1(a aVar, String str, Function1 function1, JSONObject jSONObject, CardViewInfo cardViewInfo, String str2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$callbackId = str;
        this.$uiDataCallback = function1;
        this.$params = jSONObject;
        this.$cardViewInfo = cardViewInfo;
        this.$cardUniqueKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CardManagerProxy$replaceUIDataChannel$1(this.this$0, this.$callbackId, this.$uiDataCallback, this.$params, this.$cardViewInfo, this.$cardUniqueKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((CardManagerProxy$replaceUIDataChannel$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        final ServiceManagerProxy serviceManagerProxy = this.this$0.a;
        String widgetCode = this.$callbackId;
        final Function1<UIDataProto, Unit> function1 = this.$uiDataCallback;
        JSONObject jSONObject = this.$params;
        CardViewInfo cardViewInfo = this.$cardViewInfo;
        final String str = this.$cardUniqueKey;
        Function1<byte[], Unit> function2 = new Function1<byte[], Unit>() { // from class: pantanal.internal.datachannel.CardManagerProxy$replaceUIDataChannel$1$invokeSuspend$$inlined$replaceObserveWithCallbackId$1

            /* JADX INFO: renamed from: pantanal.internal.datachannel.CardManagerProxy$replaceUIDataChannel$1$invokeSuspend$$inlined$replaceObserveWithCallbackId$1$1, reason: invalid class name */
            @DebugMetadata(c = "pantanal.internal.datachannel.ServiceManagerProxy$replaceObserveWithCallbackId$callback$1$1$1", f = "ServiceManagerProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
                final /* synthetic */ Function1 $cb;
                final /* synthetic */ MessageNano $data;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(Function1 function1, MessageNano messageNano, Continuation continuation) {
                    super(2, continuation);
                    this.$cb = function1;
                    this.$data = messageNano;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass1(this.$cb, this.$data, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.b.b(obj);
                    AbstractC0212gk.a("panta:sdk:ServiceManagerProxy.callback.invoke");
                    this.$cb.invoke(this.$data);
                    AbstractC0212gk.b();
                    return Unit.a;
                }
            }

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
                ServiceManagerProxy serviceManagerProxy2 = serviceManagerProxy;
                Function1 function3 = function1;
                try {
                    serviceManagerProxy2.getClass();
                    Intrinsics.checkNotNullParameter(UIDataProto.class, "clazz");
                    Constructor declaredConstructor = UIDataProto.class.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    MessageNano messageNanoMergeFrom = MessageNano.mergeFrom((MessageNano) declaredConstructor.newInstance(null), it);
                    if (messageNanoMergeFrom == null) {
                        throw new NullPointerException("null cannot be cast to non-null type pantanal.app.nano.UIDataProto");
                    }
                    P5 p5 = P5.b;
                    R8 r8 = R8.a;
                    objA = kotlinx.coroutines.a.d(p5, Nf.a, new AnonymousClass1(function3, (UIDataProto) messageNanoMergeFrom, null), 2);
                    String str2 = str;
                    Throwable thA = Result.a(objA);
                    if (thA != null) {
                        ILog.DefaultImpls.e$default(Oh.b, "ServiceManagerProxy", com.heytap.log.a.g(str2, ",replaceObserveWithCallbackId parse data error: ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
                    }
                } catch (Throwable th) {
                    objA = kotlin.b.a(th);
                }
            }
        };
        serviceManagerProxy.d.put(AbstractC0510rc.f(widgetCode), function2);
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "ServiceManagerProxy", com.heytap.log.a.g(str, ",replaceObserveWithCallbackId: callbackId = ", widgetCode), false, null, false, 0, false, null, 252, null);
        com.pantanal.fundation.internal.track.a aVarI = com.pantanal.fundation.internal.track.a.f.i();
        Intrinsics.checkNotNullParameter(widgetCode, "widgetCode");
        M5 m5 = (M5) aVarI.c().get(widgetCode);
        if (m5 != null) {
            m5.a(VibrateUtils.STRENGTH_MIN_EDGE, 32, false);
        }
        b bVarA = serviceManagerProxy.a();
        ClientProxy clientProxyD = bVarA != null ? bVarA.d(cardViewInfo.getEntrance()) : null;
        if (clientProxyD == null) {
            ILog.DefaultImpls.w$default(oh, "ServiceManagerProxy", com.heytap.log.a.g(str, ",replaceObserveWithCallbackId failed,clientProxy is null,callbackId = ", widgetCode), false, null, false, 0, false, null, 252, null);
        }
        if (clientProxyD != null) {
            byte[] bytes = String.valueOf(jSONObject).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            ClientProxy.DefaultImpls.replaceObserve$default(clientProxyD, widgetCode, bytes, function2, true, null, 16, null);
        }
        return Unit.a;
    }
}
