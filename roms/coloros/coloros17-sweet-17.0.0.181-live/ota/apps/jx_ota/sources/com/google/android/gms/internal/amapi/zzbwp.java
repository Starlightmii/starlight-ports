package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzbwp implements zzaro {
    FAILURE_REASON_UNSPECIFIED(0),
    INVALID_NOTIFICATION_RECEIVER_COMPONENT_EXCEPTION(1),
    INVALID_ADMIN_COMPONENT_EXCEPTION(2),
    ENVIRONMENT_NOT_READY(3),
    UNKNOWN_EXCEPTION(4),
    INVALID_ENROLLMENT_TOKEN_EXCEPTION(5),
    LAFORGE_ADDITION_ACCOUNT_ERROR(6);

    private final int zzi;

    zzbwp(int i9) {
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
