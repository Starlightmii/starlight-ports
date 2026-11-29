package pantanal.app.seedling;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.channel.server.IUserContext;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.CardBlurHandler;
import com.oplus.seedling.sdk.SeedlingInitConfig;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.seedling.sdk.callback.ParseDataByEngineCallback;
import com.oplus.seedling.sdk.entity.EngineType;
import com.oplus.seedling.sdk.seedling.ISeedling;
import com.oplus.seedling.sdk.seedling.IViewStatusListener;
import com.oplus.seedling.sdk.seedling.NewSeedlingCardOptions;
import com.oplus.seedling.sdk.seedling.SeedlingCardEngineType;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.Hc;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.M5;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.P5;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Rh;
import com.oplus.systemui.plugins.r8.Rk;
import com.oplus.systemui.plugins.r8.S9;
import com.oplus.systemui.plugins.r8.Sk;
import com.oplus.systemui.plugins.r8.Tk;
import com.oplus.systemui.plugins.r8.Uk;
import com.oplus.systemui.plugins.r8.Vk;
import com.oplus.utrace.lib.HLogConst;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import pantanal.app.CardKt;
import pantanal.app.ICardLifecycle;
import pantanal.app.ILaunchInterceptor;
import pantanal.app.IPantanalService;
import pantanal.app.OnLoadCallback;
import pantanal.app.SeedlingCard;
import pantanal.app.TimeOutLoadCallback;
import pantanal.app.TimeoutExtKt;
import pantanal.app.UIDataInterceptor;
import pantanal.app.bean.CardCategory;
import pantanal.app.bean.CardViewInfo;
import pantanal.app.bean.CardViewInfoKt;
import pantanal.app.bean.Configuration;
import pantanal.app.bean.Entrance;
import pantanal.app.bean.Mode;
import pantanal.app.bean.PantanalUIData;
import pantanal.decision.IServiceDecision;
import pantanal.decision.ServiceInfo;
import pantanal.internal.datachannel.CardAction;
import pantanal.internal.datachannel.ServiceManagerProxy;

/* JADX INFO: loaded from: classes.dex */
public final class b implements IPantanalService, SeedlingCard {
    public final ServiceManagerProxy a;
    public Context b;
    public final CardViewInfo c;
    public final Configuration d;
    public final IServiceDecision e;
    public final AtomicBoolean f;
    public final String g;
    public final String h;
    public d i;
    public View j;
    public volatile UIDataInterceptor k;
    public boolean l;
    public volatile OnLoadCallback m;
    public volatile PantanalUIData n;
    public boolean o;
    public View p;
    public final Tk q;
    public long r;
    public final InterfaceC0206ge s;
    public final InterfaceC0206ge t;

