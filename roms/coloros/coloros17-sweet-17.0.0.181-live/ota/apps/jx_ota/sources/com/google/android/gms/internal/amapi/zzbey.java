package com.google.android.gms.internal.amapi;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class zzbey {
    private static final zzave zza = zzave.zza("internal:transport-authorization-state");

    public static void zzb(zzbbh zzbbhVar) {
        zzbbhVar.zzd(new zzbeu(null));
    }

    public static void zzc(zzavd zzavdVar, int i9, zzbdd zzbddVar, Executor executor) {
        zzavdVar.zzb(zza, new zzbew(i9, zzbddVar, executor));
        zzavdVar.zzb(zzbkx.zza, zzbbf.PRIVACY_AND_INTEGRITY);
    }
}
