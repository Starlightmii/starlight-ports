package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzcdx implements zzarp {
    static final zzarp zza = new zzcdx();

    private zzcdx() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzcdy zzcdyVar;
        switch (i9) {
            case 0:
                zzcdyVar = zzcdy.API_LAYER_UNSPECIFIED;
                break;
            case 1:
                zzcdyVar = zzcdy.API_LAYER_PUBLIC;
                break;
            case 2:
                zzcdyVar = zzcdy.API_LAYER_WIRE;
                break;
            case 3:
                zzcdyVar = zzcdy.API_LAYER_WIRE_GMS;
                break;
            case 4:
                zzcdyVar = zzcdy.API_LAYER_WIRE_PHONESKY;
                break;
            case 5:
                zzcdyVar = zzcdy.API_LAYER_PUBLIC_LISTENABLE_FUTURE;
                break;
            case 6:
                zzcdyVar = zzcdy.API_LAYER_PUBLIC_KOTLIN_SUSPEND;
                break;
            default:
                zzcdyVar = null;
                break;
        }
        return zzcdyVar != null;
    }
}
