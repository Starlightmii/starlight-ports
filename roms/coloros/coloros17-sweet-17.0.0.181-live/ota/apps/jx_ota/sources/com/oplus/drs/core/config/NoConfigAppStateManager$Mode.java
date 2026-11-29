package com.oplus.drs.core.config;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class NoConfigAppStateManager$Mode {
    public static final NoConfigAppStateManager$Mode NORMAL_FALLBACK;
    public static final NoConfigAppStateManager$Mode REALTIME_FALLBACK;
    public static final NoConfigAppStateManager$Mode REVERT_TO_PENDING;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ NoConfigAppStateManager$Mode[] f7388a;

    static {
        NoConfigAppStateManager$Mode noConfigAppStateManager$Mode = new NoConfigAppStateManager$Mode("REALTIME_FALLBACK", 0);
        REALTIME_FALLBACK = noConfigAppStateManager$Mode;
        NoConfigAppStateManager$Mode noConfigAppStateManager$Mode2 = new NoConfigAppStateManager$Mode("NORMAL_FALLBACK", 1);
        NORMAL_FALLBACK = noConfigAppStateManager$Mode2;
        NoConfigAppStateManager$Mode noConfigAppStateManager$Mode3 = new NoConfigAppStateManager$Mode("REVERT_TO_PENDING", 2);
        REVERT_TO_PENDING = noConfigAppStateManager$Mode3;
        f7388a = new NoConfigAppStateManager$Mode[]{noConfigAppStateManager$Mode, noConfigAppStateManager$Mode2, noConfigAppStateManager$Mode3};
    }

    public static NoConfigAppStateManager$Mode valueOf(String str) {
        return (NoConfigAppStateManager$Mode) Enum.valueOf(NoConfigAppStateManager$Mode.class, str);
    }

    public static NoConfigAppStateManager$Mode[] values() {
        return (NoConfigAppStateManager$Mode[]) f7388a.clone();
    }
}
