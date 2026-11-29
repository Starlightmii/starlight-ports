package pantanal.internal.datachannel;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.M5;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.P5;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Si;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.bean.CardViewInfoKt;
import pantanal.app.bean.Entrance;
import pantanal.app.bean.PantanalUIData;
import pantanal.app.nano.UIDataProto;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final ServiceManagerProxy a;
    public final P5 b;
    public final LinkedHashMap c;
    public final HashSet d;
    public final ConcurrentHashMap e;

    public a(ServiceManagerProxy serviceManagerProxy) {
        Intrinsics.checkNotNullParameter(serviceManagerProxy, "serviceManagerProxy");
        this.a = serviceManagerProxy;
        this.b = P5.b;
        this.c = new LinkedHashMap();
        this.d = new HashSet();
        this.e = new ConcurrentHashMap();
    }

    public static String a(CardViewInfo cardViewInfo) {
        String str = "card:" + cardViewInfo.getType() + "&" + cardViewInfo.getCardId() + "&" + cardViewInfo.getHostId();
        Intrinsics.checkNotNullExpressionValue(str, "sb.toString()");
        return str;
    }

    public final void b(final Function1 cb, final CardViewInfo cardViewInfo, JSONObject jSONObject, ServiceManagerProxy serviceManagerProxy, final String cardUniqueKey) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        Intrinsics.checkNotNullParameter(cardViewInfo, "cardViewInfo");
        Intrinsics.checkNotNullParameter(cardUniqueKey, "cardUniqueKey");
        final String strA = a(cardViewInfo);
        ILog.DefaultImpls.i$default(Oh.b, "CardManagerProxy", cardUniqueKey + " createUIDataChannel: callbackId = " + strA + ", params=" + jSONObject, false, null, false, 0, false, null, 252, null);
        Function1<UIDataProto, Unit> function1 = new Function1<UIDataProto, Unit>() { // from class: pantanal.internal.datachannel.CardManagerProxy$createUIDataChannel$uiDataCallback$1
            final /* synthetic */ boolean $isSeedlingCard = true;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(UIDataProto uIDataProto) {
                UIDataProto it = uIDataProto;
                Intrinsics.checkNotNullParameter(it, "it");
                ILog.DefaultImpls.i$default(Oh.b, "CardManagerProxy", cardUniqueKey + " received data, shouldParseSeedlingUIData:" + this.a.b.getShouldParseSeedlingUIData(), false, "UIDataProto:" + it, false, 0, false, null, 244, null);
                Entrance entrance = cardViewInfo.getEntrance();
                int type = cardViewInfo.getType();
                boolean shouldParseSeedlingUIData = this.a.b.getShouldParseSeedlingUIData();
                final a aVar = this;
                final String str = strA;
                final boolean z = this.$isSeedlingCard;
                final Function1<PantanalUIData, Unit> function2 = cb;
                Si.c(it, entrance, type, shouldParseSeedlingUIData, new Function1<PantanalUIData, Unit>() { // from class: pantanal.internal.datachannel.CardManagerProxy$createUIDataChannel$uiDataCallback$1.1

                    /* JADX INFO: renamed from: pantanal.internal.datachannel.CardManagerProxy$createUIDataChannel$uiDataCallback$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: loaded from: classes2.dex */
                    @DebugMetadata(c = "pantanal.internal.datachannel.CardManagerProxy$createUIDataChannel$uiDataCallback$1$1$1", f = "CardManagerProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    final class C00091 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
                        final /* synthetic */ String $callbackId;
                        final /* synthetic */ Function1<PantanalUIData, Unit> $cb;
                        final /* synthetic */ PantanalUIData $uiData;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C00091(String str, Function1 function1, PantanalUIData pantanalUIData, Continuation continuation) {
                            super(2, continuation);
                            this.$callbackId = str;
                            this.$cb = function1;
                            this.$uiData = pantanalUIData;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C00091(this.$callbackId, this.$cb, this.$uiData, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
                            return ((C00091) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.b.b(obj);
                            AbstractC0212gk.a("panta:sdk:CardManagerProxy.UIDataCb " + this.$callbackId);
                            this.$cb.invoke(this.$uiData);
                            AbstractC0212gk.b();
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(PantanalUIData pantanalUIData) {
                        PantanalUIData uiData = pantanalUIData;
                        Intrinsics.checkNotNullParameter(uiData, "uiData");
                        aVar.e.put(str, uiData);
                        if (z) {
                            AbstractC0212gk.a("panta:sdk:CardManagerProxy.UIDataCb " + str);
                            function2.invoke(uiData);
                            AbstractC0212gk.b();
                        } else {
                            P5 p5 = P5.b;
                            R8 r8 = R8.a;
                            kotlinx.coroutines.a.d(p5, Nf.a, new C00091(str, function2, uiData, null), 2);
                        }
                        return Unit.a;
                    }
                });
                return Unit.a;
            }
        };
        this.c.put(strA, function1);
        this.d.add(strA);
        CardViewInfoKt.getLoadEvent(cardViewInfo).l(0);
        kotlinx.coroutines.a.d(this.b, null, new CardManagerProxy$createUIDataChannel$1(this, strA, function1, jSONObject, cardViewInfo, serviceManagerProxy, cardUniqueKey, null), 3);
    }

    public final void c(Function1 cb, CardViewInfo cardViewInfo, String cardUniqueKey) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        Intrinsics.checkNotNullParameter(cardViewInfo, "cardViewInfo");
        Intrinsics.checkNotNullParameter(cardUniqueKey, "cardUniqueKey");
        String strA = a(cardViewInfo);
        ILog.DefaultImpls.i$default(Oh.b, "CardManagerProxy", com.heytap.log.a.g(cardUniqueKey, ",destroyUIDataChannel: callbackId = ", strA), false, null, false, 0, false, null, 252, null);
        Object objRemove = this.c.remove(strA);
        Function1 function1 = TypeIntrinsics.isFunctionOfArity(objRemove, 1) ? (Function1) objRemove : null;
        this.d.remove(strA);
        CardViewInfoKt.getLoadEvent(cardViewInfo).a(1100, 31, false);
        kotlinx.coroutines.a.d(this.b, null, new CardManagerProxy$destroyUIDataChannel$1(strA, cardUniqueKey, null, function1, cardViewInfo, this), 3);
        this.e.remove(strA);
    }

    public final void d(final Function1 cb, final CardViewInfo cardViewInfo, JSONObject jSONObject, final String cardUniqueKey) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        Intrinsics.checkNotNullParameter(cardViewInfo, "cardViewInfo");
        Intrinsics.checkNotNullParameter(cardUniqueKey, "cardUniqueKey");
        String strA = a(cardViewInfo);
        CardViewInfoKt.buildLogPreMsg(cardViewInfo);
        ILog.DefaultImpls.i$default(Oh.b, "CardManagerProxy", com.heytap.log.a.g(cardUniqueKey, ",replaceUIDataChannel: callbackId = ", strA), false, null, false, 0, false, null, 252, null);
        Function1<UIDataProto, Unit> function1 = new Function1<UIDataProto, Unit>() { // from class: pantanal.internal.datachannel.CardManagerProxy$replaceUIDataChannel$uiDataCallback$1
            final /* synthetic */ boolean $isSeedlingCard = true;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(UIDataProto uIDataProto) {
                UIDataProto it = uIDataProto;
                Intrinsics.checkNotNullParameter(it, "it");
                ILog.DefaultImpls.i$default(Oh.b, "CardManagerProxy", cardUniqueKey + " received data, shouldParseSeedlingUIData:" + this.a.b.getShouldParseSeedlingUIData(), false, "UIDataProto:" + it, false, 0, false, null, 244, null);
                Entrance entrance = cardViewInfo.getEntrance();
                int type = cardViewInfo.getType();
                boolean shouldParseSeedlingUIData = this.a.b.getShouldParseSeedlingUIData();
                final boolean z = this.$isSeedlingCard;
                final Function1<PantanalUIData, Unit> function2 = cb;
                Si.c(it, entrance, type, shouldParseSeedlingUIData, new Function1<PantanalUIData, Unit>() { // from class: pantanal.internal.datachannel.CardManagerProxy$replaceUIDataChannel$uiDataCallback$1.1

                    /* JADX INFO: renamed from: pantanal.internal.datachannel.CardManagerProxy$replaceUIDataChannel$uiDataCallback$1$1$1, reason: invalid class name and collision with other inner class name */
                    @DebugMetadata(c = "pantanal.internal.datachannel.CardManagerProxy$replaceUIDataChannel$uiDataCallback$1$1$1", f = "CardManagerProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    final class C00101 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
                        final /* synthetic */ Function1<PantanalUIData, Unit> $cb;
                        final /* synthetic */ PantanalUIData $uiData;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C00101(Function1 function1, PantanalUIData pantanalUIData, Continuation continuation) {
                            super(2, continuation);
                            this.$cb = function1;
                            this.$uiData = pantanalUIData;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C00101(this.$cb, this.$uiData, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
                            return ((C00101) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.b.b(obj);
                            AbstractC0212gk.a("panta:sdk:CardManagerProxy.UIDataCb");
                            this.$cb.invoke(this.$uiData);
                            AbstractC0212gk.b();
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(PantanalUIData pantanalUIData) {
                        PantanalUIData uiData = pantanalUIData;
                        Intrinsics.checkNotNullParameter(uiData, "uiData");
                        if (z) {
                            function2.invoke(uiData);
                        } else {
                            P5 p5 = P5.b;
                            R8 r8 = R8.a;
                            kotlinx.coroutines.a.d(p5, Nf.a, new C00101(function2, uiData, null), 2);
                        }
                        return Unit.a;
                    }
                });
                return Unit.a;
            }
        };
        this.c.put(strA, function1);
        CardViewInfoKt.getLoadEvent(cardViewInfo).a(VibrateUtils.STRENGTH_MIN_EDGE, 40, false);
        kotlinx.coroutines.a.d(this.b, null, new CardManagerProxy$replaceUIDataChannel$1(this, strA, function1, jSONObject, cardViewInfo, cardUniqueKey, null), 3);
    }

    public final void e(CardAction action, CardViewInfo cardViewInfo, String cardUniqueKeyWithSubKey) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(cardViewInfo, "cardViewInfo");
        Intrinsics.checkNotNullParameter(cardUniqueKeyWithSubKey, "cardUniqueKeyWithSubKey");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Oh oh = Oh.b;
        ConcurrentHashMap<String, String> param = action.getParam();
        ILog.DefaultImpls.i$default(oh, "CardManagerProxy", com.heytap.log.a.g(cardUniqueKeyWithSubKey, ",requestCardAction: life_circle:", param != null ? param.get("life_circle") : null), false, "action:" + action, false, 0, false, null, 244, null);
        if (action.getAction() == 2) {
            ConcurrentHashMap<String, String> param2 = action.getParam();
            int i = 11;
            if (param2 != null && Intrinsics.areEqual(param2.get("life_circle"), CardAction.LIFE_CIRCLE_VALUE_UPDATE_DATA)) {
                i = 21;
            }
            M5 loadEvent = CardViewInfoKt.getLoadEvent(cardViewInfo);
            int iU = AbstractC0423o8.u(action);
            if (iU == 0) {
                loadEvent.getClass();
            } else {
                loadEvent.a(iU, i, false);
            }
        }
        kotlinx.coroutines.a.d(this.b, null, new CardManagerProxy$requestCardAction$2(this, action, cardViewInfo, cardUniqueKeyWithSubKey, jCurrentTimeMillis, null), 3);
    }

    public final void f(Function1 cb, CardViewInfo cardViewInfo, String cardUniqueKey) {
        a aVar;
        Intrinsics.checkNotNullParameter(cb, "cb");
        Intrinsics.checkNotNullParameter(cardViewInfo, "cardViewInfo");
        Intrinsics.checkNotNullParameter(cardUniqueKey, "cardUniqueKey");
        String strA = a(cardViewInfo);
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "CardManagerProxy", com.heytap.log.a.g(CardViewInfoKt.buildLogPreMsg(cardViewInfo), "stopObserveUIDataChannel: callbackId = ", strA), false, null, false, 0, false, null, 252, null);
        CardViewInfoKt.getLoadEvent(cardViewInfo).a(1100, 36, false);
        Object objRemove = this.c.remove(strA);
        Function1 function1 = TypeIntrinsics.isFunctionOfArity(objRemove, 1) ? (Function1) objRemove : null;
        if (function1 != null) {
            aVar = this;
            kotlinx.coroutines.a.d(aVar.b, null, new CardManagerProxy$stopObserveUIDataChannel$1$1(strA, cardUniqueKey, null, function1, cardViewInfo, this), 3);
        } else {
            aVar = this;
            ILog.DefaultImpls.w$default(oh, "CardManagerProxy", com.heytap.log.a.f(CardViewInfoKt.buildLogPreMsg(cardViewInfo), " uiDataCallback is null"), false, null, false, 0, false, null, 252, null);
            Unit unit = Unit.a;
        }
        aVar.e.remove(strA);
    }
}
