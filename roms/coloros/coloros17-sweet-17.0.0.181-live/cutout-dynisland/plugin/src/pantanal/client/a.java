package pantanal.client;

import android.content.Context;
import com.oplus.channel.server.IUserContext;
import com.oplus.channel.server.ServerChannel;
import com.oplus.channel.server.utils.LogUtil;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.seedling.sdk.cardservice.CardServiceEntranceHelper;
import com.oplus.seedling.sdk.manager.ISeedlingManager;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.C0659wl;
import com.oplus.systemui.plugins.r8.C0687xl;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.I5;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.M5;
import com.oplus.systemui.plugins.r8.M7;
import com.oplus.systemui.plugins.r8.Nh;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Ph;
import com.oplus.systemui.plugins.r8.Qh;
import com.oplus.systemui.plugins.r8.Sh;
import com.oplus.systemui.plugins.r8.Th;
import com.oplus.systemui.plugins.r8.Vh;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.SuperChannelProxyManager;
import pantanal.app.app_card.engine.AppDragonFlyCardSmartEngineChecker;
import pantanal.app.app_card.engine.SmartEngineChecker;
import pantanal.app.bean.CardCategory;
import pantanal.app.bean.Configuration;
import pantanal.app.bean.Entrance;
import pantanal.app.bean.Mode;
import pantanal.app.groupcard.GroupCardManager;
import pantanal.app.instant.engine.InstantAppCardClient;
import pantanal.content.c;
import pantanal.decision.IServiceDecision;
import pantanal.internal.datachannel.ServiceManagerProxy;
import pantanal.internal.datachannel.b;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public volatile GroupCardManager a;
    public Context b;
    public IUserContext c;
    public Configuration d;
    public ServiceManagerProxy e;
    public final C0659wl f;
    public final AtomicBoolean g;
    public volatile boolean h;
    public Nh i;

    public a() {
        Oh oh = Oh.b;
        Oh.h = "1.3.180";
        Oh.i = "98117b2";
        Oh.d.getLogConfig().resetLogMsgSuffix(Oh.a());
        this.d = new Configuration(new Configuration.Builder());
        this.f = new C0659wl();
        this.g = new AtomicBoolean(false);
        kotlin.a.b(new Function0<C0730z8>() { // from class: pantanal.client.PantanalClient$cardEngineVersionGetter$2
            @Override // kotlin.jvm.functions.Function0
            public final C0730z8 invoke() {
                return new C0730z8(14);
            }
        });
    }

    public static void b(Context context, Configuration configuration) {
        AbstractC0212gk.a("panta:sdk:PantanalClient.checkAndInitInstantSdk#" + configuration.getShouldPreInitSeedlingPlugin());
        if (configuration.getShouldPreInitInstantSdk() && configuration.getSupportedCardCategory().contains(CardCategory.INSTANT)) {
            InstantAppCardClient.INSTANCE.initAsync(context, configuration, new Sh(), (Function0) null);
        } else {
            ILog.DefaultImpls.i$default(Oh.b, "PantanalClient", "checkAndInitInstantSdk shouldPreInitInstantSdk:" + configuration.getShouldPreInitInstantSdk() + " supportedCardCategory is " + configuration.getSupportedCardCategory() + ",do not init instant sdk in advance.", false, null, false, 0, false, null, 252, null);
        }
        AbstractC0212gk.b();
    }

    public static void h(Context context, Configuration configuration) {
        String strE = Vh.e(configuration.getEntrance().toString());
        String strE2 = Vh.e(configuration.getSupportedCardCategory().toString());
        Pair pair = new Pair(StatisticsTrackUtil.KEY_ENTRANCE, strE);
        Pair pair2 = new Pair(StatisticsTrackUtil.KEY_ENTRANCE_PKG_NAME, context.getPackageName());
        Oh oh = Oh.b;
        StatisticsTrackUtil.uploadTechTrack$default(context, StatisticsTrackUtil.EVENT_ID_PANTANAL_SDK_INIT_INFO, kotlin.collections.a.J(pair, pair2, new Pair(StatisticsTrackUtil.KEY_PANTA_SDK_HASH, Vh.e(Oh.a())), new Pair(StatisticsTrackUtil.KEY_LOAD_TIME_OUT, String.valueOf(configuration.getLoadTimeout())), new Pair(StatisticsTrackUtil.KEY_SUPPORTED_CARD_CATEGORY, strE2), new Pair(StatisticsTrackUtil.KEY_SHOULD_NOTIFY_CARD_SERVICE_TO_INIT, String.valueOf(configuration.getShouldNotifyCardServiceToInit()))), null, 8, null);
    }

    public final void a(boolean z) {
        if (this.d.getEntrance() != Entrance.LAUNCHER) {
            ILog.DefaultImpls.i$default(Oh.b, "PantanalClient", "checkAndInitGroupCard return ,entrance is not right,entrance = " + this.d.getEntrance() + "!", false, null, false, 0, false, null, 252, null);
            return;
        }
        Context context = null;
        if (z && !Intrinsics.areEqual(this.d.getSupportUseServiceDecisionFromPlugin(), Boolean.TRUE)) {
            ILog.DefaultImpls.i$default(Oh.b, "PantanalClient", "checkAndInitGroupCard begin to init groupCard,cause by pantaSdk init", false, null, false, 0, false, null, 252, null);
            Context context2 = this.b;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initContext");
            } else {
                context = context2;
            }
            d(context, "panta sdk init");
            return;
        }
        if (!z && Intrinsics.areEqual(this.d.getSupportUseServiceDecisionFromPlugin(), Boolean.TRUE)) {
            ILog.DefaultImpls.i$default(Oh.b, "PantanalClient", "checkAndInitGroupCard begin to init groupCard,cause by seedling plugin onSuccess", false, null, false, 0, false, null, 252, null);
            Context context3 = this.b;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initContext");
            } else {
                context = context3;
            }
            d(context, "seedling plugin onSuccess");
            return;
        }
        ILog.DefaultImpls.w$default(Oh.b, "PantanalClient", "checkAndInitGroupCard do nothing,isFromSdkInit =" + z + ",supportUseServiceDecisionFromPlugin = " + this.d.getSupportUseServiceDecisionFromPlugin() + " ", false, null, false, 0, false, null, 252, null);
    }

    public final void c() {
        Object objA;
        Object obj;
        Object objA2;
        if (!this.g.compareAndSet(true, false)) {
            ILog.DefaultImpls.i$default(Oh.b, "PantanalClient", "destroy fail, because has not inited, just ignore", false, null, false, 0, false, null, 252, null);
            return;
        }
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, "PantanalClient", "destroy begin entrance = " + this.d.getEntrance(), false, null, false, 0, false, null, 252, null);
        Nh contextProxy = null;
        if (this.d.getShouldNotifyCardServiceToInit()) {
            Context context = this.b;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initContext");
                context = null;
            }
            String strC = Vh.c(context, this.d.getEntrance().getProviderAuthority());
            Context context2 = this.b;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initContext");
                context2 = null;
            }
            CardServiceEntranceHelper.requestDoReleaseInCardService(context2, strC);
        } else {
            ILog.DefaultImpls.w$default(oh, "PantanalClient", "requestToCardServiceDoRelease,shouldNotifyCardServiceToInit is false,no need release.", false, null, false, 0, false, null, 252, null);
        }
        g();
        this.h = false;
        pantanal.app.seedling.a.a = null;
        if (this.d.getMode() != Mode.RENDER) {
            b bVarA = b.j.a(this.d.getEntrance());
            ILog.DefaultImpls.i$default(oh, "ClientProxyManager", com.heytap.log.a.h("destroyServiceChannel begin,clientName = ", bVarA.a.getClientName(), ",authority = ", bVarA.a.getProviderAuthority()), false, null, false, 0, false, null, 252, null);
            Object obj2 = bVarA.e;
            synchronized (obj2) {
                try {
                    bVarA.b();
                    SuperChannelProxyManager.INSTANCE.destroyAllClientProxy();
                    Nh nh = bVarA.h;
                    String strC2 = Vh.c(nh != null ? nh.b : null, bVarA.a.getProviderAuthority());
                    ServerChannel serverChannel = ServerChannel.INSTANCE;
                    boolean zDestroyBusinessServer = serverChannel.destroyBusinessServer(strC2);
                    serverChannel.destroyServer();
                    bVarA.g = null;
                    bVarA.f.set(false);
                    bVarA.h = null;
                    b.l = null;
                    try {
                        obj = obj2;
                        try {
                            ILog.DefaultImpls.i$default(oh, "ClientProxyManager", "destroyServiceChannel ,destroyBizServerResult = " + zDestroyBusinessServer, false, null, false, 0, false, null, 252, null);
                            objA2 = Unit.a;
                        } catch (Throwable th) {
                            th = th;
                            objA2 = kotlin.b.a(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj = obj2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = obj2;
                }
                Throwable thA = Result.a(objA2);
                if (thA != null) {
                    ILog.DefaultImpls.w$default(Oh.b, "ClientProxyManager", "destroyServiceChannel fail,msg = " + thA.getMessage(), false, null, false, 0, false, null, 252, null);
                }
            }
        } else {
            ILog.DefaultImpls.i$default(oh, "PantanalClient", "destroy not need destroyServerChannel, because mode is RENDER", false, null, false, 0, false, null, 252, null);
        }
        Oh oh2 = Oh.b;
        this.g.set(false);
        com.pantanal.fundation.internal.track.a aVarI = com.pantanal.fundation.internal.track.a.f.i();
        int entranceType = this.d.getEntrance().getEntranceType();
        ConcurrentHashMap concurrentHashMapC = aVarI.c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : concurrentHashMapC.entrySet()) {
            if (((M5) entry.getValue()).i == entranceType) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            M5 m5 = (M5) entry2.getValue();
            m5.d();
            m5.b = null;
            aVarI.c().remove(entry2.getKey());
        }
        I5 i5 = (I5) ((ConcurrentHashMap) aVarI.d.getValue()).remove(Integer.valueOf(entranceType));
        if (i5 != null) {
            i5.d();
            i5.b = null;
        }
        C0687xl c0687xl = (C0687xl) ((ConcurrentHashMap) aVarI.e.getValue()).remove(Integer.valueOf(entranceType));
        if (c0687xl != null) {
            c0687xl.d();
            c0687xl.b = null;
        }
        GroupCardManager groupCardManager = this.a;
        if (groupCardManager != null) {
            Context context3 = this.b;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("initContext");
                context3 = null;
            }
            groupCardManager.destroy(context3);
        }
        Context context4 = this.b;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initContext");
            context4 = null;
        }
        LogUtil.unRegisterDebugContentObserver(context4);
        ConcurrentHashMap concurrentHashMap = pantanal.content.b.a;
        Entrance entrance = this.d.getEntrance();
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        M7 m7 = (M7) pantanal.content.b.a.remove(entrance);
        if (m7 != null) {
            pantanal.content.a aVar = (pantanal.content.a) ((c) m7).d.getValue();
            aVar.getClass();
            ILog.DefaultImpls.i$default(Oh.b, "CardConfigDirectClient", "destroy entrance=" + aVar.a, false, null, false, 0, false, null, 252, null);
            ((ConcurrentHashMap) aVar.b.getValue()).clear();
        }
        InterfaceC0206ge interfaceC0206ge = com.pantanal.fundation.internal.userunlock.a.a;
        Nh nh2 = this.i;
        if (nh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextProxy");
        } else {
            contextProxy = nh2;
        }
        Intrinsics.checkNotNullParameter(contextProxy, "contextProxy");
        ILog.DefaultImpls.i$default(Oh.b, "UserUnlockManager", "Start release, unregister receiver", false, null, false, 0, false, null, 252, null);
        try {
            ((CopyOnWriteArrayList) com.pantanal.fundation.internal.userunlock.a.a.getValue()).clear();
            contextProxy.b(com.pantanal.fundation.internal.userunlock.a.b);
            objA = Unit.a;
        } catch (Throwable th4) {
            objA = kotlin.b.a(th4);
        }
        Throwable thA2 = Result.a(objA);
        if (thA2 != null) {
            ILog.DefaultImpls.e$default(Oh.b, "UserUnlockManager", com.heytap.log.a.B("release error, msg:", thA2.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }

    public final void d(Context context, String str) {
        AbstractC0212gk.a("panta:sdk:PantanalClient.initGroupCard");
        if (this.a == null) {
            this.a = GroupCardManager.Companion.getInstance();
        }
        ILog.DefaultImpls.i$default(Oh.b, "PantanalClient", "initGroupCard begin,from = " + str + ",groupCardManager= " + this.a, false, null, false, 0, false, null, 252, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("hostId", Integer.valueOf(this.d.getEntrance().getHost()));
        linkedHashMap.put("entranceType", Integer.valueOf(this.d.getEntrance().getEntranceType()));
        GroupCardManager groupCardManager = this.a;
        if (groupCardManager != null) {
            groupCardManager.init(context, new Th(), new Ph(), new Qh(), linkedHashMap);
        }
        AbstractC0212gk.b();
    }

    public final ISeedlingManager e() {
        if (!this.g.get()) {
            ILog.DefaultImpls.w$default(Oh.b, "PantanalClient", "getSeedlingManager failed, should init first.", false, null, false, 0, false, null, 252, null);
            return null;
        }
        try {
            ISeedlingManager iSeedlingManagerGainSeedlingManager = SeedlingSdk.INSTANCE.gainSeedlingManager(this.d.getEntrance().getEntranceType());
            if (iSeedlingManagerGainSeedlingManager != null) {
                return iSeedlingManagerGainSeedlingManager;
            }
            ILog.DefaultImpls.w$default(Oh.b, "PantanalClient", "getSeedlingManager failed,entrance = " + this.d.getEntrance(), false, null, false, 0, false, null, 252, null);
            return null;
        } catch (Throwable th) {
            Throwable thA = Result.a(kotlin.b.a(th));
            if (thA != null) {
                ILog.DefaultImpls.w$default(Oh.b, "PantanalClient", com.heytap.log.a.B("getSeedlingManager failed: ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
            }
            return null;
        }
    }

    public final IServiceDecision f(Entrance entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Context context = this.b;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initContext");
            context = null;
        }
        Configuration configuration = this.d;
        this.f.getClass();
        return C0659wl.a(context, entrance, configuration, this);
    }

    public final void g() {
        Object objA;
        ILog.DefaultImpls.i$default(Oh.b, "PantanalClient", "begin engine release.", false, null, false, 0, false, null, 252, null);
        try {
            if (this.d.getSupportedCardCategory().contains(CardCategory.APP)) {
                SmartEngineChecker.INSTANCE.release();
            }
            if (this.d.getSupportedCardCategory().contains(CardCategory.APP_DRAGONFLY)) {
                AppDragonFlyCardSmartEngineChecker.INSTANCE.release();
            }
            if (this.d.getSupportedCardCategory().contains(CardCategory.INSTANT)) {
                InstantAppCardClient.INSTANCE.destroy();
            }
            if (this.d.getSupportedCardCategory().contains(CardCategory.SEEDLING)) {
                pantanal.app.seedling.a.c();
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.w$default(Oh.b, "PantanalClient", com.heytap.log.a.B("releaseEngine failed: ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }
}
