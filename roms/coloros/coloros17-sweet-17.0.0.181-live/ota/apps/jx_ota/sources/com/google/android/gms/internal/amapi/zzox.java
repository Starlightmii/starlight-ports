package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzox implements zzaro {
    COMPLEXITY_UNSPECIFIED(0),
    NONE(1),
    LOW(2),
    MEDIUM(3),
    HIGH(4),
    UNRECOGNIZED(-1);

    private final int zzh;

    zzox(int i9) {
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
