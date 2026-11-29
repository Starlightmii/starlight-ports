package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzceo implements zzaro {
    MIGRATION_UNSPECIFIED(0),
    PREPARING_FOR_MIGRATION(1),
    RECEIVED_SERVER_RESPONSE(2),
    MIGRATING(3),
    MIGRATED(4),
    MIGRATION_TIMED_OUT(5),
    MIGRATION_TOKEN_EXPIRED(6),
    POLICY_NOT_FOUND(7),
    SERVER_ERROR(8),
    NETWORK_ERROR(9),
    UNKNOWN_ERROR(10),
    CONFIGURED_NETWORK_REMOVAL_ERROR(11),
    MIGRATION_FEATURE_NOT_ENABLED(12);

    private final int zzo;

    zzceo(int i9) {
        this.zzo = i9;
    }

    public static zzarp zzb() {
        return zzcen.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzo);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzo;
    }
}
