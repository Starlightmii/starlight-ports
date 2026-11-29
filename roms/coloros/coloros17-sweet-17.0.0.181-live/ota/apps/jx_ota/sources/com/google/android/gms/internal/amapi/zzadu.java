package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzadu implements zzaro {
    SYSTEM_UPDATE_VIEW_UNSPECIFIED(0),
    SYSTEM_UPDATE_VIEW_BASIC(1),
    SYSTEM_UPDATE_VIEW_INSTRUCTIONS(2),
    SYSTEM_UPDATE_VIEW_FULL(3),
    UNRECOGNIZED(-1);

    private final int zzg;

    zzadu(int i9) {
        this.zzg = i9;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzg);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this == UNRECOGNIZED ? zzaru.zzc() : this.zzg;
    }
}
