package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzbxg implements zzaro {
    DEVICE_REQUEST_FAILURE_REASON_UNSPECIFIED(0),
    DEVICE_REQUEST_FAILURE_REASON_SECURITY_EXCEPTION(1),
    DEVICE_REQUEST_FAILURE_REASON_INTERNAL_EXCEPTION(2),
    DEVICE_REQUEST_FAILURE_REASON_API_LEVEL_EXCEPTION(3),
    DEVICE_REQUEST_FAILURE_REASON_API_NOT_IMPLEMENTED(4),
    DEVICE_REQUEST_FAILURE_REASON_CLOUDDPC_NOT_INSTALLED(5),
    DEVICE_REQUEST_FAILURE_REASON_CLOUDDPC_NOT_ENABLED(6),
    DEVICE_REQUEST_FAILURE_REASON_DEADLINE_EXCEEDED(7);

    private final int zzj;

    zzbxg(int i9) {
        this.zzj = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzj);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzj;
    }
}
