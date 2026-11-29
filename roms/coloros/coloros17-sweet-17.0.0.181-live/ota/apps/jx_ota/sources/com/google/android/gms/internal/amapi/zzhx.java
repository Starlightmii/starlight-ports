package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzhx implements zzaro {
    UNSPECIFIED(0),
    SUCCESS(1),
    APP_NOT_FOUND(2),
    APP_PROTECTED(3),
    API_LEVEL(4),
    UNRECOGNIZED(-1);

    private final int zzh;

    zzhx(int i9) {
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
