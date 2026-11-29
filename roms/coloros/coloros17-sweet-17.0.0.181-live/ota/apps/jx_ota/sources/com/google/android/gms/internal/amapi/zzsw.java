package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzsw extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzts zztsVar = (zzts) obj;
        switch (zztsVar) {
            case STATE_UNSPECIFIED:
                return zztc.STATE_UNSPECIFIED;
            case PREPARING_FOR_MIGRATION:
                return zztc.PREPARING_FOR_MIGRATION;
            case RECEIVED_SERVER_RESPONSE:
                return zztc.RECEIVED_SERVER_RESPONSE;
            case MIGRATING:
                return zztc.MIGRATING;
            case MIGRATED:
                return zztc.MIGRATED;
            case MIGRATION_TIMED_OUT:
                return zztc.MIGRATION_TIMED_OUT;
            case MIGRATION_TOKEN_EXPIRED:
                return zztc.MIGRATION_TOKEN_EXPIRED;
            case POLICY_NOT_FOUND:
                return zztc.POLICY_NOT_FOUND;
            case SERVER_ERROR:
                return zztc.SERVER_ERROR;
            case NETWORK_ERROR:
                return zztc.NETWORK_ERROR;
            case UNKNOWN_ERROR:
                return zztc.UNKNOWN_ERROR;
            case CONFIGURED_NETWORK_REMOVAL_ERROR:
                return zztc.CONFIGURED_NETWORK_REMOVAL_ERROR;
            case MIGRATION_FEATURE_NOT_ENABLED:
                return zztc.MIGRATION_FEATURE_NOT_ENABLED;
            case UNRECOGNIZED:
                return zztc.UNRECOGNIZED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zztsVar)));
        }
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zztc zztcVar = (zztc) obj;
        switch (zztcVar) {
            case STATE_UNSPECIFIED:
                return zzts.STATE_UNSPECIFIED;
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
            case UNRECOGNIZED:
                return zzts.UNRECOGNIZED;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zztcVar)));
        }
    }
}
