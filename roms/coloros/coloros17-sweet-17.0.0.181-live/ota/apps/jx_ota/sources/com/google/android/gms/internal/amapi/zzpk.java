package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzpk implements zzaro {
    ISSUE_TYPE_UNSPECIFIED(0),
    PERMISSION_ISSUE(1),
    UNSUPPORTED_ON_CURRENT_VERSION(2),
    CACHED_DATA_USED(3),
    INTERNAL_ERROR(4),
    SIGNAL_UNDETERMINED(5),
    UNRECOGNIZED(-1);

    private final int zzi;

    zzpk(int i9) {
        this.zzi = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzi;
    }
}
