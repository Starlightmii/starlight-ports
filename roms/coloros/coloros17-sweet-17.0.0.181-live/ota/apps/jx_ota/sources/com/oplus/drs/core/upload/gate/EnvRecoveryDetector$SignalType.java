package com.oplus.drs.core.upload.gate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class EnvRecoveryDetector$SignalType {
    public static final EnvRecoveryDetector$SignalType NETWORK;
    public static final EnvRecoveryDetector$SignalType RESTRICTION;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnvRecoveryDetector$SignalType[] f7567a;

    static {
        EnvRecoveryDetector$SignalType envRecoveryDetector$SignalType = new EnvRecoveryDetector$SignalType("NETWORK", 0);
        NETWORK = envRecoveryDetector$SignalType;
        EnvRecoveryDetector$SignalType envRecoveryDetector$SignalType2 = new EnvRecoveryDetector$SignalType("RESTRICTION", 1);
        RESTRICTION = envRecoveryDetector$SignalType2;
        f7567a = new EnvRecoveryDetector$SignalType[]{envRecoveryDetector$SignalType, envRecoveryDetector$SignalType2};
    }

    public static EnvRecoveryDetector$SignalType valueOf(String str) {
        return (EnvRecoveryDetector$SignalType) Enum.valueOf(EnvRecoveryDetector$SignalType.class, str);
    }

    public static EnvRecoveryDetector$SignalType[] values() {
        return (EnvRecoveryDetector$SignalType[]) f7567a.clone();
    }
}
