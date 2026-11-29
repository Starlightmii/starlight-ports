package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
abstract class zzso extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzceo zzceoVar = (zzceo) obj;
        switch (zzceoVar) {
            case MIGRATION_UNSPECIFIED:
                return zza();
            case PREPARING_FOR_MIGRATION:
                return zzts.PREPARING_FOR_MIGRATION;
            case RECEIVED_SERVER_RESPONSE:
                return zzts.RECEIVED_SERVER_RESPONSE;
            case MIGRATING:
                return zzts.MIGRATING;
            case MIGRATED:
                return zzts.MIGRATED;
            case MIGRATION_TIMED_OUT:
                return zzts.MIGRATION_TIMED_OUT;
            case MIGRATION_TOKEN_EXPIRED:
                return zzts.MIGRATION_TOKEN_EXPIRED;
            case POLICY_NOT_FOUND:
                return zzts.POLICY_NOT_FOUND;
            case SERVER_ERROR:
                return zzts.SERVER_ERROR;
            case NETWORK_ERROR:
                return zzts.NETWORK_ERROR;
            case UNKNOWN_ERROR:
                return zzts.UNKNOWN_ERROR;
            case CONFIGURED_NETWORK_REMOVAL_ERROR:
                return zzts.CONFIGURED_NETWORK_REMOVAL_ERROR;
            case MIGRATION_FEATURE_NOT_ENABLED:
                return zzts.MIGRATION_FEATURE_NOT_ENABLED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzceoVar)));
        }
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzts zztsVar = (zzts) obj;
        switch (zztsVar) {
            case STATE_UNSPECIFIED:
                return zzb();
            case PREPARING_FOR_MIGRATION:
                return zzceo.PREPARING_FOR_MIGRATION;
            case RECEIVED_SERVER_RESPONSE:
                return zzceo.RECEIVED_SERVER_RESPONSE;
            case MIGRATING:
                return zzceo.MIGRATING;
            case MIGRATED:
                return zzceo.MIGRATED;
            case MIGRATION_TIMED_OUT:
                return zzceo.MIGRATION_TIMED_OUT;
            case MIGRATION_TOKEN_EXPIRED:
                return zzceo.MIGRATION_TOKEN_EXPIRED;
            case POLICY_NOT_FOUND:
                return zzceo.POLICY_NOT_FOUND;
            case SERVER_ERROR:
                return zzceo.SERVER_ERROR;
            case NETWORK_ERROR:
                return zzceo.NETWORK_ERROR;
            case UNKNOWN_ERROR:
                return zzceo.UNKNOWN_ERROR;
            case CONFIGURED_NETWORK_REMOVAL_ERROR:
                return zzceo.CONFIGURED_NETWORK_REMOVAL_ERROR;
            case MIGRATION_FEATURE_NOT_ENABLED:
                return zzceo.MIGRATION_FEATURE_NOT_ENABLED;
            case UNRECOGNIZED:
                return zzc();
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zztsVar)));
        }
    }

    public abstract zzts zza();

    public abstract zzceo zzb();

    public abstract zzceo zzc();
}
