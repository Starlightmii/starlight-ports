package com.oplus.systemui.plugins.r8;

import com.oplus.seedling.sdk.SeedlingInitConfig;
import com.oplus.seedling.sdk.entity.EngineType;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.Configuration;
import pantanal.app.seedling.SeedingEngineType;

/* JADX INFO: loaded from: classes.dex */
public abstract class Rk {
    /* JADX WARN: Code duplicated, block: B:11:0x0024  */
    public static final SeedlingInitConfig a(Configuration configuration) {
        EngineType engineType;
        SeedingEngineType seedingEngineType;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        SeedlingInitConfig.Builder builder = new SeedlingInitConfig.Builder();
        Vk seedingConfiguration = configuration.getSeedingConfiguration();
        if (seedingConfiguration == null || (seedingEngineType = seedingConfiguration.a) == null) {
            engineType = EngineType.STANDARD;
        } else {
            Intrinsics.checkNotNullParameter(seedingEngineType, "<this>");
            engineType = seedingEngineType == SeedingEngineType.Standard ? EngineType.STANDARD : EngineType.LITE;
            if (engineType == null) {
                engineType = EngineType.STANDARD;
            }
        }
        return builder.engineType(engineType).supportInteruptCreatingSeedlingCard(configuration.getSupportInterruptLoadingSeedlingCard()).isContextLoadedByAppDefaultClassLoader(configuration.isContextLoadedByAppDefaultClassLoader()).hostClassLoader(configuration.getHostClassLoader()).deltaOfLCAParentClassLoader(configuration.getDeltaOfLCAParentClassLoader()).initViaPantacardSdk(true).needHostHandleCardBg(configuration.getNeedHostHandleCardBg()).isHostLightColor(configuration.isHostLightColor()).extrasDataToEngine(configuration.getExtrasDataToEngine()).checkForceCopySwitch(configuration.getCheckForceCopySwitch()).entranceType(configuration.getEntrance().getEntranceType()).isSupportAddParamsToIntent(configuration.isSupportAddParamsToIntent()).extrasDataToEngine(configuration.getExtrasDataToPlugin()).build();
    }
}
