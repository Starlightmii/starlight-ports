package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzri implements zzaro {
    ISSUE_LEVEL_UNSPECIFIED(0),
    WARNING(1),
    ERROR(2),
    UNRECOGNIZED(-1);

    private final int zzf;

    zzri(int i9) {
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
