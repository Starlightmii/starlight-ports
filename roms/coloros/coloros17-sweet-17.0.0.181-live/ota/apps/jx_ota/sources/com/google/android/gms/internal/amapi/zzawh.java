package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzawh {
    private static zzawh zza;
    private final List zzb = Collections.emptyList();
    private int zzc = 0;

    public static synchronized zzawh zza() {
        try {
            if (zza == null) {
                zza = new zzawh();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    public final synchronized List zzb() {
        this.zzc++;
        return this.zzb;
    }

    public final synchronized boolean zzc() {
        return false;
    }
}
