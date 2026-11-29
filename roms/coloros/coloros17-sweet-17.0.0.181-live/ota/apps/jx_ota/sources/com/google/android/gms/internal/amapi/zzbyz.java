package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbyz implements zzarp {
    static final zzarp zza = new zzbyz();

    private zzbyz() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzbza zzbzaVar;
        if (i9 == 0) {
            zzbzaVar = zzbza.FAILURE_REASON_UNSPECIFIED;
        } else if (i9 != 1) {
            zzbzaVar = i9 != 2 ? null : zzbza.AUTHENTICATION_ERROR;
        } else {
            zzbzaVar = zzbza.FAILURE_REASON_UNKNOWN;
        }
        return zzbzaVar != null;
    }
}
