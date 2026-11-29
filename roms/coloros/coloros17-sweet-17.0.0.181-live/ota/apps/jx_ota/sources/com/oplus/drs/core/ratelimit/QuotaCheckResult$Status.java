package com.oplus.drs.core.ratelimit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class QuotaCheckResult$Status {
    public static final QuotaCheckResult$Status ALLOWED;
    public static final QuotaCheckResult$Status APP_EXCEEDED;
    public static final QuotaCheckResult$Status GLOBAL_EXCEEDED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ QuotaCheckResult$Status[] f7507a;

    static {
        QuotaCheckResult$Status quotaCheckResult$Status = new QuotaCheckResult$Status("ALLOWED", 0);
        ALLOWED = quotaCheckResult$Status;
        QuotaCheckResult$Status quotaCheckResult$Status2 = new QuotaCheckResult$Status("APP_EXCEEDED", 1);
        APP_EXCEEDED = quotaCheckResult$Status2;
        QuotaCheckResult$Status quotaCheckResult$Status3 = new QuotaCheckResult$Status("GLOBAL_EXCEEDED", 2);
        GLOBAL_EXCEEDED = quotaCheckResult$Status3;
        f7507a = new QuotaCheckResult$Status[]{quotaCheckResult$Status, quotaCheckResult$Status2, quotaCheckResult$Status3};
    }

    public static QuotaCheckResult$Status valueOf(String str) {
        return (QuotaCheckResult$Status) Enum.valueOf(QuotaCheckResult$Status.class, str);
    }

    public static QuotaCheckResult$Status[] values() {
        return (QuotaCheckResult$Status[]) f7507a.clone();
    }
}
