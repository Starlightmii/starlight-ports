package com.oplus.seedling.sdk.plugin.classloader;

import com.oplus.pantanal.plugin.classloader.PantaBaseDexClassLoader;
import com.oplus.pantanal.plugin.classloader.PantaBaseDexClassLoaderKt;
import com.oplus.seedling.sdk.SeedlingInitConfig;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.L6;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingClassLoader extends PantaBaseDexClassLoader {
    private static final String CHANNEL_CLASS_PREFIX = "com.oplus.channel.server.";
    public static final Companion Companion = new Companion(null);
    private static final String SEEDLING_CLASS_PREFIX = "com.oplus.seedling.sdk.";
    private static final String TAG = "SeedlingClassLoader";
    private long createDate;
    private final String dexPath;
    private final ClassLoader mHostClassLoader;
    private final SeedlingInitConfig mSeedlingInitConfig;
    private final Set<String> pantaInterfacePackages;
    private final Set<String> serviceDecisionApiClasses;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeedlingClassLoader(String dexPath, String filePath, String nativeLibPath, ClassLoader mHostClassLoader, SeedlingInitConfig seedlingInitConfig) {
        super(dexPath, filePath, nativeLibPath, PantaBaseDexClassLoaderKt.calLCAParentClassLoader(mHostClassLoader, seedlingInitConfig != null ? seedlingInitConfig.getDeltaOfLCAParentClassLoader() : 1));
        Intrinsics.checkNotNullParameter(dexPath, "dexPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(nativeLibPath, "nativeLibPath");
        Intrinsics.checkNotNullParameter(mHostClassLoader, "mHostClassLoader");
        this.dexPath = dexPath;
        this.mHostClassLoader = mHostClassLoader;
        this.mSeedlingInitConfig = seedlingInitConfig;
        this.createDate = System.currentTimeMillis();
        this.serviceDecisionApiClasses = AbstractC0594uc.E("pantanal.decision.DecisionCardConfig", "pantanal.decision.DecisionObserver", "pantanal.decision.IServiceDecision", "pantanal.decision.PantaSceneInfo", "pantanal.decision.PantaSceneListObserver", "pantanal.decision.SeedlingServiceInfo", "pantanal.decision.ServiceInfo", "pantanal.decision.StatisticsBean");
        this.pantaInterfacePackages = AbstractC0594uc.E("pantanal.app.", "pantanal.annotaions.");
    }

    private final boolean shouldUseHostClassLoaderToLoadClass(String str) {
        if ((str == null || !StringsKt__StringsJVMKt.startsWith$default(str, SEEDLING_CLASS_PREFIX, false, 2, null)) && ((str == null || !StringsKt__StringsJVMKt.startsWith$default(str, CHANNEL_CLASS_PREFIX, false, 2, null)) && ((str == null || !StringsKt__StringsJVMKt.startsWith$default(str, PantaBaseDexClassLoader.FUNCTION, false, 2, null)) && !L6.a0(this.serviceDecisionApiClasses, str)))) {
            for (String str2 : this.pantaInterfacePackages) {
                if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
                }
            }
            return false;
        }
        return true;
    }

    public final long getCreateDate() {
        return this.createDate;
    }

    public final Set<String> getPantaInterfacePackages() {
        return this.pantaInterfacePackages;
    }

    public final Set<String> getServiceDecisionApiClasses() {
        return this.serviceDecisionApiClasses;
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str) throws ClassNotFoundException {
        PantaBaseDexClassLoader.Companion.ensureFileReadOnly(this.dexPath);
        if (shouldUseHostClassLoaderToLoadClass(str)) {
            Class<?> clazz = this.mHostClassLoader.loadClass(str);
            Intrinsics.checkNotNullExpressionValue(clazz, "clazz");
            return clazz;
        }
        Class<?> clazz2 = super.loadClass(str);
        Intrinsics.checkNotNullExpressionValue(clazz2, "clazz");
        return clazz2;
    }

    public final void setCreateDate(long j) {
        this.createDate = j;
    }
}
