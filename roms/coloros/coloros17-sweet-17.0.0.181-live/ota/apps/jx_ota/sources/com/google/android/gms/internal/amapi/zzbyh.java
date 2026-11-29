package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbyh implements zzarp {
    static final zzarp zza = new zzbyh();

    private zzbyh() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzbyi zzbyiVar;
        if (i9 == 0) {
            zzbyiVar = zzbyi.GET_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED;
        } else if (i9 == 1) {
            zzbyiVar = zzbyi.GET_ENVIRONMENT_FAILURE_REASON_SECURITY_EXCEPTION;
        } else if (i9 != 2) {
            zzbyiVar = i9 != 3 ? null : zzbyi.GET_ENVIRONMENT_FAILURE_REASON_API_NOT_IMPLEMENTED;
        } else {
            zzbyiVar = zzbyi.GET_ENVIRONMENT_FAILURE_REASON_INTERNAL_EXCEPTION;
        }
        return zzbyiVar != null;
    }
}
