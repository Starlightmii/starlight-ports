package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzbzj implements zzaro {
    SUCCESS_STATE_UNSPECIFIED(0),
    RESULT_OK(1),
    RESULT_SKIPPED_SIGNIN(2);

    private final int zze;

    zzbzj(int i9) {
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
