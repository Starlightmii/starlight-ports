package com.google.android.managementapi.commands.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Command$RequestDeviceInfoStatus$Status {
    public static final Command$RequestDeviceInfoStatus$Status PENDING_USER_ACTION;
    public static final Command$RequestDeviceInfoStatus$Status STATUS_UNSPECIFIED;
    public static final Command$RequestDeviceInfoStatus$Status SUCCEEDED;
    public static final Command$RequestDeviceInfoStatus$Status UNSUPPORTED;
    public static final Command$RequestDeviceInfoStatus$Status USER_DECLINED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Command$RequestDeviceInfoStatus$Status[] f5256a;

    static {
        Command$RequestDeviceInfoStatus$Status command$RequestDeviceInfoStatus$Status = new Command$RequestDeviceInfoStatus$Status("STATUS_UNSPECIFIED", 0);
        STATUS_UNSPECIFIED = command$RequestDeviceInfoStatus$Status;
        Command$RequestDeviceInfoStatus$Status command$RequestDeviceInfoStatus$Status2 = new Command$RequestDeviceInfoStatus$Status("SUCCEEDED", 1);
        SUCCEEDED = command$RequestDeviceInfoStatus$Status2;
        Command$RequestDeviceInfoStatus$Status command$RequestDeviceInfoStatus$Status3 = new Command$RequestDeviceInfoStatus$Status("PENDING_USER_ACTION", 2);
        PENDING_USER_ACTION = command$RequestDeviceInfoStatus$Status3;
        Command$RequestDeviceInfoStatus$Status command$RequestDeviceInfoStatus$Status4 = new Command$RequestDeviceInfoStatus$Status("USER_DECLINED", 3);
        USER_DECLINED = command$RequestDeviceInfoStatus$Status4;
        Command$RequestDeviceInfoStatus$Status command$RequestDeviceInfoStatus$Status5 = new Command$RequestDeviceInfoStatus$Status("UNSUPPORTED", 4);
        UNSUPPORTED = command$RequestDeviceInfoStatus$Status5;
        f5256a = new Command$RequestDeviceInfoStatus$Status[]{command$RequestDeviceInfoStatus$Status, command$RequestDeviceInfoStatus$Status2, command$RequestDeviceInfoStatus$Status3, command$RequestDeviceInfoStatus$Status4, command$RequestDeviceInfoStatus$Status5};
    }

    public static Command$RequestDeviceInfoStatus$Status valueOf(String str) {
        return (Command$RequestDeviceInfoStatus$Status) Enum.valueOf(Command$RequestDeviceInfoStatus$Status.class, str);
    }

    public static Command$RequestDeviceInfoStatus$Status[] values() {
        return (Command$RequestDeviceInfoStatus$Status[]) f5256a.clone();
    }
}
