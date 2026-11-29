package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Device$Ownership {
    public static final Device$Ownership COMPANY_OWNED;
    public static final Device$Ownership OWNERSHIP_UNSPECIFIED;
    public static final Device$Ownership PERSONALLY_OWNED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Device$Ownership[] f5264a;

    static {
        Device$Ownership device$Ownership = new Device$Ownership("OWNERSHIP_UNSPECIFIED", 0);
        OWNERSHIP_UNSPECIFIED = device$Ownership;
        Device$Ownership device$Ownership2 = new Device$Ownership("COMPANY_OWNED", 1);
        COMPANY_OWNED = device$Ownership2;
        Device$Ownership device$Ownership3 = new Device$Ownership("PERSONALLY_OWNED", 2);
        PERSONALLY_OWNED = device$Ownership3;
        f5264a = new Device$Ownership[]{device$Ownership, device$Ownership2, device$Ownership3};
    }

    public static Device$Ownership valueOf(String str) {
        return (Device$Ownership) Enum.valueOf(Device$Ownership.class, str);
    }

    public static Device$Ownership[] values() {
        return (Device$Ownership[]) f5264a.clone();
    }
}
