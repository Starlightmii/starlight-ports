package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzbza implements zzaro {
    FAILURE_REASON_UNSPECIFIED(0),
    FAILURE_REASON_UNKNOWN(1),
    AUTHENTICATION_ERROR(2);

    private final int zze;

    zzbza(int i9) {
        this.zze = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zze);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zze;
    }
}
