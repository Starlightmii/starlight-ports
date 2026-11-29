package com.google.android.managementapi.common.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Role$RoleType {
    public static final Role$RoleType COMPANION_APP;
    public static final Role$RoleType DEVICE_POLICY_CONTROLLER;
    public static final Role$RoleType IDENTITY_PROVIDER;
    public static final Role$RoleType KIOSK;
    public static final Role$RoleType MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE;
    public static final Role$RoleType ROLE_TYPE_UNSPECIFIED;
    public static final Role$RoleType SECURITY_TOOL;
    public static final Role$RoleType SYSTEM_HEALTH_MONITORING;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Role$RoleType[] f5261a;

    static {
        Role$RoleType role$RoleType = new Role$RoleType("ROLE_TYPE_UNSPECIFIED", 0);
        ROLE_TYPE_UNSPECIFIED = role$RoleType;
        Role$RoleType role$RoleType2 = new Role$RoleType("COMPANION_APP", 1);
        COMPANION_APP = role$RoleType2;
        Role$RoleType role$RoleType3 = new Role$RoleType("MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE", 2);
        MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE = role$RoleType3;
        Role$RoleType role$RoleType4 = new Role$RoleType("IDENTITY_PROVIDER", 3);
        IDENTITY_PROVIDER = role$RoleType4;
        Role$RoleType role$RoleType5 = new Role$RoleType("SECURITY_TOOL", 4);
        SECURITY_TOOL = role$RoleType5;
        Role$RoleType role$RoleType6 = new Role$RoleType("DEVICE_POLICY_CONTROLLER", 5);
        DEVICE_POLICY_CONTROLLER = role$RoleType6;
        Role$RoleType role$RoleType7 = new Role$RoleType("KIOSK", 6);
        KIOSK = role$RoleType7;
        Role$RoleType role$RoleType8 = new Role$RoleType("SYSTEM_HEALTH_MONITORING", 7);
        SYSTEM_HEALTH_MONITORING = role$RoleType8;
        f5261a = new Role$RoleType[]{role$RoleType, role$RoleType2, role$RoleType3, role$RoleType4, role$RoleType5, role$RoleType6, role$RoleType7, role$RoleType8};
    }

    public static Role$RoleType valueOf(String str) {
        return (Role$RoleType) Enum.valueOf(Role$RoleType.class, str);
    }

    public static Role$RoleType[] values() {
        return (Role$RoleType[]) f5261a.clone();
    }
}
