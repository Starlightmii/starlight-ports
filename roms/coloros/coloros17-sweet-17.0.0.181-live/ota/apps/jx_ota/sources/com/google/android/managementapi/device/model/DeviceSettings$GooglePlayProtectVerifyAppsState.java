package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceSettings$GooglePlayProtectVerifyAppsState {
    public static final DeviceSettings$GooglePlayProtectVerifyAppsState DISABLED;
    public static final DeviceSettings$GooglePlayProtectVerifyAppsState ENABLED;
    public static final DeviceSettings$GooglePlayProtectVerifyAppsState ENFORCED_BY_POLICY;
    public static final DeviceSettings$GooglePlayProtectVerifyAppsState GOOGLE_PLAY_PROTECT_VERIFY_APPS_STATE_UNSPECIFIED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ DeviceSettings$GooglePlayProtectVerifyAppsState[] f5267a;

    static {
        DeviceSettings$GooglePlayProtectVerifyAppsState deviceSettings$GooglePlayProtectVerifyAppsState = new DeviceSettings$GooglePlayProtectVerifyAppsState("GOOGLE_PLAY_PROTECT_VERIFY_APPS_STATE_UNSPECIFIED", 0);
        GOOGLE_PLAY_PROTECT_VERIFY_APPS_STATE_UNSPECIFIED = deviceSettings$GooglePlayProtectVerifyAppsState;
        DeviceSettings$GooglePlayProtectVerifyAppsState deviceSettings$GooglePlayProtectVerifyAppsState2 = new DeviceSettings$GooglePlayProtectVerifyAppsState("ENFORCED_BY_POLICY", 1);
        ENFORCED_BY_POLICY = deviceSettings$GooglePlayProtectVerifyAppsState2;
        DeviceSettings$GooglePlayProtectVerifyAppsState deviceSettings$GooglePlayProtectVerifyAppsState3 = new DeviceSettings$GooglePlayProtectVerifyAppsState("ENABLED", 2);
        ENABLED = deviceSettings$GooglePlayProtectVerifyAppsState3;
        DeviceSettings$GooglePlayProtectVerifyAppsState deviceSettings$GooglePlayProtectVerifyAppsState4 = new DeviceSettings$GooglePlayProtectVerifyAppsState("DISABLED", 3);
        DISABLED = deviceSettings$GooglePlayProtectVerifyAppsState4;
        f5267a = new DeviceSettings$GooglePlayProtectVerifyAppsState[]{deviceSettings$GooglePlayProtectVerifyAppsState, deviceSettings$GooglePlayProtectVerifyAppsState2, deviceSettings$GooglePlayProtectVerifyAppsState3, deviceSettings$GooglePlayProtectVerifyAppsState4};
    }

    public static DeviceSettings$GooglePlayProtectVerifyAppsState valueOf(String str) {
        return (DeviceSettings$GooglePlayProtectVerifyAppsState) Enum.valueOf(DeviceSettings$GooglePlayProtectVerifyAppsState.class, str);
    }

    public static DeviceSettings$GooglePlayProtectVerifyAppsState[] values() {
        return (DeviceSettings$GooglePlayProtectVerifyAppsState[]) f5267a.clone();
    }
}
