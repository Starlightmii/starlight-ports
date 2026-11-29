package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzcbc implements zzaro {
    PENDING_STATE_UNSPECIFIED(0),
    PENDING_PHONESKY_UPDATE(1),
    PENDING_CLOUDDPC_UPDATE_OR_INSTALLATION(2);

    private final int zze;

    zzcbc(int i9) {
        this.zze = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zze);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zze;
    }
}
