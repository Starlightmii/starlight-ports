package com.google.android.managementapi.commands.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Command$StatusCase$Kind {
    public static final Command$StatusCase$Kind CLEAR_APPS_DATA_STATUS;
    public static final Command$StatusCase$Kind INSTALL_CUSTOM_APP_STATUS;
    public static final Command$StatusCase$Kind NONE;
    public static final Command$StatusCase$Kind REQUEST_DEVICE_INFO_STATUS;
    public static final Command$StatusCase$Kind UNINSTALL_CUSTOM_APP_STATUS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Command$StatusCase$Kind[] f5258a;

    static {
        Command$StatusCase$Kind command$StatusCase$Kind = new Command$StatusCase$Kind("NONE", 0);
        NONE = command$StatusCase$Kind;
        Command$StatusCase$Kind command$StatusCase$Kind2 = new Command$StatusCase$Kind("CLEAR_APPS_DATA_STATUS", 1);
        CLEAR_APPS_DATA_STATUS = command$StatusCase$Kind2;
        Command$StatusCase$Kind command$StatusCase$Kind3 = new Command$StatusCase$Kind("INSTALL_CUSTOM_APP_STATUS", 2);
        INSTALL_CUSTOM_APP_STATUS = command$StatusCase$Kind3;
        Command$StatusCase$Kind command$StatusCase$Kind4 = new Command$StatusCase$Kind("UNINSTALL_CUSTOM_APP_STATUS", 3);
        UNINSTALL_CUSTOM_APP_STATUS = command$StatusCase$Kind4;
        Command$StatusCase$Kind command$StatusCase$Kind5 = new Command$StatusCase$Kind("REQUEST_DEVICE_INFO_STATUS", 4);
        REQUEST_DEVICE_INFO_STATUS = command$StatusCase$Kind5;
        f5258a = new Command$StatusCase$Kind[]{command$StatusCase$Kind, command$StatusCase$Kind2, command$StatusCase$Kind3, command$StatusCase$Kind4, command$StatusCase$Kind5};
    }

    public static Command$StatusCase$Kind valueOf(String str) {
        return (Command$StatusCase$Kind) Enum.valueOf(Command$StatusCase$Kind.class, str);
    }

    public static Command$StatusCase$Kind[] values() {
        return (Command$StatusCase$Kind[]) f5258a.clone();
    }
}
