package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzkb implements zzaro {
    UNSPECIFIED(0),
    GENERIC_ERROR(1),
    PENDING(2),
    COMPLETE(3),
    UNRECOGNIZED(-1);

    private final int zzg;

    zzkb(int i9) {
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
