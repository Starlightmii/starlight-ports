package com.oplus.systemui.livealert.seedling.origin;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Looper;
import android.os.UserManager;
import com.oplus.channel.server.IServerBusiness;
import com.oplus.channel.server.IUserContext;
import com.oplus.channel.server.ServerChannel;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.pantanal.log.printer.EncryptConfig;
import com.oplus.pantanal.log.printer.EncryptType;
import com.oplus.seedling.sdk.SeedlingInitConfig;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.seedling.sdk.cardservice.CardServiceEntranceHelper;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.AbstractC0264ih;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nh;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Rh;
import com.oplus.systemui.plugins.r8.Rk;
import com.oplus.systemui.plugins.r8.Vh;
import com.oplus.systemui.plugins.r8.Vk;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.utrace.sdk.ULog;
import com.oplus.utrace.sdk.UTraceApp;
import com.pantanal.fundation.internal.log.LogcatPrinter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.CardCategory;
import pantanal.app.bean.Configuration;
import pantanal.app.bean.Entrance;
import pantanal.app.bean.Mode;
import pantanal.app.bean.PantaCardEngineType;
import pantanal.app.seedling.SeedingEngineType;
import pantanal.internal.datachannel.ServiceManagerProxy;

/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC0022h {
    public static final Object k = kotlin.a.a(LazyThreadSafetyMode.b, new com.oplus.systemui.livealert.classic.common.a(4));
    public volatile CopyOnWriteArraySet a = new CopyOnWriteArraySet();
    public int b;
    public Context c;
    public final boolean d;
    public final B e;
    public final x f;
    public A g;
    public y h;
    public pantanal.client.a i;
    public boolean j;

    public C() {
        new CopyOnWriteArraySet();
        this.d = !((Boolean) com.oplus.systemui.plugins.common.config.a.e.getValue()).booleanValue();
        this.e = new B(Looper.getMainLooper());
        this.f = new x(0, this);
        this.j = true;
    }

    public final pantanal.client.a a() {
        if (this.i == null) {
            synchronized (this) {
                try {
                    if (this.i == null) {
                        pantanal.client.a aVar = new pantanal.client.a();
                        this.i = aVar;
                        com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", "create client " + aVar);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        pantanal.client.a aVar2 = this.i;
        Intrinsics.checkNotNull(aVar2);
        return aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0865  */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    public final void b(boolean z, IUserContext userContext, Context context) {
        Object objA;
        Object objA2;
        Nh contextProxy;
        Object objA3;
        Nh contextProxy2;
        IServerBusiness iServerBusinessCreateBusinessServer;
        int i;
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        this.c = context;
        y yVar = this.h;
        if (yVar == null || yVar.b) {
            this.h = new y(this, userContext);
        }
        y yVar2 = this.h;
        boolean z2 = (yVar2 == null || (i = yVar2.c) == 1 || i == 0) ? false : true;
        com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", hashCode() + " init force: " + z + ", isUnInit: " + z2 + ", userContext: " + userContext.hashCode() + ", userId: " + userContext.getUserId());
        if (z || z2) {
            y yVar3 = this.h;
            if (yVar3 != null) {
                yVar3.c = 0;
                com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", "init SeedlingSdkInitCallback. userId: " + yVar3.a.getUserId());
            }
            this.e.removeCallbacks(this.f);
            Configuration.Builder builderSeedlingConfiguration = new Configuration.Builder().seedlingConfiguration(new Vk(SeedingEngineType.Lite));
            CardCategory cardCategory = CardCategory.SEEDLING;
            Configuration.Builder builderSupportedCardCategory = builderSeedlingConfiguration.supportedCardCategory(AbstractC0324kl.B(cardCategory));
            Entrance entrance = Entrance.STATUS_BAR;
            Configuration.Builder builderIsSupportAddParamsToIntent = builderSupportedCardCategory.entrance(entrance.getEntranceType()).supportEntranceList(H6.S(entrance, Entrance.AOD, Entrance.NOTIFICATION)).shouldPreInitSeedlingPlugin(this.d).shouldParseSeedlingUIData(true).isSupportChildThread(true).isSupportAddParamsToIntent(true);
            if (context != null) {
                builderIsSupportAddParamsToIntent.deltaOfLCAParentClassLoader(2);
                ClassLoader classLoader = context.getClassLoader();
                Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
                builderIsSupportAddParamsToIntent.hostClassLoader(classLoader);
            }
            if (!this.j) {
                com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", this + " not alive");
                return;
            }
            y initCallBack = this.h;
            if (initCallBack != null) {
                pantanal.client.a aVarA = a();
                IUserContext userContext2 = initCallBack.a;
                Configuration configuration = builderIsSupportAddParamsToIntent.build();
                aVarA.getClass();
                Intrinsics.checkNotNullParameter(userContext2, "userContext");
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(initCallBack, "initCallBack");
                Oh oh = Oh.b;
                ILog.DefaultImpls.i$default(oh, "PantanalClient", "init with callback use userContext = " + userContext2 + ", cfg = " + configuration, false, null, false, 0, false, null, 252, null);
                aVarA.c = userContext2;
                Context context2 = userContext2.getContext();
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(initCallBack, "initCallBack");
                AbstractC0212gk.a("panta:sdk:PantanalClient.init#cb");
                ILog.DefaultImpls.i$default(oh, "PantanalClient", "init with callback. cfg = " + configuration, false, null, false, 0, false, null, 252, null);
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(initCallBack, "initCallBack");
                AbstractC0212gk.a("panta:sdk:PantanalClient.init resContext#cb");
                ILog.DefaultImpls.i$default(oh, "PantanalClient", "init resContext with callback. cfg = " + configuration, false, null, false, 0, false, null, 252, null);
                aVarA.getClass();
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                if (aVarA.g.compareAndSet(false, true)) {
                    AbstractC0212gk.a("panta:sdk:PantanalClient.init");
                    Oh oh2 = Oh.b;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    ULog.i("PantaCard", "PantaLog begin to init ");
                    try {
                        Oh.g = (String) Vh.b(context2, "com.oplus.pantanal.ums", "APP_BUILD_TYPE", "");
                        objA = Integer.valueOf(ULog.i("PantaCard", "initUmsDebugType umsBuildType:" + Oh.g));
                    } catch (Throwable th) {
                        objA = kotlin.b.a(th);
                    }
                    Throwable thA = Result.a(objA);
                    if (thA != null) {
                        ULog.e("PantaCard", "initUmsDebugType error", thA);
                    }
                    Oh oh3 = Oh.b;
                    EncryptType encryptType = Intrinsics.areEqual("release", Oh.g) ? EncryptType.BASE64 : EncryptType.NONE;
                    LogcatPrinter logcatPrinter = Oh.d;
                    logcatPrinter.getLogConfig().resetMsgEncryptType(encryptType);
                    ULog.i("PantaCard", "resetMsgEncryptType to " + encryptType);
                    EncryptConfig encryptConfig = Intrinsics.areEqual("release", Oh.g) ? new EncryptConfig("xxx", "yyy", "#", true, null, null, 48, null) : null;
                    logcatPrinter.getLogConfig().resetMsgEncryptConfig(encryptConfig);
                    ULog.i("PantaCard", "resetMsgEncryptConfig to " + encryptConfig);
                    String logTagSecondaryPrefix = configuration.getEntrance().getShortName();
                    Intrinsics.checkNotNullParameter(logTagSecondaryPrefix, "logTagSecondaryPrefix");
                    Oh.d.getLogConfig().resetLogTagSecondaryPrefix(logTagSecondaryPrefix);
                    ILog.DefaultImpls.i$default(oh3, "PantanalClient", "PantanalClient begin to init, resContext=null, config is " + configuration, false, null, false, 0, false, null, 252, null);
                    IUserContext iUserContext = aVarA.c;
                    Intrinsics.checkNotNullParameter(context2, "commonContext");
                    Nh nh = new Nh();
                    nh.a = iUserContext;
                    nh.b = context2;
                    aVarA.i = nh;
                    com.pantanal.fundation.internal.track.a aVarI = com.pantanal.fundation.internal.track.a.f.i();
                    Intrinsics.checkNotNullParameter(context2, "context");
                    aVarI.a.putAll(kotlin.collections.a.J(new Pair("package_name", context2.getPackageName()), new Pair(StatisticsTrackUtil.KEY_PANTA_SDK_HASH, Vh.e(Oh.a()))));
                    aVarI.b = context2.getApplicationContext();
                    UTraceApp.init(context2, "PantaCardSdk", true);
                    boolean zA = AbstractC0264ih.a(true);
                    ILog.DefaultImpls.i$default(oh3, "PantanalClient", AbstractC0517rj.h(zA ? 1 : 0, "PantanalClient begin to init,utraceFlagValue: "), false, null, false, 0, false, null, 252, null);
                    UTraceApp.setFlag(1, zA ? 1 : 0);
                    Context context3 = context2.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "context.applicationContext");
                    aVarA.b = context3;
                    aVarA.d = configuration;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("initContext");
                        context3 = null;
                    }
                    Context context4 = aVarA.b;
                    if (context4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("initContext");
                        context4 = null;
                    }
                    String pkgName = context4.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(pkgName, "initContext.packageName");
                    Intrinsics.checkNotNullParameter(context3, "context");
                    Intrinsics.checkNotNullParameter(pkgName, "pkgName");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        objA2 = context3.getPackageManager().getPackageInfo(pkgName, 0).versionName;
                    } catch (Throwable th2) {
                        objA2 = kotlin.b.a(th2);
                    }
                    Throwable thA2 = Result.a(objA2);
                    if (thA2 != null) {
                        ILog.DefaultImpls.e$default(Oh.b, "PantanalUtils", com.heytap.log.a.B("getAppVersion: error:", thA2.getMessage()), false, null, false, 0, false, null, 252, null);
                    }
                    boolean z3 = objA2 instanceof Result.Failure;
                    Object obj = objA2;
                    if (z3) {
                        obj = "unknown";
                    }
                    String appVersionName = (String) obj;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    Oh oh4 = Oh.b;
                    StringBuilder sbM = AbstractC0517rj.m("getAppVersionName pkgName:", pkgName, " versionName:", appVersionName, ", costTime:");
                    sbM.append(jCurrentTimeMillis2);
                    ILog.DefaultImpls.i$default(oh4, "PantanalUtils", sbM.toString(), false, null, false, 0, false, null, 252, null);
                    Intrinsics.checkNotNullExpressionValue(appVersionName, "versionName");
                    Intrinsics.checkNotNullParameter(appVersionName, "appVersionName");
                    Oh.j = appVersionName;
                    Oh.d.getLogConfig().resetLogMsgSuffix(Oh.a());
                    if (configuration.getMode() != Mode.RENDER) {
                        pantanal.internal.datachannel.b bVarA = pantanal.internal.datachannel.b.j.a(configuration.getEntrance());
                        Nh nh2 = aVarA.i;
                        if (nh2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("contextProxy");
                            contextProxy2 = null;
                        } else {
                            contextProxy2 = nh2;
                        }
                        Intrinsics.checkNotNullParameter(contextProxy2, "contextProxy");
                        ILog.DefaultImpls.i$default(oh4, "ClientProxyManager", "initServerChannel begin", false, null, false, 0, false, null, 252, null);
                        synchronized (bVarA.e) {
                            if (bVarA.f.compareAndSet(false, true)) {
                                ILog.DefaultImpls.i$default(oh4, "ClientProxyManager", "initServerChannel: " + contextProxy2.b.getPackageName(), false, null, false, 0, false, null, 252, null);
                                bVarA.h = contextProxy2;
                                bVarA.c();
                                try {
                                    iServerBusinessCreateBusinessServer = ServerChannel.INSTANCE.createBusinessServer(Vh.c(contextProxy2.b, bVarA.a.getProviderAuthority()));
                                    iServerBusinessCreateBusinessServer.startServer();
                                } catch (IllegalStateException e) {
                                    ILog.DefaultImpls.e$default(Oh.b, "ClientProxyManager", "initServerChannel Server for authority:" + bVarA.a.getProviderAuthority() + " has been created, errorMsg:" + e.getMessage(), false, null, false, 0, false, null, 252, null);
                                    iServerBusinessCreateBusinessServer = null;
                                }
                                bVarA.g = iServerBusinessCreateBusinessServer;
                                Context applicationContext = contextProxy2.b;
                                if (pantanal.internal.datachannel.b.k == null) {
                                    if (applicationContext.getApplicationContext() != null) {
                                        applicationContext = applicationContext.getApplicationContext();
                                    }
                                    pantanal.internal.datachannel.b.k = applicationContext;
                                }
                            } else {
                                ILog.DefaultImpls.w$default(oh4, "ClientProxyManager", "initServerChannel,already initialized! no need to init again!", false, null, false, 0, false, null, 252, null);
                            }
                            Unit unit = Unit.a;
                        }
                    } else {
                        ILog.DefaultImpls.i$default(oh4, "PantanalClient", "not need initServerChannel, because mode = Mode.RENDER", false, null, false, 0, false, null, 252, null);
                    }
                    AbstractC0212gk.a("panta:sdk:PantanalClient.GlobalInitModule");
                    Nh nh3 = aVarA.i;
                    if (nh3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contextProxy");
                        contextProxy = null;
                    } else {
                        contextProxy = nh3;
                    }
                    boolean zIsSupportChildThread = configuration.isSupportChildThread();
                    Intrinsics.checkNotNullParameter(contextProxy, "contextProxy");
                    Oh oh5 = Oh.b;
                    ILog.DefaultImpls.i$default(oh5, "GlobalInitModule", "begin to init other sdks.", false, null, false, 0, false, null, 252, null);
                    InterfaceC0206ge interfaceC0206ge = com.pantanal.fundation.internal.userunlock.a.a;
                    Intrinsics.checkNotNullParameter(contextProxy, "contextProxy");
                    contextProxy.getClass();
                    Intrinsics.checkNotNullParameter("user", "serviceName");
                    Context appContext = contextProxy.b;
                    Object systemService = appContext.getSystemService("user");
                    UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
                    Boolean boolValueOf = userManager != null ? Boolean.valueOf(userManager.isUserUnlocked()) : null;
                    IUserContext iUserContext2 = contextProxy.a;
                    ILog.DefaultImpls.i$default(oh5, "UserUnlockManager", "Start init, register receiver, isUserUnlocked:" + boolValueOf + ",contextProxy = " + contextProxy + ",userid= " + (iUserContext2 != null ? Integer.valueOf(iUserContext2.getUserId()) : null), false, null, false, 0, false, null, 252, null);
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.USER_UNLOCKED");
                    try {
                        contextProxy.a(com.pantanal.fundation.internal.userunlock.a.b, intentFilter);
                        objA3 = Unit.a;
                    } catch (Throwable th3) {
                        objA3 = kotlin.b.a(th3);
                    }
                    Throwable thA3 = Result.a(objA3);
                    if (thA3 != null) {
                        ILog.DefaultImpls.e$default(Oh.b, "UserUnlockManager", com.heytap.log.a.B("init error, msg:", thA3.getMessage()), false, null, false, 0, false, null, 252, null);
                    }
                    IUserContext appContext2 = contextProxy.a;
                    Oh oh6 = Oh.b;
                    if (appContext2 != null) {
                        ILog.DefaultImpls.i$default(oh6, "GlobalInitModule", "begin init StaticSdk with userContext = " + appContext2 + ",uid = " + appContext2.getUserId() + ",isSupportChildThread=" + zIsSupportChildThread, false, null, false, 0, false, null, 252, null);
                        com.pantanal.server.content.sdk.a aVarJ = com.pantanal.server.content.sdk.a.c.j();
                        Intrinsics.checkNotNullParameter(appContext2, "appContext");
                        aVarJ.b = appContext2;
                        aVarJ.a = appContext2.getContext().getApplicationContext();
                        com.pantanal.server.content.sdk.a.l = zIsSupportChildThread;
                        Ze.e("StaticSdk", Intrinsics.stringPlus("init IUserContext,staticSdk version:1.1.48-beta949a1af-SNAPSHOT,isSupportChildThread:", Boolean.valueOf(zIsSupportChildThread)));
                        com.pantanal.server.content.sdk.a.f();
                        if (com.pantanal.server.content.sdk.a.g == -1) {
                            com.pantanal.server.content.sdk.a.c();
                        }
                        com.pantanal.server.content.sdk.a.b();
                    } else {
                        ILog.DefaultImpls.i$default(oh6, "GlobalInitModule", AbstractC0517rj.j("begin init StaticSdk with common context,isSupportChildThread=", zIsSupportChildThread), false, null, false, 0, false, null, 252, null);
                        com.pantanal.server.content.sdk.a aVarJ2 = com.pantanal.server.content.sdk.a.c.j();
                        Intrinsics.checkNotNullParameter(appContext, "appContext");
                        aVarJ2.a = appContext.getApplicationContext();
                        com.pantanal.server.content.sdk.a.l = zIsSupportChildThread;
                        Ze.e("StaticSdk", Intrinsics.stringPlus("init context,staticSdk version:1.1.48-beta949a1af-SNAPSHOT,isSupportChildThread:", Boolean.valueOf(zIsSupportChildThread)));
                        com.pantanal.server.content.sdk.a.f();
                        if (com.pantanal.server.content.sdk.a.g == -1) {
                            com.pantanal.server.content.sdk.a.c();
                        }
                        com.pantanal.server.content.sdk.a.b();
                    }
                    AbstractC0212gk.b();
                    Nh nh4 = aVarA.i;
                    if (nh4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contextProxy");
                        nh4 = null;
                    }
                    aVarA.e = new ServiceManagerProxy(nh4, configuration);
                    configuration.getLogger();
                    AbstractC0212gk.a("panta:sdk:PantanalClient.initCardService");
                    if (aVarA.d.getShouldNotifyCardServiceToInit()) {
                        Context context5 = aVarA.b;
                        if (context5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("initContext");
                            context5 = null;
                        }
                        String strC = Vh.c(context5, aVarA.d.getEntrance().getProviderAuthority());
                        Context context6 = aVarA.b;
                        if (context6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("initContext");
                            context6 = null;
                        }
                        CardServiceEntranceHelper.requestDoInitChannelInCardService(context6, strC);
                        Unit unit2 = Unit.a;
                        ILog.DefaultImpls.i$default(Oh.b, "PantanalClient", "requestToCardServiceDoInit result = " + unit2, false, null, false, 0, false, null, 252, null);
                    } else {
                        ILog.DefaultImpls.w$default(Oh.b, "PantanalClient", "requestToCardServiceDoInit,shouldNotifyCardServiceToInit is false,no need notify init.", false, null, false, 0, false, null, 252, null);
                    }
                    AbstractC0212gk.b();
                    pantanal.client.a.h(context2, configuration);
                    Vh.d(context2.getClass());
                    aVarA.a(true);
                    AbstractC0212gk.b();
                } else {
                    ILog.DefaultImpls.w$default(Oh.b, "PantanalClient", "PantanalClient begin to init failed,already initialized!!", false, null, false, 0, false, null, 252, null);
                }
                configuration.getSupportedCardCategory().contains(CardCategory.INSTANT);
                AbstractC0212gk.a("panta:sdk:PantanalClient.checkAndInitSeedlingPlugin#" + configuration.getShouldPreInitSeedlingPlugin());
                if (!configuration.getShouldPreInitSeedlingPlugin()) {
                    ILog.DefaultImpls.i$default(oh, "PantanalClient", "shouldPreInitSeedlingPlugin is " + configuration.getShouldPreInitSeedlingPlugin() + ",do not init seedling sdk in advance.", false, null, false, 0, false, null, 252, null);
                    if (configuration.getEntrance() != Entrance.POI || configuration.getSupportedCardCategory().contains(cardCategory)) {
                        Rh rh = pantanal.app.seedling.a.a;
                        IUserContext iUserContext3 = aVarA.c;
                        pantanal.app.seedling.a.c = iUserContext3 != null ? new WeakReference(iUserContext3) : null;
                        pantanal.app.seedling.a.a = new Rh(aVarA, initCallBack);
                    } else {
                        ILog.DefaultImpls.i$default(oh, "PantanalClient", "checkAndInitSeedlingPlugin return,because poi not support seedling card.", false, null, false, 0, false, null, 252, null);
                    }
                    pantanal.client.a.b(context2, configuration);
                    AbstractC0212gk.b();
                    AbstractC0212gk.b();
                    initCallBack.d = true;
                    if (this.d) {
                    }
                    initCallBack.a(PantaCardEngineType.SEEDLING);
                }
                SeedlingInitConfig seedlingInitConfigA = Rk.a(configuration);
                IUserContext iUserContext4 = aVarA.c;
                if (iUserContext4 != null) {
                    ILog.DefaultImpls.i$default(oh, "PantanalClient", "checkAndInitSeedlingPlugin,begin init SeedlingSdk with usercontext = " + iUserContext4 + ",uid = " + Integer.valueOf(iUserContext4.getUserId()) + ",seedlingInitConfig = " + seedlingInitConfigA, false, null, false, 0, false, null, 252, null);
                    Rh rh2 = pantanal.app.seedling.a.a;
                    IUserContext iUserContext5 = aVarA.c;
                    pantanal.app.seedling.a.c = iUserContext5 != null ? new WeakReference(iUserContext5) : null;
                    SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
                    IUserContext iUserContext6 = aVarA.c;
                    Intrinsics.checkNotNull(iUserContext6);
                    seedlingSdk.init(iUserContext6, seedlingInitConfigA, new Rh(aVarA, initCallBack));
                } else {
                    ILog.DefaultImpls.i$default(oh, "PantanalClient", "checkAndInitSeedlingPlugin,begin init SeedlingSdk with common context", false, null, false, 0, false, null, 252, null);
                    SeedlingSdk seedlingSdk2 = SeedlingSdk.INSTANCE;
                    Context context7 = aVarA.b;
                    if (context7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("initContext");
                        context7 = null;
                    }
                    seedlingSdk2.init(context7, seedlingInitConfigA, new Rh(aVarA, initCallBack));
                }
                AbstractC0212gk.b();
                pantanal.client.a.b(context2, configuration);
                AbstractC0212gk.b();
                AbstractC0212gk.b();
                initCallBack.d = true;
                if (this.d) {
                    initCallBack.a(PantaCardEngineType.SEEDLING);
                }
            }
        }
    }

    public final void c(InterfaceC0021g listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        y yVar = this.h;
        int i = yVar != null ? yVar.c : -1;
        if (i == -1 || i == 0) {
            com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", "register add to listeners..");
            if (this.a.contains(listener)) {
                return;
            }
            this.a.add(listener);
            return;
        }
        if (i == 1) {
            com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", "register callback success because init successful..");
            if (!this.a.contains(listener)) {
                this.a.add(listener);
            }
            listener.onSuccess();
            return;
        }
        if (i != 2) {
            return;
        }
        com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", "register callback because init fail..");
        if (this.a.contains(listener)) {
            return;
        }
        this.a.add(listener);
    }

    public final void d() {
        com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", this + " do release " + a());
        this.e.removeMessages(1);
        this.e.removeCallbacks(this.f);
        A a = this.g;
        if (a != null) {
            Object obj = com.oplus.systemui.livealert.seedling.common.a.c;
            com.heytap.log.strategy.f.x().a().removeCallbacks(a);
            a.f = true;
            a.d.removeMessages(1);
            a.e = null;
        }
        y yVar = this.h;
        if (yVar != null) {
            if (yVar.c != -1) {
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0021g) it.next()).onDestroy();
                }
            }
            yVar.b = true;
            com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", "destroy SeedlingSdkInitCallback. userId: " + yVar.a.getUserId());
        }
    }
}
