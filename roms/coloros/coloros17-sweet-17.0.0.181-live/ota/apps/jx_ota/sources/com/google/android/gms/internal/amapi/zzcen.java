package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzcen implements zzarp {
    static final zzarp zza = new zzcen();

    private zzcen() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzceo zzceoVar;
        switch (i9) {
            case 0:
                zzceoVar = zzceo.MIGRATION_UNSPECIFIED;
                break;
            case 1:
                zzceoVar = zzceo.PREPARING_FOR_MIGRATION;
                break;
            case 2:
                zzceoVar = zzceo.RECEIVED_SERVER_RESPONSE;
                break;
            case 3:
                zzceoVar = zzceo.MIGRATING;
                break;
            case 4:
                zzceoVar = zzceo.MIGRATED;
                break;
            case 5:
                zzceoVar = zzceo.MIGRATION_TIMED_OUT;
                break;
            case 6:
                zzceoVar = zzceo.MIGRATION_TOKEN_EXPIRED;
                break;
            case 7:
                zzceoVar = zzceo.POLICY_NOT_FOUND;
                break;
            case 8:
                zzceoVar = zzceo.SERVER_ERROR;
                break;
            case 9:
                zzceoVar = zzceo.NETWORK_ERROR;
                break;
            case 10:
                zzceoVar = zzceo.UNKNOWN_ERROR;
                break;
            case 11:
                zzceoVar = zzceo.CONFIGURED_NETWORK_REMOVAL_ERROR;
                break;
            case 12:
                zzceoVar = zzceo.MIGRATION_FEATURE_NOT_ENABLED;
                break;
            default:
                zzceoVar = null;
                break;
        }
        return zzceoVar != null;
    }
}
