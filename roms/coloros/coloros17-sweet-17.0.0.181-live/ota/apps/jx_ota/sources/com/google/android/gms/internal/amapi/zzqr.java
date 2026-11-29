package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzqr implements zzaro {
    WORK_PROFILE_STATE_UNSPECIFIED(0),
    WORK_PROFILE_PRESENT(1),
    WORK_PROFILE_NOT_PRESENT(2),
    UNRECOGNIZED(-1);

    private final int zzf;

    zzqr(int i9) {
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
