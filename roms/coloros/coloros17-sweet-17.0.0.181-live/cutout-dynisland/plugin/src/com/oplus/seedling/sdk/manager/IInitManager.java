package com.oplus.seedling.sdk.manager;

import android.content.Context;
import android.content.res.Configuration;
import com.oplus.channel.server.IUserContext;
import com.oplus.seedling.sdk.callback.InstallMonitorCallback;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface IInitManager {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int FEATURE_INIT_SDK_WITH_USER_CONTEXT = 1;
    public static final int FEATURE_PLUGIN_EXCHANGE_GIT_COMMIT_HASH = 2;
    public static final int FEATURE_PLUGIN_INIT_IN_CHILD_THREAD = 4;
    public static final int FEATURE_PLUGIN_SUPPORT_NOTIFY_GAS_BLUR = 3;
    public static final int FEATURE_SDK_INTERNAL_INIT_CALLBACK = 0;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int FEATURE_INIT_SDK_WITH_USER_CONTEXT = 1;
        public static final int FEATURE_PLUGIN_EXCHANGE_GIT_COMMIT_HASH = 2;
        public static final int FEATURE_PLUGIN_INIT_IN_CHILD_THREAD = 4;
        public static final int FEATURE_PLUGIN_SUPPORT_NOTIFY_GAS_BLUR = 3;
        public static final int FEATURE_SDK_INTERNAL_INIT_CALLBACK = 0;

        private Companion() {
        }
    }

    void dispatchConfigurationChanged(Configuration configuration);

    List<String> exchangeVersion(String str, String str2);

    void initSdk(Context context, InstallMonitorCallback installMonitorCallback);

    void initSdk(IUserContext iUserContext, InstallMonitorCallback installMonitorCallback);

    boolean isPluginSupportFeature(int i);

    void notifyHostBlurAbilityChanged(boolean z, boolean z2, Map<String, ? extends Object> map);

    void onTrimMemory(int i);

    void quitSdk(Context context);

    void releaseSdk();
}
