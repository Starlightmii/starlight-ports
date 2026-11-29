package pantanal.app;

import android.util.Base64;
import com.google.protobuf.nano.MessageNano;
import com.heytap.log.a;
import com.oplus.channel.server.ClientProxy;
import com.oplus.channel.server.IServerBusiness;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.G8;
import com.oplus.systemui.plugins.r8.Oh;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.bean.SuperChannelInfo;
import pantanal.app.nano.UIDataProto;

/* JADX INFO: loaded from: classes.dex */
public final class SuperChannelManager {
    private static final int DECOMPRESS_SIZE = 1024;
    private static final long DELAY_OBSERVE_TIME = 200;
    private static final String KEY_SUPPORT_SUPER_CHANNEL = "supportSuperChannel";
    private static final String OBSERVE = "observe:";
    private static final String TAG = "SuperChannelManager";
    private static final String TAG_CARD_DATA = "data";
    private static final String TAG_COMPRESS = "compress";
    private static final String TAG_FORCE_CHANGE = "forceChangeCardUI";
    private static final String TAG_WIDGET_CODE = "cardId";
    public static final SuperChannelManager INSTANCE = new SuperChannelManager();
    private static final Map<String, Function1<byte[], Unit>> superChannelObserveMap = new LinkedHashMap();

