package com.oplus.drs.core.upload.gate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class EnvRecoveryDetector$GateCheckProfile {
    public static final EnvRecoveryDetector$GateCheckProfile FULL_CHECK;
    public static final EnvRecoveryDetector$GateCheckProfile SKIP_BATTERY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnvRecoveryDetector$GateCheckProfile[] f7566a;

    static {
        EnvRecoveryDetector$GateCheckProfile envRecoveryDetector$GateCheckProfile = new EnvRecoveryDetector$GateCheckProfile("FULL_CHECK", 0);
        FULL_CHECK = envRecoveryDetector$GateCheckProfile;
        EnvRecoveryDetector$GateCheckProfile envRecoveryDetector$GateCheckProfile2 = new EnvRecoveryDetector$GateCheckProfile("SKIP_BATTERY", 1);
        SKIP_BATTERY = envRecoveryDetector$GateCheckProfile2;
        f7566a = new EnvRecoveryDetector$GateCheckProfile[]{envRecoveryDetector$GateCheckProfile, envRecoveryDetector$GateCheckProfile2};
    }

    public static EnvRecoveryDetector$GateCheckProfile valueOf(String str) {
        return (EnvRecoveryDetector$GateCheckProfile) Enum.valueOf(EnvRecoveryDetector$GateCheckProfile.class, str);
    }

    public static EnvRecoveryDetector$GateCheckProfile[] values() {
        return (EnvRecoveryDetector$GateCheckProfile[]) f7566a.clone();
    }
}
