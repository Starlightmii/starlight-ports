package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzza implements zzaro {
    VERSION_UNSPECIFIED(0),
    NOT_UP_TO_DATE(1),
    UP_TO_DATE(2),
    UNRECOGNIZED(-1);

    private final int zzf;

    zzza(int i9) {
        this.zzf = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzf);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzf;
    }
}
