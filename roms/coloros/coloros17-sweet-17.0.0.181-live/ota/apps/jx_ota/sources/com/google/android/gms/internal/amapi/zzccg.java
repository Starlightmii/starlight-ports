package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzccg implements zzarp {
    static final zzarp zza = new zzccg();

    private zzccg() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzcch zzcchVar;
        if (i9 != 0) {
            zzcchVar = i9 != 1 ? null : zzcch.APP_ROLES_LISTENER_ON_APP_ROLES_SET_EXCEPTION;
        } else {
            zzcchVar = zzcch.FAILURE_REASON_UNSPECIFIED;
        }
        return zzcchVar != null;
    }
}
