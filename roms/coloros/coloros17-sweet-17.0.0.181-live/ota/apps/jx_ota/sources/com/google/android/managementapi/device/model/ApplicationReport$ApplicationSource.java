package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ApplicationReport$ApplicationSource {
    public static final ApplicationReport$ApplicationSource APPLICATION_SOURCE_UNSPECIFIED;
    public static final ApplicationReport$ApplicationSource INSTALLED_FROM_PLAY_STORE;
    public static final ApplicationReport$ApplicationSource SYSTEM_APP_FACTORY_VERSION;
    public static final ApplicationReport$ApplicationSource SYSTEM_APP_UPDATED_VERSION;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ApplicationReport$ApplicationSource[] f5262a;

    static {
        ApplicationReport$ApplicationSource applicationReport$ApplicationSource = new ApplicationReport$ApplicationSource("APPLICATION_SOURCE_UNSPECIFIED", 0);
        APPLICATION_SOURCE_UNSPECIFIED = applicationReport$ApplicationSource;
        ApplicationReport$ApplicationSource applicationReport$ApplicationSource2 = new ApplicationReport$ApplicationSource("SYSTEM_APP_FACTORY_VERSION", 1);
        SYSTEM_APP_FACTORY_VERSION = applicationReport$ApplicationSource2;
        ApplicationReport$ApplicationSource applicationReport$ApplicationSource3 = new ApplicationReport$ApplicationSource("SYSTEM_APP_UPDATED_VERSION", 2);
        SYSTEM_APP_UPDATED_VERSION = applicationReport$ApplicationSource3;
        ApplicationReport$ApplicationSource applicationReport$ApplicationSource4 = new ApplicationReport$ApplicationSource("INSTALLED_FROM_PLAY_STORE", 3);
        INSTALLED_FROM_PLAY_STORE = applicationReport$ApplicationSource4;
        f5262a = new ApplicationReport$ApplicationSource[]{applicationReport$ApplicationSource, applicationReport$ApplicationSource2, applicationReport$ApplicationSource3, applicationReport$ApplicationSource4};
    }

    public static ApplicationReport$ApplicationSource valueOf(String str) {
        return (ApplicationReport$ApplicationSource) Enum.valueOf(ApplicationReport$ApplicationSource.class, str);
    }

    public static ApplicationReport$ApplicationSource[] values() {
        return (ApplicationReport$ApplicationSource[]) f5262a.clone();
    }
}
