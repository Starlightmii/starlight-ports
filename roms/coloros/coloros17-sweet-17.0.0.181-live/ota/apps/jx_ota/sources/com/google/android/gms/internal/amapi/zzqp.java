package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzqp implements zzaro {
    MANAGEMENT_MODE_UNSPECIFIED(0),
    DEVICE_OWNER(1),
    PROFILE_OWNER(2),
    UNMANAGED(3),
    UNRECOGNIZED(-1);

    private final int zzg;

    zzqp(int i9) {
        this.zzg = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzg);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzg;
    }
}
