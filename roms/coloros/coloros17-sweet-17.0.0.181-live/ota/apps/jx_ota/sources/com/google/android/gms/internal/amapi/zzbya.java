package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzbya implements zzaro {
    REMOVAL_STATUS_UNSPECIFIED(0),
    REMOVAL_SUCCEEDED(1),
    REMOVAL_FAILED_WITH_UNKNOWN_REASON(2),
    REMOVAL_FAILED_NOT_CALLER_CONFIGURED(3),
    SKIPPED_DUPLICATE(4),
    SKIPPED_REMAINING_ON_FAILURE(5),
    SKIPPED_NOT_PASSED_FOR_REMOVAL(6);

    private final int zzi;

    zzbya(int i9) {
        this.zzi = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzi;
    }
}
