package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zztc implements zzaro {
    STATE_UNSPECIFIED(0),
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
    MIGRATION_FEATURE_NOT_ENABLED(12),
    UNRECOGNIZED(-1);

    private final int zzp;

    zztc(int i9) {
        this.zzp = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzp);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzp;
    }
}
