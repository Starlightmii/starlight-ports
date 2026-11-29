package com.google.android.managementapi.commands.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Command$CustomAppOperationStatus$OperationStatus {
    public static final Command$CustomAppOperationStatus$OperationStatus OPERATION_STATUS_UNSPECIFIED;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_FAILURE;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_FAILURE_ABORTED;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_FAILURE_APP_NOT_FOUND;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_FAILURE_BLOCKED;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_FAILURE_CONFLICT;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_FAILURE_INCOMPATIBLE;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_FAILURE_INCOMPATIBLE_CERTIFICATES;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_FAILURE_INVALID;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_FAILURE_INVALID_PACKAGE_URI;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_FAILURE_NOT_CUSTOM;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_FAILURE_STORAGE;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_FAILURE_SYSTEM_APP;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_SUCCESS;
    public static final Command$CustomAppOperationStatus$OperationStatus STATUS_UNKNOWN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Command$CustomAppOperationStatus$OperationStatus[] f5254a;

    static {
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus = new Command$CustomAppOperationStatus$OperationStatus("OPERATION_STATUS_UNSPECIFIED", 0);
        OPERATION_STATUS_UNSPECIFIED = command$CustomAppOperationStatus$OperationStatus;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus2 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_SUCCESS", 1);
        STATUS_SUCCESS = command$CustomAppOperationStatus$OperationStatus2;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus3 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_FAILURE_INVALID", 2);
        STATUS_FAILURE_INVALID = command$CustomAppOperationStatus$OperationStatus3;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus4 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_FAILURE", 3);
        STATUS_FAILURE = command$CustomAppOperationStatus$OperationStatus4;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus5 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_FAILURE_ABORTED", 4);
        STATUS_FAILURE_ABORTED = command$CustomAppOperationStatus$OperationStatus5;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus6 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_FAILURE_BLOCKED", 5);
        STATUS_FAILURE_BLOCKED = command$CustomAppOperationStatus$OperationStatus6;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus7 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_FAILURE_INCOMPATIBLE", 6);
        STATUS_FAILURE_INCOMPATIBLE = command$CustomAppOperationStatus$OperationStatus7;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus8 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_FAILURE_STORAGE", 7);
        STATUS_FAILURE_STORAGE = command$CustomAppOperationStatus$OperationStatus8;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus9 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_FAILURE_CONFLICT", 8);
        STATUS_FAILURE_CONFLICT = command$CustomAppOperationStatus$OperationStatus9;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus10 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_FAILURE_NOT_CUSTOM", 9);
        STATUS_FAILURE_NOT_CUSTOM = command$CustomAppOperationStatus$OperationStatus10;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus11 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_FAILURE_APP_NOT_FOUND", 10);
        STATUS_FAILURE_APP_NOT_FOUND = command$CustomAppOperationStatus$OperationStatus11;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus12 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_UNKNOWN", 11);
        STATUS_UNKNOWN = command$CustomAppOperationStatus$OperationStatus12;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus13 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_FAILURE_INCOMPATIBLE_CERTIFICATES", 12);
        STATUS_FAILURE_INCOMPATIBLE_CERTIFICATES = command$CustomAppOperationStatus$OperationStatus13;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus14 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_FAILURE_SYSTEM_APP", 13);
        STATUS_FAILURE_SYSTEM_APP = command$CustomAppOperationStatus$OperationStatus14;
        Command$CustomAppOperationStatus$OperationStatus command$CustomAppOperationStatus$OperationStatus15 = new Command$CustomAppOperationStatus$OperationStatus("STATUS_FAILURE_INVALID_PACKAGE_URI", 14);
        STATUS_FAILURE_INVALID_PACKAGE_URI = command$CustomAppOperationStatus$OperationStatus15;
        f5254a = new Command$CustomAppOperationStatus$OperationStatus[]{command$CustomAppOperationStatus$OperationStatus, command$CustomAppOperationStatus$OperationStatus2, command$CustomAppOperationStatus$OperationStatus3, command$CustomAppOperationStatus$OperationStatus4, command$CustomAppOperationStatus$OperationStatus5, command$CustomAppOperationStatus$OperationStatus6, command$CustomAppOperationStatus$OperationStatus7, command$CustomAppOperationStatus$OperationStatus8, command$CustomAppOperationStatus$OperationStatus9, command$CustomAppOperationStatus$OperationStatus10, command$CustomAppOperationStatus$OperationStatus11, command$CustomAppOperationStatus$OperationStatus12, command$CustomAppOperationStatus$OperationStatus13, command$CustomAppOperationStatus$OperationStatus14, command$CustomAppOperationStatus$OperationStatus15};
    }

    public static Command$CustomAppOperationStatus$OperationStatus valueOf(String str) {
        return (Command$CustomAppOperationStatus$OperationStatus) Enum.valueOf(Command$CustomAppOperationStatus$OperationStatus.class, str);
    }

    public static Command$CustomAppOperationStatus$OperationStatus[] values() {
        return (Command$CustomAppOperationStatus$OperationStatus[]) f5254a.clone();
    }
}
