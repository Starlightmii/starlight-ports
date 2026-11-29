package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzcbd implements zzarp {
    static final zzarp zza = new zzcbd();

    private zzcbd() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzcbe zzcbeVar;
        switch (i9) {
            case 0:
                zzcbeVar = zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED;
                break;
            case 1:
                zzcbeVar = zzcbe.UNKNOWN_ERROR;
                break;
            case 2:
                zzcbeVar = zzcbe.NOT_AUTHORISED_ERROR;
                break;
            case 3:
                zzcbeVar = zzcbe.INSTALL_CONSENT_DECLINED_ERROR;
                break;
            case 4:
                zzcbeVar = zzcbe.INSTALL_CONSENT_DISMISSED_ERROR;
                break;
            case 5:
                zzcbeVar = zzcbe.INSTALL_UNRECOVERABLE_FAILURE;
                break;
            case 6:
                zzcbeVar = zzcbe.INSTALL_RECOVERABLE_FAILURE;
                break;
            case 7:
                zzcbeVar = zzcbe.UPDATE_UNRECOVERABLE_FAILURE;
                break;
            case 8:
                zzcbeVar = zzcbe.UPDATE_RECOVERABLE_FAILURE;
                break;
            case 9:
                zzcbeVar = zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_SECURITY_EXCEPTION;
                break;
            case 10:
                zzcbeVar = zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_INTERNAL_EXCEPTION;
                break;
            case 11:
                zzcbeVar = zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_API_NOT_IMPLEMENTED;
                break;
            case 12:
                zzcbeVar = zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_NOTIFICATION_RECEIVER_COMPONENT_NAME_EXCEPTION;
                break;
            case 13:
                zzcbeVar = zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_NOTIFICATION_RECEIVER_DOES_NOT_SUBCLASS;
                break;
            case 14:
                zzcbeVar = zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_NOTIFICATION_RECEIVER_SERVICE_NOT_EXPORTED;
                break;
            case 15:
                zzcbeVar = zzcbe.PREPARE_ENVIRONMENT_FAILURE_REASON_ENVIRONMENT_LISTENER_EXCEPTION;
                break;
            case 16:
                zzcbeVar = zzcbe.GOOGLE_PLAY_SERVICES_UNSUPPORTED_API_CALL_EXCEPTION;
                break;
            case 17:
                zzcbeVar = zzcbe.GOOGLE_PLAY_SERVICES_CONNECTION_RESULT_FAILURE;
                break;
            case 18:
                zzcbeVar = zzcbe.GOOGLE_PLAY_SERVICES_API_EXCEPTION;
                break;
            case 19:
                zzcbeVar = zzcbe.PLAY_STORE_UPDATE_UNRECOVERABLE_EXCEPTION;
                break;
            case 20:
                zzcbeVar = zzcbe.ANDROID_DEVICE_POLICY_INSTALL_OR_UPDATE_UNRECOVERABLE_EXCEPTION;
                break;
            case 21:
                zzcbeVar = zzcbe.ANDROID_DEVICE_POLICY_INSTALL_OR_UPDATE_RECOVERABLE_EXCEPTION;
                break;
            case 22:
                zzcbeVar = zzcbe.GMSCORE_INVALID_ARGUMENT_DEVICE_POLICY_OPERATION_ERROR;
                break;
            case 23:
                zzcbeVar = zzcbe.GMSCORE_RESPONSE_UNRECOGNIZED;
                break;
            case 24:
                zzcbeVar = zzcbe.GMSCORE_CLIENT_UNKNOWN_EXCEPTION;
                break;
            case 25:
                zzcbeVar = zzcbe.ANDROID_DEVICE_POLICY_UNEXPECTED_ENVIRONMENT_STATE_ERROR;
                break;
            default:
                zzcbeVar = null;
                break;
        }
        return zzcbeVar != null;
    }
}
