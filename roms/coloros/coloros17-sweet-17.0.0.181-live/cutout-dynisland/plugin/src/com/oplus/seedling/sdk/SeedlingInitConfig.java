package com.oplus.seedling.sdk;

import com.heytap.log.a;
import com.oplus.seedling.sdk.entity.EngineType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingInitConfig {
    private Builder builder;
    private boolean checkForceCopySwitch;
    private int deltaOfLCAParentClassLoader;
    private final EngineType engineType;
    private final String entranceAuthorityName;
    private int entranceType;
    private Map<String, Object> extrasDataToEngine;
    private Map<String, ? extends Object> extrasDataToPlugin;
    private ClassLoader hostClassLoader;
    private boolean initViaPantacardSdk;
    private boolean isContextLoadedByAppDefaultClassLoader;
    private boolean isHostLightColor;
    private boolean isSupportAddParamsToIntent;
    private boolean needHostHandleCardBg;
    private final boolean shouldNotifyCardServiceToInit;
    private boolean supportInteruptCreatingSeedlingCard;

    public static final class Builder {
        private ClassLoader hostClassLoader;
        private boolean initViaPantacardSdk;
        private boolean isSupportAddParamsToIntent;
        private boolean needHostHandleCardBg;
        private boolean shouldNotifyCardServiceToInit;
        private boolean supportInteruptCreatingSeedlingCard;
        private EngineType engineType = EngineType.STANDARD;
        private String entranceAuthorityName = "";
        private boolean isContextLoadedByAppDefaultClassLoader = true;
        private int deltaOfLCAParentClassLoader = 1;
        private boolean isHostLightColor = true;
        private Map<String, Object> extrasDataToEngine = new LinkedHashMap();
        private boolean checkForceCopySwitch = true;
        private int entranceType = -1;
        private Map<String, ? extends Object> extrasDataToPlugin = new LinkedHashMap();

        public final SeedlingInitConfig build() {
            return new SeedlingInitConfig(this);
        }

        public final Builder checkForceCopySwitch(boolean z) {
            this.checkForceCopySwitch = z;
            return this;
        }

        public final Builder deltaOfLCAParentClassLoader(int i) {
            this.deltaOfLCAParentClassLoader = i;
            return this;
        }

        public final Builder engineType(EngineType engineType) {
            Intrinsics.checkNotNullParameter(engineType, "engineType");
            this.engineType = engineType;
            return this;
        }

        public final Builder entranceAuthorityName(String entranceAuthorityName) {
            Intrinsics.checkNotNullParameter(entranceAuthorityName, "entranceAuthorityName");
            this.entranceAuthorityName = entranceAuthorityName;
            return this;
        }

        public final Builder entranceType(int i) {
            this.entranceType = i;
            return this;
        }

        public final Builder extrasDataToEngine(Map<String, ? extends Object> extrasDataToEngine) {
            Intrinsics.checkNotNullParameter(extrasDataToEngine, "extrasDataToEngine");
            this.extrasDataToEngine.putAll(extrasDataToEngine);
            return this;
        }

        public final Builder extrasDataToPlugin(Map<String, ? extends Object> extrasDataToPlugin) {
            Intrinsics.checkNotNullParameter(extrasDataToPlugin, "extrasDataToPlugin");
            this.extrasDataToPlugin = extrasDataToPlugin;
            return this;
        }

        public final boolean getCheckForceCopySwitch$pantanal_client_release() {
            return this.checkForceCopySwitch;
        }

        public final int getDeltaOfLCAParentClassLoader$pantanal_client_release() {
            return this.deltaOfLCAParentClassLoader;
        }

        public final EngineType getEngineType$pantanal_client_release() {
            return this.engineType;
        }

        public final String getEntranceAuthorityName$pantanal_client_release() {
            return this.entranceAuthorityName;
        }

        public final int getEntranceType$pantanal_client_release() {
            return this.entranceType;
        }

        public final Map<String, Object> getExtrasDataToEngine$pantanal_client_release() {
            return this.extrasDataToEngine;
        }

        public final Map<String, Object> getExtrasDataToPlugin$pantanal_client_release() {
            return this.extrasDataToPlugin;
        }

        public final ClassLoader getHostClassLoader$pantanal_client_release() {
            return this.hostClassLoader;
        }

        public final boolean getInitViaPantacardSdk$pantanal_client_release() {
            return this.initViaPantacardSdk;
        }

        public final boolean getNeedHostHandleCardBg$pantanal_client_release() {
            return this.needHostHandleCardBg;
        }

        public final boolean getShouldNotifyCardServiceToInit$pantanal_client_release() {
            return this.shouldNotifyCardServiceToInit;
        }

        public final boolean getSupportInteruptCreatingSeedlingCard$pantanal_client_release() {
            return this.supportInteruptCreatingSeedlingCard;
        }

        public final Builder hostClassLoader(ClassLoader classLoader) {
            this.hostClassLoader = classLoader;
            return this;
        }

        public final Builder initViaPantacardSdk(boolean z) {
            this.initViaPantacardSdk = z;
            return this;
        }

        public final Builder isContextLoadedByAppDefaultClassLoader(boolean z) {
            this.isContextLoadedByAppDefaultClassLoader = z;
            return this;
        }

        public final boolean isContextLoadedByAppDefaultClassLoader$pantanal_client_release() {
            return this.isContextLoadedByAppDefaultClassLoader;
        }

        public final Builder isHostLightColor(boolean z) {
            this.isHostLightColor = z;
            return this;
        }

        public final boolean isHostLightColor$pantanal_client_release() {
            return this.isHostLightColor;
        }

        public final Builder isSupportAddParamsToIntent(boolean z) {
            this.isSupportAddParamsToIntent = z;
            return this;
        }

        public final boolean isSupportAddParamsToIntent$pantanal_client_release() {
            return this.isSupportAddParamsToIntent;
        }

        public final Builder needHostHandleCardBg(boolean z) {
            this.needHostHandleCardBg = z;
            return this;
        }

        public final void setCheckForceCopySwitch$pantanal_client_release(boolean z) {
            this.checkForceCopySwitch = z;
        }

        public final void setContextLoadedByAppDefaultClassLoader$pantanal_client_release(boolean z) {
            this.isContextLoadedByAppDefaultClassLoader = z;
        }

        public final void setDeltaOfLCAParentClassLoader$pantanal_client_release(int i) {
            this.deltaOfLCAParentClassLoader = i;
        }

        public final void setEngineType$pantanal_client_release(EngineType engineType) {
            Intrinsics.checkNotNullParameter(engineType, "<set-?>");
            this.engineType = engineType;
        }

        public final void setEntranceAuthorityName$pantanal_client_release(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.entranceAuthorityName = str;
        }

        public final void setEntranceType$pantanal_client_release(int i) {
            this.entranceType = i;
        }

        public final void setExtrasDataToEngine$pantanal_client_release(Map<String, Object> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.extrasDataToEngine = map;
        }

        public final void setExtrasDataToPlugin$pantanal_client_release(Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.extrasDataToPlugin = map;
        }

        public final void setHostClassLoader$pantanal_client_release(ClassLoader classLoader) {
            this.hostClassLoader = classLoader;
        }

        public final void setHostLightColor$pantanal_client_release(boolean z) {
            this.isHostLightColor = z;
        }

        public final void setInitViaPantacardSdk$pantanal_client_release(boolean z) {
            this.initViaPantacardSdk = z;
        }

        public final void setNeedHostHandleCardBg$pantanal_client_release(boolean z) {
            this.needHostHandleCardBg = z;
        }

        public final void setShouldNotifyCardServiceToInit$pantanal_client_release(boolean z) {
            this.shouldNotifyCardServiceToInit = z;
        }

        public final void setSupportAddParamsToIntent$pantanal_client_release(boolean z) {
            this.isSupportAddParamsToIntent = z;
        }

        public final void setSupportInteruptCreatingSeedlingCard$pantanal_client_release(boolean z) {
            this.supportInteruptCreatingSeedlingCard = z;
        }

        public final Builder shouldNotifyCardServiceToInit(boolean z) {
            this.shouldNotifyCardServiceToInit = z;
            return this;
        }

        public final Builder supportInteruptCreatingSeedlingCard(boolean z) {
            this.supportInteruptCreatingSeedlingCard = z;
            return this;
        }
    }

    public SeedlingInitConfig(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
        this.engineType = builder.getEngineType$pantanal_client_release();
        this.shouldNotifyCardServiceToInit = this.builder.getShouldNotifyCardServiceToInit$pantanal_client_release();
        this.entranceAuthorityName = this.builder.getEntranceAuthorityName$pantanal_client_release();
        this.supportInteruptCreatingSeedlingCard = this.builder.getSupportInteruptCreatingSeedlingCard$pantanal_client_release();
        this.isContextLoadedByAppDefaultClassLoader = this.builder.isContextLoadedByAppDefaultClassLoader$pantanal_client_release();
        this.initViaPantacardSdk = this.builder.getInitViaPantacardSdk$pantanal_client_release();
        this.hostClassLoader = this.builder.getHostClassLoader$pantanal_client_release();
        this.deltaOfLCAParentClassLoader = this.builder.getDeltaOfLCAParentClassLoader$pantanal_client_release();
        this.needHostHandleCardBg = this.builder.getNeedHostHandleCardBg$pantanal_client_release();
        this.isHostLightColor = this.builder.isHostLightColor$pantanal_client_release();
        this.extrasDataToEngine = this.builder.getExtrasDataToEngine$pantanal_client_release();
        this.checkForceCopySwitch = this.builder.getCheckForceCopySwitch$pantanal_client_release();
        this.entranceType = this.builder.getEntranceType$pantanal_client_release();
        this.isSupportAddParamsToIntent = this.builder.isSupportAddParamsToIntent$pantanal_client_release();
        this.extrasDataToPlugin = this.builder.getExtrasDataToPlugin$pantanal_client_release();
    }

    public static /* synthetic */ SeedlingInitConfig copy$default(SeedlingInitConfig seedlingInitConfig, Builder builder, int i, Object obj) {
        if ((i & 1) != 0) {
            builder = seedlingInitConfig.builder;
        }
        return seedlingInitConfig.copy(builder);
    }

    public final Builder component1() {
        return this.builder;
    }

    public final SeedlingInitConfig copy(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return new SeedlingInitConfig(builder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SeedlingInitConfig) && Intrinsics.areEqual(this.builder, ((SeedlingInitConfig) obj).builder);
    }

    public final Builder getBuilder() {
        return this.builder;
    }

    public final boolean getCheckForceCopySwitch() {
        return this.checkForceCopySwitch;
    }

    public final int getDeltaOfLCAParentClassLoader() {
        return this.deltaOfLCAParentClassLoader;
    }

    public final EngineType getEngineType() {
        return this.engineType;
    }

    public final String getEntranceAuthorityName() {
        return this.entranceAuthorityName;
    }

    public final int getEntranceType() {
        return this.entranceType;
    }

    public final Map<String, Object> getExtrasDataToEngine() {
        return this.extrasDataToEngine;
    }

    public final Map<String, Object> getExtrasDataToPlugin() {
        return this.extrasDataToPlugin;
    }

    public final ClassLoader getHostClassLoader() {
        return this.hostClassLoader;
    }

    public final boolean getInitViaPantacardSdk() {
        return this.initViaPantacardSdk;
    }

    public final boolean getNeedHostHandleCardBg() {
        return this.needHostHandleCardBg;
    }

    public final boolean getShouldNotifyCardServiceToInit() {
        return this.shouldNotifyCardServiceToInit;
    }

    public final boolean getSupportInteruptCreatingSeedlingCard() {
        return this.supportInteruptCreatingSeedlingCard;
    }

    public int hashCode() {
        return this.builder.hashCode();
    }

    public final boolean isContextLoadedByAppDefaultClassLoader() {
        return this.isContextLoadedByAppDefaultClassLoader;
    }

    public final boolean isHostLightColor() {
        return this.isHostLightColor;
    }

    public final boolean isSupportAddParamsToIntent() {
        return this.isSupportAddParamsToIntent;
    }

    public final void setBuilder(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<set-?>");
        this.builder = builder;
    }

    public final void setCheckForceCopySwitch(boolean z) {
        this.checkForceCopySwitch = z;
    }

    public final void setContextLoadedByAppDefaultClassLoader(boolean z) {
        this.isContextLoadedByAppDefaultClassLoader = z;
    }

    public final void setDeltaOfLCAParentClassLoader(int i) {
        this.deltaOfLCAParentClassLoader = i;
    }

    public final void setEntranceType(int i) {
        this.entranceType = i;
    }

    public final void setExtrasDataToEngine(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extrasDataToEngine = map;
    }

    public final void setExtrasDataToPlugin(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extrasDataToPlugin = map;
    }

    public final void setHostClassLoader(ClassLoader classLoader) {
        this.hostClassLoader = classLoader;
    }

    public final void setHostLightColor(boolean z) {
        this.isHostLightColor = z;
    }

    public final void setInitViaPantacardSdk(boolean z) {
        this.initViaPantacardSdk = z;
    }

    public final void setNeedHostHandleCardBg(boolean z) {
        this.needHostHandleCardBg = z;
    }

    public final void setSupportAddParamsToIntent(boolean z) {
        this.isSupportAddParamsToIntent = z;
    }

    public final void setSupportInteruptCreatingSeedlingCard(boolean z) {
        this.supportInteruptCreatingSeedlingCard = z;
    }

    public String toString() {
        EngineType engineType = this.engineType;
        boolean z = this.shouldNotifyCardServiceToInit;
        String str = this.entranceAuthorityName;
        boolean z2 = this.isContextLoadedByAppDefaultClassLoader;
        boolean z3 = this.initViaPantacardSdk;
        boolean z4 = this.supportInteruptCreatingSeedlingCard;
        int i = this.deltaOfLCAParentClassLoader;
        boolean z5 = this.needHostHandleCardBg;
        boolean z6 = this.isHostLightColor;
        int i2 = this.entranceType;
        boolean z7 = this.checkForceCopySwitch;
        Map<String, Object> map = this.extrasDataToEngine;
        boolean z8 = this.isSupportAddParamsToIntent;
        Map<String, ? extends Object> map2 = this.extrasDataToPlugin;
        ClassLoader classLoader = this.hostClassLoader;
        StringBuilder sb = new StringBuilder("SeedlingInitConfig(engineType=");
        sb.append(engineType);
        sb.append(", shouldNotifyCardServiceToInit=");
        sb.append(z);
        sb.append(", entranceAuthorityName='");
        sb.append(str);
        sb.append("', isContextLoadedByAppDefaultClassLoader='");
        sb.append(z2);
        sb.append("', initViaPantacardSdk='");
        a.A(sb, z3, "', supportInteruptCreatingSeedlingCard=", z4, ",deltaOfLCAParentClassLoader='");
        sb.append(i);
        sb.append("', needHostHandleCardBg='");
        sb.append(z5);
        sb.append("', isHostLightColor='");
        sb.append(z6);
        sb.append("', entranceType='");
        sb.append(i2);
        sb.append(",checkForceCopySwitch='");
        sb.append(z7);
        sb.append(",extrasDataToEngine='");
        sb.append(map);
        sb.append("', isSupportAddParamsToIntent='");
        sb.append(z8);
        sb.append("', extrasDataToPlugin='");
        sb.append(map2);
        sb.append("', hostClassLoader='");
        sb.append(classLoader);
        sb.append("') ");
        return sb.toString();
    }
}
