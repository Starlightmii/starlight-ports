package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzqe implements zzaro {
    UPDATE_STATUS_UNKNOWN(0),
    UP_TO_DATE(1),
    UNKNOWN_UPDATE_AVAILABLE(2),
    SECURITY_UPDATE_AVAILABLE(3),
    OS_UPDATE_AVAILABLE(4),
    UNRECOGNIZED(-1);

    private final int zzh;

    zzqe(int i9) {
        this.zzh = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzh);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzh;
    }
}
