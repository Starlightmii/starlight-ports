package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzds implements zzaro {
    ACCOUNT_SETUP_FAILURE_REASON_UNSPECIFIED(0),
    ACCOUNT_SETUP_FAILURE_REASON_UNKNOWN(1),
    ACCOUNT_SETUP_FAILURE_ATTEMPT_CANCELLED(2),
    ACCOUNT_SETUP_FAILURE_REQUIRED_ACCOUNT_NOT_IN_ENTERPRISE(3),
    ACCOUNT_SETUP_FAILURE_NEW_ACCOUNT_NOT_IN_ENTERPRISE(4),
    UNRECOGNIZED(-1);

    private final int zzh;

    zzds(int i9) {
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
