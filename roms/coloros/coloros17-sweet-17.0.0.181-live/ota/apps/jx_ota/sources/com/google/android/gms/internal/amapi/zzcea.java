package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzcea implements zzaro {
    COMMAND_SOURCE_UNSPECIFIED(0),
    DEVICE(1),
    SERVER(2);

    private final int zze;

    zzcea(int i9) {
        this.zze = i9;
    }

    public static zzarp zzb() {
        return zzcdz.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zze);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zze;
    }
}
