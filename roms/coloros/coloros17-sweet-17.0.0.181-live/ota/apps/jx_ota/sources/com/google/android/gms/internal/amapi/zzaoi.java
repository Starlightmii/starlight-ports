package com.google.android.gms.internal.amapi;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class zzaoi implements Closeable {
    private static final ThreadLocal zza = new zzaoh();
    private int zzb = 0;

    public static int zza() {
        return zzd().zzb;
    }

    public static zzaoi zzc() {
        zzaoi zzaoiVarZzd = zzd();
        int i9 = zzaoiVarZzd.zzb + 1;
        zzaoiVarZzd.zzb = i9;
        if (i9 != 0) {
            return zzaoiVarZzd;
        }
        throw new AssertionError("Overflow of RecursionDepth (possible error in core library)");
    }

    private static zzaoi zzd() {
        return (zzaoi) zza.get();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i9 = this.zzb;
        if (i9 <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.zzb = i9 - 1;
    }

    public final int zzb() {
        return this.zzb;
    }
}
