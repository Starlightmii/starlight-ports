package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbws implements zzarp {
    static final zzarp zza = new zzbws();

    private zzbws() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzbwt zzbwtVar;
        if (i9 == 0) {
            zzbwtVar = zzbwt.PENDING_STATE_UNSPECIFIED;
        } else if (i9 == 1) {
            zzbwtVar = zzbwt.START_ACCOUNT_SETUP_TRIGGER;
        } else if (i9 == 2) {
            zzbwtVar = zzbwt.SEND_START_ACCOUTNT_SETUP_REQUEST;
        } else if (i9 != 3) {
            zzbwtVar = i9 != 4 ? null : zzbwt.ADD_DASHER_ACCOUNT;
        } else {
            zzbwtVar = zzbwt.ADD_LAFORGE_ACCOUNT;
        }
        return zzbwtVar != null;
    }
}
