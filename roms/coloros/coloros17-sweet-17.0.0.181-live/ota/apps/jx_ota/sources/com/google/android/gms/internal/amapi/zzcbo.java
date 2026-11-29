package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzcbo implements zzaro {
    OPERATION_TYPE_UNSPECIFIED(0),
    GET(1),
    UPDATE(2),
    OEM_GET(3);

    private final int zzf;

    zzcbo(int i9) {
        this.zzf = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzf);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzf;
    }
}
