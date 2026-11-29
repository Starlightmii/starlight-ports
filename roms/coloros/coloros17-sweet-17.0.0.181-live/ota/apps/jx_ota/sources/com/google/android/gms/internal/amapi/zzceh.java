package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzceh implements zzarp {
    static final zzarp zza = new zzceh();

    private zzceh() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzcei zzceiVar;
        switch (i9) {
            case 0:
                zzceiVar = zzcei.UNSPECIFIED_LOG;
                break;
            case 1:
                zzceiVar = zzcei.SETUP_STARTED_EVENT;
                break;
            case 2:
                zzceiVar = zzcei.SETUP_COMPLETE_EVENT;
                break;
            case 3:
                zzceiVar = zzcei.SETUP_STEP_STARTED_EVENT;
                break;
            case 4:
                zzceiVar = zzcei.SETUP_STEP_COMPLETE_EVENT;
                break;
            case 5:
                zzceiVar = zzcei.FCM_CLIENT_MESSAGE_RECEIVED;
                break;
            case 6:
                zzceiVar = zzcei.FCM_CLIENT_POLICY_PULL;
                break;
            case 7:
                zzceiVar = zzcei.FCM_CLIENT_COMMAND_FETCH;
                break;
            case 8:
                zzceiVar = zzcei.SETUP_APP_INSTALL_DETAIL_EVENT;
                break;
            case 9:
                zzceiVar = zzcei.STATUS_REPORT_EVENT;
                break;
            case 10:
                zzceiVar = zzcei.NETWORK_EVENT;
                break;
            case 11:
                zzceiVar = zzcei.EXTENSIBILITY_EVENT;
                break;
            case 12:
                zzceiVar = zzcei.COMMAND_EVENT;
                break;
            case 13:
                zzceiVar = zzcei.FCM_CLIENT_BUG_REPORT;
                break;
            case 14:
                zzceiVar = zzcei.RECOVERY;
                break;
            case 15:
                zzceiVar = zzcei.LOST_MODE;
                break;
            case 16:
                zzceiVar = zzcei.START_LOST_MODE;
                break;
            case 17:
                zzceiVar = zzcei.STOP_LOST_MODE;
                break;
            case 18:
                zzceiVar = zzcei.POLICY_APPLICATION_START;
                break;
            case 19:
                zzceiVar = zzcei.POLICY_APPLICATION_END;
                break;
            case 20:
                zzceiVar = zzcei.MCM_CHANGED;
                break;
            case 21:
                zzceiVar = zzcei.APPLICATIONS_REPORTING;
                break;
            case 22:
                zzceiVar = zzcei.POLICY_QUEUED;
                break;
            case 23:
                zzceiVar = zzcei.POLICY_UPDATE_STARTED;
                break;
            case 24:
                zzceiVar = zzcei.POLICY_PULLED;
                break;
            case 25:
                zzceiVar = zzcei.COMPLIANCE_FLOW_START;
                break;
            case 26:
                zzceiVar = zzcei.COMPLIANCE_FLOW_END;
                break;
            case 27:
                zzceiVar = zzcei.POLICY_SIGNATURE_VERIFICATION;
                break;
            case 28:
                zzceiVar = zzcei.DPC_MIGRATION_EVENT;
                break;
            case 29:
                zzceiVar = zzcei.APP_AUTO_INSTALL_ERROR_REPORTING;
                break;
            case 30:
                zzceiVar = zzcei.ONC_METRICS;
                break;
            case 31:
                zzceiVar = zzcei.OEM_CONFIG_POLICY_EVENT;
                break;
            case 32:
                zzceiVar = zzcei.OEM_CONFIG_COMMAND_EVENT;
                break;
            case 33:
                zzceiVar = zzcei.USER_RESTRICTION_EVENT;
                break;
            case 34:
                zzceiVar = zzcei.DEVICE_WIPE_RATE_LIMITER_EVENT;
                break;
            case 35:
                zzceiVar = zzcei.WORK_PROFILE_HATS;
                break;
            case 36:
                zzceiVar = zzcei.WORK_PROFILE_SCHEDULE_HATS;
                break;
            case 37:
                zzceiVar = zzcei.WORK_PROFILE_REQUEST_HATS;
                break;
            case 38:
                zzceiVar = zzcei.WORK_PROFILE_PRESENT_HATS;
                break;
            case 39:
                zzceiVar = zzcei.REPORT_COMPLIANCE_EVENT;
                break;
            case 40:
                zzceiVar = zzcei.DEVICE_REQUEST_EVENT;
                break;
            case 41:
                zzceiVar = zzcei.PREPARE_ENVIRONMENT_EVENT;
                break;
            case 42:
                zzceiVar = zzcei.LOCKED_BY_DEVICE_FINANCE;
                break;
            case 43:
                zzceiVar = zzcei.UNLOCKED_BY_DEVICE_FINANCE;
                break;
            case 44:
                zzceiVar = zzcei.OEM_CONFIG_FEEDBACK_EVENT;
                break;
            case 45:
                zzceiVar = zzcei.USER_SIGN_IN_EVENT;
                break;
            case 46:
                zzceiVar = zzcei.CUSTOM_APP_EVENT;
                break;
            case 47:
                zzceiVar = zzcei.GET_ENVIRONMENT_EVENT;
                break;
            case 48:
                zzceiVar = zzcei.PLAY_STORE_EVENT;
                break;
            case 49:
                zzceiVar = zzcei.APP_STANDBY_BUCKET_EVENT;
                break;
            case 50:
                zzceiVar = zzcei.PLAY_STORE_SELF_UPDATE_RETRIED;
                break;
            case 51:
                zzceiVar = zzcei.PLAY_STORE_SELF_UPDATE_INTERMEDIATE_JUMP;
                break;
            case 52:
                zzceiVar = zzcei.UPDATED_ENVIRONMENT_EVENT;
                break;
            case 53:
                zzceiVar = zzcei.ONC_CERT_EXTENSION_EVENT;
                break;
            case 54:
                zzceiVar = zzcei.COLLECT_SOFTWARE_INFO_EVENT;
                break;
            case 55:
                zzceiVar = zzcei.COLLECT_HARDWARE_INFO_EVENT;
                break;
            case 56:
                zzceiVar = zzcei.COLLECT_NETWORK_INFO_EVENT;
                break;
            case 57:
                zzceiVar = zzcei.COLLECT_DEVICE_SETTINGS_EVENT;
                break;
            case 58:
                zzceiVar = zzcei.COLLECT_APPLICATION_REPORTS_EVENT;
                break;
            case 59:
                zzceiVar = zzcei.COLLECT_MANAGEMENT_STATE_INFO_EVENT;
                break;
            case 60:
                zzceiVar = zzcei.COLLECT_WORK_PROFILE_STATE_EVENT;
                break;
            case 61:
                zzceiVar = zzcei.ADD_ESIM_EVENT;
                break;
            case 62:
                zzceiVar = zzcei.REMOVE_ESIM_EVENT;
                break;
            case 63:
                zzceiVar = zzcei.PASSWORD_POLICIES_PENDING_NON_COMPLIANCE_EVENT;
                break;
            case 64:
                zzceiVar = zzcei.DEVICE_MANAGEMENT_MODE_EVENT;
                break;
            case 65:
                zzceiVar = zzcei.POLICY_UPDATE_TIMEOUT_AFTER_FCM_PING;
                break;
            case 66:
                zzceiVar = zzcei.PERMISSION_GRANT_EVENT;
                break;
            case 67:
                zzceiVar = zzcei.ACCOUNT_SETUP_EVENT;
                break;
            case 68:
                zzceiVar = zzcei.DEFAULT_PERMISSION_POLICY;
                break;
            case 69:
                zzceiVar = zzcei.DELEGATION_SCOPE_EVENT;
                break;
            case 70:
                zzceiVar = zzcei.EMM_BUSINESS_NAME_SET_EVENT;
                break;
            case 71:
                zzceiVar = zzcei.CUSTOM_DPC_BTE_DEVICE_ENROLLMENT_START_ACCOUNT_SETUP_EVENT;
                break;
            case 72:
                zzceiVar = zzcei.APP_NON_MATCHING_SIGNATURE_EVENT;
                break;
            case 73:
                zzceiVar = zzcei.APPLICATIONS_HANDLER_METRICS;
                break;
            case 74:
                zzceiVar = zzcei.CUSTOM_DPC_BTE_DEVICE_ENROLLMENT_COMPLETE_AUTHENTICATION_EVENT;
                break;
            case 75:
                zzceiVar = zzcei.CUSTOM_DPC_BTE_DEVICE_ENROLLMENT_COMPLETE_LAFORGE_ACCOUNT_SETUP_EVENT;
                break;
            case 76:
                zzceiVar = zzcei.CUSTOM_DPC_BTE_DEVICE_ENROLLMENT_LIST_ACCOUNT_SETUP_ATTEMPTS_EVENT;
                break;
            case 77:
                zzceiVar = zzcei.CUSTOM_DPC_BTE_DEVICE_ENROLLMENT_CANCEL_ACCOUNT_SETUP_ATTEMPT_EVENT;
                break;
            case 78:
                zzceiVar = zzcei.CUSTOM_DPC_BTE_DEVICE_ENROLLMENT_GET_ENVIRONMENT_EVENT;
                break;
            case 79:
                zzceiVar = zzcei.POLICY_APPLICATION_FAILURE_METRICS;
                break;
            case 80:
                zzceiVar = zzcei.PLAY_INTEGRITY_API_WARM_UP_EVENT;
                break;
            case 81:
                zzceiVar = zzcei.PLAY_INTEGRITY_API_TOKEN_REQUEST_EVENT;
                break;
            case 82:
                zzceiVar = zzcei.POLICY_JOB_SCHEDULED;
                break;
            case 83:
            default:
                zzceiVar = null;
                break;
            case 84:
                zzceiVar = zzcei.APP_ROLES_EVENT;
                break;
            case 85:
                zzceiVar = zzcei.FAILED_PASSWORD_ATTEMPTS_METRIC;
                break;
            case 86:
                zzceiVar = zzcei.APPLICATIONS_HANDLER_RESULT;
                break;
            case 87:
                zzceiVar = zzcei.RECEIVED_KEYED_APP_STATES_EVENT;
                break;
            case 88:
                zzceiVar = zzcei.OEM_SYSTEM_UPDATE_EVENT;
                break;
        }
        return zzceiVar != null;
    }
}
