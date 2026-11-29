package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.google.common.util.concurrent.q0;
import com.google.common.util.concurrent.w;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class zzbsg implements zzbsq {
    final /* synthetic */ zzbsi zza;
    private final zzbsp zzb;
    private Future zzc;

    public zzbsg(zzbsi zzbsiVar, zzbsp zzbspVar) {
        Objects.requireNonNull(zzbsiVar);
        this.zza = zzbsiVar;
        this.zzb = zzbspVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbsq
    public final zzavg zza(zzavg zzavgVar) {
        this.zzc.cancel(false);
        this.zzc = null;
        Iterator it = this.zza.zzi.iterator();
        if (!it.hasNext()) {
            return zzavgVar;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbsq
    public final void zzb(zzbsn zzbsnVar, String str, zzazu zzazuVar) {
        zzbwb zzbwbVarZzb = zzbwa.zzb(str, -1L);
        zzbsi zzbsiVar = this.zza;
        Executor zzbrnVar = zzbsiVar.zzf != w.b() ? new zzbrn(zzbsiVar.zzf) : new zzbri();
        zzazp zzazpVar = zzblf.zzc;
        if (zzazuVar.zzg(zzazpVar)) {
            String str2 = (String) zzazuVar.zzb(zzazpVar);
            if (zzbsiVar.zzv.zza(str2) == null) {
                zzbsnVar.zzj(zzbsi.zzc);
                zzbsnVar.zzi(zzbcf.zzh.zzh("Can't find decompressor for " + str2), new zzazu());
                return;
            }
        }
        zzbtb zzbtbVarZzb = zzbsnVar.zzb();
        y.l(zzbtbVarZzb, "statsTraceCtx not present from stream");
        Long l4 = (Long) zzazuVar.zzb(zzblf.zzb);
        zzawu zzawuVarZzq = zzbtbVarZzb.zza(zzbsiVar.zzu).zzq(zzayg.zza, zzbsiVar);
        zzawm zzawmVarZzl = l4 == null ? zzawuVarZzq.zzl() : zzawuVarZzq.zzm(zzawz.zze(l4.longValue(), TimeUnit.NANOSECONDS, zzbsiVar.zzz), this.zzb.zzv());
        zzbvz zzbvzVarZza = zzbwa.zza();
        zzbrx zzbrxVar = new zzbrx(zzbrnVar, zzbsiVar.zzf, zzbsnVar, zzawmVarZzl, zzbwbVarZzb);
        zzbsnVar.zzj(zzbrxVar);
        q0 q0Var = new q0();
        zzbrnVar.execute(new zzbsd(this, zzawmVarZzl, zzbwbVarZzb, zzbvzVarZza, str, zzbsnVar, zzbrxVar, q0Var, zzbtbVarZzb, zzazuVar, zzbrnVar));
        zzbrnVar.execute(new zzbsc(this, zzawmVarZzl, zzbvzVarZza, zzbwbVarZzb, q0Var, str, zzazuVar, zzbsnVar, zzbrxVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbsq
    public final void zzc() {
        Future future = this.zzc;
        if (future != null) {
            future.cancel(false);
            this.zzc = null;
        }
        zzbsi zzbsiVar = this.zza;
        Iterator it = zzbsiVar.zzi.iterator();
        if (it.hasNext()) {
            throw null;
        }
        zzbsi.zzw(zzbsiVar, this.zzb);
    }

    public final void zze() {
        zzbsi zzbsiVar = this.zza;
        if (zzbsiVar.zzk != Long.MAX_VALUE) {
            this.zzc = this.zzb.zzv().schedule(new zzbse(this), zzbsiVar.zzk, TimeUnit.MILLISECONDS);
        } else {
            this.zzc = new FutureTask(new zzbsa(this), null);
        }
        zzbsiVar.zzx.zzf(zzbsiVar, this.zzb);
    }
}
