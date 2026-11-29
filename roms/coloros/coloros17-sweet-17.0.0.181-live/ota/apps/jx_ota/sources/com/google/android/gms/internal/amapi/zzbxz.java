package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbxz implements zzarp {
    static final zzarp zza = new zzbxz();

    private zzbxz() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzbya zzbyaVar;
        switch (i9) {
            case 0:
                zzbyaVar = zzbya.REMOVAL_STATUS_UNSPECIFIED;
                break;
            case 1:
                zzbyaVar = zzbya.REMOVAL_SUCCEEDED;
                break;
            case 2:
                zzbyaVar = zzbya.REMOVAL_FAILED_WITH_UNKNOWN_REASON;
                break;
            case 3:
                zzbyaVar = zzbya.REMOVAL_FAILED_NOT_CALLER_CONFIGURED;
                break;
            case 4:
                zzbyaVar = zzbya.SKIPPED_DUPLICATE;
                break;
            case 5:
                zzbyaVar = zzbya.SKIPPED_REMAINING_ON_FAILURE;
                break;
            case 6:
                zzbyaVar = zzbya.SKIPPED_NOT_PASSED_FOR_REMOVAL;
                break;
            default:
                zzbyaVar = null;
                break;
        }
        return zzbyaVar != null;
    }
}
