package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzalm {
    GENERAL(false, true),
    BOOLEAN(false, false),
    CHARACTER(false, false),
    INTEGRAL(true, false),
    FLOAT(true, true);

    private final boolean zzg;

    zzalm(boolean z10, boolean z11) {
        this.zzg = z11;
    }

    public final boolean zza() {
        return this.zzg;
    }
}
