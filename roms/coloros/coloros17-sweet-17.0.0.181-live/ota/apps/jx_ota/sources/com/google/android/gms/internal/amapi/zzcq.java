package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzcq implements zzaro {
    AUTHENTICATION_TYPE_UNSPECIFIED(0),
    USER_AUTHENTICATED(1),
    ANONYMOUS(2),
    UNRECOGNIZED(-1);

    private final int zzf;

    zzcq(int i9) {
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
