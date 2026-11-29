package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Device$WorkProfileState {
    public static final Device$WorkProfileState WORK_PROFILE_NOT_PRESENT;
    public static final Device$WorkProfileState WORK_PROFILE_PRESENT;
    public static final Device$WorkProfileState WORK_PROFILE_STATE_UNSPECIFIED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Device$WorkProfileState[] f5265a;

    static {
        Device$WorkProfileState device$WorkProfileState = new Device$WorkProfileState("WORK_PROFILE_STATE_UNSPECIFIED", 0);
        WORK_PROFILE_STATE_UNSPECIFIED = device$WorkProfileState;
        Device$WorkProfileState device$WorkProfileState2 = new Device$WorkProfileState("WORK_PROFILE_PRESENT", 1);
        WORK_PROFILE_PRESENT = device$WorkProfileState2;
        Device$WorkProfileState device$WorkProfileState3 = new Device$WorkProfileState("WORK_PROFILE_NOT_PRESENT", 2);
        WORK_PROFILE_NOT_PRESENT = device$WorkProfileState3;
        f5265a = new Device$WorkProfileState[]{device$WorkProfileState, device$WorkProfileState2, device$WorkProfileState3};
    }

    public static Device$WorkProfileState valueOf(String str) {
        return (Device$WorkProfileState) Enum.valueOf(Device$WorkProfileState.class, str);
    }

    public static Device$WorkProfileState[] values() {
        return (Device$WorkProfileState[]) f5265a.clone();
    }
}
