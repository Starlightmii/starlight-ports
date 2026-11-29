package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzcef implements zzarp {
    static final zzarp zza = new zzcef();

    private zzcef() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzceg zzcegVar;
        if (i9 == 0) {
            zzcegVar = zzceg.UNSPECIFIED_STATE;
        } else if (i9 == 1) {
            zzcegVar = zzceg.SUCCESS;
        } else if (i9 == 2) {
            zzcegVar = zzceg.FAILURE;
        } else if (i9 != 3) {
            zzcegVar = i9 != 4 ? null : zzceg.START;
        } else {
            zzcegVar = zzceg.TIMEOUT;
        }
        return zzcegVar != null;
    }
}
