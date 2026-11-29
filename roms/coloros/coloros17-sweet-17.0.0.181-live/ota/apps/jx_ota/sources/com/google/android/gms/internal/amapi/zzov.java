package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzov implements zzaro {
    ENCRYPTION_STATUS_UNSPECIFIED(0),
    UNSUPPORTED(1),
    INACTIVE(2),
    ACTIVATING(3),
    ACTIVE(4),
    ACTIVE_DEFAULT_KEY(5),
    ACTIVE_PER_USER(6),
    UNRECOGNIZED(-1);

    private final int zzj;

    zzov(int i9) {
        this.zzj = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzj);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzj;
    }
}
