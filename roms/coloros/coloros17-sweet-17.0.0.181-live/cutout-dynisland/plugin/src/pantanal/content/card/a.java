package pantanal.content.card;

import android.content.Context;
import android.os.SystemClock;
import android.os.UserManager;
import com.google.protobuf.nano.MessageNano;
import com.oplus.channel.server.ClientProxy;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.G5;
import com.oplus.systemui.plugins.r8.H5;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.I5;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.Nh;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.P5;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Si;
import com.oplus.systemui.plugins.r8.Vh;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;
import pantanal.app.bean.CardConfigCallback;
import pantanal.app.bean.CardConfigInfo;
import pantanal.app.bean.CardConfigsData;
import pantanal.app.bean.Entrance;
import pantanal.content.nano.CardConfigInfoListProto;
import pantanal.internal.datachannel.CardAction;
import pantanal.internal.datachannel.b;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public final Entrance a;
    public final b b;
    public final ConcurrentHashMap c;
    public final CopyOnWriteArrayList d;
    public final CardConfigsData e;
    public final InterfaceC0206ge f;
    public final InterfaceC0206ge g;
    public final AtomicBoolean h;
    public final Function1 i;

    public a(Nh contextProxy, Entrance entrance) {
        Intrinsics.checkNotNullParameter(contextProxy, "contextProxy");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.a = entrance;
        this.b = b.j.a(entrance);
        this.c = new ConcurrentHashMap();
        this.d = new CopyOnWriteArrayList();
        this.e = new CardConfigsData(new CopyOnWriteArrayList(), 0);
        this.f = kotlin.a.b(new Function0<CopyOnWriteArraySet<Function1<? super List<? extends CardConfigInfo>, ? extends Unit>>>() { // from class: pantanal.content.card.CardConfigProxy$callbackV1Set$2
            @Override // kotlin.jvm.functions.Function0
            public final CopyOnWriteArraySet<Function1<? super List<? extends CardConfigInfo>, ? extends Unit>> invoke() {
                return new CopyOnWriteArraySet<>();
            }
        });
        this.g = kotlin.a.b(new Function0<CopyOnWriteArraySet<CardConfigCallback>>() { // from class: pantanal.content.card.CardConfigProxy$callbackV2Set$2
            @Override // kotlin.jvm.functions.Function0
            public final CopyOnWriteArraySet<CardConfigCallback> invoke() {
                return new CopyOnWriteArraySet<>();
            }
        });
        this.h = new AtomicBoolean(false);
        this.i = new Function1<byte[], Unit>() { // from class: pantanal.content.card.CardConfigProxy$observeCallback$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(byte[] bArr) {
                byte[] compressedData = bArr;
                Intrinsics.checkNotNullParameter(compressedData, "bytes");
                Oh oh = Oh.b;
                a aVar = this.this$0;
                ILog.DefaultImpls.i$default(oh, "CardConfigProxy", "received card config change from CardService,CardConfigChange Callback called for " + aVar.a + ",old size = " + aVar.d.size(), false, null, false, 0, false, null, 252, null);
                I5 i5A = com.pantanal.fundation.internal.track.a.f.i().a(this.this$0.a.getEntranceType());
                int size = this.this$0.d.size();
                if (i5A.c.isEmpty()) {
                    i5A.i("ums_notify");
                }
                ConcurrentHashMap concurrentHashMap = i5A.b;
                if (concurrentHashMap != null) {
                    concurrentHashMap.put("old_config_size", Integer.valueOf(size));
                }
                i5A.h(50);
                this.this$0.c.clear();
                Intrinsics.checkNotNullParameter(compressedData, "compressedData");
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(compressedData);
                    try {
                        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr2 = new byte[1024];
                                while (true) {
                                    int i = gZIPInputStream.read(bArr2);
                                    if (i <= 0) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr2, 0, i);
                                    try {
                                        throw th;
                                    } catch (Throwable th) {
                                        AbstractC0423o8.g(gZIPInputStream, th);
                                        throw th;
                                    }
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                ILog.DefaultImpls.i$default(Oh.b, "CompressHelper", "decompressData old size=" + compressedData.length + ", new size=" + byteArray.length + ",const time=" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", false, null, false, 0, false, null, 252, null);
                                byteArrayOutputStream.close();
                                gZIPInputStream.close();
                                byteArrayInputStream.close();
                                Intrinsics.checkNotNullExpressionValue(byteArray, "{\n            // 使用 try-…}\n            }\n        }");
                                compressedData = byteArray;
                                this.this$0.d(compressedData);
                                return Unit.a;
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    AbstractC0423o8.g(byteArrayOutputStream, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            AbstractC0423o8.g(byteArrayInputStream, th5);
                            throw th6;
                        }
                    }
                } catch (IOException e) {
                    ILog.DefaultImpls.w$default(Oh.b, "CompressHelper", com.heytap.log.a.B("the original data is uncompressed and does not support decompression: ", e.getMessage()), false, null, false, 0, false, null, 252, null);
                }
            }
        };
        InterfaceC0206ge interfaceC0206ge = com.pantanal.fundation.internal.userunlock.a.a;
        Context context = contextProxy.b;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("user");
        UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
        if (userManager != null ? userManager.isUserUnlocked() : false) {
            String strH = Hc.h(AbstractC0517rj.h(entrance.getHost(), "-1&-1&"), "NA", Hc.i());
            ILog.DefaultImpls.i$default(Oh.b, "CardConfigProxy", com.heytap.log.a.f(strH, ",User unlocked = true, try get and observe data."), false, null, false, 0, false, null, 252, null);
            b(strH);
        } else {
            ILog.DefaultImpls.i$default(Oh.b, "CardConfigProxy", "User unlocked = false, request card config data later.", false, null, false, 0, false, null, 252, null);
        }
        G5 ob = new G5(this);
        Intrinsics.checkNotNullParameter(ob, "ob");
        ((CopyOnWriteArrayList) com.pantanal.fundation.internal.userunlock.a.a.getValue()).add(ob);
    }

    public static final void a(a aVar, String str) throws JSONException {
        aVar.getClass();
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "CardConfigProxy", com.heytap.log.a.f(str, ",observeCardConfigChanged,Try observe data from CardService start"), false, null, false, 0, false, null, 252, null);
        C0730z8 c0730z8 = com.pantanal.fundation.internal.track.a.f;
        com.pantanal.fundation.internal.track.a aVarI = c0730z8.i();
        Entrance entrance = aVar.a;
        aVarI.a(entrance.getEntranceType()).h(30);
        ClientProxy clientProxyD = aVar.b.d(entrance);
        if (clientProxyD != null) {
            String strA = H5.a(entrance.getEntranceType());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("support_data_compress", true);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "getCardParams().toString()");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            clientProxyD.observe(strA, bytes, aVar.i, true, str);
            ILog.DefaultImpls.i$default(oh, "CardConfigProxy", com.heytap.log.a.g(str, ",observeCardConfigChanged,Try observe data from CardService end, observe callbackId = ", H5.a(entrance.getEntranceType())), false, null, false, 0, false, null, 252, null);
            return;
        }
        String msg = com.heytap.log.a.f(str, ",observeCardConfigChanged,observe failed,clientProxy is null.");
        ILog.DefaultImpls.w$default(oh, "CardConfigProxy", msg, false, null, false, 0, false, null, 252, null);
        I5 i5A = c0730z8.i().a(entrance.getEntranceType());
        i5A.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        i5A.h(31);
        ConcurrentHashMap concurrentHashMap = i5A.b;
        if (concurrentHashMap != null) {
            concurrentHashMap.put("configs", msg);
        }
        Context context = c0730z8.i().b;
        if (context != null) {
            i5A.j(context);
        }
    }

    public final void b(String str) {
        kotlinx.coroutines.a.d(P5.b, null, new CardConfigProxy$getAndObserveData$1(str, this, null), 3);
    }

    public final void c() {
        C0730z8 c0730z8 = com.pantanal.fundation.internal.track.a.f;
        I5 i5A = c0730z8.i().a(this.a.getEntranceType());
        InterfaceC0206ge interfaceC0206ge = this.f;
        int size = ((CopyOnWriteArraySet) interfaceC0206ge.getValue()).size();
        i5A.h(52);
        ConcurrentHashMap concurrentHashMap = i5A.b;
        if (concurrentHashMap != null) {
            concurrentHashMap.put("callback_size", Integer.valueOf(size));
        }
        Context context = c0730z8.i().b;
        if (context != null) {
            i5A.j(context);
        }
        Oh oh = Oh.b;
        int size2 = ((CopyOnWriteArraySet) interfaceC0206ge.getValue()).size();
        InterfaceC0206ge interfaceC0206ge2 = this.g;
        ILog.DefaultImpls.i$default(oh, "CardConfigProxy", AbstractC0517rj.g(size2, ((Set) interfaceC0206ge2.getValue()).size(), "notifyAllObservers,cnt of v1 observers = ", ",cnt of v2 observers = "), false, null, false, 0, false, null, 252, null);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.d);
        for (Function1 function1 : (CopyOnWriteArraySet) interfaceC0206ge.getValue()) {
            P5 p5 = P5.b;
            R8 r8 = R8.a;
            kotlinx.coroutines.a.d(p5, Nf.a, new CardConfigProxy$notifyAllObservers$1$1(function1, this, arrayList, null), 2);
        }
        for (CardConfigCallback cardConfigCallback : (Set) interfaceC0206ge2.getValue()) {
            P5 p6 = P5.b;
            R8 r9 = R8.a;
            kotlinx.coroutines.a.d(p6, Nf.a, new CardConfigProxy$notifyAllObservers$2$1(cardConfigCallback, this, null), 2);
        }
    }

    public final void d(byte[] bArr) {
        Object objA;
        Entrance entrance = this.a;
        try {
            ArrayList cardTypes = new ArrayList();
            CardConfigInfoListProto cardConfigInfoListProto = (CardConfigInfoListProto) MessageNano.mergeFrom(new CardConfigInfoListProto(), bArr);
            CopyOnWriteArrayList copyOnWriteArrayList = this.d;
            copyOnWriteArrayList.clear();
            CardConfigInfoListProto.CardConfigInfoProto[] cardConfigInfoProtoArr = cardConfigInfoListProto.list;
            Intrinsics.checkNotNullExpressionValue(cardConfigInfoProtoArr, "protoData.list");
            ArrayList arrayList = new ArrayList(cardConfigInfoProtoArr.length);
            for (CardConfigInfoListProto.CardConfigInfoProto it : cardConfigInfoProtoArr) {
                CardConfigInfo.Companion companion = CardConfigInfo.Companion;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                CardConfigInfo cardConfigInfoFromProto = companion.fromProto(it);
                cardTypes.add(Integer.valueOf(cardConfigInfoFromProto.getType()));
                arrayList.add(cardConfigInfoFromProto);
            }
            copyOnWriteArrayList.addAll(arrayList);
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            for (Object obj : copyOnWriteArrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    H6.V();
                    throw null;
                }
                CardConfigInfo info = (CardConfigInfo) obj;
                ConcurrentHashMap concurrentHashMap = this.c;
                Integer numValueOf = Integer.valueOf(info.getType());
                Intrinsics.checkNotNullExpressionValue(info, "info");
                concurrentHashMap.put(numValueOf, info);
                arrayList2.add("sid:" + info.getServiceId() + "-type:" + info.getType());
                i = i2;
            }
            I5 i5A = com.pantanal.fundation.internal.track.a.f.i().a(entrance.getEntranceType());
            i5A.getClass();
            Intrinsics.checkNotNullParameter(cardTypes, "cardTypes");
            i5A.h(51);
            ConcurrentHashMap concurrentHashMap2 = i5A.b;
            if (concurrentHashMap2 != null) {
                concurrentHashMap2.put("config_size", Integer.valueOf(cardTypes.size()));
            }
            ConcurrentHashMap concurrentHashMap3 = i5A.b;
            if (concurrentHashMap3 != null) {
                concurrentHashMap3.put("configs", Vh.e(cardTypes.toString()));
            }
            ILog.DefaultImpls.i$default(Oh.b, "CardConfigProxy", "Notify card change to entrance:" + entrance + ",total size:" + copyOnWriteArrayList.size() + ",cardConfigResultStatus = " + cardConfigInfoListProto.cardConfigResultStatus + ",cardConfigs:" + arrayList2, false, null, false, 0, false, null, 252, null);
            this.e.resetData(copyOnWriteArrayList, cardConfigInfoListProto.cardConfigResultStatus);
            this.h.compareAndSet(false, true);
            c();
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.w$default(Oh.b, "CardConfigProxy", com.heytap.log.a.B("parse card config data failed,msg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }

    public final void e(String str) {
        String strG = com.heytap.log.a.g(str, "_sk=", Hc.i());
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "CardConfigProxy", com.heytap.log.a.f(strG, ",Try get all data from CardService start"), false, null, false, 0, false, null, 252, null);
        Pair pair = new Pair(CardAction.CONFIGURATION_LIST_KEY, CardAction.PUBLISH_CONFIGURATION_LIST);
        Entrance entrance = this.a;
        CardAction cardAction = new CardAction(5, Hc.f(pair, new Pair(CardAction.CONFIGURATION_OBSERVER_ID, H5.a(entrance.getEntranceType())), new Pair("support_data_compress", "true")), false, false, 12, null);
        int host = entrance.getHost();
        com.pantanal.fundation.internal.track.a.f.i().a(entrance.getEntranceType()).h(40);
        ClientProxy clientProxyD = this.b.d(entrance);
        if (clientProxyD == null) {
            ILog.DefaultImpls.w$default(oh, "CardConfigProxy", com.heytap.log.a.f(str, ",requestToPublishAllConfig,send requet failed,clientProxy is null."), false, null, false, 0, false, null, 252, null);
            return;
        }
        byte[] byteArray = MessageNano.toByteArray(Si.b(cardAction, -1, -1, host, null, strG));
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(\n           …          )\n            )");
        clientProxyD.request(byteArray, true, strG);
        ILog.DefaultImpls.i$default(oh, "CardConfigProxy", strG + ",Try get all data from CardService end.", false, null, false, 0, false, null, 252, null);
    }
}
