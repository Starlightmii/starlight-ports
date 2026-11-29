package pantanal.app.bean;

import android.os.Bundle;
import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.InterfaceC0287jc;
import com.oplus.systemui.plugins.r8.Nc;
import com.oplus.systemui.plugins.r8.Vk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.ILaunchInterceptor;
import pantanal.app.ILaunchInterceptorV2;

/* JADX INFO: loaded from: classes.dex */
public final class Configuration {
    private Builder builder;
    private final Bundle bundle;
    private boolean checkForceCopySwitch;
    private int deltaOfLCAParentClassLoader;
    private boolean enableInstantCardView;
    private boolean enableV2Callback;
    private final Entrance entrance;
    private Map<String, ? extends Object> extrasDataToEngine;
    private Map<String, ? extends Object> extrasDataToPlugin;
    private ClassLoader hostClassLoader;
    private final Nc instantConfiguration;
    private boolean interceptorInstantCardReload;
    private boolean isContextLoadedByAppDefaultClassLoader;
    private boolean isHostLightColor;
    private boolean isSupportAddParamsToIntent;
    private boolean isSupportChildThread;
    private final Map<Entrance, ILaunchInterceptorV2> launchInterceptorMap;
    private final ILaunchInterceptor launcherInterceptor;
    private final int loadTimeout;
    private final InterfaceC0287jc logger;
    private final Mode mode;
    private boolean needHostHandleCardBg;
    private final Vk seedingConfiguration;
    private boolean shouldNotifyCardServiceToInit;
    private boolean shouldParseSeedlingUIData;
    private boolean shouldPreInitInstantSdk;
    private boolean shouldPreInitSeedlingPlugin;
    private final List<Entrance> supportEntranceList;
    private boolean supportInterruptLoadingSeedlingCard;
    private Boolean supportUseServiceDecisionFromPlugin;
    private final List<CardCategory> supportedCardCategory;

    public static final class Builder {
        private Bundle bundle;
        private boolean enableInstantCardView;
        private boolean enableV2Callback;
        private ClassLoader hostClassLoader;
        private Nc instantConfiguration;
        private boolean isSupportAddParamsToIntent;
        private boolean isSupportChildThread;
        private ILaunchInterceptor launcherInterceptor;
        private InterfaceC0287jc logger;
        private boolean needHostHandleCardBg;
        private Vk seedingConfiguration;
        private boolean shouldNotifyCardServiceToInit;
        private boolean shouldParseSeedlingUIData;
        private boolean shouldPreInitInstantSdk;
        private boolean shouldPreInitSeedlingPlugin;
        private boolean supportInterruptLoadingSeedlingCard;
        private Boolean supportUseServiceDecisionFromPlugin;
        private Entrance entrance = Entrance.UNKNOWN;
        private List<Entrance> supportEntranceList = new ArrayList();
        private Map<Entrance, ILaunchInterceptorV2> launchInterceptorMap = new LinkedHashMap();
        private Mode mode = Mode.STANDARD;
        private List<? extends CardCategory> supportedCardCategory = new ArrayList();
        private int loadTimeout = -1;
        private boolean isContextLoadedByAppDefaultClassLoader = true;
        private int deltaOfLCAParentClassLoader = 1;
        private boolean isHostLightColor = true;
        private boolean checkForceCopySwitch = true;
        private Map<String, Object> extrasDataToEngine = new LinkedHashMap();
        private Map<String, ? extends Object> extrasDataToPlugin = new LinkedHashMap();
        private boolean interceptorInstantCardReload = true;

        public final Configuration build() {
            return new Configuration(this);
        }

        public final Builder checkForceCopySwitch(boolean z) {
            this.checkForceCopySwitch = z;
            return this;
        }

        public final Builder deltaOfLCAParentClassLoader(int i) {
            this.deltaOfLCAParentClassLoader = i;
            return this;
        }

        public final Builder enableInstantCardView(boolean z) {
            this.enableInstantCardView = z;
            return this;
        }

        public final Builder enableV2Callback(boolean z) {
            this.enableV2Callback = z;
            return this;
        }

        public final Builder entrance(int i) {
            this.entrance = Entrance.Companion.findByType(i);
            return this;
        }

