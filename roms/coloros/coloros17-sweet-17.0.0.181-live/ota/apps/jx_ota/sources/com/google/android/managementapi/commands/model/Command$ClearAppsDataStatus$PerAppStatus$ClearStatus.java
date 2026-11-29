package com.google.android.managementapi.commands.model;

import com.oplus.thirdkit.sdk.util.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Command$ClearAppsDataStatus$PerAppStatus$ClearStatus {
    public static final Command$ClearAppsDataStatus$PerAppStatus$ClearStatus API_LEVEL;
    public static final Command$ClearAppsDataStatus$PerAppStatus$ClearStatus APP_NOT_FOUND;
    public static final Command$ClearAppsDataStatus$PerAppStatus$ClearStatus APP_PROTECTED;
    public static final Command$ClearAppsDataStatus$PerAppStatus$ClearStatus SUCCESS;
    public static final Command$ClearAppsDataStatus$PerAppStatus$ClearStatus UNSPECIFIED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Command$ClearAppsDataStatus$PerAppStatus$ClearStatus[] f5253a;

    static {
        Command$ClearAppsDataStatus$PerAppStatus$ClearStatus command$ClearAppsDataStatus$PerAppStatus$ClearStatus = new Command$ClearAppsDataStatus$PerAppStatus$ClearStatus("UNSPECIFIED", 0);
        UNSPECIFIED = command$ClearAppsDataStatus$PerAppStatus$ClearStatus;
        Command$ClearAppsDataStatus$PerAppStatus$ClearStatus command$ClearAppsDataStatus$PerAppStatus$ClearStatus2 = new Command$ClearAppsDataStatus$PerAppStatus$ClearStatus(Constants.REPAIR_RESULT_SUCCESS, 1);
        SUCCESS = command$ClearAppsDataStatus$PerAppStatus$ClearStatus2;
        Command$ClearAppsDataStatus$PerAppStatus$ClearStatus command$ClearAppsDataStatus$PerAppStatus$ClearStatus3 = new Command$ClearAppsDataStatus$PerAppStatus$ClearStatus("APP_NOT_FOUND", 2);
        APP_NOT_FOUND = command$ClearAppsDataStatus$PerAppStatus$ClearStatus3;
        Command$ClearAppsDataStatus$PerAppStatus$ClearStatus command$ClearAppsDataStatus$PerAppStatus$ClearStatus4 = new Command$ClearAppsDataStatus$PerAppStatus$ClearStatus("APP_PROTECTED", 3);
        APP_PROTECTED = command$ClearAppsDataStatus$PerAppStatus$ClearStatus4;
        Command$ClearAppsDataStatus$PerAppStatus$ClearStatus command$ClearAppsDataStatus$PerAppStatus$ClearStatus5 = new Command$ClearAppsDataStatus$PerAppStatus$ClearStatus("API_LEVEL", 4);
        API_LEVEL = command$ClearAppsDataStatus$PerAppStatus$ClearStatus5;
        f5253a = new Command$ClearAppsDataStatus$PerAppStatus$ClearStatus[]{command$ClearAppsDataStatus$PerAppStatus$ClearStatus, command$ClearAppsDataStatus$PerAppStatus$ClearStatus2, command$ClearAppsDataStatus$PerAppStatus$ClearStatus3, command$ClearAppsDataStatus$PerAppStatus$ClearStatus4, command$ClearAppsDataStatus$PerAppStatus$ClearStatus5};
    }

    public static Command$ClearAppsDataStatus$PerAppStatus$ClearStatus valueOf(String str) {
        return (Command$ClearAppsDataStatus$PerAppStatus$ClearStatus) Enum.valueOf(Command$ClearAppsDataStatus$PerAppStatus$ClearStatus.class, str);
    }

    public static Command$ClearAppsDataStatus$PerAppStatus$ClearStatus[] values() {
        return (Command$ClearAppsDataStatus$PerAppStatus$ClearStatus[]) f5253a.clone();
    }
}
