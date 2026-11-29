package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzcdy implements zzaro {
    API_LAYER_UNSPECIFIED(0),
    API_LAYER_PUBLIC(1),
    API_LAYER_WIRE(2),
    API_LAYER_WIRE_GMS(3),
    API_LAYER_WIRE_PHONESKY(4),
    API_LAYER_PUBLIC_LISTENABLE_FUTURE(5),
    API_LAYER_PUBLIC_KOTLIN_SUSPEND(6);

    private final int zzi;

    zzcdy(int i9) {
        this.zzi = i9;
    }

    public static zzarp zzb() {
        return zzcdx.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzi;
    }
}
