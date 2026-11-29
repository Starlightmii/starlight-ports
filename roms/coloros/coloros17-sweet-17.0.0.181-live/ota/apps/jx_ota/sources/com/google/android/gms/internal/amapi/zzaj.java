package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaj {
    private static zzai zza;

    public static synchronized zzai zza() {
        try {
            if (zza == null) {
                zzb(new zzam());
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    public static synchronized void zzb(zzai zzaiVar) {
        if (zza != null) {
            throw new IllegalStateException("init() already called");
        }
        zza = zzaiVar;
    }
}
