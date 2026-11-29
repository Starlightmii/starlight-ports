package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzcdv implements zzarp {
    static final zzarp zza = new zzcdv();

    private zzcdv() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzcdw zzcdwVar;
        switch (i9) {
            case 0:
                zzcdwVar = zzcdw.ANDROID_COMPONENT_ENABLED_STATE_UNSPECIFIED;
                break;
            case 1:
                zzcdwVar = zzcdw.ENABLED_STATE_ERROR;
                break;
            case 2:
                zzcdwVar = zzcdw.ENABLED_STATE_UNRECOGNIZED;
                break;
            case 3:
                zzcdwVar = zzcdw.ENABLED_STATE_DEFAULT;
                break;
            case 4:
                zzcdwVar = zzcdw.ENABLED;
                break;
            case 5:
                zzcdwVar = zzcdw.DISABLED;
                break;
            case 6:
                zzcdwVar = zzcdw.DISABLED_USER;
                break;
            case 7:
                zzcdwVar = zzcdw.DISABLED_UNTIL_USED;
                break;
            default:
                zzcdwVar = null;
                break;
        }
        return zzcdwVar != null;
    }
}
