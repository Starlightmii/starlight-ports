package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SoftwareInfo$SystemUpdateInfo$UpdateStatus {
    public static final SoftwareInfo$SystemUpdateInfo$UpdateStatus OS_UPDATE_AVAILABLE;
    public static final SoftwareInfo$SystemUpdateInfo$UpdateStatus SECURITY_UPDATE_AVAILABLE;
    public static final SoftwareInfo$SystemUpdateInfo$UpdateStatus UNKNOWN_UPDATE_AVAILABLE;
    public static final SoftwareInfo$SystemUpdateInfo$UpdateStatus UPDATE_STATUS_UNKNOWN;
    public static final SoftwareInfo$SystemUpdateInfo$UpdateStatus UP_TO_DATE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ SoftwareInfo$SystemUpdateInfo$UpdateStatus[] f5277a;

    static {
        SoftwareInfo$SystemUpdateInfo$UpdateStatus softwareInfo$SystemUpdateInfo$UpdateStatus = new SoftwareInfo$SystemUpdateInfo$UpdateStatus("UPDATE_STATUS_UNKNOWN", 0);
        UPDATE_STATUS_UNKNOWN = softwareInfo$SystemUpdateInfo$UpdateStatus;
        SoftwareInfo$SystemUpdateInfo$UpdateStatus softwareInfo$SystemUpdateInfo$UpdateStatus2 = new SoftwareInfo$SystemUpdateInfo$UpdateStatus("UP_TO_DATE", 1);
        UP_TO_DATE = softwareInfo$SystemUpdateInfo$UpdateStatus2;
        SoftwareInfo$SystemUpdateInfo$UpdateStatus softwareInfo$SystemUpdateInfo$UpdateStatus3 = new SoftwareInfo$SystemUpdateInfo$UpdateStatus("UNKNOWN_UPDATE_AVAILABLE", 2);
        UNKNOWN_UPDATE_AVAILABLE = softwareInfo$SystemUpdateInfo$UpdateStatus3;
        SoftwareInfo$SystemUpdateInfo$UpdateStatus softwareInfo$SystemUpdateInfo$UpdateStatus4 = new SoftwareInfo$SystemUpdateInfo$UpdateStatus("SECURITY_UPDATE_AVAILABLE", 3);
        SECURITY_UPDATE_AVAILABLE = softwareInfo$SystemUpdateInfo$UpdateStatus4;
        SoftwareInfo$SystemUpdateInfo$UpdateStatus softwareInfo$SystemUpdateInfo$UpdateStatus5 = new SoftwareInfo$SystemUpdateInfo$UpdateStatus("OS_UPDATE_AVAILABLE", 4);
        OS_UPDATE_AVAILABLE = softwareInfo$SystemUpdateInfo$UpdateStatus5;
        f5277a = new SoftwareInfo$SystemUpdateInfo$UpdateStatus[]{softwareInfo$SystemUpdateInfo$UpdateStatus, softwareInfo$SystemUpdateInfo$UpdateStatus2, softwareInfo$SystemUpdateInfo$UpdateStatus3, softwareInfo$SystemUpdateInfo$UpdateStatus4, softwareInfo$SystemUpdateInfo$UpdateStatus5};
    }

    public static SoftwareInfo$SystemUpdateInfo$UpdateStatus valueOf(String str) {
        return (SoftwareInfo$SystemUpdateInfo$UpdateStatus) Enum.valueOf(SoftwareInfo$SystemUpdateInfo$UpdateStatus.class, str);
    }

    public static SoftwareInfo$SystemUpdateInfo$UpdateStatus[] values() {
        return (SoftwareInfo$SystemUpdateInfo$UpdateStatus[]) f5277a.clone();
    }
}
