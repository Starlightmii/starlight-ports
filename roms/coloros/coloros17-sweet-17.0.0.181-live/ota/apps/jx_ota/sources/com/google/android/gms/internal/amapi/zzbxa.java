package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzbxa implements zzaro {
    CLOUDDPC_VERSION_INFO_STATUS_UNSPECIFIED(0),
    CLOUDDPC_INSTALLED(1),
    CLOUDDPC_NOT_INSTALLED(2),
    CLOUDDPC_VERSION_INFO_ERROR(3);

    private final int zzf;

    zzbxa(int i9) {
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
