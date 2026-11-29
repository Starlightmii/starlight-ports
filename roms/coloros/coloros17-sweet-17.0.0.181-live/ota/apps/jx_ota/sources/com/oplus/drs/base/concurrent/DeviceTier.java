package com.oplus.drs.base.concurrent;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceTier {
    public static final DeviceTier HIGH;
    public static final DeviceTier LOW;
    public static final DeviceTier MID;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ DeviceTier[] f7373a;

    static {
        DeviceTier deviceTier = new DeviceTier("LOW", 0);
        LOW = deviceTier;
        DeviceTier deviceTier2 = new DeviceTier("MID", 1);
        MID = deviceTier2;
        DeviceTier deviceTier3 = new DeviceTier("HIGH", 2);
        HIGH = deviceTier3;
        f7373a = new DeviceTier[]{deviceTier, deviceTier2, deviceTier3};
    }

    public static DeviceTier valueOf(String str) {
        return (DeviceTier) Enum.valueOf(DeviceTier.class, str);
    }

    public static DeviceTier[] values() {
        return (DeviceTier[]) f7373a.clone();
    }
}
