package com.oplus.drs.track.legacy;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7861a;

    static {
        int[] iArr = new int[LegacyDrainManager$TableType.values().length];
        f7861a = iArr;
        try {
            iArr[LegacyDrainManager$TableType.REALTIME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7861a[LegacyDrainManager$TableType.TIMING_ALL_NET.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7861a[LegacyDrainManager$TableType.TIMING_WIFI.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7861a[LegacyDrainManager$TableType.HASH_ALL_NET_AS_NR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f7861a[LegacyDrainManager$TableType.HASH_WIFI_AS_NR.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
