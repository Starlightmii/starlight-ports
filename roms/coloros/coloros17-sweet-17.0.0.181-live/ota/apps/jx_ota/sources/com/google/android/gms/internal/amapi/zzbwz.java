package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbwz implements zzarp {
    static final zzarp zza = new zzbwz();

    private zzbwz() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzbxa zzbxaVar;
        if (i9 == 0) {
            zzbxaVar = zzbxa.CLOUDDPC_VERSION_INFO_STATUS_UNSPECIFIED;
        } else if (i9 == 1) {
            zzbxaVar = zzbxa.CLOUDDPC_INSTALLED;
        } else if (i9 != 2) {
            zzbxaVar = i9 != 3 ? null : zzbxa.CLOUDDPC_VERSION_INFO_ERROR;
        } else {
            zzbxaVar = zzbxa.CLOUDDPC_NOT_INSTALLED;
        }
        return zzbxaVar != null;
    }
}
