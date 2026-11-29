package com.oplus.drs.core.monitor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class IMonitor$RestrictionLevel {
    public static final IMonitor$RestrictionLevel HIGH;
    public static final IMonitor$RestrictionLevel LOW;
    public static final IMonitor$RestrictionLevel MID;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ IMonitor$RestrictionLevel[] f7490a;

    static {
        IMonitor$RestrictionLevel iMonitor$RestrictionLevel = new IMonitor$RestrictionLevel("LOW", 0);
        LOW = iMonitor$RestrictionLevel;
        IMonitor$RestrictionLevel iMonitor$RestrictionLevel2 = new IMonitor$RestrictionLevel("MID", 1);
        MID = iMonitor$RestrictionLevel2;
        IMonitor$RestrictionLevel iMonitor$RestrictionLevel3 = new IMonitor$RestrictionLevel("HIGH", 2);
        HIGH = iMonitor$RestrictionLevel3;
        f7490a = new IMonitor$RestrictionLevel[]{iMonitor$RestrictionLevel, iMonitor$RestrictionLevel2, iMonitor$RestrictionLevel3};
    }

    public static IMonitor$RestrictionLevel valueOf(String str) {
        return (IMonitor$RestrictionLevel) Enum.valueOf(IMonitor$RestrictionLevel.class, str);
    }

    public static IMonitor$RestrictionLevel[] values() {
        return (IMonitor$RestrictionLevel[]) f7490a.clone();
    }
}
