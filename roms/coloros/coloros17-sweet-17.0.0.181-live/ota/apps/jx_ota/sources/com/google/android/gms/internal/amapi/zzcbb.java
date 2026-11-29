package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzcbb implements zzarp {
    static final zzarp zza = new zzcbb();

    private zzcbb() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzcbc zzcbcVar;
        if (i9 == 0) {
            zzcbcVar = zzcbc.PENDING_STATE_UNSPECIFIED;
        } else if (i9 != 1) {
            zzcbcVar = i9 != 2 ? null : zzcbc.PENDING_CLOUDDPC_UPDATE_OR_INSTALLATION;
        } else {
            zzcbcVar = zzcbc.PENDING_PHONESKY_UPDATE;
        }
        return zzcbcVar != null;
    }
}
