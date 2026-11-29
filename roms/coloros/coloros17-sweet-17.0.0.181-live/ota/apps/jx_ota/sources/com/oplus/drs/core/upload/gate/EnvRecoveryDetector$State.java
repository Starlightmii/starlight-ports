package com.oplus.drs.core.upload.gate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class EnvRecoveryDetector$State {
    public static final EnvRecoveryDetector$State IDLE;
    public static final EnvRecoveryDetector$State WAITING_STABLE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnvRecoveryDetector$State[] f7568a;

    static {
        EnvRecoveryDetector$State envRecoveryDetector$State = new EnvRecoveryDetector$State("IDLE", 0);
        IDLE = envRecoveryDetector$State;
        EnvRecoveryDetector$State envRecoveryDetector$State2 = new EnvRecoveryDetector$State("WAITING_STABLE", 1);
        WAITING_STABLE = envRecoveryDetector$State2;
        f7568a = new EnvRecoveryDetector$State[]{envRecoveryDetector$State, envRecoveryDetector$State2};
    }

    public static EnvRecoveryDetector$State valueOf(String str) {
        return (EnvRecoveryDetector$State) Enum.valueOf(EnvRecoveryDetector$State.class, str);
    }

    public static EnvRecoveryDetector$State[] values() {
        return (EnvRecoveryDetector$State[]) f7568a.clone();
    }
}
