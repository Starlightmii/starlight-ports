package pantanal.internal.datachannel;

import com.google.protobuf.nano.MessageNano;
import com.oplus.channel.server.ClientProxy;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.M5;
import com.oplus.systemui.plugins.r8.Nh;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Si;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.bean.CardViewInfoKt;
import pantanal.app.bean.Configuration;
import pantanal.app.bean.Mode;

/* JADX INFO: loaded from: classes.dex */
public final class ServiceManagerProxy {
    public final Nh a;
    public final Configuration b;
    public final InterfaceC0206ge c;
    public final LinkedHashMap d;

    public ServiceManagerProxy(Nh contextProxy, Configuration configuration) {
        Intrinsics.checkNotNullParameter(contextProxy, "contextProxy");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.a = contextProxy;
        this.b = configuration;
        this.c = kotlin.a.b(new Function0<b>() { // from class: pantanal.internal.datachannel.ServiceManagerProxy$clientProxyManager$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final b invoke() {
                if (this.this$0.b.getMode() != Mode.RENDER) {
                    return b.j.a(this.this$0.b.getEntrance());
                }
                ILog.DefaultImpls.i$default(Oh.b, "ServiceManagerProxy", ",clientProxyManager return null because mode = Mode.RENDER ", false, null, false, 0, false, null, 252, null);
                return null;
            }
        });
        this.d = new LinkedHashMap();
    }

    public final b a() {
        return (b) this.c.getValue();
    }

    public final Unit b(CardAction cardAction, CardViewInfo cardViewInfo, String str, long j) {
        String str2;
        int iU;
        int type = cardViewInfo.getType();
        int cardId = cardViewInfo.getCardId();
        int hostId = cardViewInfo.getHostId();
        StringBuilder sb = new StringBuilder();
        sb.append("[cardUniqueKey=" + str + ",");
        Intrinsics.checkNotNullParameter(cardAction, "<this>");
        StringBuilder sb2 = new StringBuilder("CardAction(");
        sb2.append("action=" + cardAction.getAction());
        ConcurrentHashMap<String, String> param = cardAction.getParam();
        if (param == null || !(!param.isEmpty())) {
            sb2.append(")");
        } else {
            sb2.append(",param=" + cardAction.getParam() + ")");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "simpleCardAction.toString()");
        sb.append(" action=" + string + "]");
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply {\n…}]\")\n        }.toString()");
        if (a() == null) {
            ILog.DefaultImpls.w$default(Oh.b, "ServiceManagerProxy", str + ",requestCardAction failed,clientProxyManager = null.businessTag =" + string2 + " ", false, null, false, 0, false, null, 252, null);
            return Unit.a;
        }
        b bVarA = a();
        ClientProxy clientProxyD = bVarA != null ? bVarA.d(cardViewInfo.getEntrance()) : null;
        if (clientProxyD == null) {
            ILog.DefaultImpls.w$default(Oh.b, "ServiceManagerProxy", str + ",requestCardAction failed,cardServiceProxy = null,entrance = " + cardViewInfo.getEntrance() + ".businessTag = " + string2, false, null, false, 0, false, null, 252, null);
            return Unit.a;
        }
        if (cardAction.getAction() == 2) {
            ConcurrentHashMap<String, String> param2 = cardAction.getParam();
            int i = 12;
            if (param2 != null) {
                str2 = param2.get("life_circle");
                if (Intrinsics.areEqual(param2.get("life_circle"), CardAction.LIFE_CIRCLE_VALUE_UPDATE_DATA)) {
                    i = 22;
                }
            } else {
                str2 = "";
            }
            M5 m5 = (M5) com.pantanal.fundation.internal.track.a.f.i().c().get(type + "&" + cardId + "&" + hostId);
            if (m5 != null && (iU = AbstractC0423o8.u(cardAction)) != 0) {
                m5.a(iU, i, false);
            }
        } else {
            str2 = "";
        }
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "ServiceManagerProxy", "requestCardAction: lifeCircle = " + ((Object) str2) + ", costTime = " + (System.currentTimeMillis() - j) + "ms", false, com.heytap.log.a.B("businessTag:", string2), false, 0, false, null, 244, null);
        String str3 = str2;
        AbstractC0212gk.a("panta:sdk:ServiceManagerProxy.request " + CardViewInfoKt.generateUniqueCardKey(cardViewInfo) + " " + (str3 != null ? str3 : ""));
        byte[] byteArray = MessageNano.toByteArray(Si.b(cardAction, type, cardId, hostId, cardViewInfo, str));
        boolean shouldForceFetch = cardAction.getShouldForceFetch();
        boolean shouldNotify = cardAction.getShouldNotify();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(\n           …          )\n            )");
        clientProxyD.request(byteArray, shouldForceFetch, string2, shouldNotify);
        AbstractC0212gk.b();
        StringBuilder sb3 = new StringBuilder();
        com.heytap.log.a.z(sb3, str, ",requestCardAction request done,bussinessTag = ", string2, ",clientProxy = ");
        sb3.append(clientProxyD);
        ILog.DefaultImpls.v$default(oh, "ServiceManagerProxy", sb3.toString(), false, null, false, 0, false, null, 252, null);
        return Unit.a;
    }
}
