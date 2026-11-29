package com.google.android.managementapi.environment.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Environment$AndroidDevicePolicyEnvironment$Version {
    public static final Environment$AndroidDevicePolicyEnvironment$Version NOT_UP_TO_DATE;
    public static final Environment$AndroidDevicePolicyEnvironment$Version UP_TO_DATE;
    public static final Environment$AndroidDevicePolicyEnvironment$Version VERSION_UNSPECIFIED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Environment$AndroidDevicePolicyEnvironment$Version[] f5280a;

    static {
        Environment$AndroidDevicePolicyEnvironment$Version environment$AndroidDevicePolicyEnvironment$Version = new Environment$AndroidDevicePolicyEnvironment$Version("VERSION_UNSPECIFIED", 0);
        VERSION_UNSPECIFIED = environment$AndroidDevicePolicyEnvironment$Version;
        Environment$AndroidDevicePolicyEnvironment$Version environment$AndroidDevicePolicyEnvironment$Version2 = new Environment$AndroidDevicePolicyEnvironment$Version("NOT_UP_TO_DATE", 1);
        NOT_UP_TO_DATE = environment$AndroidDevicePolicyEnvironment$Version2;
        Environment$AndroidDevicePolicyEnvironment$Version environment$AndroidDevicePolicyEnvironment$Version3 = new Environment$AndroidDevicePolicyEnvironment$Version("UP_TO_DATE", 2);
        UP_TO_DATE = environment$AndroidDevicePolicyEnvironment$Version3;
        f5280a = new Environment$AndroidDevicePolicyEnvironment$Version[]{environment$AndroidDevicePolicyEnvironment$Version, environment$AndroidDevicePolicyEnvironment$Version2, environment$AndroidDevicePolicyEnvironment$Version3};
    }

    public static Environment$AndroidDevicePolicyEnvironment$Version valueOf(String str) {
        return (Environment$AndroidDevicePolicyEnvironment$Version) Enum.valueOf(Environment$AndroidDevicePolicyEnvironment$Version.class, str);
    }

    public static Environment$AndroidDevicePolicyEnvironment$Version[] values() {
        return (Environment$AndroidDevicePolicyEnvironment$Version[]) f5280a.clone();
    }
}
