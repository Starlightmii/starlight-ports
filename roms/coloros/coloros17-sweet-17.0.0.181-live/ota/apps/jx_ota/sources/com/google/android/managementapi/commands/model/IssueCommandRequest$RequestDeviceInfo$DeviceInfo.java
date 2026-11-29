package com.google.android.managementapi.commands.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class IssueCommandRequest$RequestDeviceInfo$DeviceInfo {
    public static final IssueCommandRequest$RequestDeviceInfo$DeviceInfo DEVICE_INFO_UNSPECIFIED;
    public static final IssueCommandRequest$RequestDeviceInfo$DeviceInfo EID;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ IssueCommandRequest$RequestDeviceInfo$DeviceInfo[] f5260a;

    static {
        IssueCommandRequest$RequestDeviceInfo$DeviceInfo issueCommandRequest$RequestDeviceInfo$DeviceInfo = new IssueCommandRequest$RequestDeviceInfo$DeviceInfo("DEVICE_INFO_UNSPECIFIED", 0);
        DEVICE_INFO_UNSPECIFIED = issueCommandRequest$RequestDeviceInfo$DeviceInfo;
        IssueCommandRequest$RequestDeviceInfo$DeviceInfo issueCommandRequest$RequestDeviceInfo$DeviceInfo2 = new IssueCommandRequest$RequestDeviceInfo$DeviceInfo("EID", 1);
        EID = issueCommandRequest$RequestDeviceInfo$DeviceInfo2;
        f5260a = new IssueCommandRequest$RequestDeviceInfo$DeviceInfo[]{issueCommandRequest$RequestDeviceInfo$DeviceInfo, issueCommandRequest$RequestDeviceInfo$DeviceInfo2};
    }

    public static IssueCommandRequest$RequestDeviceInfo$DeviceInfo valueOf(String str) {
        return (IssueCommandRequest$RequestDeviceInfo$DeviceInfo) Enum.valueOf(IssueCommandRequest$RequestDeviceInfo$DeviceInfo.class, str);
    }

    public static IssueCommandRequest$RequestDeviceInfo$DeviceInfo[] values() {
        return (IssueCommandRequest$RequestDeviceInfo$DeviceInfo[]) f5260a.clone();
    }
}
