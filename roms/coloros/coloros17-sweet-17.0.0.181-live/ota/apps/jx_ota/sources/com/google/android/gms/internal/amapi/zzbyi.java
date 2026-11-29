package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzbyi implements zzaro {
    GET_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED(0),
    GET_ENVIRONMENT_FAILURE_REASON_SECURITY_EXCEPTION(1),
    GET_ENVIRONMENT_FAILURE_REASON_INTERNAL_EXCEPTION(2),
    GET_ENVIRONMENT_FAILURE_REASON_API_NOT_IMPLEMENTED(3);

    private final int zzf;

    zzbyi(int i9) {
        this.zzf = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzf);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzf;
    }
}
