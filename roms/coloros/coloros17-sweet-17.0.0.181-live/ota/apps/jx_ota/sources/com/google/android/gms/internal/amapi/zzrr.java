package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzrr implements zzaro {
    WIFI_SECURITY_UNSPECIFIED(0),
    OPEN(1),
    PERSONAL(2),
    ENTERPRISE_EAP(3),
    ENTERPRISE_192(4),
    UNRECOGNIZED(-1);

    private final int zzh;

    zzrr(int i9) {
        this.zzh = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzh);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzh;
    }
}
