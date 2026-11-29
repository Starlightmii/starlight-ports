package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbwo implements zzarp {
    static final zzarp zza = new zzbwo();

    private zzbwo() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzbwp zzbwpVar;
        switch (i9) {
            case 0:
                zzbwpVar = zzbwp.FAILURE_REASON_UNSPECIFIED;
                break;
            case 1:
                zzbwpVar = zzbwp.INVALID_NOTIFICATION_RECEIVER_COMPONENT_EXCEPTION;
                break;
            case 2:
                zzbwpVar = zzbwp.INVALID_ADMIN_COMPONENT_EXCEPTION;
                break;
            case 3:
                zzbwpVar = zzbwp.ENVIRONMENT_NOT_READY;
                break;
            case 4:
                zzbwpVar = zzbwp.UNKNOWN_EXCEPTION;
                break;
            case 5:
                zzbwpVar = zzbwp.INVALID_ENROLLMENT_TOKEN_EXCEPTION;
                break;
            case 6:
                zzbwpVar = zzbwp.LAFORGE_ADDITION_ACCOUNT_ERROR;
                break;
            default:
                zzbwpVar = null;
                break;
        }
        return zzbwpVar != null;
    }
}
