package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbxf implements zzarp {
    static final zzarp zza = new zzbxf();

    private zzbxf() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzbxg zzbxgVar;
        switch (i9) {
            case 0:
                zzbxgVar = zzbxg.DEVICE_REQUEST_FAILURE_REASON_UNSPECIFIED;
                break;
            case 1:
                zzbxgVar = zzbxg.DEVICE_REQUEST_FAILURE_REASON_SECURITY_EXCEPTION;
                break;
            case 2:
                zzbxgVar = zzbxg.DEVICE_REQUEST_FAILURE_REASON_INTERNAL_EXCEPTION;
                break;
            case 3:
                zzbxgVar = zzbxg.DEVICE_REQUEST_FAILURE_REASON_API_LEVEL_EXCEPTION;
                break;
            case 4:
                zzbxgVar = zzbxg.DEVICE_REQUEST_FAILURE_REASON_API_NOT_IMPLEMENTED;
                break;
            case 5:
                zzbxgVar = zzbxg.DEVICE_REQUEST_FAILURE_REASON_CLOUDDPC_NOT_INSTALLED;
                break;
            case 6:
                zzbxgVar = zzbxg.DEVICE_REQUEST_FAILURE_REASON_CLOUDDPC_NOT_ENABLED;
                break;
            case 7:
                zzbxgVar = zzbxg.DEVICE_REQUEST_FAILURE_REASON_DEADLINE_EXCEEDED;
                break;
            default:
                zzbxgVar = null;
                break;
        }
        return zzbxgVar != null;
    }
}
