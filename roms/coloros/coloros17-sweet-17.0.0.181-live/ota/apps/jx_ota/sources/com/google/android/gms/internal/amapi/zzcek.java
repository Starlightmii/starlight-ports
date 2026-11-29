package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzcek implements zzaro {
    MIGRATION_EVENT_TYPE_UNSPECIFIED(0),
    MIGRATION_EVENT_TYPE_START_MIGRATION(1),
    MIGRATION_EVENT_TYPE_GET_MIGRATION(2),
    MIGRATION_EVENT_TYPE_LIST_MIGRATIONS(3),
    MIGRATION_EVENT_TYPE_ATTEMPT_CHANGED(4),
    MIGRATION_EVENT_TYPE_STATUS_UPDATED(5),
    MIGRATION_EVENT_TYPE_OWNERSHIP_TRANSFERRED(6),
    MIGRATION_EVENT_TYPE_DECODE_MIGRATION_TOKEN(7),
    MIGRATION_EVENT_TYPE_CONFIGURED_NETWORK_REMOVAL(8),
    MIGRATION_EVENT_TYPE_INITIALIZE_CLIENT(9),
    MIGRATION_EVENT_TYPE_CLEAN_UP(10);

    private final int zzm;

    zzcek(int i9) {
        this.zzm = i9;
    }

    public static zzarp zzb() {
        return zzcej.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzm);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzm;
    }
}
