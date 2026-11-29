package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzqq implements zzaro {
    OWNERSHIP_UNSPECIFIED(0),
    COMPANY_OWNED(1),
    PERSONALLY_OWNED(2),
    UNRECOGNIZED(-1);

    private final int zzf;

    zzqq(int i9) {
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
