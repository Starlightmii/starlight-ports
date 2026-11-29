package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzcdw implements zzaro {
    ANDROID_COMPONENT_ENABLED_STATE_UNSPECIFIED(0),
    ENABLED_STATE_ERROR(1),
    ENABLED_STATE_UNRECOGNIZED(2),
    ENABLED_STATE_DEFAULT(3),
    ENABLED(4),
    DISABLED(5),
    DISABLED_USER(6),
    DISABLED_UNTIL_USED(7);

    private final int zzj;

    zzcdw(int i9) {
        this.zzj = i9;
    }

    public static zzarp zzb() {
        return zzcdv.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzj);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzj;
    }
}
