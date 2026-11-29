package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzcbn implements zzarp {
    static final zzarp zza = new zzcbn();

    private zzcbn() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzcbo zzcboVar;
        if (i9 == 0) {
            zzcboVar = zzcbo.OPERATION_TYPE_UNSPECIFIED;
        } else if (i9 == 1) {
            zzcboVar = zzcbo.GET;
        } else if (i9 != 2) {
            zzcboVar = i9 != 3 ? null : zzcbo.OEM_GET;
        } else {
            zzcboVar = zzcbo.UPDATE;
        }
        return zzcboVar != null;
    }
}
