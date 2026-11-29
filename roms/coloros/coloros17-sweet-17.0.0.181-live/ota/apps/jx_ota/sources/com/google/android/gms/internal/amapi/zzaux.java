package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzaux implements zzarp {
    static final zzarp zza = new zzaux();

    private zzaux() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzauy zzauyVar;
        switch (i9) {
            case 0:
                zzauyVar = zzauy.UNSPECIFIED_ENTRY_POINT;
                break;
            case 1:
                zzauyVar = zzauy.API_SERVER;
                break;
            case 2:
                zzauyVar = zzauy.MANIFOLD_SERVER;
                break;
            case 3:
                zzauyVar = zzauy.CLOUDDPS;
                break;
            case 4:
                zzauyVar = zzauy.CLOUDDPC;
                break;
            case 5:
                zzauyVar = zzauy.CLOUDDPC_EXTENSIBILITY;
                break;
            case 6:
                zzauyVar = zzauy.PLAY_EMM_API_SERVER;
                break;
            default:
                zzauyVar = null;
                break;
        }
        return zzauyVar != null;
    }
}
