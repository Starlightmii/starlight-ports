package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceSettings$EncryptionStatus {
    public static final DeviceSettings$EncryptionStatus ACTIVATING;
    public static final DeviceSettings$EncryptionStatus ACTIVE;
    public static final DeviceSettings$EncryptionStatus ACTIVE_DEFAULT_KEY;
    public static final DeviceSettings$EncryptionStatus ACTIVE_PER_USER;
    public static final DeviceSettings$EncryptionStatus ENCRYPTION_STATUS_UNSPECIFIED;
    public static final DeviceSettings$EncryptionStatus INACTIVE;
    public static final DeviceSettings$EncryptionStatus UNSUPPORTED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ DeviceSettings$EncryptionStatus[] f5266a;

    static {
        DeviceSettings$EncryptionStatus deviceSettings$EncryptionStatus = new DeviceSettings$EncryptionStatus("ENCRYPTION_STATUS_UNSPECIFIED", 0);
        ENCRYPTION_STATUS_UNSPECIFIED = deviceSettings$EncryptionStatus;
        DeviceSettings$EncryptionStatus deviceSettings$EncryptionStatus2 = new DeviceSettings$EncryptionStatus("UNSUPPORTED", 1);
        UNSUPPORTED = deviceSettings$EncryptionStatus2;
        DeviceSettings$EncryptionStatus deviceSettings$EncryptionStatus3 = new DeviceSettings$EncryptionStatus("INACTIVE", 2);
        INACTIVE = deviceSettings$EncryptionStatus3;
        DeviceSettings$EncryptionStatus deviceSettings$EncryptionStatus4 = new DeviceSettings$EncryptionStatus("ACTIVATING", 3);
        ACTIVATING = deviceSettings$EncryptionStatus4;
        DeviceSettings$EncryptionStatus deviceSettings$EncryptionStatus5 = new DeviceSettings$EncryptionStatus("ACTIVE", 4);
        ACTIVE = deviceSettings$EncryptionStatus5;
        DeviceSettings$EncryptionStatus deviceSettings$EncryptionStatus6 = new DeviceSettings$EncryptionStatus("ACTIVE_DEFAULT_KEY", 5);
        ACTIVE_DEFAULT_KEY = deviceSettings$EncryptionStatus6;
        DeviceSettings$EncryptionStatus deviceSettings$EncryptionStatus7 = new DeviceSettings$EncryptionStatus("ACTIVE_PER_USER", 6);
        ACTIVE_PER_USER = deviceSettings$EncryptionStatus7;
        f5266a = new DeviceSettings$EncryptionStatus[]{deviceSettings$EncryptionStatus, deviceSettings$EncryptionStatus2, deviceSettings$EncryptionStatus3, deviceSettings$EncryptionStatus4, deviceSettings$EncryptionStatus5, deviceSettings$EncryptionStatus6, deviceSettings$EncryptionStatus7};
    }

    public static DeviceSettings$EncryptionStatus valueOf(String str) {
        return (DeviceSettings$EncryptionStatus) Enum.valueOf(DeviceSettings$EncryptionStatus.class, str);
    }

    public static DeviceSettings$EncryptionStatus[] values() {
        return (DeviceSettings$EncryptionStatus[]) f5266a.clone();
    }
}
