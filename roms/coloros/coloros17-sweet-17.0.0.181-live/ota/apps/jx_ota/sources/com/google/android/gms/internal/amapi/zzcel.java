package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzcel implements zzarp {
    static final zzarp zza = new zzcel();

    private zzcel() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzcem zzcemVar;
        switch (i9) {
            case 0:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_UNSPECIFIED;
                break;
            case 1:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_TOKEN_PARSE_EXCEPTION;
                break;
            case 2:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_TOKEN_SIGNATURE_EXCEPTION;
                break;
            case 3:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_API_LEVEL_EXCEPTION;
                break;
            case 4:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_DEVICE_ID_MISMATCH_EXCEPTION;
                break;
            case 5:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_MANAGEMENT_MODE_MISMATCH_EXCEPTION;
                break;
            case 6:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_DPC_PACKAGE_NAME_MISMATCH_EXCEPTION;
                break;
            case 7:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_DPC_PACKAGE_SIGNATURE_MISMATCH_EXCEPTION;
                break;
            case 8:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_AWAITING_MIGRATION_EXCEPTION;
                break;
            case 9:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_TOKEN_EXPIRED_EXCEPTION;
                break;
            case 10:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_MIGRATION_NOT_FOUND;
                break;
            case 11:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_UNEXPECTED_MIGRATION_STATUS;
                break;
            case 12:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_EMPTY_TOKEN_EXCEPTION;
                break;
            case 13:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_SECURITY_EXCEPTION;
                break;
            case 14:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_NOTIFICATION_RECEIVER_COMPONENT_NAME_EXCEPTION;
                break;
            case 15:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_MANAGED_ACCOUNT_EXCEPTION;
                break;
            case 16:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_INTERNAL_EXCEPTION;
                break;
            case 17:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_TRANSFER_OWNERSHIP_FAILED;
                break;
            case 18:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_CONFIGURED_NETWORK_REMOVAL_FAILED;
                break;
            case 19:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_NETWORK_REMOVAL_REQUESTED_ON_COMPANY_OWNED;
                break;
            case 20:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_NULL_DEVICE_POLICY_MANAGER;
                break;
            case 21:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_CLOUDDPC_NOT_INSTALLED;
                break;
            case 22:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_NOTIFICATION_RECEIVER_DOES_NOT_SUBCLASS;
                break;
            case 23:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_NOTIFICATION_RECEIVER_SERVICE_NOT_EXPORTED;
                break;
            case 24:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_ADMIN_COMPONENT_NAME_NOT_SAME_PACKAGE;
                break;
            case 25:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_ADMIN_COMPONENT_NAME_NOT_ACTIVE_ADMIN;
                break;
            case 26:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_ACCESS_WIFI_STATE_PERMISSION_MISSING;
                break;
            case 27:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_PACKAGE_MANAGER_SERVICES_RETURNED_NULL;
                break;
            case 28:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_CLOUDDPC_PACKAGE_INFO_RETURNED_NULL;
                break;
            case 29:
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_CLOUDDPC_VERSION_TOO_OLD;
                break;
            default:
                zzcemVar = null;
                break;
        }
        return zzcemVar != null;
    }
}
