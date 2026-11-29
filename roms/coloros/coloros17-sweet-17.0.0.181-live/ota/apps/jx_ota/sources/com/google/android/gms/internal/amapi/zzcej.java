package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzcej implements zzarp {
    static final zzarp zza = new zzcej();

    private zzcej() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzcek zzcekVar;
        switch (i9) {
            case 0:
                zzcekVar = zzcek.MIGRATION_EVENT_TYPE_UNSPECIFIED;
                break;
            case 1:
                zzcekVar = zzcek.MIGRATION_EVENT_TYPE_START_MIGRATION;
                break;
            case 2:
                zzcekVar = zzcek.MIGRATION_EVENT_TYPE_GET_MIGRATION;
                break;
            case 3:
                zzcekVar = zzcek.MIGRATION_EVENT_TYPE_LIST_MIGRATIONS;
                break;
            case 4:
                zzcekVar = zzcek.MIGRATION_EVENT_TYPE_ATTEMPT_CHANGED;
                break;
            case 5:
                zzcekVar = zzcek.MIGRATION_EVENT_TYPE_STATUS_UPDATED;
                break;
            case 6:
                zzcekVar = zzcek.MIGRATION_EVENT_TYPE_OWNERSHIP_TRANSFERRED;
                break;
            case 7:
                zzcekVar = zzcek.MIGRATION_EVENT_TYPE_DECODE_MIGRATION_TOKEN;
                break;
            case 8:
                zzcekVar = zzcek.MIGRATION_EVENT_TYPE_CONFIGURED_NETWORK_REMOVAL;
                break;
            case 9:
                zzcekVar = zzcek.MIGRATION_EVENT_TYPE_INITIALIZE_CLIENT;
                break;
            case 10:
                zzcekVar = zzcek.MIGRATION_EVENT_TYPE_CLEAN_UP;
                break;
            default:
                zzcekVar = null;
                break;
        }
        return zzcekVar != null;
    }
}
