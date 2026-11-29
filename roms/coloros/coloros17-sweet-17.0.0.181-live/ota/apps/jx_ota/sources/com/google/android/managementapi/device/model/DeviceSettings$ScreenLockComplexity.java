package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceSettings$ScreenLockComplexity {
    public static final DeviceSettings$ScreenLockComplexity COMPLEXITY_UNSPECIFIED;
    public static final DeviceSettings$ScreenLockComplexity HIGH;
    public static final DeviceSettings$ScreenLockComplexity LOW;
    public static final DeviceSettings$ScreenLockComplexity MEDIUM;
    public static final DeviceSettings$ScreenLockComplexity NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ DeviceSettings$ScreenLockComplexity[] f5268a;

    static {
        DeviceSettings$ScreenLockComplexity deviceSettings$ScreenLockComplexity = new DeviceSettings$ScreenLockComplexity("COMPLEXITY_UNSPECIFIED", 0);
        COMPLEXITY_UNSPECIFIED = deviceSettings$ScreenLockComplexity;
        DeviceSettings$ScreenLockComplexity deviceSettings$ScreenLockComplexity2 = new DeviceSettings$ScreenLockComplexity("NONE", 1);
        NONE = deviceSettings$ScreenLockComplexity2;
        DeviceSettings$ScreenLockComplexity deviceSettings$ScreenLockComplexity3 = new DeviceSettings$ScreenLockComplexity("LOW", 2);
        LOW = deviceSettings$ScreenLockComplexity3;
        DeviceSettings$ScreenLockComplexity deviceSettings$ScreenLockComplexity4 = new DeviceSettings$ScreenLockComplexity("MEDIUM", 3);
        MEDIUM = deviceSettings$ScreenLockComplexity4;
        DeviceSettings$ScreenLockComplexity deviceSettings$ScreenLockComplexity5 = new DeviceSettings$ScreenLockComplexity("HIGH", 4);
        HIGH = deviceSettings$ScreenLockComplexity5;
        f5268a = new DeviceSettings$ScreenLockComplexity[]{deviceSettings$ScreenLockComplexity, deviceSettings$ScreenLockComplexity2, deviceSettings$ScreenLockComplexity3, deviceSettings$ScreenLockComplexity4, deviceSettings$ScreenLockComplexity5};
    }

    public static DeviceSettings$ScreenLockComplexity valueOf(String str) {
        return (DeviceSettings$ScreenLockComplexity) Enum.valueOf(DeviceSettings$ScreenLockComplexity.class, str);
    }

    public static DeviceSettings$ScreenLockComplexity[] values() {
        return (DeviceSettings$ScreenLockComplexity[]) f5268a.clone();
    }
}
