package com.google.android.managementapi.device.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent {
    public static final SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent KERNEL;
    public static final SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent SECURITY_PATCH_COMPONENT_UNSPECIFIED;
    public static final SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent SYSTEM;
    public static final SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent SYSTEM_MODULES;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent[] f5275a;

    static {
        SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent softwareInfo$SecurityPatchInfo$SecurityPatchComponent = new SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent("SECURITY_PATCH_COMPONENT_UNSPECIFIED", 0);
        SECURITY_PATCH_COMPONENT_UNSPECIFIED = softwareInfo$SecurityPatchInfo$SecurityPatchComponent;
        SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent softwareInfo$SecurityPatchInfo$SecurityPatchComponent2 = new SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent("SYSTEM", 1);
        SYSTEM = softwareInfo$SecurityPatchInfo$SecurityPatchComponent2;
        SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent softwareInfo$SecurityPatchInfo$SecurityPatchComponent3 = new SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent("SYSTEM_MODULES", 2);
        SYSTEM_MODULES = softwareInfo$SecurityPatchInfo$SecurityPatchComponent3;
        SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent softwareInfo$SecurityPatchInfo$SecurityPatchComponent4 = new SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent("KERNEL", 3);
        KERNEL = softwareInfo$SecurityPatchInfo$SecurityPatchComponent4;
        f5275a = new SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent[]{softwareInfo$SecurityPatchInfo$SecurityPatchComponent, softwareInfo$SecurityPatchInfo$SecurityPatchComponent2, softwareInfo$SecurityPatchInfo$SecurityPatchComponent3, softwareInfo$SecurityPatchInfo$SecurityPatchComponent4};
    }

    public static SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent valueOf(String str) {
        return (SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent) Enum.valueOf(SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent.class, str);
    }

    public static SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent[] values() {
        return (SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent[]) f5275a.clone();
    }
}
