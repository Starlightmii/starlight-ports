package com.google.android.managementapi.environment.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class EnvironmentEvent$EventCase$Kind {
    public static final EnvironmentEvent$EventCase$Kind ANDROID_DEVICE_POLICY_INSTALL_CONSENT_ACCEPTED;
    public static final EnvironmentEvent$EventCase$Kind NONE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnvironmentEvent$EventCase$Kind[] f5281a;

    static {
        EnvironmentEvent$EventCase$Kind environmentEvent$EventCase$Kind = new EnvironmentEvent$EventCase$Kind("NONE", 0);
        NONE = environmentEvent$EventCase$Kind;
        EnvironmentEvent$EventCase$Kind environmentEvent$EventCase$Kind2 = new EnvironmentEvent$EventCase$Kind("ANDROID_DEVICE_POLICY_INSTALL_CONSENT_ACCEPTED", 1);
        ANDROID_DEVICE_POLICY_INSTALL_CONSENT_ACCEPTED = environmentEvent$EventCase$Kind2;
        f5281a = new EnvironmentEvent$EventCase$Kind[]{environmentEvent$EventCase$Kind, environmentEvent$EventCase$Kind2};
    }

    public static EnvironmentEvent$EventCase$Kind valueOf(String str) {
        return (EnvironmentEvent$EventCase$Kind) Enum.valueOf(EnvironmentEvent$EventCase$Kind.class, str);
    }

    public static EnvironmentEvent$EventCase$Kind[] values() {
        return (EnvironmentEvent$EventCase$Kind[]) f5281a.clone();
    }
}