    public b(ServiceManagerProxy proxy, Context context, CardViewInfo cardViewInfo, Configuration configuration, String randomKey, IServiceDecision iServiceDecision) {
        String str;
        NewSeedlingCardOptions newSeedlingCardOptions;
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(cardViewInfo, "cardViewInfo");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(randomKey, "randomKey");
        this.a = proxy;
        this.b = context;
        this.c = cardViewInfo;
        this.d = configuration;
        this.e = iServiceDecision;
        this.f = new AtomicBoolean(false);
        String strGenerateUniqueCardKey = CardViewInfoKt.generateUniqueCardKey(cardViewInfo);
        this.g = strGenerateUniqueCardKey;
        String strH = Hc.h(strGenerateUniqueCardKey, cardViewInfo.getServiceId(), randomKey);
        this.h = strH;
        this.l = cardViewInfo.isDragging();
        ServiceInfo serviceInfo = cardViewInfo.getServiceInfo();
        this.o = (serviceInfo == null || (newSeedlingCardOptions = serviceInfo.getNewSeedlingCardOptions()) == null) ? false : newSeedlingCardOptions.getShouldShow();
        this.s = kotlin.a.b(new Function0<pantanal.internal.datachannel.a>() { // from class: pantanal.app.seedling.SeedlingCardImpl$cardManager$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final pantanal.internal.datachannel.a invoke() {
                boolean z = this.this$0.d.getMode() == Mode.RENDER;
                boolean zIsLocalCard = this.this$0.c.isLocalCard();
                if (!z && !zIsLocalCard) {
                    return new pantanal.internal.datachannel.a(this.this$0.a);
                }
                ILog.DefaultImpls.w$default(Oh.b, "SeedlingCard", this.this$0.h + ",CardManagerProxy return null,isRenderMode=" + z + ",isLocalCard=" + zIsLocalCard, false, null, false, 0, false, null, 252, null);
                return null;
            }
        });
        this.t = kotlin.a.b(new Function0<SharedPreferences>() { // from class: pantanal.app.seedling.SeedlingCardImpl$sp$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final SharedPreferences invoke() {
                Context contextD = this.this$0.d();
                if (contextD != null) {
                    return contextD.getSharedPreferences("LocalCardUIData", 0);
                }
                return null;
            }
        });
        Sk sk = new Sk(this);
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", strH + ",init SeedlingCardImpl,configuration is " + configuration, false, null, false, 0, false, null, 252, null);
        CardViewInfoKt.getLoadEvent(cardViewInfo).a(100, 30, false);
        boolean z = this.l;
        if (z) {
            str = strH;
            ILog.DefaultImpls.i$default(oh, "SeedlingCard", str + ",init SeedlingCardImpl,isDragging = " + z + ",no need to createUIDataChannel", false, null, false, 0, false, null, 252, null);
        } else {
            pantanal.internal.datachannel.a aVarC = c();
            if (aVarC != null) {
                str = strH;
                aVarC.b(new SeedlingCardImpl$initCardManager$1(1, this, b.class, "receiveUIData", "receiveUIData(Lpantanal/app/bean/PantanalUIData;)V", 0), cardViewInfo, CardViewInfoKt.getObserveParamsJSONObject(cardViewInfo, strH), proxy, str);
            } else {
                str = strH;
            }
        }
        if (configuration.getMode() == Mode.LIFECYCLE) {
            ILog.DefaultImpls.w$default(oh, "SeedlingCard", str + ",init SeedlingCardImpl,configuration.mode is " + configuration.getMode() + ",no need to create seedling engine!", false, null, false, 0, false, null, 252, null);
            return;
        }
        ILog.DefaultImpls.v$default(oh, "SeedlingCard", str + ",initCardBlurHandler begin,blurHandler = " + cardViewInfo.getCardBlurHandler(), false, null, false, 0, false, null, 252, null);
        if (cardViewInfo.getCardBlurHandler() != null) {
            this.q = new Tk(this);
        }
        this.i = new d(cardViewInfo, sk, this, this.q, str, iServiceDecision);
    }

    public static final void a(final PantanalUIData pantanalUIData, final b bVar) {
        Object objA;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        boolean zShouldShowInEntrance;
        Context context;
        M5 loadEvent = CardViewInfoKt.getLoadEvent(bVar.c);
        int length = pantanalUIData.getData().length;
        LinkedList linkedList = loadEvent.k;
        try {
            if (linkedList.size() == 10) {
                linkedList.remove(0);
            }
            linkedList.add(new Pair(Long.valueOf(System.currentTimeMillis()), Integer.valueOf(length)));
            loadEvent.h(HLogConst.DEFAULT_MAX_LOG_FILES_MB);
            objA = loadEvent;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "BaseTrackEvent", loadEvent.d + " buildProcessField error " + thA, true, null, false, 0, false, null, 248, null);
        }
        bVar.r = System.currentTimeMillis();
        SeedlingUIData seedlingUIData = pantanalUIData.getSeedlingUIData();
        String str = bVar.h;
        Unit unit = null;
        if (seedlingUIData == null) {
            ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", com.heytap.log.a.f(str, ",handleStrongRemindLevel seedlingUIData is null"), false, null, false, 0, false, null, 252, null);
        } else {
            CardViewInfo cardViewInfo = bVar.c;
            ServiceInfo serviceInfo = cardViewInfo.getServiceInfo();
            Integer numValueOf = serviceInfo != null ? Integer.valueOf(serviceInfo.getSeedlingType()) : null;
            if (numValueOf != null && numValueOf.intValue() == 1) {
                int remindLevel = seedlingUIData.getRemindLevel();
                ServiceInfo serviceInfo2 = cardViewInfo.getServiceInfo();
                Boolean boolValueOf = serviceInfo2 != null ? Boolean.valueOf(serviceInfo2.isSupportStrongRemind()) : null;
                ILog.DefaultImpls.v$default(Oh.b, "SeedlingCard", str + ", remindLevel = " + remindLevel + ",isSupportStrongRemind = " + boolValueOf, false, null, false, 0, false, null, 252, null);
                if (remindLevel != 0 && Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    seedlingUIData.setRemindLevel(0);
                    pantanalUIData.setSeedlingUIData(seedlingUIData);
                }
            } else {
                ILog.DefaultImpls.d$default(Oh.b, "SeedlingCard", com.heytap.log.a.f(str, ",seedlingType is not live"), false, null, false, 0, false, null, 252, null);
            }
        }
        if (bVar.f.get()) {
            ILog.DefaultImpls.w$default(Oh.b, "SeedlingCard", com.heytap.log.a.f(bVar.h, ", begin to receiveUIData but card is release"), false, null, false, 0, false, null, 252, null);
        }
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", bVar.h + ", begin to receiveUIData tag = " + bVar.g + ",cardUniqueKey = " + pantanalUIData.getCardUniqueKey() + ",dataPantanal = " + pantanalUIData, false, null, false, 0, false, null, 252, null);
        SeedlingUIData seedlingUIData2 = pantanalUIData.getSeedlingUIData();
        if (seedlingUIData2 != null) {
            if (seedlingUIData2.isMilestone()) {
                Entrance entrance = bVar.c.getEntrance();
                zShouldShowInEntrance = entrance.shouldShowInEntrance(seedlingUIData2.getImportance());
                if (entrance.getEntranceType() == 8) {
                    zShouldShowInEntrance &= !seedlingUIData2.getRequestHideStatusBar();
                }
                bVar.o = zShouldShowInEntrance;
            } else {
                zShouldShowInEntrance = bVar.o;
            }
            pantanalUIData.setSeedlingUIData(SeedlingUIData.copy$default(seedlingUIData2, null, null, null, false, 0, zShouldShowInEntrance, null, null, null, null, null, null, null, false, null, null, null, null, 0, false, null, null, null, null, null, null, null, 134217695, null));
            String trackId = seedlingUIData2.getTrackId();
            ILog.DefaultImpls.d$default(oh, "SeedlingCard", com.heytap.log.a.g(bVar.h, ", receiveUIData traceId = ", trackId), false, null, false, 0, false, null, 252, null);
            if (trackId != null && trackId.length() > 0 && (context = bVar.b) != null) {
                Pair pair = new Pair("milestoneMark", trackId);
                CardViewInfo cardViewInfo2 = bVar.c;
                StatisticsTrackUtil.uploadTechTrack$default(context, StatisticsTrackUtil.EVENT_ID_RECEIVE_UIDATA, kotlin.collections.a.K(pair, new Pair(StatisticsTrackUtil.KEY_SERVICE_ID, cardViewInfo2.getServiceId()), new Pair(StatisticsTrackUtil.KEY_SERVICE_INSTANCE_ID, cardViewInfo2.getServiceInstanceId()), new Pair(StatisticsTrackUtil.KEY_ENTRANCE, String.valueOf(cardViewInfo2.getEntrance().getEntranceType()))), null, 8, null);
            }
        }
        bVar.n = pantanalUIData;
        if (Intrinsics.areEqual(bVar.c.getServiceId(), "536871060") && bVar.c.getEntrance() == Entrance.LAUNCHER && bVar.d() != null) {
            byte[] data = pantanalUIData.getData();
            Charset charsetDefaultCharset = Charset.defaultCharset();
            Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset()");
            String str2 = new String(data, charsetDefaultCharset);
            ILog.DefaultImpls.i$default(oh, "SeedlingCard", com.heytap.log.a.f(bVar.h, ",start save uiData to sp file"), false, str2, false, 0, false, null, 244, null);
            SharedPreferences sharedPreferences = (SharedPreferences) bVar.t.getValue();
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("53687106002", str2)) != null) {
                editorPutString.apply();
            }
        }
        CardViewInfo cardViewInfo3 = bVar.c;
        if (!cardViewInfo3.getEntrance().isAODorHeadset() && !cardViewInfo3.getEntrance().isWatch()) {
            bVar.g(pantanalUIData);
            return;
        }
        final Uk uk = new Uk(pantanalUIData, bVar);
        final String str3 = new String(pantanalUIData.getData(), Charsets.UTF_8);
        d dVar = bVar.i;
        if (dVar != null) {
            dVar.j(new Function0<Unit>() { // from class: pantanal.app.seedling.SeedlingCardImpl$receiveUIData$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Unit invoke() {
                    ISeedling iSeedling;
                    Oh oh2 = Oh.b;
                    String str4 = this.this$0.h;
                    int length2 = pantanalUIData.getData().length;
                    d dVar2 = this.this$0.i;
                    ILog.DefaultImpls.i$default(oh2, "SeedlingCard", str4 + ",start parseDataByEngine dataSize=" + length2 + " ,iSeedling: " + (dVar2 != null ? dVar2.q : null), false, null, false, 0, false, null, 252, null);
                    d dVar3 = this.this$0.i;
                    if (dVar3 != null && (iSeedling = dVar3.q) != null) {
                        iSeedling.parseDataByEngine(str3, uk);
                    }
                    return Unit.a;
                }
            });
            unit = Unit.a;
        }
        if (unit == null) {
            ILog.DefaultImpls.i$default(oh, "SeedlingCard", com.heytap.log.a.f(bVar.h, ",start parseDataByEngine but engine is null"), false, null, false, 0, false, null, 252, null);
        }
    }

    public final String b() {
        return com.heytap.log.a.k(new StringBuilder(), this.h, "_sk=", Hc.i());
    }

    public final pantanal.internal.datachannel.a c() {
        return (pantanal.internal.datachannel.a) this.s.getValue();
    }

    public final Context d() {
        if (this.f.get()) {
            ILog.DefaultImpls.w$default(Oh.b, "SeedlingCard", com.heytap.log.a.j(new StringBuilder(), this.h, ",this card is release"), false, null, false, 0, false, null, 252, null);
        }
        return this.b;
    }

    public final ISeedling e(String str) {
        d dVar = this.i;
        if (dVar == null) {
            ILog.DefaultImpls.w$default(Oh.b, "SeedlingCard", this.h + "," + str + ", engine is null", false, null, false, 0, false, null, 252, null);
            return null;
        }
        if (dVar.q != null) {
            d dVar2 = this.i;
            if (dVar2 != null) {
                return dVar2.q;
            }
            return null;
        }
        ILog.DefaultImpls.w$default(Oh.b, "SeedlingCard", this.h + "," + str + ", iSeedling is null", false, null, false, 0, false, null, 252, null);
        return null;
    }

    @Override // pantanal.app.Card
    public final void exitLongPressMode() {
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", com.heytap.log.a.j(new StringBuilder(), this.h, ",exitLongPressMode seedling card do nothing"), false, null, false, 0, false, null, 252, null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void f(PantanalUIData pantanalUIData) {
        Uri targetUri;
        Object objA;
        Uri uri;
        Uri uriBuild;
        UIDataInterceptor uIDataInterceptor = this.k;
        boolean zOnReceiveUIData = uIDataInterceptor != null ? uIDataInterceptor.onReceiveUIData(pantanalUIData) : false;
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", this.h + ",handleReceiveUIData: " + this.g + ", needIntercept: " + zOnReceiveUIData + ", allowReceiveUIDataBackground=" + this.c.getAllowReceiveUIDataBackground() + " panta seedlingUIData:" + pantanalUIData.getSeedlingUIData(), false, null, false, 0, false, null, 252, null);
        Unit unit = null;
        if (!zOnReceiveUIData) {
            ILog.DefaultImpls.v$default(oh, "SeedlingCard", com.heytap.log.a.f(this.h, ",handleDataWasNotIntercepted begin"), false, null, false, 0, false, null, 252, null);
            if (d() == null) {
                ILog.DefaultImpls.w$default(oh, "SeedlingCard", com.heytap.log.a.f(this.h, ",onInterceptUIDataAndRenderView,handleDataWasNotIntercepted, context is null"), false, null, false, 0, false, null, 252, null);
                return;
            }
            CardViewInfoKt.getLoadEvent(this.c).j(2);
            View view = this.j;
            String str = this.h;
            if (view == null) {
                ILog.DefaultImpls.w$default(oh, "SeedlingCard", com.heytap.log.a.f(str, ",checkShouldStopRefreshingCard return false,because last engineView is null."), false, null, false, 0, false, null, 252, null);
            } else if (SeedlingSdk.INSTANCE.shouldInterruptCreatingCard()) {
                CardViewInfo cardViewInfo = this.c;
                if (cardViewInfo.getWaitCardDataTimeOut() > 0) {
                    ILog.DefaultImpls.i$default(oh, "SeedlingCard", this.h + ",handleDataWasNotIntercepted: " + this.g + ",not intercept data,but need stop card data refreshing.", false, null, false, 0, false, null, 252, null);
                    return;
                }
                ILog.DefaultImpls.w$default(oh, "SeedlingCard", str + ",checkShouldStopRefreshingCard return false,not set waitCardDataTimeOut,curVal = " + cardViewInfo.getWaitCardDataTimeOut() + ".", false, null, false, 0, false, null, 252, null);
            } else {
                ILog.DefaultImpls.w$default(oh, "SeedlingCard", com.heytap.log.a.f(str, ",checkShouldStopRefreshingCard return false,because shouldInterruptCreatingCard return false."), false, null, false, 0, false, null, 252, null);
            }
            if (this.m == null) {
                ILog.DefaultImpls.i$default(oh, "SeedlingCard", this.h + ",onInterceptUIDataAndRenderView: " + this.g + ", clientCallback is null return,because card not load, cardUIData: " + this.n, false, null, false, 0, false, null, 252, null);
                return;
            }
            d dVar = this.i;
            if (dVar != null) {
                PantanalUIData pantanalUIData2 = this.n;
                byte[] data = pantanalUIData2 != null ? pantanalUIData2.getData() : null;
                Context contextD = d();
                Intrinsics.checkNotNull(contextD);
                dVar.i(data, contextD);
                unit = Unit.a;
            }
            if (unit == null) {
                ILog.DefaultImpls.i$default(oh, "SeedlingCard", this.h + ",,handleDataWasNotIntercepted: " + this.g + ",not intercept data,but engine is null,do nothing.", false, null, false, 0, false, null, 252, null);
                return;
            }
            return;
        }
        ILog.DefaultImpls.v$default(oh, "SeedlingCard", this.h + ",handleDataWasIntercepted,engine = " + this.i + ",data=" + this.n, false, null, false, 0, false, null, 252, null);
        CardViewInfoKt.getLoadEvent(this.c).j(5);
        Context context = d();
        String data2 = new String(pantanalUIData.getData(), Charsets.UTF_8);
        IUserContext iUserContext = this.a.a.a;
        Integer numValueOf = iUserContext != null ? Integer.valueOf(iUserContext.getUserId()) : null;
        String suffixMsg = this.g;
        Intrinsics.checkNotNullParameter(data2, "data");
        Intrinsics.checkNotNullParameter(suffixMsg, "suffixMsg");
        if (context == null) {
            ILog.DefaultImpls.e$default(oh, "UriUtils", com.heytap.log.a.B("takeUriPermissionIfNeed error, because context is null, ", suffixMsg), false, null, false, 0, false, null, 252, null);
        } else if (StringsKt.p(data2, "content:")) {
            String string = StringsKt__StringsKt.trim((CharSequence) StringsKt.B(StringsKt__StringsKt.substringBefore$default("content:" + StringsKt__StringsKt.substringAfter$default(data2, "content:", (String) null, 2, (Object) null), "\"", (String) null, 2, (Object) null), "\\", "")).toString();
            Uri originUri = Uri.parse(string);
            if (numValueOf != null) {
                Intrinsics.checkNotNullExpressionValue(originUri, "originUri");
                int iIntValue = numValueOf.intValue();
                Intrinsics.checkNotNullParameter(originUri, "originUri");
                if (iIntValue != -2 && Intrinsics.areEqual("content", originUri.getScheme()) && TextUtils.isEmpty(originUri.getUserInfo())) {
                    uri = originUri;
                    ILog.DefaultImpls.i$default(oh, "UriUtils", AbstractC0517rj.h(iIntValue, "maybeAddUserId uri change, add userId:"), false, null, false, 0, false, null, 252, null);
                    uriBuild = uri.buildUpon().encodedAuthority(iIntValue + "@" + uri.getEncodedAuthority()).build();
                } else {
                    uri = originUri;
                    ILog.DefaultImpls.i$default(oh, "UriUtils", "maybeAddUserId uri not change, use originUri", false, null, false, 0, false, null, 252, null);
                    uriBuild = uri;
                }
                targetUri = uriBuild;
                ILog.DefaultImpls.i$default(oh, "UriUtils", "maybeAddUserId userId:" + iIntValue + ", resultUri:" + uriBuild + ", originUri:" + uri, false, null, false, 0, false, null, 252, null);
                Intrinsics.checkNotNullExpressionValue(targetUri, "resultUri");
            } else {
                Intrinsics.checkNotNullExpressionValue(originUri, "{\n            originUri\n        }");
                targetUri = originUri;
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(targetUri, "targetUri");
            try {
                context.getContentResolver().takePersistableUriPermission(targetUri, 1);
                ILog.DefaultImpls.i$default(oh, "UriUtils", "takePersistableUserUriPermission success, targetUri:" + targetUri, false, null, false, 0, false, null, 252, null);
                objA = Boolean.TRUE;
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                ILog.DefaultImpls.e$default(Oh.b, "UriUtils", "takePersistableUserUriPermission error, targetUri:" + targetUri + ", errorMsg:" + thA.getMessage(), false, null, false, 0, false, null, 252, null);
            }
            Boolean bool = Boolean.FALSE;
            if (objA instanceof Result.Failure) {
                objA = bool;
            }
            boolean zBooleanValue = ((Boolean) objA).booleanValue();
            ILog.DefaultImpls.i$default(Oh.b, "UriUtils", "takeUriPermissionIfNeed need " + suffixMsg + ", isSucceed:" + zBooleanValue + ", targetUri:" + targetUri + ", src:" + string, false, null, false, 0, false, null, 252, null);
        } else {
            ILog.DefaultImpls.i$default(oh, "UriUtils", com.heytap.log.a.B("takeUriPermissionIfNeed not need, because data does not contain content:, just ignore ", suffixMsg), false, null, false, 0, false, null, 252, null);
        }
        d dVar2 = this.i;
        if (dVar2 != null) {
            ILog.DefaultImpls.i$default(Oh.b, "SeedCardEngine", dVar2.e + ",notifyCardDataWasIntercepted,isWaitingCardData=" + dVar2.m, false, null, false, 0, false, null, 252, null);
            dVar2.c();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(PantanalUIData pantanalUIData) {
        CardViewInfoKt.getLoadEvent(this.c).j(1);
        Unit unit = null;
        if (this.k != null) {
            SeedlingUIData seedlingUIData = pantanalUIData.getSeedlingUIData();
            String str = this.g;
            String str2 = this.h;
            if (seedlingUIData != null) {
                ILog.DefaultImpls.v$default(Oh.b, "SeedlingCard", str2 + " debugSeedlingUiData, panta seedlingUIData:" + seedlingUIData + ", " + str + " onInterceptUIDataAndRenderView", false, null, false, 0, false, null, 252, null);
            } else {
                ILog.DefaultImpls.w$default(Oh.b, "SeedlingCard", com.heytap.log.a.g(str2, ",debugSeedlingUiData,panta seedlingUIData is null ", str), false, null, false, 0, false, null, 252, null);
            }
            boolean allowReceiveUIDataBackground = this.c.getAllowReceiveUIDataBackground();
            AbstractC0212gk.a("panta:sdk:SeedlingCardImpl.handleReceiveUIData#" + allowReceiveUIDataBackground + " " + this.g);
            if (allowReceiveUIDataBackground) {
                f(pantanalUIData);
            } else {
                P5 p5 = P5.b;
                R8 r8 = R8.a;
                kotlinx.coroutines.a.d(p5, Nf.a, new SeedlingCardImpl$onInterceptUIDataAndRenderView$1(this, pantanalUIData, null), 2);
            }
            AbstractC0212gk.b();
            return;
        }
        if (d() == null) {
            ILog.DefaultImpls.w$default(Oh.b, "SeedlingCard", com.heytap.log.a.f(this.h, ",handleDataWithNoInterceptor, context is null"), false, null, false, 0, false, null, 252, null);
            return;
        }
        Oh oh = Oh.b;
        String str3 = this.h;
        String str4 = this.g;
        PantanalUIData pantanalUIData2 = this.n;
        ILog.DefaultImpls.v$default(oh, "SeedlingCard", str3 + ", handleDataWithNoInterceptor: " + str4 + ", data = " + (pantanalUIData2 != null ? pantanalUIData2.getData() : null) + ".", false, null, false, 0, false, null, 252, null);
        CardViewInfoKt.getLoadEvent(this.c).j(2);
        if (this.m == null) {
            ILog.DefaultImpls.i$default(oh, "SeedlingCard", this.h + ",onInterceptUIDataAndRenderView: " + this.g + ", clientCallback is null return,because card not load, cardUIData: " + this.n, false, null, false, 0, false, null, 252, null);
            return;
        }
        d dVar = this.i;
        if (dVar != null) {
            PantanalUIData pantanalUIData3 = this.n;
            byte[] data = pantanalUIData3 != null ? pantanalUIData3.getData() : null;
            Context contextD = d();
            Intrinsics.checkNotNull(contextD);
            dVar.i(data, contextD);
            unit = Unit.a;
        }
        if (unit == null) {
            ILog.DefaultImpls.w$default(oh, "SeedlingCard", com.heytap.log.a.f(this.h, ",handleDataWithNoInterceptor, context is null"), false, null, false, 0, false, null, 252, null);
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final SeedlingCardEngineType getCardEngineType() {
        SeedlingCardEngineType cardEngineType;
        ISeedling iSeedlingE = e("getCardEngineType");
        return (iSeedlingE == null || (cardEngineType = iSeedlingE.getCardEngineType()) == null) ? SeedlingCardEngineType.ENGINE_TYPE_UNKNOWN : cardEngineType;
    }

    @Override // pantanal.app.Card
    public final CardCategory getCardType() {
        return CardCategory.SEEDLING;
    }

    @Override // pantanal.app.SeedlingCard
    public final String getCodeContext() {
        ISeedling iSeedlingE = e("getCodeContext");
        if (iSeedlingE != null) {
            return iSeedlingE.getCodeContext();
        }
        return null;
    }

    @Override // pantanal.app.SeedlingCard
    public final String getCurrentPageId() {
        Function0 function0;
        String currentPageId;
        ISeedling iSeedlingE = e("getCurrentPageId");
        if (iSeedlingE != null && (currentPageId = iSeedlingE.getCurrentPageId()) != null) {
            return currentPageId;
        }
        d dVar = this.i;
        String str = (dVar == null || (function0 = dVar.r) == null) ? null : (String) ((SeedlingEngine$saveSeedlingData$1) function0).invoke();
        return str == null ? "" : str;
    }

    @Override // pantanal.app.Card
    public final Object getCustomConfig(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // pantanal.app.Card
    public final Object getInnerCard() {
        d dVar = this.i;
        if (dVar != null) {
            return dVar.q;
        }
        return null;
    }

    @Override // pantanal.app.SeedlingCard
    public final String getServiceId() {
        String serviceId;
        ISeedling iSeedlingE = e("getServiceId");
        return (iSeedlingE == null || (serviceId = iSeedlingE.getServiceId()) == null) ? this.c.getServiceId() : serviceId;
    }

    @Override // pantanal.app.SeedlingCard
    public final long getTimestamp() {
        ISeedling iSeedlingE = e("getTimestamp");
        return iSeedlingE != null ? iSeedlingE.getTimestamp() : this.c.getTimestamp();
    }

    @Override // pantanal.app.IPantanalService
    public final PantanalUIData getUIData() {
        PantanalUIData pantanalUIData = this.n;
        if (pantanalUIData != null) {
            return pantanalUIData;
        }
        pantanal.internal.datachannel.a aVarC = c();
        if (aVarC == null) {
            return null;
        }
        CardViewInfo cardViewInfo = this.c;
        Intrinsics.checkNotNullParameter(cardViewInfo, "cardViewInfo");
        return (PantanalUIData) aVarC.e.get(pantanal.internal.datachannel.a.a(cardViewInfo));
    }

    @Override // pantanal.app.SeedlingCard
    public final String getUpkVersion() {
        String upkVersion;
        ISeedling iSeedlingE = e("getUpkVersion");
        if (iSeedlingE != null && (upkVersion = iSeedlingE.getUpkVersion()) != null) {
            return upkVersion;
        }
        d dVar = this.i;
        String str = dVar != null ? dVar.s : null;
        return str == null ? "" : str;
    }

    @Override // pantanal.app.IPantanalService
    public final View getView() {
        return this.j;
    }

    @Override // pantanal.app.SeedlingCard
    public final View getViewBySize(int i) {
        ISeedling iSeedlingE = e("getViewBySize");
        if (iSeedlingE != null) {
            return iSeedlingE.getViewBySize(i);
        }
        return null;
    }

    @Override // pantanal.app.SeedlingCard
    public final List getViewListBySize(int i) {
        List<View> viewListBySize;
        ISeedling iSeedlingE = e("getViewListBySize");
        return (iSeedlingE == null || (viewListBySize = iSeedlingE.getViewListBySize(i)) == null) ? EmptyList.b : viewListBySize;
    }

    @Override // pantanal.app.SeedlingCard
    public final Object getViewProperty(View view, String key) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(key, "key");
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", this.h + ",getViewProperty,view = " + view + ", key = " + key, false, null, false, 0, false, null, 252, null);
        d dVar = this.i;
        if (dVar == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(key, "key");
        ISeedling iSeedling = dVar.q;
        if (iSeedling != null) {
            return iSeedling.getViewProperty(view, key);
        }
        return null;
    }

    @Override // pantanal.app.SeedlingCard
    public final Bitmap getViewScreenShot() {
        ISeedling iSeedling;
        d dVar = this.i;
        if (dVar == null || (iSeedling = dVar.q) == null) {
            return null;
        }
        return iSeedling.getViewScreenshot();
    }

    public final CardAction h(CardAction cardAction, String oldAndNewSize) {
        CardAction cardAction2 = new CardAction(cardAction.getAction(), Hc.f(new Pair[0]), cardAction.getShouldForceFetch(), cardAction.getShouldNotify());
        ConcurrentHashMap<String, String> param = cardAction.getParam();
        String str = this.h;
        if (param != null) {
            ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", str + ",packCardAction:origin params:" + param, false, null, false, 0, false, null, 252, null);
            ConcurrentHashMap<String, String> param2 = cardAction2.getParam();
            if (param2 != null) {
                param2.putAll(param);
            }
        }
        CardAction.Companion.getClass();
        Unit unit = null;
        if (Intrinsics.areEqual(cardAction, CardAction.ACTION_UPDATE_DATA) ? true : Intrinsics.areEqual(cardAction, CardAction.ACTION_HOST_CHANGE)) {
            d dVar = this.i;
            if (dVar != null) {
                dVar.h(cardAction2.getParam(), true, false, "");
                unit = Unit.a;
            }
            if (unit == null) {
                ILog.DefaultImpls.w$default(Oh.b, "SeedlingCard", com.heytap.log.a.f(str, ",engine is null,fillActionData failed."), false, null, false, 0, false, null, 252, null);
                return cardAction2;
            }
        } else if (Intrinsics.areEqual(cardAction, CardAction.ACTION_SIZE_CHANGE)) {
            d dVar2 = this.i;
            if (dVar2 != null) {
                ConcurrentHashMap<String, String> param3 = cardAction2.getParam();
                Intrinsics.checkNotNullParameter(oldAndNewSize, "oldAndNewSize");
                dVar2.h(param3, true, true, oldAndNewSize);
                unit = Unit.a;
            }
            if (unit == null) {
                ILog.DefaultImpls.w$default(Oh.b, "SeedlingCard", com.heytap.log.a.f(str, ",engine is null,fillActionData failed."), false, null, false, 0, false, null, 252, null);
                return cardAction2;
            }
        } else {
            d dVar3 = this.i;
            if (dVar3 != null) {
                dVar3.h(cardAction2.getParam(), false, false, "");
                unit = Unit.a;
            }
            if (unit == null) {
                ILog.DefaultImpls.w$default(Oh.b, "SeedlingCard", com.heytap.log.a.f(str, ",engine is null,fillActionData failed."), false, null, false, 0, false, null, 252, null);
            }
        }
        return cardAction2;
    }

    @Override // pantanal.app.IPantanalService
    public final void load(OnLoadCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Oh oh = Oh.b;
        StringBuilder sb = new StringBuilder();
        String str = this.h;
        sb.append(str);
        sb.append(", begin to load card: config = ");
        Configuration configuration = this.d;
        sb.append(configuration);
        ILog.DefaultImpls.v$default(oh, "SeedlingCard", sb.toString(), false, null, false, 0, false, null, 252, null);
        CardViewInfo cardViewInfo = this.c;
        TimeOutLoadCallback timeOutLoadCallbackCreateTimeOutLoadCallback = TimeoutExtKt.createTimeOutLoadCallback(this.g, cardViewInfo.getLoadCardTimeOut() != -1 ? cardViewInfo.getLoadCardTimeOut() : configuration.getLoadTimeout(), callback);
        timeOutLoadCallbackCreateTimeOutLoadCallback.startLoadCountDown();
        if (this.f.get()) {
            ILog.DefaultImpls.w$default(oh, "SeedlingCard", com.heytap.log.a.f(str, ", begin to load but card is release"), false, null, false, 0, false, null, 248, null);
        }
        CardViewInfoKt.getLoadEvent(cardViewInfo).q(VibrateUtils.STRENGTH_OFFSET, 10);
        load(new Bundle(), timeOutLoadCallbackCreateTimeOutLoadCallback);
    }

    @Override // pantanal.app.SeedlingCard
    public final void notifyCanStartAnimation(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        ISeedling iSeedlingE = e("notifyCanStartAnimation");
        if (iSeedlingE != null) {
            iSeedlingE.notifyCanStartAnimation(view, z);
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final void notifyLiteReload() {
        ISeedling iSeedlingE = e("notifyLiteReload");
        if (iSeedlingE != null) {
            iSeedlingE.notifyLiteReload();
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final void notifySizeChange(int i, int i2) {
        String strB = b();
        Oh oh = Oh.b;
        StringBuilder sb = new StringBuilder();
        sb.append(strB);
        sb.append(",notifySizeChange, [oldSize, newSize]:[");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append("],cardTag:");
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", com.heytap.log.a.j(sb, this.g, ","), false, null, false, 0, false, null, 252, null);
        String str = i + "&" + i2;
        pantanal.internal.datachannel.a aVarC = c();
        if (aVarC != null) {
            CardAction.Companion.getClass();
            aVarC.e(h(CardAction.ACTION_SIZE_CHANGE, str), this.c, strB);
        }
    }

    @Override // pantanal.app.ILifecycle
    public final void onCreate() {
        String strB = b();
        Oh oh = Oh.b;
        CardViewInfo cardViewInfo = this.c;
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", strB + ",launch onCreate & onUpdateData,cardTag:" + this.g + " onCreate ctx:" + cardViewInfo.getUTraceCodeContext("SecondTermTraceContext"), false, null, false, 0, false, null, 252, null);
        CardViewInfoKt.getLoadEvent(cardViewInfo).h(300);
        pantanal.internal.datachannel.a aVarC = c();
        if (aVarC != null) {
            CardAction.Companion.getClass();
            aVarC.e(h(CardAction.ACTION_CREATE, ""), cardViewInfo, strB);
        }
        pantanal.internal.datachannel.a aVarC2 = c();
        if (aVarC2 != null) {
            CardAction.Companion.getClass();
            aVarC2.e(h(CardAction.ACTION_UPDATE_DATA, ""), cardViewInfo, strB);
        }
    }

    @Override // pantanal.app.ILifecycle
    public final void onDestroy() {
        CardViewInfo cardViewInfo = this.c;
        CardViewInfoKt.getLoadEvent(cardViewInfo).h(1000);
        String strB = b();
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", strB + ", launch onDestroy,cardTag:" + this.g, false, null, false, 0, false, null, 252, null);
        pantanal.internal.datachannel.a aVarC = c();
        if (aVarC != null) {
            CardAction.Companion.getClass();
            aVarC.e(h(CardAction.ACTION_DESTROY, ""), cardViewInfo, strB);
        }
    }

    @Override // pantanal.app.Card
    public final boolean onDragEnd(boolean z) {
        Oh oh = Oh.b;
        StringBuilder sb = new StringBuilder();
        String str = this.h;
        sb.append(str);
        sb.append(",onDragEnd callReplaceUIDataChannel() ");
        sb.append(this.g);
        sb.append(", needReplaceChannel =");
        sb.append(z);
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", sb.toString(), false, null, false, 0, false, null, 252, null);
        CardViewInfo cardViewInfo = this.c;
        CardViewInfoKt.getLoadEvent(cardViewInfo).a(VibrateUtils.STRENGTH_MIN_EDGE, 20, false);
        if (z) {
            pantanal.internal.datachannel.a aVarC = c();
            if (aVarC != null) {
                aVarC.d(new SeedlingCardImpl$onDragEnd$2(1, this, b.class, "receiveUIData", "receiveUIData(Lpantanal/app/bean/PantanalUIData;)V", 0), cardViewInfo, CardViewInfoKt.getObserveParamsJSONObject(cardViewInfo, str), str);
            }
        } else {
            pantanal.internal.datachannel.a aVarC2 = c();
            if (aVarC2 != null) {
                SeedlingCardImpl$onDragEnd$1 seedlingCardImpl$onDragEnd$1 = new SeedlingCardImpl$onDragEnd$1(1, this, b.class, "receiveUIData", "receiveUIData(Lpantanal/app/bean/PantanalUIData;)V", 0);
                CardViewInfo cardViewInfo2 = this.c;
                aVarC2.b(seedlingCardImpl$onDragEnd$1, cardViewInfo2, CardViewInfoKt.getObserveParamsJSONObject(cardViewInfo2, str), null, this.h);
            }
        }
        return false;
    }

    @Override // pantanal.app.Card
    public final void onDragStart() {
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", this.h + ",onDragStart: " + this.g, false, null, false, 0, false, null, 252, null);
        this.l = true;
    }

    @Override // pantanal.app.ICardLifecycle
    public final void onForceUpdate(ICardLifecycle.LifeCycleValue lifeCycleValue) {
        SeedlingCard.DefaultImpls.onForceUpdate(this, lifeCycleValue);
    }

    @Override // pantanal.app.ILifecycle
    public final void onHide() {
        CardViewInfo cardViewInfo = this.c;
        CardViewInfoKt.getLoadEvent(cardViewInfo).h(700);
        final String strB = b();
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", strB + ", launch onHide, engine=" + this.i + " cardTag:" + this.g + " lastReceiveUIDataTime:" + this.r + " cardViewInfo = " + cardViewInfo, false, null, false, 0, false, null, 252, null);
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: pantanal.app.seedling.SeedlingCardImpl$onHide$doAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                pantanal.internal.datachannel.a aVarC = this.c();
                if (aVarC != null) {
                    b bVar = this;
                    CardAction.Companion.getClass();
                    aVarC.e(bVar.h(CardAction.ACTION_HIDE, ""), this.c, strB);
                }
                d dVar = this.i;
                if (dVar == null) {
                    return null;
                }
                ILog.DefaultImpls.i$default(Oh.b, "SeedCardEngine", dVar.e + "," + dVar.g + ", onInVisible = " + (!dVar.i), false, null, false, 0, false, null, 252, null);
                CardViewInfoKt.getLoadEvent(dVar.a).k(700);
                ISeedling iSeedling = dVar.q;
                if (iSeedling != null && dVar.i) {
                    dVar.i = false;
                    iSeedling.onHide();
                }
                return Unit.a;
            }
        };
        d dVar = this.i;
        if (dVar != null) {
            dVar.j(new Function0<Unit>() { // from class: pantanal.app.seedling.SeedlingCardImpl$onHide$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Unit invoke() {
                    function0.invoke();
                    return Unit.a;
                }
            });
        }
    }

    @Override // pantanal.app.ICardLifecycle
    public final void onHostChange(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        String strB = b();
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", strB + ", onHostChange,cardTag:" + this.g + ",jsonString = " + jsonString.length(), false, null, false, 0, false, null, 252, null);
        CardViewInfo cardViewInfo = this.c;
        cardViewInfo.setInitData(jsonString);
        pantanal.internal.datachannel.a aVarC = c();
        if (aVarC != null) {
            CardAction.Companion.getClass();
            aVarC.e(h(CardAction.ACTION_HOST_CHANGE, ""), cardViewInfo, strB);
        }
    }

    @Override // pantanal.app.Card
    public final void onRenderFailed() {
        SeedlingCard.DefaultImpls.onRenderFailed(this);
    }

    @Override // pantanal.app.ICardLifecycle
    public final void onScrollState(int i) {
        SeedlingCard.DefaultImpls.onScrollState(this, i);
    }

    @Override // pantanal.app.ILifecycle
    public final void onShow() {
        CardViewInfo cardViewInfo = this.c;
        CardViewInfoKt.getLoadEvent(cardViewInfo).h(600);
        final String strB = b();
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", strB + ", launch onShow, engine=" + this.i + " cardTag:" + this.g + " lastReceiveUIDataTime:" + this.r + " cardViewInfo = " + cardViewInfo, false, null, false, 0, false, null, 252, null);
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: pantanal.app.seedling.SeedlingCardImpl$onShow$doAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                Oh oh = Oh.b;
                String str = strB;
                b bVar = this;
                ILog.DefaultImpls.v$default(oh, "SeedlingCard", str + ", launch onShow,do action ,cardTag:" + bVar.g + ",cardViewInfo = " + bVar.c, false, null, false, 0, false, null, 252, null);
                pantanal.internal.datachannel.a aVarC = this.c();
                if (aVarC != null) {
                    b bVar2 = this;
                    CardAction.Companion.getClass();
                    aVarC.e(bVar2.h(CardAction.ACTION_SHOW, ""), this.c, strB);
                }
                d dVar = this.i;
                if (dVar == null) {
                    return null;
                }
                ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar.e + "," + dVar.g + ", onVisible = " + dVar.i + " , iSeedling = " + dVar.q + " seedlingLoadFinished:" + dVar.k + " seedlingDefaultViewLoading:" + dVar.j, false, null, false, 0, false, null, 252, null);
                CardViewInfoKt.getLoadEvent(dVar.a).k(600);
                ISeedling iSeedling = dVar.q;
                if (iSeedling != null && !dVar.i) {
                    dVar.i = true;
                    iSeedling.onShow();
                }
                return Unit.a;
            }
        };
        d dVar = this.i;
        if (dVar != null) {
            dVar.j(new Function0<Unit>() { // from class: pantanal.app.seedling.SeedlingCardImpl$onShow$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Unit invoke() {
                    function0.invoke();
                    return Unit.a;
                }
            });
        }
    }

    @Override // pantanal.app.ICardLifecycle
    public final void onSubscribe() {
        String strB = b();
        CardViewInfo cardViewInfo = this.c;
        CardViewInfoKt.getLoadEvent(cardViewInfo).h(200);
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", strB + ", launch onSubscribe,cardTag:" + this.g, false, null, false, 0, false, null, 252, null);
        pantanal.internal.datachannel.a aVarC = c();
        if (aVarC != null) {
            CardAction.Companion.getClass();
            aVarC.e(h(CardAction.ACTION_SUBSCRIBED, ""), cardViewInfo, strB);
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final void onTrimMemory(int i) {
        ISeedling iSeedlingE = e("onTrimMemory");
        if (iSeedlingE != null) {
            iSeedlingE.onTrimMemory(i);
        }
    }

    @Override // pantanal.app.ICardLifecycle
    public final void onUnsubscribe() {
        CardViewInfo cardViewInfo = this.c;
        CardViewInfoKt.getLoadEvent(cardViewInfo).h(900);
        String strB = b();
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", strB + ", launch onUnsubscribe,cardTag:" + this.g, false, null, false, 0, false, null, 252, null);
        pantanal.internal.datachannel.a aVarC = c();
        if (aVarC != null) {
            CardAction.Companion.getClass();
            aVarC.e(h(CardAction.ACTION_UNSUBSCRIBED, ""), cardViewInfo, strB);
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final void parseDataByEngine(String data, ParseDataByEngineCallback callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ISeedling iSeedlingE = e("parseDataByEngine");
        if (iSeedlingE != null) {
            iSeedlingE.parseDataByEngine(data, callback);
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final boolean performCardClickAction(Map map) {
        ISeedling iSeedlingE = e("performCardClickAction");
        if (iSeedlingE != null) {
            return iSeedlingE.performCardClickAction(map);
        }
        return false;
    }

    @Override // pantanal.app.Card
    public final boolean performMenuItemClickAction(String action, Map map) {
        Intrinsics.checkNotNullParameter(action, "action");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0116 A[PHI: r14
      0x0116: PHI (r14v7 java.util.concurrent.ConcurrentHashMap) = (r14v4 java.util.concurrent.ConcurrentHashMap), (r14v9 java.util.concurrent.ConcurrentHashMap) binds: [B:25:0x0136, B:18:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // pantanal.app.IPantanalService
    public final void release() {
        ConcurrentHashMap concurrentHashMap;
        Unit unit;
        ConcurrentHashMap concurrentHashMap2;
        String str;
        CardViewInfo cardViewInfo = this.c;
        CardViewInfoKt.getLoadEvent(cardViewInfo).q(1100, 1);
        Oh oh = Oh.b;
        StringBuilder sb = new StringBuilder();
        String str2 = this.h;
        sb.append(str2);
        sb.append(", begin to release: ");
        sb.append(this.g);
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", sb.toString(), false, null, false, 0, false, null, 252, null);
        Unit unit2 = null;
        if (cardViewInfo.getCardBlurHandler() == null) {
            ILog.DefaultImpls.i$default(oh, "SeedlingCard", com.heytap.log.a.f(str2, ", notifyHostDestroyBlurView just return because host not set cardBlurHandler."), false, null, false, 0, false, null, 252, null);
        } else {
            View view = this.p;
            if (view == null) {
                ILog.DefaultImpls.i$default(oh, "SeedlingCard", com.heytap.log.a.f(str2, ", notifyHostDestroyBlurView just return because targetView is null."), false, null, false, 0, false, null, 252, null);
            } else {
                ILog.DefaultImpls.i$default(oh, "SeedlingCard", str2 + ", notifyHostDestroyBlurView  begin,blurView = " + view + ".", false, null, false, 0, false, null, 252, null);
                CardBlurHandler cardBlurHandler = cardViewInfo.getCardBlurHandler();
                if (cardBlurHandler != null) {
                    View view2 = this.p;
                    Intrinsics.checkNotNull(view2);
                    cardBlurHandler.onRequestBlur(view2, false, new LinkedHashMap());
                }
                this.p = null;
                cardViewInfo.setCardBlurHandler(null);
            }
        }
        releaseView();
        CardViewInfoKt.getLoadEvent(cardViewInfo).a(1100, 30, false);
        if (this.l) {
            pantanal.internal.datachannel.a aVarC = c();
            if (aVarC != null) {
                str = str2;
                concurrentHashMap = null;
                aVarC.f(new SeedlingCardImpl$destroyUIDataChannel$1(1, this, b.class, "receiveUIData", "receiveUIData(Lpantanal/app/bean/PantanalUIData;)V", 0), cardViewInfo, str);
                unit2 = Unit.a;
            } else {
                str = str2;
                concurrentHashMap = null;
            }
            if (unit2 == null) {
                concurrentHashMap2 = concurrentHashMap;
                ILog.DefaultImpls.w$default(oh, "SeedlingCard", str + ", begin to destroyUIDataChannel,isDragging = " + this.l + ",cardManager is null,", false, null, false, 0, false, null, 252, null);
            } else {
                concurrentHashMap2 = concurrentHashMap;
            }
        } else {
            pantanal.internal.datachannel.a aVarC2 = c();
            if (aVarC2 != null) {
                concurrentHashMap = null;
                aVarC2.c(new SeedlingCardImpl$destroyUIDataChannel$3(1, this, b.class, "receiveUIData", "receiveUIData(Lpantanal/app/bean/PantanalUIData;)V", 0), cardViewInfo, str2);
                unit = Unit.a;
            } else {
                concurrentHashMap = null;
                unit = null;
            }
            if (unit == null) {
                concurrentHashMap2 = concurrentHashMap;
                ILog.DefaultImpls.w$default(oh, "SeedlingCard", str2 + ", begin to destroyUIDataChannel,isDragging = " + this.l + ",cardManager is null,", false, null, false, 0, false, null, 252, null);
            } else {
                concurrentHashMap2 = concurrentHashMap;
            }
        }
        C0730z8 c0730z8 = com.pantanal.fundation.internal.track.a.f;
        M5 m5 = (M5) c0730z8.i().c().remove(cardViewInfo.getType() + "&" + cardViewInfo.getCardId() + "&" + cardViewInfo.getHostId());
        if (m5 != null) {
            m5.l.set(true);
            Context context = c0730z8.i().b;
            if (context != null) {
                m5.n(context);
            }
            m5.c.clear();
            m5.k.clear();
            m5.d();
            m5.d();
            m5.b = concurrentHashMap2;
        }
    }

    @Override // pantanal.app.Card
    public final void releaseView() {
        Unit unit;
        CardViewInfoKt.getLoadEvent(this.c).q(1100, 2);
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", com.heytap.log.a.g(this.h, ", releaseView: ", this.g), false, null, false, 0, false, null, 252, null);
        d dVar = this.i;
        if (dVar != null) {
            CardViewInfoKt.getLoadEvent(dVar.a).a(1100, 21, false);
            ILog.DefaultImpls.i$default(oh, "SeedCardEngine", dVar.e + ",releaseView: seedling = " + dVar.q + "  " + dVar.g, false, null, false, 0, false, null, 252, null);
            dVar.l = true;
            ISeedling iSeedling = dVar.q;
            if (iSeedling != null) {
                iSeedling.destroy();
            }
            dVar.q = null;
            dVar.k = false;
            dVar.j = false;
            ((Handler) dVar.o.getValue()).removeCallbacks((Runnable) dVar.p.getValue());
            dVar.e();
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ILog.DefaultImpls.e$default(oh, "SeedlingCard", com.heytap.log.a.f(this.h, ", releaseView: engine is null"), false, null, false, 0, false, null, 252, null);
        }
        this.i = null;
        this.n = null;
        this.j = null;
        this.b = null;
        this.f.set(true);
        this.m = null;
        this.k = null;
    }

    @Override // pantanal.app.SeedlingCard
    public final void setAODStatus(boolean z) {
        ISeedling iSeedlingE = e("setAODStatus");
        if (iSeedlingE != null) {
            iSeedlingE.setAODStatus(z);
        }
    }

    @Override // pantanal.app.Card
    public final void setAllowCardRefreshable(boolean z) {
        ISeedling iSeedlingE = e("setAllowCardRefreshable");
        AbstractC0212gk.a("panta:sdk:SeedlingCardImpl.setAllowCardRefreshable#" + z + " " + this.g + " engine is null：" + (iSeedlingE == null));
        if (iSeedlingE != null) {
            iSeedlingE.setAllowCardRefreshable(z);
        }
        AbstractC0212gk.b();
    }

    @Override // pantanal.app.SeedlingCard
    public final void setDynamicConfiguration(View view, Bundle configurations) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(configurations, "configurations");
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", this.h + ",setDynamicConfiguration,view = " + view + ",bundle=" + this.d, false, null, false, 0, false, null, 252, null);
        d dVar = this.i;
        if (dVar != null) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(configurations, "configurations");
            ISeedling iSeedling = dVar.q;
            if (iSeedling != null) {
                iSeedling.setDynamicConfiguration(view, configurations);
            }
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final void setMaxHeight(int i) {
        ISeedling iSeedlingE = e("setMaxHeight");
        if (iSeedlingE != null) {
            iSeedlingE.setMaxHeight(i);
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final void setMaxWidth(int i) {
        ISeedling iSeedlingE = e("setMaxWidth");
        if (iSeedlingE != null) {
            iSeedlingE.setMaxWidth(i);
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final void setScreenLocked(boolean z) {
        ISeedling iSeedlingE = e("setScreenLocked");
        if (iSeedlingE != null) {
            iSeedlingE.setScreenLocked(z);
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final void setSecondaryScreenCapsuleDarkMode(boolean z, boolean z2, int i) {
        ISeedling iSeedlingE = e("setSecondaryScreenCapsuleDarkMode");
        if (iSeedlingE != null) {
            iSeedlingE.setSecondaryScreenCapsuleDarkMode(z, z2, i);
        }
    }

    @Override // pantanal.app.IPantanalService
    public final void setUIDataInterceptor(UIDataInterceptor cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.k = cb;
    }

    @Override // pantanal.app.SeedlingCard
    public final void setViewStatusListener(View view, IViewStatusListener iViewStatusListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", this.h + ",setViewStatusListener,view = " + view, false, null, false, 0, false, null, 252, null);
        d dVar = this.i;
        if (dVar != null) {
            Intrinsics.checkNotNullParameter(view, "view");
            ISeedling iSeedling = dVar.q;
            if (iSeedling != null) {
                iSeedling.setViewStatusListener(view, iViewStatusListener);
            }
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final void setWidgetColor(int i, boolean z) {
        ISeedling iSeedlingE = e("setWidgetColor");
        if (iSeedlingE != null) {
            iSeedlingE.setWidgetColor(i, z);
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final void setMaxHeight(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        ISeedling iSeedlingE = e("setMaxHeightWithView");
        if (iSeedlingE != null) {
            iSeedlingE.setMaxHeight(view, i);
        }
    }

    @Override // pantanal.app.SeedlingCard
    public final void setMaxWidth(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        ISeedling iSeedlingE = e("setMaxWidthWithView");
        if (iSeedlingE != null) {
            iSeedlingE.setMaxWidth(view, i);
        }
    }

    @Override // pantanal.app.ILifecycle
    public final void onShow(Bundle showData) {
        Intrinsics.checkNotNullParameter(showData, "showData");
        ILog.DefaultImpls.i$default(Oh.b, "SeedlingCard", this.h + ",onShow handle showData = " + showData, false, null, false, 0, false, null, 252, null);
        onShow();
    }

    /* JADX WARN: Type inference failed for: r5v23, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // pantanal.app.IPantanalService
    public final void load(Bundle bundle, OnLoadCallback callback) {
        boolean z;
        Unit unit;
        PantanalUIData uIData;
        EngineType engineType;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Oh oh = Oh.b;
        String str = " " + this.h + ", begin to load view,cardViewInfo = " + this.c + "， bundle:";
        String string = bundle.toString();
        Intrinsics.checkNotNullExpressionValue(string, "bundle.toString()");
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", str, false, string, false, 0, false, null, 244, null);
        CardViewInfoKt.getLoadEvent(this.c).q(VibrateUtils.STRENGTH_OFFSET, 11);
        Context app = d();
        byte[] bArr = null;
        if (app != null) {
            CardViewInfoKt.getLoadEvent(this.c).a(VibrateUtils.STRENGTH_OFFSET, 20, false);
            Rh rh = a.a;
            Entrance entrance = this.c.getEntrance();
            ILaunchInterceptor launcherInterceptor = this.d.getLauncherInterceptor();
            Vk seedingConfiguration = this.d.getSeedingConfiguration();
            SeedingEngineType seedingEngineType = seedingConfiguration != null ? seedingConfiguration.a : null;
            Configuration configuration = this.d;
            Intrinsics.checkNotNullParameter(app, "app");
            Intrinsics.checkNotNullParameter(entrance, "entrance");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            SeedingEngineType seedingEngineType2 = seedingEngineType;
            Context context = app;
            ILog.DefaultImpls.v$default(oh, "SeedCardClient", "begin init,entrance = " + entrance + ",engineType = " + seedingEngineType, true, null, false, 0, false, null, 248, null);
            if (a.b().a) {
                ILog.DefaultImpls.w$default(oh, "SeedCardClient", "init,seedlingStatusMonitor.setup == true,return .", false, null, false, 0, false, null, 252, null);
                z = true;
            } else {
                AbstractC0212gk.a("panta:sdk:SeedlingCardClient.init");
                a.b().a = true;
                ILog.DefaultImpls.w$default(oh, "SeedCardClient", "begin init ,mark seedlingStatusMonitor.setup = true,next step is initSeedlingSdkAsync", false, null, false, 0, false, null, 252, null);
                a.e = entrance;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                a.d = context;
                a.i = configuration;
                ?? r5 = a.k;
                ((S9) r5.getValue()).a = launcherInterceptor;
                ((S9) r5.getValue()).b = configuration.getEnableV2Callback();
                if (seedingEngineType2 != null) {
                    Intrinsics.checkNotNullParameter(seedingEngineType2, "<this>");
                    if (seedingEngineType2 == SeedingEngineType.Standard) {
                        engineType = EngineType.STANDARD;
                    } else {
                        engineType = EngineType.LITE;
                    }
                } else {
                    engineType = null;
                }
                EngineType engineType2 = engineType;
                ILog.DefaultImpls.v$default(oh, "SeedCardClient", "begin initSeedlingSdkAsync,engine Type = " + engineType, false, null, false, 0, false, null, 252, null);
                a.b().getClass();
                if (a.b().b) {
                    ILog.DefaultImpls.w$default(oh, "SeedCardClient", "initSeedlingSdkAsync,engine Type = " + engineType2 + ",already inited.", false, null, false, 0, false, null, 252, null);
                } else {
                    if (a.d == null) {
                        ILog.DefaultImpls.e$default(oh, "SeedCardClient", "initSeedlingSdkAsync failed,because context is null.", false, null, false, 0, false, null, 252, null);
                    } else {
                        a.b().b = true;
                        SeedlingInitConfig seedlingInitConfigA = Rk.a(configuration);
                        z = true;
                        ILog.DefaultImpls.i$default(oh, "SeedCardClient", "begin initSeedlingSdkAsync,mark seedlingStatusMonitor.hasInit = true,seedlingConfig = " + seedlingInitConfigA + " ", false, null, false, 0, false, null, 252, null);
                        WeakReference weakReference = a.c;
                        IUserContext iUserContext = weakReference != null ? (IUserContext) weakReference.get() : null;
                        if (iUserContext != null) {
                            ILog.DefaultImpls.d$default(oh, "SeedCardClient", "initSeedlingSdkAsync,init SeedlingSdk with userContext", false, null, false, 0, false, null, 252, null);
                            SeedlingSdk.INSTANCE.init(iUserContext, seedlingInitConfigA, a.l);
                        } else {
                            Context context2 = a.d;
                            if (context2 != null) {
                                ILog.DefaultImpls.d$default(oh, "SeedCardClient", "initSeedlingSdkAsync,init SeedlingSdk with common context", false, null, false, 0, false, null, 252, null);
                                SeedlingSdk.INSTANCE.init(context2, seedlingInitConfigA, a.l);
                            }
                        }
                    }
                    AbstractC0212gk.b();
                }
                z = true;
                AbstractC0212gk.b();
            }
            unit = Unit.a;
        } else {
            z = true;
            unit = null;
        }
        if (unit == null) {
            ILog.DefaultImpls.w$default(oh, "SeedlingCard", com.heytap.log.a.f(this.h, ", begin to load view, context is null"), false, null, false, 0, false, null, 252, null);
        }
        if (this.n != null && this.m == null) {
            uIData = this.n;
        } else {
            String string2 = bundle.getString(CardKt.KEY_UIDATA);
            if (string2 == null || (uIData = (PantanalUIData) com.pantanal.fundation.internal.json.a.a(PantanalUIData.class, string2)) == null) {
                uIData = getUIData();
            }
        }
        this.m = callback;
        String string3 = bundle.getString(CardKt.KEY_SEEDLING_INIT_DATA);
        if (string3 != null && string3.length() > 0) {
            this.c.setInitData(string3);
        }
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", this.h + ",renderEngineView,obtainView: " + this.g + ", cardEngine: " + this.i + ", data is null : " + (uIData == null ? z : false), false, null, false, 0, false, null, 252, null);
        this.n = uIData;
        if (d() == null) {
            ILog.DefaultImpls.w$default(oh, "SeedlingCard", com.heytap.log.a.f(this.h, ",onInterceptUIDataAndRenderView return, context is null."), false, null, false, 0, false, null, 252, null);
            return;
        }
        if (this.i == null) {
            ILog.DefaultImpls.w$default(oh, "SeedlingCard", com.heytap.log.a.f(this.h, ",onInterceptUIDataAndRenderView,renderEngineView failed,seedlingEngine is null!"), false, null, false, 0, false, null, 252, null);
            return;
        }
        PantanalUIData pantanalUIData = this.n;
        byte[] data = pantanalUIData != null ? pantanalUIData.getData() : null;
        if (data == null) {
            CardViewInfo cardViewInfo = this.c;
            if (cardViewInfo.isLocalCard() && Intrinsics.areEqual(cardViewInfo.getServiceId(), "53687106002")) {
                SharedPreferences sharedPreferences = (SharedPreferences) this.t.getValue();
                String string4 = sharedPreferences != null ? sharedPreferences.getString("53687106002", "") : null;
                if (string4 != null) {
                    byte[] bytes = string4.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    bArr = bytes;
                }
                ILog.DefaultImpls.i$default(oh, "SeedlingCard", com.heytap.log.a.f(this.h, ",renderEngineView,isNeedUseLocalUIData == true"), false, string4 == null ? "" : string4, false, 0, false, null, 244, null);
                data = bArr;
            }
        }
        d dVar = this.i;
        if (dVar != null) {
            Context contextD = d();
            Intrinsics.checkNotNull(contextD);
            dVar.i(data, contextD);
        }
    }
}