    /* JADX INFO: renamed from: pantanal.app.SuperChannelManager$observeBySuperChannel$1, reason: invalid class name */
    @DebugMetadata(c = "pantanal.app.SuperChannelManager", f = "SuperChannelManager.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {103}, m = "observeBySuperChannel", n = {"callbackId", "observerKey", "cardUniqueKey", "$this$observeBySuperChannel_u24lambda_u243", "superCallback", "clientProxy", "params"}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7"})
    public static final class AnonymousClass1<T extends MessageNano> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SuperChannelManager.this.observeBySuperChannel(null, null, null, null, null, this);
        }
    }

    private SuperChannelManager() {
    }

    private final String decompressData(String str) {
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.h(str.length(), "+ deCompress src size is "), false, null, false, 0, false, null, 252, null);
        byte[] bArrDecode = Base64.decode(str, 1);
        Inflater inflater = new Inflater();
        inflater.setInput(bArrDecode);
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        while (!inflater.finished()) {
            try {
                byteArrayOutputStream.write(bArr, 0, inflater.inflate(bArr));
            } catch (Throwable th) {
                Throwable thA = Result.a(b.a(th));
                if (thA == null) {
                    return null;
                }
                ILog.DefaultImpls.i$default(Oh.b, TAG, a.B("deCompress has error: ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
                return null;
            }
        }
        inflater.end();
        return byteArrayOutputStream.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UIDataProto jsonToPB(byte[] bArr) {
        byte[] bytes;
        Charset charset = Charsets.UTF_8;
        JSONObject jSONObject = new JSONObject(new String(bArr, charset));
        UIDataProto uIDataProto = new UIDataProto();
        String strOptString = jSONObject.optString(TAG_CARD_DATA);
        if (jSONObject.optInt(TAG_COMPRESS) == 1) {
            strOptString = decompressData(strOptString);
        }
        uIDataProto.cardId = jSONObject.optInt(TAG_WIDGET_CODE);
        if (strOptString != null) {
            bytes = strOptString.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        uIDataProto.data = bytes;
        uIDataProto.forceChangeCardUI = jSONObject.optBoolean(TAG_FORCE_CHANGE);
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.g(bArr.length, uIDataProto.data.length, "get UIDataProto. params size:  ", "  data size is: "), false, null, false, 0, false, null, 252, null);
        return uIDataProto;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final <T extends MessageNano> Object observeBySuperChannel(String str, String str2, final Function1<? super T, Unit> function1, SuperChannelInfo superChannelInfo, String str3, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Function1<byte[], Unit> function2;
        ClientProxy clientProxy;
        byte[] bytes;
        String string;
        String str4 = str;
        final String str5 = str2;
        SuperChannelInfo superChannelInfo2 = superChannelInfo;
        final String str6 = str3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        Unit unit = null;
        if (i2 == 0) {
            b.b(obj);
            if (!superChannelInfo2.getCardViewInfo().getSupportSuperChannel()) {
                ILog.DefaultImpls.i$default(Oh.b, TAG, a.f(str6, ",observeBySuperChannel, not support super channel."), false, null, false, 0, false, null, 252, null);
                return Unit.a;
            }
            IServerBusiness serverBusiness = superChannelInfo2.getServerBusiness();
            if (serverBusiness != null) {
                SuperChannelProxyManager.INSTANCE.setServerBusiness(serverBusiness);
            }
            JSONObject jsonObject = superChannelInfo2.getJsonObject();
            if (jsonObject != null) {
                jsonObject.put(KEY_SUPPORT_SUPER_CHANNEL, superChannelInfo2.getCardViewInfo().getSupportSuperChannel());
            }
            final String str7 = "observeBySuperChannel";
            function2 = new Function1<byte[], Unit>() { // from class: pantanal.app.SuperChannelManager$observeBySuperChannel$2$superCallback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
                    invoke2(bArr);
                    return Unit.a;
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(byte[] it) {
                    Object objA;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Oh oh = Oh.b;
                    String str8 = str6;
                    String str9 = str7;
                    int length = it.length;
                    String str10 = str5;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str8);
                    sb.append(",");
                    sb.append(str9);
                    sb.append(",new data come by super channel,step1,byte size =");
                    sb.append(length);
                    ILog.DefaultImpls.v$default(oh, "SuperChannelManager", a.k(sb, ",  observerKey = ", str10, " refresh data"), false, null, false, 0, false, null, 252, null);
                    String str11 = str6;
                    Function1<T, Unit> function3 = function1;
                    try {
                        UIDataProto uIDataProtoJsonToPB = SuperChannelManager.INSTANCE.jsonToPB(it);
                        String string2 = uIDataProtoJsonToPB.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "data.toString()");
                        ILog.DefaultImpls.i$default(oh, "SuperChannelManager", str11 + ",transform json to proto data", false, string2, false, 0, false, null, 244, null);
                        Intrinsics.checkNotNull(uIDataProtoJsonToPB, "null cannot be cast to non-null type T of pantanal.app.SuperChannelManager.observeBySuperChannel$lambda$3.<no name provided>.invoke$lambda$0");
                        function3.invoke((T) uIDataProtoJsonToPB);
                        objA = Unit.a;
                    } catch (Throwable th) {
                        objA = b.a(th);
                    }
                    String str12 = str6;
                    String str13 = str5;
                    Throwable thA = Result.a(objA);
                    if (thA != null) {
                        ILog.DefaultImpls.i$default(Oh.b, "SuperChannelManager", str12 + ",super channel invoke callback error: " + thA + "   observerKey:  " + str13, false, null, false, 0, false, null, 252, null);
                    }
                }
            };
            superChannelObserveMap.put(str5, function2);
            int entranceType = superChannelInfo2.getCardViewInfo().getEntrance().getEntranceType();
            SuperChannelProxyManager superChannelProxyManager = SuperChannelProxyManager.INSTANCE;
            String componentName = superChannelInfo2.getCardViewInfo().getComponentName();
            if (componentName == null) {
                componentName = "";
            }
            clientProxy = superChannelProxyManager.getClientProxy(superChannelProxyManager.getClientProxyName(componentName, entranceType), entranceType, superChannelInfo2.getCardViewInfo());
            ILog.DefaultImpls.v$default(Oh.b, TAG, str6 + ",super channel send data to support sdk:  callbackId: " + str4 + "   cardViewInfo:  " + superChannelInfo2.getCardViewInfo() + "  has json params:   " + (superChannelInfo2.getJsonObject() != null), false, null, false, 0, false, null, 252, null);
            JSONObject jsonObject2 = superChannelInfo2.getJsonObject();
            if (jsonObject2 == null || (string = jsonObject2.toString()) == null) {
                bytes = null;
            } else {
                bytes = string.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            }
            anonymousClass1.L$0 = str4;
            anonymousClass1.L$1 = str5;
            anonymousClass1.L$2 = str6;
            anonymousClass1.L$3 = superChannelInfo2;
            anonymousClass1.L$4 = superChannelInfo2;
            anonymousClass1.L$5 = function2;
            anonymousClass1.L$6 = clientProxy;
            anonymousClass1.L$7 = bytes;
            anonymousClass1.label = 1;
            if (G8.a(DELAY_OBSERVE_TIME, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byte[] bArr = (byte[]) anonymousClass1.L$7;
            ClientProxy clientProxy2 = (ClientProxy) anonymousClass1.L$6;
            Function1<byte[], Unit> function3 = (Function1) anonymousClass1.L$5;
            SuperChannelInfo superChannelInfo3 = (SuperChannelInfo) anonymousClass1.L$4;
            String str8 = (String) anonymousClass1.L$2;
            String str9 = (String) anonymousClass1.L$1;
            String str10 = (String) anonymousClass1.L$0;
            b.b(obj);
            clientProxy = clientProxy2;
            str5 = str9;
            bytes = bArr;
            function2 = function3;
            superChannelInfo2 = superChannelInfo3;
            str4 = str10;
            str6 = str8;
        }
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, str6 + ",start observe after delay. callbackId: " + str4 + ",clientProxy = " + clientProxy + ",json params:  " + superChannelInfo2.getJsonObject(), false, null, false, 0, false, null, 252, null);
        if (clientProxy != null) {
            AbstractC0212gk.a("panta:sdk:SuperChannelManager.observe " + str5);
            clientProxy.observe(str4, bytes, function2, true, str6);
            AbstractC0212gk.b();
            unit = Unit.a;
        }
        if (unit == null) {
            ILog.DefaultImpls.i$default(oh, TAG, str6 + ",super channel clientProxy is null:  callbackId: " + str4 + "   cardViewInfo:  " + superChannelInfo2.getCardViewInfo() + "    callback:  " + function2, false, null, false, 0, false, null, 252, null);
        }
        return Unit.a;
    }

    public final void unObserveBySuperChannel(String componentName, String observerKey, int i, CardViewInfo cardViewInfo, String cardUniqueKey) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(observerKey, "observerKey");
        Intrinsics.checkNotNullParameter(cardViewInfo, "cardViewInfo");
        Intrinsics.checkNotNullParameter(cardUniqueKey, "cardUniqueKey");
        Map<String, Function1<byte[], Unit>> map = superChannelObserveMap;
        if (!map.containsKey(observerKey)) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, a.g(cardUniqueKey, ",unObserveBySuperChannel failed,not contains observeKey:", observerKey), false, null, false, 0, false, null, 252, null);
            return;
        }
        Function1<byte[], Unit> function1Remove = map.remove(observerKey);
        if (function1Remove != null) {
            Oh oh = Oh.b;
            ILog.DefaultImpls.i$default(oh, TAG, cardUniqueKey + ",unObserveBySuperChannel:  componentName  " + componentName + "  observerKey  " + observerKey + "  entranceType    " + i + "   callback:  " + function1Remove, false, null, false, 0, false, null, 252, null);
            SuperChannelProxyManager superChannelProxyManager = SuperChannelProxyManager.INSTANCE;
            ClientProxy clientProxy = superChannelProxyManager.getClientProxy(superChannelProxyManager.getClientProxyName(componentName, i), i, cardViewInfo);
            if (clientProxy == null) {
                ILog.DefaultImpls.w$default(oh, TAG, cardUniqueKey + ",unObserveBySuperChannel failed, client proxy is null.  componentName  " + componentName + "  observerKey  " + observerKey + "  entranceType    " + i + "   callback:  " + function1Remove, false, null, false, 0, false, null, 252, null);
                return;
            }
            AbstractC0212gk.a("panta:sdk:SuperChannelManager.observe " + observerKey);
            clientProxy.unObserve(function1Remove, true);
            AbstractC0212gk.b();
            StringBuilder sb = new StringBuilder();
            a.z(sb, cardUniqueKey, ",unObserveBySuperChannel done. componentName  ", componentName, "  entranceType    ");
            sb.append(i);
            sb.append("   callback:  ");
            sb.append(function1Remove);
            ILog.DefaultImpls.w$default(oh, TAG, sb.toString(), false, null, false, 0, false, null, 252, null);
        }
    }
}
