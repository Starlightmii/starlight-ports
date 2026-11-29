package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzccb implements zzaro {
    UPDATED_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED(0),
    UPDATED_ENVIRONMENT_FAILURE_REASON_ENVIRONMENT_LISTENER_EXCEPTION(1);

    private final int zzd;

    zzccb(int i9) {
        this.zzd = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzd);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzd;
    }
}
