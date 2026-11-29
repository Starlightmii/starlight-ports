package com.google.android.gms.internal.amapi;

import com.google.common.util.concurrent.d0;
import com.google.common.util.concurrent.w;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class zzbew {
    private final int zza;
    private final ConcurrentHashMap zzb = new ConcurrentHashMap(8);
    private final Executor zzc;
    private final zzbdd zzd;

    public zzbew(int i9, zzbdd zzbddVar, Executor executor) {
        this.zza = i9;
        this.zzd = zzbddVar;
        this.zzc = executor;
    }

    public final d0 zza(zzazz zzazzVar) {
        d0 d0Var;
        String strZzi = zzazzVar.zzi();
        boolean zZzj = zzazzVar.zzj();
        if (zZzj && (d0Var = (d0) this.zzb.get(strZzi)) != null) {
            return d0Var;
        }
        d0 d0VarZza = this.zzd.zza(this.zza, strZzi);
        if (zZzj) {
            this.zzb.putIfAbsent(strZzi, d0VarZza);
            w.a(d0VarZza, new zzbev(this, strZzi, d0VarZza), w.b());
        }
        return d0VarZza;
    }
}
