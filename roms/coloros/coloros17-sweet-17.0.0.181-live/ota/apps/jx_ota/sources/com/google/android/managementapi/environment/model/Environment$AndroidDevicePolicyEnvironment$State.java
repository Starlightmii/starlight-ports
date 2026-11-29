package com.google.android.managementapi.environment.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Environment$AndroidDevicePolicyEnvironment$State {
    public static final Environment$AndroidDevicePolicyEnvironment$State INSTALLED;
    public static final Environment$AndroidDevicePolicyEnvironment$State NOT_INSTALLED;
    public static final Environment$AndroidDevicePolicyEnvironment$State READY;
    public static final Environment$AndroidDevicePolicyEnvironment$State STATE_UNSPECIFIED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Environment$AndroidDevicePolicyEnvironment$State[] f5279a;

    static {
        Environment$AndroidDevicePolicyEnvironment$State environment$AndroidDevicePolicyEnvironment$State = new Environment$AndroidDevicePolicyEnvironment$State("STATE_UNSPECIFIED", 0);
        STATE_UNSPECIFIED = environment$AndroidDevicePolicyEnvironment$State;
        Environment$AndroidDevicePolicyEnvironment$State environment$AndroidDevicePolicyEnvironment$State2 = new Environment$AndroidDevicePolicyEnvironment$State("NOT_INSTALLED", 1);
        NOT_INSTALLED = environment$AndroidDevicePolicyEnvironment$State2;
        Environment$AndroidDevicePolicyEnvironment$State environment$AndroidDevicePolicyEnvironment$State3 = new Environment$AndroidDevicePolicyEnvironment$State("INSTALLED", 2);
        INSTALLED = environment$AndroidDevicePolicyEnvironment$State3;
        Environment$AndroidDevicePolicyEnvironment$State environment$AndroidDevicePolicyEnvironment$State4 = new Environment$AndroidDevicePolicyEnvironment$State("READY", 3);
        READY = environment$AndroidDevicePolicyEnvironment$State4;
        f5279a = new Environment$AndroidDevicePolicyEnvironment$State[]{environment$AndroidDevicePolicyEnvironment$State, environment$AndroidDevicePolicyEnvironment$State2, environment$AndroidDevicePolicyEnvironment$State3, environment$AndroidDevicePolicyEnvironment$State4};
    }

    public static Environment$AndroidDevicePolicyEnvironment$State valueOf(String str) {
        return (Environment$AndroidDevicePolicyEnvironment$State) Enum.valueOf(Environment$AndroidDevicePolicyEnvironment$State.class, str);
    }

    public static Environment$AndroidDevicePolicyEnvironment$State[] values() {
        return (Environment$AndroidDevicePolicyEnvironment$State[]) f5279a.clone();
    }
}
