package com.oplus.drs.track.legacy;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class LegacyDrainManager$TableType {
    public static final LegacyDrainManager$TableType HASH_ALL_NET_AS_NR;
    public static final LegacyDrainManager$TableType HASH_WIFI_AS_NR;
    public static final LegacyDrainManager$TableType REALTIME;
    public static final LegacyDrainManager$TableType TIMING_ALL_NET;
    public static final LegacyDrainManager$TableType TIMING_WIFI;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ LegacyDrainManager$TableType[] f7854a;

    static {
        LegacyDrainManager$TableType legacyDrainManager$TableType = new LegacyDrainManager$TableType("REALTIME", 0);
        REALTIME = legacyDrainManager$TableType;
        LegacyDrainManager$TableType legacyDrainManager$TableType2 = new LegacyDrainManager$TableType("TIMING_ALL_NET", 1);
        TIMING_ALL_NET = legacyDrainManager$TableType2;
        LegacyDrainManager$TableType legacyDrainManager$TableType3 = new LegacyDrainManager$TableType("TIMING_WIFI", 2);
        TIMING_WIFI = legacyDrainManager$TableType3;
        LegacyDrainManager$TableType legacyDrainManager$TableType4 = new LegacyDrainManager$TableType("HASH_ALL_NET_AS_NR", 3);
        HASH_ALL_NET_AS_NR = legacyDrainManager$TableType4;
        LegacyDrainManager$TableType legacyDrainManager$TableType5 = new LegacyDrainManager$TableType("HASH_WIFI_AS_NR", 4);
        HASH_WIFI_AS_NR = legacyDrainManager$TableType5;
        f7854a = new LegacyDrainManager$TableType[]{legacyDrainManager$TableType, legacyDrainManager$TableType2, legacyDrainManager$TableType3, legacyDrainManager$TableType4, legacyDrainManager$TableType5};
    }

    public static LegacyDrainManager$TableType valueOf(String str) {
        return (LegacyDrainManager$TableType) Enum.valueOf(LegacyDrainManager$TableType.class, str);
    }

    public static LegacyDrainManager$TableType[] values() {
        return (LegacyDrainManager$TableType[]) f7854a.clone();
    }
}
