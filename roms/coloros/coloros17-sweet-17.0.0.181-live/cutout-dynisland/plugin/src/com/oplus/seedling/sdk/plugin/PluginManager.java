package com.oplus.seedling.sdk.plugin;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.oplus.channel.server.IUserContext;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.pantanal.plugin.Constants;
import com.oplus.pantanal.plugin.InflaterFactory;
import com.oplus.pantanal.plugin.PluginContext;
import com.oplus.pantanal.plugin.PluginFileUtils;
import com.oplus.pantanal.plugin.PluginUpdateCallback;
import com.oplus.pantanal.plugin.UmsUpdateHelper;
import com.oplus.seedling.sdk.LogUtils;
import com.oplus.seedling.sdk.SeedlingInitConfig;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.seedling.sdk.callback.InitCallback;
import com.oplus.seedling.sdk.callback.InstallMonitorCallback;
import com.oplus.seedling.sdk.entity.EngineType;
import com.oplus.seedling.sdk.manager.IInitManager;
import com.oplus.seedling.sdk.manager.ISeedlingManager;
import com.oplus.seedling.sdk.plugin.bean.SeedlingSdkConfigBean;
import com.oplus.seedling.sdk.plugin.classloader.SeedlingClassLoader;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.seedling.sdk.utils.CallerTraceUtil;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.G8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Tb;
import com.oplus.systemui.plugins.r8.Vh;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PluginManager implements PluginUpdateCallback {
    private static final long INTERNAL_SDK_INIT_TIMEOUT = 8000;
    private static final long SDK_DELAY_QUIT = 100;
    private static final String SECONDARY_HOME_PKG = "com.oplus.secondaryhome";
    private static final long SHUTDOWN_TIMEOUTS = 1000;
    private static final String TAG = "PluginManager";
    private Integer entranceSdkVersionCode;
    private PluginManager$hostConfigurationChangedCallback$1 hostConfigurationChangedCallback;
    private volatile IInitManager initManager;
    private PluginContext pluginContext;
    private DexClassLoader pluginDexClassLoader;
    private String pluginGitCommitHash;
    private Integer pluginVersionCode;
    private String pluginVersionName;
    private final ConcurrentHashMap<Integer, ISeedlingManager> seedlingManagerMap;
    public static final Companion Companion = new Companion(null);
    private static final InterfaceC0206ge sInstance$delegate = a.a(LazyThreadSafetyMode.b, new Function0<PluginManager>() { // from class: com.oplus.seedling.sdk.plugin.PluginManager$Companion$sInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final PluginManager invoke() {
            return new PluginManager(null);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PluginManager getSInstance() {
            return (PluginManager) PluginManager.sInstance$delegate.getValue();
        }

        private Companion() {
        }
    }

    public static final class InstallMonitor implements InstallMonitorCallback {
        private volatile Boolean isSdkInternalInitSuccess;
        private InitCallback mInitCallback;

        private final PluginUpdateCallback buildInitCallbackWrapper(final InitCallback initCallback) {
            return new PluginUpdateCallback() { // from class: com.oplus.seedling.sdk.plugin.PluginManager$InstallMonitor$buildInitCallbackWrapper$1
                @Override // com.oplus.pantanal.plugin.PluginUpdateCallback
                public void onPluginCheckUpdateResult(int i, int i2, int i3, long j) {
                    InitCallback initCallback2 = initCallback;
                    if (initCallback2 != null) {
                        initCallback2.onPluginCheckUpdateResult(i, i2, i3, j);
                    }
                }

                @Override // com.oplus.pantanal.plugin.PluginUpdateCallback
                public void onPluginUpdated() {
                    PluginUpdateCallback.DefaultImpls.onPluginUpdated(this);
                }

                @Override // com.oplus.pantanal.plugin.PluginUpdateCallback
                public void onPluginCheckUpdateResult(int i, int i2) {
                    Oh oh = Oh.b;
                    StringBuilder sbL = com.heytap.log.a.l(i, "UmsUpdateCallback-onPluginCheckUpdateResult, pkgName:", SeedlingSdk.INSTANCE.getEntrancePkgName$pantanal_client_release(), ", status=", ", pluginType=");
                    sbL.append(i2);
                    ILog.DefaultImpls.i$default(oh, "PluginManager", sbL.toString(), false, null, false, 0, false, null, 252, null);
                    InitCallback initCallback2 = initCallback;
                    if (initCallback2 != null) {
                        initCallback2.onPluginCheckUpdateResult(i, i2);
                    }
                }
            };
        }

        public final long getAssetsFileSize(Context context, String path) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(path, "path");
            try {
                return context.getResources().getAssets().open(path).available();
            } catch (IOException e) {
                ILog.DefaultImpls.e$default(Oh.b, PluginManager.TAG, com.heytap.log.a.B("getAssetsFileSize fail: ", e.getMessage()), false, null, false, 0, false, null, 252, null);
                return -1L;
            }
        }

        public final InitCallback getMInitCallback() {
            return this.mInitCallback;
        }

        public final Boolean isSdkInternalInitSuccess() {
            return this.isSdkInternalInitSuccess;
        }

        @Override // com.oplus.seedling.sdk.callback.InstallMonitorCallback
        public void onSdkInternalInited(boolean z) {
            ILog.DefaultImpls.i$default(Oh.b, PluginManager.TAG, "onSdkInternalInited " + hashCode() + " isSuccess = " + z, false, null, false, 0, false, null, 252, null);
            synchronized (this) {
                this.isSdkInternalInitSuccess = Boolean.valueOf(z);
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                notify();
                Unit unit = Unit.a;
            }
        }

        @Override // com.oplus.seedling.sdk.callback.InstallMonitorCallback
        public void onUmsUpdated() throws PackageManager.NameNotFoundException {
            Oh oh = Oh.b;
            ILog.DefaultImpls.i$default(oh, PluginManager.TAG, "On ums updated.", false, null, false, 0, false, null, 252, null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
            Context urtContext = seedlingSdk.getSAppContext$pantanal_client_release().createPackageContext("com.oplus.pantanal.ums", 2);
            PluginManager$InstallMonitor$onUmsUpdated$reportPluginFileInitExecution$1 pluginManager$InstallMonitor$onUmsUpdated$reportPluginFileInitExecution$1 = new Function1<String, Unit>() { // from class: com.oplus.seedling.sdk.plugin.PluginManager$InstallMonitor$onUmsUpdated$reportPluginFileInitExecution$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String errorMessage) {
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    PluginManager.Companion.getSInstance().reportPluginFileInitExecution(errorMessage);
                }
            };
            PluginUpdateCallback pluginUpdateCallbackBuildInitCallbackWrapper = buildInitCallbackWrapper(this.mInitCallback);
            boolean z = seedlingSdk.getSEngineType$pantanal_client_release() == EngineType.LITE;
            Intrinsics.checkNotNullExpressionValue(urtContext, "urtContext");
            UmsUpdateHelper.checkPluginIfNeedUpdate(urtContext, seedlingSdk.getSAppContext$pantanal_client_release(), pluginManager$InstallMonitor$onUmsUpdated$reportPluginFileInitExecution$1, pluginUpdateCallbackBuildInitCallbackWrapper, z);
            ILog.DefaultImpls.i$default(oh, PluginManager.TAG, " onUmsUpdated: end  consuming: " + (System.currentTimeMillis() - jCurrentTimeMillis), false, null, false, 0, false, null, 252, null);
        }

        public final void setMInitCallback(InitCallback initCallback) {
            this.mInitCallback = initCallback;
        }

        public final void setSdkInternalInitSuccess(Boolean bool) {
            this.isSdkInternalInitSuccess = bool;
        }
    }

    /* JADX INFO: renamed from: com.oplus.seedling.sdk.plugin.PluginManager$invokeReleaseSdk$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(c = "com.oplus.seedling.sdk.plugin.PluginManager$invokeReleaseSdk$1", f = "PluginManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PluginManager.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Unit unit;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b.b(obj);
            Oh oh = Oh.b;
            ILog.DefaultImpls.i$default(oh, PluginManager.TAG, "Start invoke release sdk,step2", false, null, false, 0, false, null, 252, null);
            AbstractC0212gk.a("panta:sdk:PluginManager.invokeReleaseSdk");
            try {
                IInitManager iInitManagerLoadInitManager = PluginManager.this.loadInitManager();
                if (iInitManagerLoadInitManager != null) {
                    iInitManagerLoadInitManager.releaseSdk();
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    ILog.DefaultImpls.w$default(oh, PluginManager.TAG, "releaseSdk failed via manager is null.", false, null, false, 0, false, null, 252, null);
                }
                objA = Unit.a;
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                ILog.DefaultImpls.e$default(Oh.b, PluginManager.TAG, "Exception happen for invoke release sdk ", false, null, false, 0, false, thA, 124, null);
            }
            AbstractC0212gk.b();
            return Unit.a;
        }
    }

    public /* synthetic */ PluginManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void doInit(InitCallback initCallback, boolean z, SeedlingInitConfig seedlingInitConfig) {
        Object objA;
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "doInit begin", false, null, false, 0, false, null, 252, null);
        String pathLocalConfig = SeedlingConstants.PluginFilePath.getPathLocalConfig(SeedlingSdk.INSTANCE.getSAppContext$pantanal_client_release());
        ILog.DefaultImpls.i$default(oh, PluginFileUtils.TAG, com.heytap.log.a.C("Start load local config for ", pathLocalConfig, "."), false, null, false, 0, false, null, 252, null);
        File file = new File(pathLocalConfig);
        Object objC = null;
        if (file.exists()) {
            try {
                FileReader fileReader = new FileReader(file);
                try {
                    objC = new Tb().c(fileReader, SeedlingSdkConfigBean.class);
                    fileReader.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC0423o8.g(fileReader, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                ILog.DefaultImpls.e$default(Oh.b, PluginFileUtils.TAG, com.heytap.log.a.C("Exception while read config : ", e.getMessage(), "."), false, null, false, 0, false, null, 252, null);
            }
        } else {
            ILog.DefaultImpls.w$default(oh, PluginFileUtils.TAG, "File is not exist.", false, null, false, 0, false, null, 252, null);
        }
        if (objC == null) {
            reportInitFail$default(this, 1000, "doInit, localConfig is null, consider this is the first time to copy plugin and failed", initCallback, null, 8, null);
            return;
        }
        if (this.pluginDexClassLoader == null || z) {
            try {
                this.pluginDexClassLoader = initPluginClassLoader(seedlingInitConfig);
                objA = Unit.a;
            } catch (Throwable th3) {
                objA = b.a(th3);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                reportInitFail$default(this, 1000, com.heytap.log.a.C("doInit, initPluginClassLoader fail ", thA.getMessage(), " "), initCallback, null, 8, null);
                return;
            }
        }
        AbstractC0212gk.a("panta:sdk:PluginManager.doInitSdk");
        doInitSdk(seedlingInitConfig, initCallback);
        AbstractC0212gk.b();
    }

    public static /* synthetic */ void doInit$default(PluginManager pluginManager, InitCallback initCallback, boolean z, SeedlingInitConfig seedlingInitConfig, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        pluginManager.doInit(initCallback, z, seedlingInitConfig);
    }

    private final void doInitSdk(SeedlingInitConfig seedlingInitConfig, InitCallback initCallback) {
        Object objA;
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "doInitSdk,begin.", false, null, false, 0, false, null, 252, null);
        this.entranceSdkVersionCode = Integer.valueOf(Integer.parseInt("10030180"));
        try {
            invokeExchangeVersion();
            boolean zIsPluginSupportFeature$pantanal_client_release = isPluginSupportFeature$pantanal_client_release(0);
            InstallMonitor installMonitor = new InstallMonitor();
            ILog.DefaultImpls.i$default(oh, TAG, "doInitSdk, SeedlingSdk version of entrance = 1.3.180, 10030180, isSupportCallback:" + zIsPluginSupportFeature$pantanal_client_release, false, null, false, 0, false, null, 252, null);
            installMonitor.setMInitCallback(initCallback);
            if (zIsPluginSupportFeature$pantanal_client_release) {
                handleInitAsync(installMonitor, initCallback, seedlingInitConfig);
            } else {
                R8 r8 = R8.a;
                kotlinx.coroutines.a.e(Nf.a, new PluginManager$doInitSdk$1$1(this, installMonitor, initCallback, null));
                SeedlingSdk.INSTANCE.isInitialed$pantanal_client_release().set(2);
                initCallback.onSuccess();
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            reportInitFail(1002, "doInitSdk error, Exception happen for doInitSdk.", initCallback, thA);
        }
    }

    private final DexClassLoader gainPluginClassLoader() {
        DexClassLoader dexClassLoader = this.pluginDexClassLoader;
        if (dexClassLoader != null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "plugin class loader has inited,classloader = " + dexClassLoader, false, null, false, 0, false, null, 252, null);
            return dexClassLoader;
        }
        DexClassLoader dexClassLoaderInitPluginClassLoader$default = initPluginClassLoader$default(this, null, 1, null);
        this.pluginDexClassLoader = dexClassLoaderInitPluginClassLoader$default;
        Intrinsics.checkNotNull(dexClassLoaderInitPluginClassLoader$default);
        Vh.d(dexClassLoaderInitPluginClassLoader$default.getClass());
        ILog.DefaultImpls.w$default(Oh.b, TAG, "gainPluginClassLoader,pluginDexClassLoader create in gainPluginClassLoader!!", false, null, false, 0, false, null, 252, null);
        return dexClassLoaderInitPluginClassLoader$default;
    }

    private final ClassLoader getHostClassLoader(SeedlingInitConfig seedlingInitConfig) {
        if ((seedlingInitConfig != null ? seedlingInitConfig.getHostClassLoader() : null) != null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "initPluginClassLoader,hostClassLoader use initConfig's classloader.", false, null, false, 0, false, null, 252, null);
            ClassLoader hostClassLoader = seedlingInitConfig.getHostClassLoader();
            Intrinsics.checkNotNull(hostClassLoader);
            return hostClassLoader;
        }
        if (seedlingInitConfig == null || seedlingInitConfig.isContextLoadedByAppDefaultClassLoader()) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "initPluginClassLoader,hostClassLoader use sAppContext's classLoader.", false, null, false, 0, false, null, 252, null);
            ClassLoader classLoader = SeedlingSdk.INSTANCE.getSAppContext$pantanal_client_release().getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader, "SeedlingSdk.sAppContext.classLoader");
            return classLoader;
        }
        SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
        ClassLoader hostAppClassLoader = seedlingSdk.getSAppContext$pantanal_client_release().getClassLoader().getParent();
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "initPluginClassLoader,use appContext's parent classloader,classloader = ", false, null, false, 0, false, null, 252, null);
        if (hostAppClassLoader.getParent() == null) {
            ILog.DefaultImpls.e$default(oh, TAG, "initPluginClassLoader,hostAppClassLoader.parent is null,use origin classloadr,check your cofing. ", false, null, false, 0, false, null, 252, null);
            hostAppClassLoader = seedlingSdk.getSAppContext$pantanal_client_release().getClassLoader();
        }
        Intrinsics.checkNotNullExpressionValue(hostAppClassLoader, "hostAppClassLoader");
        return hostAppClassLoader;
    }

    private final void handleInitAsync(InstallMonitor installMonitor, InitCallback initCallback, SeedlingInitConfig seedlingInitConfig) throws Throwable {
        InitCallback initCallback2;
        Oh oh;
        synchronized (installMonitor) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (isPluginSupportFeature$pantanal_client_release(4)) {
                    invokeInitSdk(installMonitor, initCallback);
                    initCallback2 = initCallback;
                } else {
                    R8 r8 = R8.a;
                    initCallback2 = initCallback;
                    kotlinx.coroutines.a.d(AbstractC0200g8.a(Nf.a), null, new PluginManager$handleInitAsync$1$1(this, installMonitor, initCallback2, null), 3);
                }
                oh = Oh.b;
                ILog.DefaultImpls.i$default(oh, TAG, "doInitSdk wait invokeInitSdk", false, null, false, 0, false, null, 252, null);
                Intrinsics.checkNotNull(installMonitor, "null cannot be cast to non-null type java.lang.Object");
                installMonitor.wait(INTERNAL_SDK_INIT_TIMEOUT);
                ILog.DefaultImpls.i$default(oh, TAG, "doInitSdk wait invokeInitSdk end, Time consuming " + (System.currentTimeMillis() - jCurrentTimeMillis), false, null, false, 0, false, null, 252, null);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Intrinsics.areEqual(installMonitor.isSdkInternalInitSuccess(), Boolean.TRUE)) {
            SeedlingSdk.INSTANCE.isInitialed$pantanal_client_release().set(2);
            initCallback2.onSuccess();
            notifyHostBlurAbilityChanged(seedlingInitConfig);
            return;
        }
        ILog.DefaultImpls.e$default(oh, TAG, "doInitSdk fail, " + installMonitor.hashCode() + " isSdkInternalInitSuccess = " + installMonitor.isSdkInternalInitSuccess(), false, null, false, 0, false, null, 252, null);
        invokeReleaseSdk();
        reportInitFail$default(this, 1002, "sdk internal init fail", initCallback2, null, 8, null);
    }

    private final DexClassLoader initPluginClassLoader(SeedlingInitConfig seedlingInitConfig) throws IllegalAccessException, NoSuchFieldException {
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "initPluginClassLoader,Start init class loader,initConfig = " + seedlingInitConfig, false, null, false, 0, false, null, 252, null);
        SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
        Vh.d(seedlingSdk.getSAppContext$pantanal_client_release().getClass());
        Context sAppContext$pantanal_client_release = seedlingSdk.getSAppContext$pantanal_client_release();
        Context contextHookResources = ReflectUtils.hookResources(sAppContext$pantanal_client_release);
        if (contextHookResources != null) {
            this.pluginContext = new PluginContext(contextHookResources, contextHookResources.getTheme(), sAppContext$pantanal_client_release);
        }
        ClassLoader hostClassLoader = getHostClassLoader(seedlingInitConfig);
        ILog.DefaultImpls.i$default(oh, TAG, "initPluginClassLoader,hostAppClassLoader is " + hostClassLoader, false, null, false, 0, false, null, 252, null);
        String pathPlugin = SeedlingConstants.PluginFilePath.getPathPlugin(seedlingSdk.getSAppContext$pantanal_client_release());
        String absolutePath = seedlingSdk.getSAppContext$pantanal_client_release().getFilesDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "SeedlingSdk.sAppContext.filesDir.absolutePath");
        SeedlingClassLoader seedlingClassLoader = new SeedlingClassLoader(pathPlugin, absolutePath, SeedlingConstants.PluginFilePath.getPathFolderSo(seedlingSdk.getSAppContext$pantanal_client_release()), hostClassLoader, seedlingInitConfig);
        PluginContext pluginContext = this.pluginContext;
        if (pluginContext != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(pluginContext);
            Field declaredField = LayoutInflater.class.getDeclaredField("mFactory2");
            declaredField.setAccessible(true);
            declaredField.set(layoutInflaterFrom, new InflaterFactory(layoutInflaterFrom.getFactory2(), seedlingClassLoader));
        }
        return seedlingClassLoader;
    }

    public static /* synthetic */ DexClassLoader initPluginClassLoader$default(PluginManager pluginManager, SeedlingInitConfig seedlingInitConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            seedlingInitConfig = null;
        }
        return pluginManager.initPluginClassLoader(seedlingInitConfig);
    }

    private final void initSdkWithUserContext(InstallMonitorCallback installMonitorCallback, InitCallback initCallback) {
        IInitManager iInitManagerLoadInitManager;
        boolean zIsPluginSupportFeature$pantanal_client_release = isPluginSupportFeature$pantanal_client_release(1);
        if (zIsPluginSupportFeature$pantanal_client_release) {
            IUserContext curUserContext$pantanal_client_release = SeedlingSdk.INSTANCE.getCurUserContext$pantanal_client_release();
            if (curUserContext$pantanal_client_release == null || (iInitManagerLoadInitManager = loadInitManager()) == null) {
                return;
            }
            ILog.DefaultImpls.w$default(Oh.b, TAG, "initSdkWithUserContext success", false, null, false, 0, false, null, 252, null);
            iInitManagerLoadInitManager.initSdk(curUserContext$pantanal_client_release, installMonitorCallback);
            return;
        }
        reportInitFail$default(this, 1003, "initSdkWithUserContext error, because isSupportInitWithContext:" + zIsPluginSupportFeature$pantanal_client_release + ", pluginSdkVersionCode:" + this.pluginVersionCode, initCallback, null, 8, null);
    }

    private final void invokeExchangeVersion() {
        Object objA;
        final String str = "invokeExchangeVersion";
        try {
            Oh oh = Oh.b;
            ILog.DefaultImpls.i$default(oh, TAG, "invokeExchangeVersion, Start invoke init exchange version.", false, null, false, 0, false, null, 252, null);
            IInitManager iInitManagerLoadInitManager = loadInitManager();
            List<String> listExchangeVersion = iInitManagerLoadInitManager != null ? iInitManagerLoadInitManager.exchangeVersion("1.3.180-98117b2", "10030180") : null;
            if (listExchangeVersion != null) {
                String str2 = listExchangeVersion.get(0);
                String str3 = listExchangeVersion.get(1);
                ILog.DefaultImpls.i$default(oh, TAG, "invokeExchangeVersion, plugin SeedlingSdk version name = " + str2 + ", VersionCode = " + str3, false, null, false, 0, false, null, 252, null);
                this.pluginVersionName = str2;
                this.pluginVersionCode = Integer.valueOf(Integer.parseInt(str3));
                if (!isPluginSupportFeature$pantanal_client_release(2) || listExchangeVersion.size() <= 2) {
                    ILog.DefaultImpls.i$default(oh, TAG, "invokeExchangeVersion,plugin not support git commit hash or return list size < 3!", false, null, false, 0, false, null, 252, null);
                } else {
                    this.pluginGitCommitHash = listExchangeVersion.get(2);
                }
                objA = Unit.a;
            } else {
                objA = new Function0<Unit>() { // from class: com.oplus.seedling.sdk.plugin.PluginManager$invokeExchangeVersion$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        ILog.DefaultImpls.e$default(Oh.b, "PluginManager", com.heytap.log.a.f(str, ",get plugin version failed!"), false, null, false, 0, false, null, 252, null);
                    }
                };
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, com.heytap.log.a.C("invokeExchangeVersion,Exception happen for invoke exchange version : ", thA.getMessage(), "."), false, null, false, 0, false, null, 252, null);
        }
        LogUtils.injectPluginVersionInfo(this.pluginVersionName, this.pluginGitCommitHash);
        Oh oh2 = Oh.b;
        String str4 = this.pluginGitCommitHash;
        String str5 = this.pluginVersionName;
        ILog.DefaultImpls.d$default(oh2, "tj", "injectSeedlingPluginVersionInfo,", false, null, false, 0, false, null, 252, null);
        Oh.f = str4;
        Oh.e = str5;
        Oh.d.getLogConfig().resetLogMsgSuffix(Oh.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeInitSdk(InstallMonitorCallback installMonitorCallback, InitCallback initCallback) {
        Object objA;
        Unit unit;
        AbstractC0212gk.a("panta:sdk:PluginManager.invokeInitSdk");
        SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
        String strB = com.heytap.log.a.B("Start invoke init sdk, pkgName:", seedlingSdk.getSAppContext$pantanal_client_release().getPackageName());
        Context sAppContext$pantanal_client_release = this.pluginContext;
        if (sAppContext$pantanal_client_release == null) {
            sAppContext$pantanal_client_release = seedlingSdk.getSAppContext$pantanal_client_release();
        }
        try {
            if (seedlingSdk.getCurUserContext$pantanal_client_release() != null) {
                ILog.DefaultImpls.w$default(Oh.b, TAG, strB + " use userContext.", false, null, false, 0, false, null, 252, null);
                initSdkWithUserContext(installMonitorCallback, initCallback);
            } else {
                Oh oh = Oh.b;
                ILog.DefaultImpls.w$default(oh, TAG, strB + " use normal context.", false, null, false, 0, false, null, 252, null);
                IInitManager iInitManagerLoadInitManager = loadInitManager();
                if (iInitManagerLoadInitManager != null) {
                    iInitManagerLoadInitManager.initSdk(sAppContext$pantanal_client_release, installMonitorCallback);
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    ILog.DefaultImpls.w$default(oh, TAG, "initSdk failed via manager is null.", false, null, false, 0, false, null, 252, null);
                }
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            reportInitFail(1002, com.heytap.log.a.f(strB, " error, Exception happen for doInitSdk."), initCallback, thA);
        }
        AbstractC0212gk.b();
    }

    private final void invokeOnTrimMemory(int i) {
        Object objA;
        Unit unit;
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "Start invoke invokeOnTrimMemory.", false, null, false, 0, false, null, 252, null);
        try {
            IInitManager iInitManagerLoadInitManager = loadInitManager();
            if (iInitManagerLoadInitManager != null) {
                iInitManagerLoadInitManager.onTrimMemory(i);
                unit = Unit.a;
            } else {
                unit = null;
            }
            if (unit == null) {
                ILog.DefaultImpls.w$default(oh, TAG, "onTrimMemory invoke failed via manager is null.", false, null, false, 0, false, null, 252, null);
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, "Exception happen for invoke onTrimMemory", false, null, false, 0, false, thA, 124, null);
        }
    }

    private final void invokeReleaseSdk() throws Throwable {
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "invokeReleaseSdk,begin,step1", false, null, false, 0, false, null, 252, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        R8 r8 = R8.a;
        kotlinx.coroutines.a.e(Nf.a, new AnonymousClass1(null));
        ILog.DefaultImpls.i$default(oh, TAG, "invokeReleaseSdk,end,cost = " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", false, null, false, 0, false, null, 252, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IInitManager loadInitManager() {
        Object objA;
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "Start load init manager.", false, null, false, 0, false, null, 252, null);
        if (this.initManager != null) {
            ILog.DefaultImpls.i$default(oh, TAG, "loadInitManager,initManager has init,just return", false, null, false, 0, false, null, 252, null);
            return this.initManager;
        }
        AbstractC0212gk.a("panta:sdk:PluginManager.loadInitManager");
        Vh.d(SeedlingSdk.INSTANCE.getClass());
        try {
            Class<?> clsLoadClass = gainPluginClassLoader().loadClass(SeedlingConstants.PluginClassField.PACKAGE_PATH_SEEDLING_SDK);
            Intrinsics.checkNotNullExpressionValue(clsLoadClass, "pluginDexClassLoader.loa…ACKAGE_PATH_SEEDLING_SDK)");
            Vh.d(clsLoadClass);
            Object obj = clsLoadClass.getDeclaredField("INSTANCE").get(null);
            ILog.DefaultImpls.i$default(oh, TAG, "loadInitManager  field.get(null) " + obj + "  class " + obj.getClass(), false, null, false, 0, false, null, 252, null);
            Vh.d(obj.getClass());
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.seedling.sdk.manager.IInitManager");
            this.initManager = (IInitManager) obj;
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, com.heytap.log.a.B("Exception happen for loadInitManager,msg = ", thA.getMessage()), false, null, false, 0, false, thA, 124, null);
            String packageName = SeedlingSdk.INSTANCE.getSAppContext$pantanal_client_release().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "SeedlingSdk.sAppContext.packageName");
            reportStatistics(StatisticsTrackUtil.EVENT_ID_LOAD_CLASS_ERROR, packageName, com.heytap.log.a.h("Exception happen for loadInitManager,msg = ", thA.getMessage(), " trace:", CallerTraceUtil.getCallerTrace(TAG, thA.getStackTrace())));
        }
        if (this.initManager == null) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, "initManager is null.", false, null, false, 0, false, null, 252, null);
        }
        AbstractC0212gk.b();
        return this.initManager;
    }

    private final ISeedlingManager loadSeedlingManager(int i) {
        Object objA;
        ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.e(i, "Start load seedling manager for ", "."), false, null, false, 0, false, null, 252, null);
        AbstractC0212gk.a("panta:sdk:PluginManager.loadSeedlingManager");
        ISeedlingManager iSeedlingManager = null;
        try {
            Class<?> clsLoadClass = gainPluginClassLoader().loadClass(SeedlingConstants.PluginClassField.PACKAGE_PATH_SEEDLING_MANAGER);
            Intrinsics.checkNotNullExpressionValue(clsLoadClass, "pluginDexClassLoader.loa…GE_PATH_SEEDLING_MANAGER)");
            Method[] declaredMethods = clsLoadClass.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "clazz.declaredMethods");
            for (Method method : declaredMethods) {
                if (Intrinsics.areEqual(Constants.PluginClassField.METHOD_GET_INSTANCE_SEEDLING_MANAGER, method.getName())) {
                    ILog.DefaultImpls.i$default(Oh.b, TAG, "Find the method of getInstance.", false, null, false, 0, false, null, 252, null);
                    Object objInvoke = method.invoke(null, Integer.valueOf(i));
                    if (!(objInvoke instanceof ISeedlingManager)) {
                        break;
                    }
                    iSeedlingManager = (ISeedlingManager) objInvoke;
                    break;
                }
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, "Exception happen for loadSeedlingManager.", false, null, false, 0, false, thA, 124, null);
            String packageName = SeedlingSdk.INSTANCE.getSAppContext$pantanal_client_release().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "SeedlingSdk.sAppContext.packageName");
            reportStatistics(StatisticsTrackUtil.EVENT_ID_LOAD_CLASS_ERROR, packageName, com.heytap.log.a.B("Exception happen for loadSeedlingManager. trace:", CallerTraceUtil.getCallerTrace(TAG, thA.getStackTrace())));
        }
        if (iSeedlingManager == null) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, "seedlingmanager is null.", false, null, false, 0, false, null, 252, null);
        }
        AbstractC0212gk.b();
        return iSeedlingManager;
    }

    private final void reportInitFail(int i, String str, InitCallback initCallback, Throwable th) {
        String pkgName = SeedlingSdk.INSTANCE.getSAppContext$pantanal_client_release().getPackageName();
        String strH = com.heytap.log.a.h("reportInitFail pkgName:", pkgName, " errorMsgToEntrance:", str);
        if (th == null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, strH, false, null, false, 0, false, null, 252, null);
        } else {
            String strG = com.heytap.log.a.g(strH, ", throwable.message:", th.getMessage());
            strH = com.heytap.log.a.g(strH, " trace: ", CallerTraceUtil.getCallerTrace(TAG, th.getStackTrace()));
            ILog.DefaultImpls.e$default(Oh.b, TAG, strG, false, null, false, 0, false, th, 124, null);
        }
        Intrinsics.checkNotNullExpressionValue(pkgName, "pkgName");
        reportStatistics(StatisticsTrackUtil.EVENT_ID_PLUGIN_INIT, pkgName, strH);
        initCallback.onFailed(i, str);
    }

    public static /* synthetic */ void reportInitFail$default(PluginManager pluginManager, int i, String str, InitCallback initCallback, Throwable th, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            th = null;
        }
        pluginManager.reportInitFail(i, str, initCallback, th);
    }

    private final void reportStatistics(String str, String str2, String str3) {
        LinkedHashMap linkedHashMapK = kotlin.collections.a.K(new Pair(StatisticsTrackUtil.KEY_PACKAGE_NAME, str2));
        if (str3 != null) {
            linkedHashMapK.put("message", str3);
        }
        StatisticsTrackUtil.uploadTechTrack$default(SeedlingSdk.INSTANCE.getSAppContext$pantanal_client_release(), str, linkedHashMapK, null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showConfigMsg(String str, PluginContext pluginContext, Context context, Configuration configuration) {
        Resources resources;
        Resources resources2;
        ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.f(str, " showConfigMsg: "), false, null, false, 0, false, null, 252, null);
        Configuration configuration2 = null;
        Configuration configuration3 = (context == null || (resources2 = context.getResources()) == null) ? null : resources2.getConfiguration();
        if (pluginContext != null && (resources = pluginContext.getResources()) != null) {
            configuration2 = resources.getConfiguration();
        }
        showSingleConfigMsg("[pluginConfig]", configuration2);
        showSingleConfigMsg("[hostContext]", configuration3);
        showSingleConfigMsg("[newConfig]", configuration);
    }

    public static /* synthetic */ void showConfigMsg$default(PluginManager pluginManager, String str, PluginContext pluginContext, Context context, Configuration configuration, int i, Object obj) {
        if ((i & 2) != 0) {
            pluginContext = null;
        }
        if ((i & 4) != 0) {
            context = null;
        }
        if ((i & 8) != 0) {
            configuration = null;
        }
        pluginManager.showConfigMsg(str, pluginContext, context, configuration);
    }

    private final void showSingleConfigMsg(String str, Configuration configuration) {
        if (configuration == null) {
            return;
        }
        int i = configuration.densityDpi;
        int i2 = configuration.uiMode;
        StringBuilder sbL = com.heytap.log.a.l(i, "showSingleConfigMsg, ", str, " densityDpi = ", ", uiMode = ");
        sbL.append(i2);
        sbL.append(", whole config = ");
        sbL.append(configuration);
        ILog.DefaultImpls.i$default(Oh.b, TAG, sbL.toString(), false, null, false, 0, false, null, 252, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateNewConfig(Context context, Configuration configuration) {
        String packageName = context.getPackageName();
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, com.heytap.log.a.B("updateNewConfig, hostPkgName = ", packageName), false, null, false, 0, false, null, 252, null);
        if (!Intrinsics.areEqual(packageName, "com.oplus.secondaryhome")) {
            ILog.DefaultImpls.i$default(oh, TAG, "updateNewConfig, not secondaryhome, do nothing", false, null, false, 0, false, null, 252, null);
        } else {
            configuration.densityDpi = context.getResources().getConfiguration().densityDpi;
            showSingleConfigMsg("updateNewConfig finish [newConfig]", configuration);
        }
    }

    public final void dispatchConfigurationChanged$pantanal_client_release(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        try {
            this.hostConfigurationChangedCallback.onConfigurationChanged(newConfig);
            IInitManager iInitManagerLoadInitManager = loadInitManager();
            if (iInitManagerLoadInitManager != null) {
                iInitManagerLoadInitManager.dispatchConfigurationChanged(newConfig);
            }
        } catch (AbstractMethodError unused) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, "dispatchConfigurationChanged fail", false, null, false, 0, false, null, 252, null);
        }
    }

    public final ISeedlingManager gainSeedlingManager(int i) {
        String strH = AbstractC0517rj.h(i, "gainSeedlingManager, entranceType:");
        Oh oh = Oh.b;
        ILog.DefaultImpls.v$default(oh, TAG, com.heytap.log.a.f(strH, ", Start gain seedling manager."), false, null, false, 0, false, null, 252, null);
        ISeedlingManager iSeedlingManager = this.seedlingManagerMap.get(Integer.valueOf(i));
        if (iSeedlingManager != null) {
            ILog.DefaultImpls.v$default(oh, TAG, com.heytap.log.a.f(strH, ", Seedling manager is already exist,step1."), false, null, false, 0, false, null, 252, null);
            return iSeedlingManager;
        }
        synchronized (this.seedlingManagerMap) {
            ISeedlingManager iSeedlingManager2 = this.seedlingManagerMap.get(Integer.valueOf(i));
            if (iSeedlingManager2 != null) {
                ILog.DefaultImpls.v$default(oh, TAG, strH + ", Seedling manager is already exist,step2.", false, null, false, 0, false, null, 252, null);
                return iSeedlingManager2;
            }
            ISeedlingManager iSeedlingManagerLoadSeedlingManager = loadSeedlingManager(i);
            if (iSeedlingManagerLoadSeedlingManager != null) {
                ILog.DefaultImpls.i$default(oh, TAG, strH + ", Seedling manager load success,before save to cache," + this.seedlingManagerMap, false, null, false, 0, false, null, 252, null);
                this.seedlingManagerMap.put(Integer.valueOf(i), iSeedlingManagerLoadSeedlingManager);
                ILog.DefaultImpls.i$default(oh, TAG, strH + ", Seedling manager load success,after save to cache," + this.seedlingManagerMap, false, null, false, 0, false, null, 252, null);
            } else {
                iSeedlingManagerLoadSeedlingManager = null;
            }
            return iSeedlingManagerLoadSeedlingManager;
        }
    }

    public final PluginContext getPluginContext() {
        return this.pluginContext;
    }

    public final DexClassLoader getSeedlingPluginClassLoader$pantanal_client_release() {
        return this.pluginDexClassLoader;
    }

    public final void init(InitCallback initCallback, SeedlingInitConfig seedlingInitConfig) {
        Intrinsics.checkNotNullParameter(initCallback, "initCallback");
        Oh oh = Oh.b;
        ILog.DefaultImpls.i$default(oh, TAG, "Start init plugin ", false, null, false, 0, false, null, 252, null);
        registerPluginContextConfigChange$pantanal_client_release();
        AbstractC0212gk.a("panta:sdk:PluginManager.initPluginFiles");
        int iInitPluginFiles = SeedlingSdkPluginFileUtils.initPluginFiles(seedlingInitConfig);
        AbstractC0212gk.b();
        if (iInitPluginFiles == 1010 || iInitPluginFiles == 1011) {
            doInit$default(this, initCallback, false, seedlingInitConfig, 2, null);
            return;
        }
        switch (iInitPluginFiles) {
            case 1000:
                reportInitFail$default(this, 1000, "plugin copy error", initCallback, null, 8, null);
                break;
            case 1001:
                reportInitFail$default(this, 1001, "plugin verify error", initCallback, null, 8, null);
                break;
            case 1002:
                reportInitFail$default(this, 1002, "throw exception during init plugin files", initCallback, null, 8, null);
                break;
            default:
                ILog.DefaultImpls.e$default(oh, TAG, com.heytap.log.a.e(iInitPluginFiles, "init error, because ", " is not exist, maybe the code is not correct"), false, null, false, 0, false, null, 252, null);
                break;
        }
    }

    public final boolean isPluginSupportFeature$pantanal_client_release(int i) {
        Object objA;
        boolean zIsPluginSupportFeature;
        String strH = AbstractC0517rj.h(i, "isPluginSupportFeature feature:");
        try {
            IInitManager iInitManagerLoadInitManager = loadInitManager();
            if (iInitManagerLoadInitManager != null) {
                zIsPluginSupportFeature = iInitManagerLoadInitManager.isPluginSupportFeature(i);
            } else {
                ILog.DefaultImpls.w$default(Oh.b, TAG, strH + ", get result is null, so return false", false, null, false, 0, false, null, 252, null);
                zIsPluginSupportFeature = false;
            }
            objA = Boolean.valueOf(zIsPluginSupportFeature);
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, strH + ", pluginSdkVersionCode:" + this.pluginVersionCode + ", maybe version is not compatible, errorMsg:" + thA.getMessage(), false, null, false, 0, false, null, 252, null);
        }
        Boolean bool = Boolean.FALSE;
        if (objA instanceof Result.Failure) {
            objA = bool;
        }
        return ((Boolean) objA).booleanValue();
    }

    public final void notifyHostBlurAbilityChanged(boolean z, boolean z2, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        Oh oh = Oh.b;
        StringBuilder sbN = AbstractC0517rj.n("notifyHostBlurAbilityChanged begin,supportBlur=", z, ",isLightColor=", z2, ",extras=");
        sbN.append(extras);
        ILog.DefaultImpls.w$default(oh, TAG, sbN.toString(), false, null, false, 0, false, null, 252, null);
        if (!isPluginSupportFeature$pantanal_client_release(3)) {
            ILog.DefaultImpls.w$default(oh, TAG, "notifyHostBlurAbilityChanged just return,plugin is old.", false, null, false, 0, false, null, 252, null);
            return;
        }
        try {
            IInitManager iInitManagerLoadInitManager = loadInitManager();
            if (iInitManagerLoadInitManager == null) {
                ILog.DefaultImpls.e$default(oh, TAG, "notifyHostBlurAbilityChanged failed,initManager is null.", false, null, false, 0, false, null, 252, null);
            } else {
                iInitManagerLoadInitManager.notifyHostBlurAbilityChanged(z, z2, extras);
            }
            Unit unit = Unit.a;
        } catch (Throwable th) {
            b.a(th);
        }
    }

    @Override // com.oplus.pantanal.plugin.PluginUpdateCallback
    public void onPluginCheckUpdateResult(int i, int i2) {
        PluginUpdateCallback.DefaultImpls.onPluginCheckUpdateResult(this, i, i2);
    }

    @Override // com.oplus.pantanal.plugin.PluginUpdateCallback
    public void onPluginUpdated() {
    }

    public final void onTrimMemory(int i) {
        invokeOnTrimMemory(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object quit$pantanal_client_release(Continuation<? super Unit> continuation) {
        PluginManager$quit$1 pluginManager$quit$1;
        Object objA;
        PluginManager pluginManager = this;
        if (continuation instanceof PluginManager$quit$1) {
            pluginManager$quit$1 = (PluginManager$quit$1) continuation;
            int i = pluginManager$quit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                pluginManager$quit$1.label = i - Integer.MIN_VALUE;
            } else {
                pluginManager$quit$1 = new PluginManager$quit$1(pluginManager, continuation);
            }
        } else {
            pluginManager$quit$1 = new PluginManager$quit$1(pluginManager, continuation);
        }
        Object obj = pluginManager$quit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = pluginManager$quit$1.label;
        if (i2 == 0) {
            b.b(obj);
            R8 r8 = R8.a;
            Vh.d(Nf.a.getClass());
            Companion.getSInstance().pluginDexClassLoader = null;
            pluginManager$quit$1.L$0 = pluginManager;
            pluginManager$quit$1.label = 1;
            if (G8.a(SDK_DELAY_QUIT, pluginManager$quit$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pluginManager = (PluginManager) pluginManager$quit$1.L$0;
            b.b(obj);
        }
        PluginManager pluginManager2 = pluginManager;
        try {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "quit() initManager=" + pluginManager2.initManager + " ", false, null, false, 0, false, null, 252, null);
            PluginContext pluginContext = pluginManager2.pluginContext;
            if (pluginContext != null) {
                IInitManager iInitManager = pluginManager2.initManager;
                if (iInitManager != null) {
                    iInitManager.quitSdk(pluginContext);
                }
                pluginManager2.initManager = null;
                objA = Unit.a;
            } else {
                objA = null;
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, "quit() exception=" + thA, false, null, false, 0, false, null, 252, null);
        }
        pluginManager2.pluginContext = null;
        return Unit.a;
    }

    public final void registerPluginContextConfigChange$pantanal_client_release() {
        Object objA;
        try {
            SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
            seedlingSdk.getSAppContext$pantanal_client_release().unregisterComponentCallbacks(this.hostConfigurationChangedCallback);
            seedlingSdk.getSAppContext$pantanal_client_release().registerComponentCallbacks(this.hostConfigurationChangedCallback);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, com.heytap.log.a.B("registerPluginContextConfigChange error ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }

    public final void release() {
        ILog.DefaultImpls.d$default(Oh.b, TAG, "release begin,seedlingManagerMap = " + this.seedlingManagerMap, false, null, false, 0, false, null, 252, null);
        Collection<ISeedlingManager> collectionValues = this.seedlingManagerMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "seedlingManagerMap.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((ISeedlingManager) it.next()).release();
        }
        this.seedlingManagerMap.clear();
        invokeReleaseSdk();
        unregisterPluginContextConfigChange$pantanal_client_release();
        ILog.DefaultImpls.d$default(Oh.b, TAG, "pluginDexClassLoader:" + Companion.getSInstance().pluginDexClassLoader, false, null, false, 0, false, null, 252, null);
    }

    public final void releaseSeedlingManager(int i) {
        Unit unit;
        String strH = AbstractC0517rj.h(i, "releaseSeedlingManager, entranceType:");
        ISeedlingManager iSeedlingManagerRemove = this.seedlingManagerMap.remove(Integer.valueOf(i));
        if (iSeedlingManagerRemove != null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.f(strH, ", Start release seedling manager."), false, null, false, 0, false, null, 252, null);
            iSeedlingManagerRemove.release();
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, com.heytap.log.a.f(strH, ", seedlingManager is null, ignore"), false, null, false, 0, false, null, 252, null);
        }
    }

    public final void reportPluginFileInitExecution(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String pkgName = SeedlingSdk.INSTANCE.getSAppContext$pantanal_client_release().getPackageName();
        String strF = com.heytap.log.a.f(com.heytap.log.a.C("reportPluginFileInitExecution pkgName:", pkgName, "[1.3.180] "), message);
        ILog.DefaultImpls.e$default(Oh.b, TAG, strF, false, null, false, 0, false, null, 252, null);
        Intrinsics.checkNotNullExpressionValue(pkgName, "pkgName");
        reportStatistics(StatisticsTrackUtil.EVENT_ID_PLUGIN_INIT, pkgName, strF);
    }

    public final void unregisterPluginContextConfigChange$pantanal_client_release() {
        Object objA;
        Oh oh = Oh.b;
        SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
        ILog.DefaultImpls.i$default(oh, TAG, "unregisterPluginContextConfigChange SeedlingSdk.sAppContext:" + seedlingSdk.getSAppContext$pantanal_client_release() + "sAppContext.applicationContext: " + seedlingSdk.getSAppContext$pantanal_client_release().getApplicationContext(), false, null, false, 0, false, null, 252, null);
        try {
            seedlingSdk.getSAppContext$pantanal_client_release().unregisterComponentCallbacks(this.hostConfigurationChangedCallback);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, TAG, com.heytap.log.a.B("unregister hostConfigurationChangedCallback error ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }

    private PluginManager() {
        this.seedlingManagerMap = new ConcurrentHashMap<>();
        this.hostConfigurationChangedCallback = new PluginManager$hostConfigurationChangedCallback$1(this);
    }

    @Override // com.oplus.pantanal.plugin.PluginUpdateCallback
    public void onPluginCheckUpdateResult(int i, int i2, int i3, long j) {
        PluginUpdateCallback.DefaultImpls.onPluginCheckUpdateResult(this, i, i2, i3, j);
    }

    private final void notifyHostBlurAbilityChanged(SeedlingInitConfig seedlingInitConfig) {
        if (seedlingInitConfig == null) {
            ILog.DefaultImpls.w$default(Oh.b, TAG, "notifyHostBlurAbilityChanged just return,initConfig is null.", false, null, false, 0, false, null, 252, null);
        } else {
            notifyHostBlurAbilityChanged(seedlingInitConfig.getNeedHostHandleCardBg(), seedlingInitConfig.isHostLightColor(), seedlingInitConfig.getExtrasDataToEngine());
        }
    }
}