        public final Builder entranceToLauncherInterceptorMap(Map<Entrance, ? extends ILaunchInterceptorV2> entranceToLauncherInterceptorMap) {
            Intrinsics.checkNotNullParameter(entranceToLauncherInterceptorMap, "entranceToLauncherInterceptorMap");
            this.launchInterceptorMap.clear();
            this.launchInterceptorMap.putAll(entranceToLauncherInterceptorMap);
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

        public final Bundle getBundle$pantanal_interface_release() {
            return this.bundle;
        }

        public final boolean getCheckForceCopySwitch$pantanal_interface_release() {
            return this.checkForceCopySwitch;
        }

        public final int getDeltaOfLCAParentClassLoader$pantanal_interface_release() {
            return this.deltaOfLCAParentClassLoader;
        }

        public final boolean getEnableInstantCardView$pantanal_interface_release() {
            return this.enableInstantCardView;
        }

        public final boolean getEnableV2Callback$pantanal_interface_release() {
            return this.enableV2Callback;
        }

        public final Entrance getEntrance$pantanal_interface_release() {
            return this.entrance;
        }

        public final Map<String, Object> getExtrasDataToEngine$pantanal_interface_release() {
            return this.extrasDataToEngine;
        }

        public final Map<String, Object> getExtrasDataToPlugin$pantanal_interface_release() {
            return this.extrasDataToPlugin;
        }

        public final ClassLoader getHostClassLoader$pantanal_interface_release() {
            return this.hostClassLoader;
        }

        public final Nc getInstantConfiguration$pantanal_interface_release() {
            return null;
        }

        public final boolean getInterceptorInstantCardReload$pantanal_interface_release() {
            return this.interceptorInstantCardReload;
        }

        public final Map<Entrance, ILaunchInterceptorV2> getLaunchInterceptorMap$pantanal_interface_release() {
            return this.launchInterceptorMap;
        }

        public final ILaunchInterceptor getLauncherInterceptor$pantanal_interface_release() {
            return this.launcherInterceptor;
        }

        public final int getLoadTimeout$pantanal_interface_release() {
            return this.loadTimeout;
        }

        public final InterfaceC0287jc getLogger$pantanal_interface_release() {
            return null;
        }

        public final Mode getMode$pantanal_interface_release() {
            return this.mode;
        }

        public final boolean getNeedHostHandleCardBg$pantanal_interface_release() {
            return this.needHostHandleCardBg;
        }

        public final Vk getSeedingConfiguration$pantanal_interface_release() {
            return this.seedingConfiguration;
        }

        public final boolean getShouldNotifyCardServiceToInit$pantanal_interface_release() {
            return this.shouldNotifyCardServiceToInit;
        }

        public final boolean getShouldParseSeedlingUIData$pantanal_interface_release() {
            return this.shouldParseSeedlingUIData;
        }

        public final boolean getShouldPreInitInstantSdk$pantanal_interface_release() {
            return this.shouldPreInitInstantSdk;
        }

        public final boolean getShouldPreInitSeedlingPlugin$pantanal_interface_release() {
            return this.shouldPreInitSeedlingPlugin;
        }

        public final List<Entrance> getSupportEntranceList$pantanal_interface_release() {
            return this.supportEntranceList;
        }

        public final boolean getSupportInterruptLoadingSeedlingCard$pantanal_interface_release() {
            return this.supportInterruptLoadingSeedlingCard;
        }

        public final Boolean getSupportUseServiceDecisionFromPlugin$pantanal_interface_release() {
            return this.supportUseServiceDecisionFromPlugin;
        }

        public final List<CardCategory> getSupportedCardCategory$pantanal_interface_release() {
            return this.supportedCardCategory;
        }

        public final Builder hostClassLoader(ClassLoader hostClassLoader) {
            Intrinsics.checkNotNullParameter(hostClassLoader, "hostClassLoader");
            this.hostClassLoader = hostClassLoader;
            return this;
        }

        public final Builder instantConfiguration(Nc configuration) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            return this;
        }

        public final Builder interceptorInstantCardReload(boolean z) {
            this.interceptorInstantCardReload = z;
            return this;
        }

        public final Builder isContextLoadedByAppDefaultClassLoader(boolean z) {
            this.isContextLoadedByAppDefaultClassLoader = z;
            return this;
        }

        public final boolean isContextLoadedByAppDefaultClassLoader$pantanal_interface_release() {
            return this.isContextLoadedByAppDefaultClassLoader;
        }

