package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzcch implements zzaro {
    FAILURE_REASON_UNSPECIFIED(0),
    APP_ROLES_LISTENER_ON_APP_ROLES_SET_EXCEPTION(1);

    private final int zzd;

    zzcch(int i9) {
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
