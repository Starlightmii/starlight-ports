package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzyz implements zzaro {
    STATE_UNSPECIFIED(0),
    NOT_PREPARED(1),
    PREPARED(3),
    UNRECOGNIZED(-1);

    private final int zzf;

    zzyz(int i9) {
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
