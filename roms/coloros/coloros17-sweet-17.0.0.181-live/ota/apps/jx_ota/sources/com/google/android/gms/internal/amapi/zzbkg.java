package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.io.IOException;
import java.util.Collections;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
final class zzbkg implements Runnable {
    final /* synthetic */ zzbkj zza;
    private final zzbal zzb;

    public zzbkg(zzbkj zzbkjVar, zzbal zzbalVar) {
        Objects.requireNonNull(zzbkjVar);
        this.zza = zzbkjVar;
        y.l(zzbalVar, "savedListener");
        this.zzb = zzbalVar;
    }

    public static /* synthetic */ void zzb(zzbkg zzbkgVar, IOException iOException) {
        zzbkj zzbkjVar = zzbkgVar.zza;
        zzbam zzbamVarZzc = zzban.zzc();
        zzbamVarZzc.zza(zzbch.zzb(zzbcf.zzj.zzh("Unable to resolve host ".concat(String.valueOf(zzbkjVar.zzr))).zzg(iOException)));
        zzbkgVar.zzb.zza(zzbamVarZzc.zzd());
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzban zzbanVarZzh;
        Logger logger = zzbkj.zzh;
        Level level = Level.FINER;
        if (logger.isLoggable(level)) {
            zzbkj.zzh.logp(level, "io.grpc.internal.DnsNameResolver$Resolve", "run", "Attempting DNS resolution of ".concat(String.valueOf(this.zza.zzr)));
        }
        final zzban zzbanVar = null;
        boolean z10 = true;
        try {
            try {
                zzbkj zzbkjVar = this.zza;
                zzaxd zzaxdVarZzg = zzbkj.zzg(zzbkjVar);
                if (zzaxdVarZzg != null) {
                    if (zzbkj.zzh.isLoggable(level)) {
                        zzbkj.zzh.logp(level, "io.grpc.internal.DnsNameResolver$Resolve", "run", "Using proxy address " + zzaxdVarZzg.toString());
                    }
                    zzbam zzbamVarZzc = zzban.zzc();
                    zzbamVarZzc.zza(zzbch.zzc(Collections.singletonList(zzaxdVarZzg)));
                    zzbanVarZzh = zzbamVarZzc.zzd();
                } else {
                    zzbanVarZzh = zzbkjVar.zzh();
                }
                zzbanVar = zzbanVarZzh;
                zzbco zzbcoVar = zzbkjVar.zzv;
                zzbcoVar.zzc(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbkd
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzb.zza(zzbanVar);
                    }
                });
                zzbcoVar.zzb();
                if (!zzbanVar.zzd().zze()) {
                    z10 = false;
                }
            } catch (IOException e3) {
                zzbco zzbcoVar2 = this.zza.zzv;
                zzbcoVar2.zzc(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbke
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzbkg.zzb(this.zza, e3);
                    }
                });
                zzbcoVar2.zzb();
                if (zzbanVar == null || !zzbanVar.zzd().zze()) {
                }
            }
            zzbco zzbcoVar3 = this.zza.zzv;
            zzbcoVar3.zzc(new zzbkf(this, z10));
            zzbcoVar3.zzb();
        } catch (Throwable th) {
            z10 = zzbanVar != null && zzbanVar.zzd().zze();
            zzbco zzbcoVar4 = this.zza.zzv;
            zzbcoVar4.zzc(new zzbkf(this, z10));
            zzbcoVar4.zzb();
            throw th;
        }
    }
}
