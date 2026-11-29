package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbzd implements zzarp {
    static final zzarp zza = new zzbzd();

    private zzbzd() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzbze zzbzeVar;
        if (i9 == 0) {
            zzbzeVar = zzbze.PENDING_STATE_UNSPECIFIED;
        } else if (i9 == 1) {
            zzbzeVar = zzbze.LAUNCH_AUTHENTICATION_ACTIVITY_TRIGGER;
        } else if (i9 != 2) {
            zzbzeVar = i9 != 3 ? null : zzbze.ADD_ACCOUNT_COMPLETE;
        } else {
            zzbzeVar = zzbze.LAUNCH_AUTHENTICATION_ACTIVITY;
        }
        return zzbzeVar != null;
    }
}
