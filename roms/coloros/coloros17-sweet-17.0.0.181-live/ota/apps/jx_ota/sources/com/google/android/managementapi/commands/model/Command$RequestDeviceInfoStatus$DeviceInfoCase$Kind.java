package com.google.android.managementapi.commands.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind {
    public static final Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind EID_INFO;
    public static final Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind[] f5255a;

    static {
        Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind command$RequestDeviceInfoStatus$DeviceInfoCase$Kind = new Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind("NONE", 0);
        NONE = command$RequestDeviceInfoStatus$DeviceInfoCase$Kind;
        Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind command$RequestDeviceInfoStatus$DeviceInfoCase$Kind2 = new Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind("EID_INFO", 1);
        EID_INFO = command$RequestDeviceInfoStatus$DeviceInfoCase$Kind2;
        f5255a = new Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind[]{command$RequestDeviceInfoStatus$DeviceInfoCase$Kind, command$RequestDeviceInfoStatus$DeviceInfoCase$Kind2};
    }

    public static Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind valueOf(String str) {
        return (Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind) Enum.valueOf(Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind.class, str);
    }

    public static Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind[] values() {
        return (Command$RequestDeviceInfoStatus$DeviceInfoCase$Kind[]) f5255a.clone();
    }
}
