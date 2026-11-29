package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.google.common.util.concurrent.d0;
import com.google.common.util.concurrent.m0;
import com.google.common.util.concurrent.w;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class zzbeu implements zzbbl {
    private zzbeu() {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbbl
    public final zzbbi zza(zzbbj zzbbjVar, zzazu zzazuVar, zzbbk zzbbkVar) {
        zzbcf zzbcfVarZzh;
        zzbew zzbewVar = (zzbew) zzbbjVar.zza().zzc(zzbey.zza);
        d0 d0VarZza = zzbewVar.zza(zzbbjVar.zzb());
        if (!d0VarZza.isDone()) {
            Executor executor = zzbewVar.zzc;
            zzbgp zzbgpVar = new zzbgp();
            d0VarZza.addListener(new m0(d0VarZza, new zzbet(this, zzbbjVar, zzbgpVar, zzazuVar, zzbbkVar)), executor);
            return zzbgpVar;
        }
        try {
            y.s(d0VarZza.isDone(), "Future was expected to be done: %s", d0VarZza);
            zzbcfVarZzh = (zzbcf) w.c(d0VarZza);
        } catch (CancellationException | ExecutionException e3) {
            zzbcf zzbcfVarZzg = zzbcf.zzi.zzg(e3);
            String message = e3.getMessage();
            zzbcfVarZzh = message != null ? zzbcfVarZzg.zzh(message) : zzbcfVarZzg;
        }
        if (zzbcfVarZzh.zzm()) {
            return zzbbkVar.zza(zzbbjVar, zzazuVar);
        }
        zzbbjVar.zzc(zzbcfVarZzh, new zzazu());
        return new zzbes(this);
    }

    public /* synthetic */ zzbeu(zzbex zzbexVar) {
    }
}
