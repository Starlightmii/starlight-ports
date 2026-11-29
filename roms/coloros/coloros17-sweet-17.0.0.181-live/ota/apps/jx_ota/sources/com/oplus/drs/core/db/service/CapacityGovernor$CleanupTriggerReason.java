package com.oplus.drs.core.db.service;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class CapacityGovernor$CleanupTriggerReason {
    public static final CapacityGovernor$CleanupTriggerReason MANUAL;
    public static final CapacityGovernor$CleanupTriggerReason SCHEDULED;
    public static final CapacityGovernor$CleanupTriggerReason SQLITE_FULL_EXCEPTION;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ CapacityGovernor$CleanupTriggerReason[] f7389a;

    static {
        CapacityGovernor$CleanupTriggerReason capacityGovernor$CleanupTriggerReason = new CapacityGovernor$CleanupTriggerReason("SCHEDULED", 0);
        SCHEDULED = capacityGovernor$CleanupTriggerReason;
        CapacityGovernor$CleanupTriggerReason capacityGovernor$CleanupTriggerReason2 = new CapacityGovernor$CleanupTriggerReason("SQLITE_FULL_EXCEPTION", 1);
        SQLITE_FULL_EXCEPTION = capacityGovernor$CleanupTriggerReason2;
        CapacityGovernor$CleanupTriggerReason capacityGovernor$CleanupTriggerReason3 = new CapacityGovernor$CleanupTriggerReason("MANUAL", 2);
        MANUAL = capacityGovernor$CleanupTriggerReason3;
        f7389a = new CapacityGovernor$CleanupTriggerReason[]{capacityGovernor$CleanupTriggerReason, capacityGovernor$CleanupTriggerReason2, capacityGovernor$CleanupTriggerReason3};
    }

    public static CapacityGovernor$CleanupTriggerReason valueOf(String str) {
        return (CapacityGovernor$CleanupTriggerReason) Enum.valueOf(CapacityGovernor$CleanupTriggerReason.class, str);
    }

    public static CapacityGovernor$CleanupTriggerReason[] values() {
        return (CapacityGovernor$CleanupTriggerReason[]) f7389a.clone();
    }
}
