package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzcca implements zzarp {
    static final zzarp zza = new zzcca();

    private zzcca() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzccb zzccbVar;
        if (i9 != 0) {
            zzccbVar = i9 != 1 ? null : zzccb.UPDATED_ENVIRONMENT_FAILURE_REASON_ENVIRONMENT_LISTENER_EXCEPTION;
        } else {
            zzccbVar = zzccb.UPDATED_ENVIRONMENT_FAILURE_REASON_UNSPECIFIED;
        }
        return zzccbVar != null;
    }
}
