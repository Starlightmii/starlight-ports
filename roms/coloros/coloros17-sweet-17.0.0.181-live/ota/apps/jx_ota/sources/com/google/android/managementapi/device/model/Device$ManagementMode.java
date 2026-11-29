package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Device$ManagementMode {
    public static final Device$ManagementMode DEVICE_OWNER;
    public static final Device$ManagementMode MANAGEMENT_MODE_UNSPECIFIED;
    public static final Device$ManagementMode PROFILE_OWNER;
    public static final Device$ManagementMode UNMANAGED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Device$ManagementMode[] f5263a;

    static {
        Device$ManagementMode device$ManagementMode = new Device$ManagementMode("MANAGEMENT_MODE_UNSPECIFIED", 0);
        MANAGEMENT_MODE_UNSPECIFIED = device$ManagementMode;
        Device$ManagementMode device$ManagementMode2 = new Device$ManagementMode("DEVICE_OWNER", 1);
        DEVICE_OWNER = device$ManagementMode2;
        Device$ManagementMode device$ManagementMode3 = new Device$ManagementMode("PROFILE_OWNER", 2);
        PROFILE_OWNER = device$ManagementMode3;
        Device$ManagementMode device$ManagementMode4 = new Device$ManagementMode("UNMANAGED", 3);
        UNMANAGED = device$ManagementMode4;
        f5263a = new Device$ManagementMode[]{device$ManagementMode, device$ManagementMode2, device$ManagementMode3, device$ManagementMode4};
    }

    public static Device$ManagementMode valueOf(String str) {
        return (Device$ManagementMode) Enum.valueOf(Device$ManagementMode.class, str);
    }

    public static Device$ManagementMode[] values() {
        return (Device$ManagementMode[]) f5263a.clone();
    }
}