        public final Builder isHostLightColor(boolean z) {
            this.isHostLightColor = z;
            return this;
        }

        public final boolean isHostLightColor$pantanal_interface_release() {
            return this.isHostLightColor;
        }

        public final Builder isSupportAddParamsToIntent(boolean z) {
            this.isSupportAddParamsToIntent = z;
            return this;
        }

        public final boolean isSupportAddParamsToIntent$pantanal_interface_release() {
            return this.isSupportAddParamsToIntent;
        }

        public final Builder isSupportChildThread(boolean z) {
            this.isSupportChildThread = z;
            return this;
        }

        public final boolean isSupportChildThread$pantanal_interface_release() {
            return this.isSupportChildThread;
        }

        public final Builder launchInterceptor(ILaunchInterceptor interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.launcherInterceptor = interceptor;
            return this;
        }

        public final Builder loadTimeout(int i) {
            this.loadTimeout = i;
            return this;
        }

        public final Builder logger(InterfaceC0287jc logger) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            return this;
        }

        public final Builder needHostHandleCardBg(boolean z) {
            this.needHostHandleCardBg = z;
            return this;
        }

        public final Builder seedlingConfiguration(Vk configuration) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            this.seedingConfiguration = configuration;
            return this;
        }

        public final Builder setBundle(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.bundle = bundle;
            return this;
        }

        public final void setBundle$pantanal_interface_release(Bundle bundle) {
            this.bundle = bundle;
        }

        public final void setCheckForceCopySwitch$pantanal_interface_release(boolean z) {
            this.checkForceCopySwitch = z;
        }

        public final void setContextLoadedByAppDefaultClassLoader$pantanal_interface_release(boolean z) {
            this.isContextLoadedByAppDefaultClassLoader = z;
        }

        public final void setDeltaOfLCAParentClassLoader$pantanal_interface_release(int i) {
            this.deltaOfLCAParentClassLoader = i;
        }

        public final void setEnableInstantCardView$pantanal_interface_release(boolean z) {
            this.enableInstantCardView = z;
        }

        public final void setEnableV2Callback$pantanal_interface_release(boolean z) {
            this.enableV2Callback = z;
        }

        public final void setEntrance$pantanal_interface_release(Entrance entrance) {
            Intrinsics.checkNotNullParameter(entrance, "<set-?>");
            this.entrance = entrance;
        }

        public final void setExtrasDataToEngine$pantanal_interface_release(Map<String, Object> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.extrasDataToEngine = map;
        }

        public final void setExtrasDataToPlugin$pantanal_interface_release(Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.extrasDataToPlugin = map;
        }

        public final void setHostClassLoader$pantanal_interface_release(ClassLoader classLoader) {
            this.hostClassLoader = classLoader;
        }

        public final void setHostLightColor$pantanal_interface_release(boolean z) {
            this.isHostLightColor = z;
        }

        public final void setInstantConfiguration$pantanal_interface_release(Nc nc) {
        }

        public final void setInterceptorInstantCardReload$pantanal_interface_release(boolean z) {
            this.interceptorInstantCardReload = z;
        }

        public final void setLaunchInterceptorMap$pantanal_interface_release(Map<Entrance, ILaunchInterceptorV2> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.launchInterceptorMap = map;
        }

        public final void setLauncherInterceptor$pantanal_interface_release(ILaunchInterceptor iLaunchInterceptor) {
            this.launcherInterceptor = iLaunchInterceptor;
        }

        public final void setLoadTimeout$pantanal_interface_release(int i) {
            this.loadTimeout = i;
        }

        public final void setLogger$pantanal_interface_release(InterfaceC0287jc interfaceC0287jc) {
        }

        public final Builder setMode(Mode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.mode = mode;
            return this;
        }

        public final void setMode$pantanal_interface_release(Mode mode) {
            Intrinsics.checkNotNullParameter(mode, "<set-?>");
            this.mode = mode;
        }

        public final void setNeedHostHandleCardBg$pantanal_interface_release(boolean z) {
            this.needHostHandleCardBg = z;
        }

        public final void setSeedingConfiguration$pantanal_interface_release(Vk vk) {
            this.seedingConfiguration = vk;
        }

        public final void setShouldNotifyCardServiceToInit$pantanal_interface_release(boolean z) {
            this.shouldNotifyCardServiceToInit = z;
        }

        public final void setShouldParseSeedlingUIData$pantanal_interface_release(boolean z) {
            this.shouldParseSeedlingUIData = z;
        }

        public final void setShouldPreInitInstantSdk$pantanal_interface_release(boolean z) {
            this.shouldPreInitInstantSdk = z;
        }

        public final void setShouldPreInitSeedlingPlugin$pantanal_interface_release(boolean z) {
            this.shouldPreInitSeedlingPlugin = z;
        }

        public final void setSupportAddParamsToIntent$pantanal_interface_release(boolean z) {
            this.isSupportAddParamsToIntent = z;
        }

        public final void setSupportChildThread$pantanal_interface_release(boolean z) {
            this.isSupportChildThread = z;
        }

        public final void setSupportEntranceList$pantanal_interface_release(List<Entrance> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.supportEntranceList = list;
        }

        public final void setSupportInterruptLoadingSeedlingCard$pantanal_interface_release(boolean z) {
            this.supportInterruptLoadingSeedlingCard = z;
        }

        public final void setSupportUseServiceDecisionFromPlugin$pantanal_interface_release(Boolean bool) {
            this.supportUseServiceDecisionFromPlugin = bool;
        }

        public final void setSupportedCardCategory$pantanal_interface_release(List<? extends CardCategory> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.supportedCardCategory = list;
        }

        public final Builder shouldNotifyCardServiceToInit(boolean z) {
            this.shouldNotifyCardServiceToInit = z;
            return this;
        }

        public final Builder shouldParseSeedlingUIData(boolean z) {
            this.shouldParseSeedlingUIData = z;
            return this;
        }

        public final Builder shouldPreInitInstantSdk(boolean z) {
            this.shouldPreInitInstantSdk = z;
            return this;
        }

        public final Builder shouldPreInitSeedlingPlugin(boolean z) {
            this.shouldPreInitSeedlingPlugin = z;
            return this;
        }

        public final Builder supportEntranceList(List<? extends Entrance> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.supportEntranceList.clear();
            this.supportEntranceList.addAll(list);
            return this;
        }

        public final Builder supportInterruptLoadingSeedlingCard(boolean z) {
            this.supportInterruptLoadingSeedlingCard = z;
            return this;
        }

        public final Builder supportUseServiceDecisionFromPlugin(boolean z) {
            this.supportUseServiceDecisionFromPlugin = Boolean.valueOf(z);
            return this;
        }

        public final Builder supportedCardCategory(List<? extends CardCategory> cardCategory) {
            Intrinsics.checkNotNullParameter(cardCategory, "cardCategory");
            this.supportedCardCategory = cardCategory;
            return this;
        }
    }

    public Configuration(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
        this.bundle = builder.getBundle$pantanal_interface_release();
        this.entrance = this.builder.getEntrance$pantanal_interface_release();
        this.supportEntranceList = this.builder.getSupportEntranceList$pantanal_interface_release();
        this.launchInterceptorMap = this.builder.getLaunchInterceptorMap$pantanal_interface_release();
        this.mode = this.builder.getMode$pantanal_interface_release();
        this.supportedCardCategory = this.builder.getSupportedCardCategory$pantanal_interface_release();
        this.loadTimeout = this.builder.getLoadTimeout$pantanal_interface_release();
        this.seedingConfiguration = this.builder.getSeedingConfiguration$pantanal_interface_release();
        this.builder.getInstantConfiguration$pantanal_interface_release();
        this.launcherInterceptor = this.builder.getLauncherInterceptor$pantanal_interface_release();
        this.builder.getLogger$pantanal_interface_release();
        this.shouldNotifyCardServiceToInit = this.builder.getShouldNotifyCardServiceToInit$pantanal_interface_release();
        this.supportInterruptLoadingSeedlingCard = this.builder.getSupportInterruptLoadingSeedlingCard$pantanal_interface_release();
        this.shouldPreInitSeedlingPlugin = this.builder.getShouldPreInitSeedlingPlugin$pantanal_interface_release();
        this.shouldPreInitInstantSdk = this.builder.getShouldPreInitInstantSdk$pantanal_interface_release();
        this.isContextLoadedByAppDefaultClassLoader = this.builder.isContextLoadedByAppDefaultClassLoader$pantanal_interface_release();
        this.shouldParseSeedlingUIData = this.builder.getShouldParseSeedlingUIData$pantanal_interface_release();
        this.hostClassLoader = this.builder.getHostClassLoader$pantanal_interface_release();
        this.deltaOfLCAParentClassLoader = this.builder.getDeltaOfLCAParentClassLoader$pantanal_interface_release();
        this.enableV2Callback = this.builder.getEnableV2Callback$pantanal_interface_release();
        this.isHostLightColor = this.builder.isHostLightColor$pantanal_interface_release();
        this.extrasDataToEngine = this.builder.getExtrasDataToEngine$pantanal_interface_release();
        this.checkForceCopySwitch = this.builder.getCheckForceCopySwitch$pantanal_interface_release();
        this.isSupportChildThread = this.builder.isSupportChildThread$pantanal_interface_release();
        this.enableInstantCardView = this.builder.getEnableInstantCardView$pantanal_interface_release();
        this.supportUseServiceDecisionFromPlugin = this.builder.getSupportUseServiceDecisionFromPlugin$pantanal_interface_release();
        this.isSupportAddParamsToIntent = this.builder.isSupportAddParamsToIntent$pantanal_interface_release();
        this.extrasDataToPlugin = this.builder.getExtrasDataToPlugin$pantanal_interface_release();
        this.interceptorInstantCardReload = this.builder.getInterceptorInstantCardReload$pantanal_interface_release();
    }

    public static /* synthetic */ Configuration copy$default(Configuration configuration, Builder builder, int i, Object obj) {
        if ((i & 1) != 0) {
            builder = configuration.builder;
        }
        return configuration.copy(builder);
    }

    public final Builder component1() {
        return this.builder;
    }

    public final Configuration copy(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return new Configuration(builder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Configuration) && Intrinsics.areEqual(this.builder, ((Configuration) obj).builder);
    }

    public final Builder getBuilder() {
        return this.builder;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final boolean getCheckForceCopySwitch() {
        return this.checkForceCopySwitch;
    }

    public final int getDeltaOfLCAParentClassLoader() {
        return this.deltaOfLCAParentClassLoader;
    }

    public final boolean getEnableInstantCardView() {
        return this.enableInstantCardView;
    }

    public final boolean getEnableV2Callback() {
        return this.enableV2Callback;
    }

    public final Entrance getEntrance() {
        return this.entrance;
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

    public final Nc getInstantConfiguration() {
        return null;
    }

    public final boolean getInterceptorInstantCardReload() {
        return this.interceptorInstantCardReload;
    }

    public final Map<Entrance, ILaunchInterceptorV2> getLaunchInterceptorMap() {
        return this.launchInterceptorMap;
    }

    public final ILaunchInterceptor getLauncherInterceptor() {
        return this.launcherInterceptor;
    }

    public final int getLoadTimeout() {
        return this.loadTimeout;
    }

    public final InterfaceC0287jc getLogger() {
        return null;
    }

    public final Mode getMode() {
        return this.mode;
    }

    public final boolean getNeedHostHandleCardBg() {
        return this.needHostHandleCardBg;
    }

    public final Vk getSeedingConfiguration() {
        return this.seedingConfiguration;
    }

    public final boolean getShouldNotifyCardServiceToInit() {
        return this.shouldNotifyCardServiceToInit;
    }

    public final boolean getShouldParseSeedlingUIData() {
        return this.shouldParseSeedlingUIData;
    }

    public final boolean getShouldPreInitInstantSdk() {
        return this.shouldPreInitInstantSdk;
    }

    public final boolean getShouldPreInitSeedlingPlugin() {
        return this.shouldPreInitSeedlingPlugin;
    }

    public final List<Entrance> getSupportEntranceList() {
        return this.supportEntranceList;
    }

    public final boolean getSupportInterruptLoadingSeedlingCard() {
        return this.supportInterruptLoadingSeedlingCard;
    }

    public final Boolean getSupportUseServiceDecisionFromPlugin() {
        return this.supportUseServiceDecisionFromPlugin;
    }

    public final List<CardCategory> getSupportedCardCategory() {
        return this.supportedCardCategory;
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

    public final boolean isSupportChildThread() {
        return this.isSupportChildThread;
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

    public final void setEnableInstantCardView(boolean z) {
        this.enableInstantCardView = z;
    }

    public final void setEnableV2Callback(boolean z) {
        this.enableV2Callback = z;
    }

    public final void setExtrasDataToEngine(Map<String, ? extends Object> map) {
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

    public final void setInterceptorInstantCardReload(boolean z) {
        this.interceptorInstantCardReload = z;
    }

    public final void setNeedHostHandleCardBg(boolean z) {
        this.needHostHandleCardBg = z;
    }

    public final void setShouldNotifyCardServiceToInit(boolean z) {
        this.shouldNotifyCardServiceToInit = z;
    }

    public final void setShouldParseSeedlingUIData(boolean z) {
        this.shouldParseSeedlingUIData = z;
    }

    public final void setShouldPreInitInstantSdk(boolean z) {
        this.shouldPreInitInstantSdk = z;
    }

    public final void setShouldPreInitSeedlingPlugin(boolean z) {
        this.shouldPreInitSeedlingPlugin = z;
    }

    public final void setSupportAddParamsToIntent(boolean z) {
        this.isSupportAddParamsToIntent = z;
    }

    public final void setSupportChildThread(boolean z) {
        this.isSupportChildThread = z;
    }

    public final void setSupportInterruptLoadingSeedlingCard(boolean z) {
        this.supportInterruptLoadingSeedlingCard = z;
    }

    public final void setSupportUseServiceDecisionFromPlugin(Boolean bool) {
        this.supportUseServiceDecisionFromPlugin = bool;
    }

    public String toString() {
        Entrance entrance = this.entrance;
        List<Entrance> list = this.supportEntranceList;
        Mode mode = this.mode;
        int i = this.loadTimeout;
        List<CardCategory> list2 = this.supportedCardCategory;
        boolean z = this.shouldNotifyCardServiceToInit;
        boolean z2 = this.shouldPreInitSeedlingPlugin;
        Vk vk = this.seedingConfiguration;
        boolean z3 = this.shouldParseSeedlingUIData;
        boolean z4 = this.needHostHandleCardBg;
        boolean z5 = this.isHostLightColor;
        Map<Entrance, ILaunchInterceptorV2> map = this.launchInterceptorMap;
        ILaunchInterceptor iLaunchInterceptor = this.launcherInterceptor;
        boolean z6 = this.enableV2Callback;
        boolean z7 = this.checkForceCopySwitch;
        boolean z8 = this.isSupportChildThread;
        boolean z9 = this.enableInstantCardView;
        Boolean bool = this.supportUseServiceDecisionFromPlugin;
        boolean z10 = this.isSupportAddParamsToIntent;
        Map<String, ? extends Object> map2 = this.extrasDataToPlugin;
        Map<String, ? extends Object> map3 = this.extrasDataToEngine;
        StringBuilder sb = new StringBuilder("Configuration(entrance=");
        sb.append(entrance);
        sb.append(", supportEntranceList=");
        sb.append(list);
        sb.append(", mode=");
        sb.append(mode);
        sb.append(", loadTimeout=");
        sb.append(i);
        sb.append(", supportedCardCategory=");
        sb.append(list2);
        sb.append(",shouldNotifyCardServiceToInit=");
        sb.append(z);
        sb.append(", shouldPreInitSeedlingPlugin=");
        sb.append(z2);
        sb.append(", seedingConfiguration=");
        sb.append(vk);
        sb.append(", instantConfiguration=null,shouldParseSeedlingUIData=");
        a.A(sb, z3, ",needHostHandleCardBg=", z4, ",isHostLightColor=");
        sb.append(z5);
        sb.append(",launchInterceptorMap=");
        sb.append(map);
        sb.append(",launcherInterceptor=");
        sb.append(iLaunchInterceptor);
        sb.append(", enableV2Callback=");
        sb.append(z6);
        sb.append(",checkForceCopySwitch=");
        a.A(sb, z7, ",isSupportChildThread=", z8, ",enableInstantCardView=");
        sb.append(z9);
        sb.append(",supportUseServiceDecisionFromPlugin=");
        sb.append(bool);
        sb.append("isSupportAddParamsToIntent=");
        sb.append(z10);
        sb.append("extrasDataToPlugin=");
        sb.append(map2);
        sb.append("extrasDataToEngine=");
        sb.append(map3);
        sb.append(")");
        return sb.toString();
    }
}
