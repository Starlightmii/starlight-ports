package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbzi implements zzarp {
    static final zzarp zza = new zzbzi();

    private zzbzi() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzbzj zzbzjVar;
        if (i9 == 0) {
            zzbzjVar = zzbzj.SUCCESS_STATE_UNSPECIFIED;
        } else if (i9 != 1) {
            zzbzjVar = i9 != 2 ? null : zzbzj.RESULT_SKIPPED_SIGNIN;
        } else {
            zzbzjVar = zzbzj.RESULT_OK;
        }
        return zzbzjVar != null;
    }
}
