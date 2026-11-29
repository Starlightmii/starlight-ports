package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.google.common.util.concurrent.q0;
import com.google.common.util.concurrent.w;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbsc extends zzbij {
    final /* synthetic */ zzawm zza;
    final /* synthetic */ q0 zzb;
    final /* synthetic */ zzazu zzc;
    final /* synthetic */ zzbsn zzd;
    final /* synthetic */ zzbrx zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbsc(zzbsg zzbsgVar, zzawm zzawmVar, zzbvz zzbvzVar, zzbwb zzbwbVar, q0 q0Var, String str, zzazu zzazuVar, zzbsn zzbsnVar, zzbrx zzbrxVar) {
        super(zzawmVar);
        this.zza = zzawmVar;
        this.zzb = q0Var;
        this.zzc = zzazuVar;
        this.zzd = zzbsnVar;
        this.zze = zzbrxVar;
        Objects.requireNonNull(zzbsgVar);
    }

    private final void zzb() {
        q0 q0Var = this.zzb;
        zzbso zzbsoVar = zzbsi.zzc;
        if (q0Var.isCancelled()) {
            return;
        }
        try {
            y.s(q0Var.isDone(), "Future was expected to be done: %s", q0Var);
            zzbsf zzbsfVar = (zzbsf) w.c(q0Var);
            zzazu zzazuVar = this.zzc;
            zzbbk zzbbkVar = zzbsfVar.zzb;
            zzbrq zzbrqVar = zzbsfVar.zza;
            this.zze.zzh(zzbrqVar.zzi(zzbbkVar.zza(zzbrqVar, zzazuVar)));
            this.zza.zzg(new zzbsb(this, this.zzd), w.b());
        } catch (Throwable th) {
            try {
                this.zzd.zzi(zzbcf.zzf(th), new zzazu());
                this.zza.zzj(null);
                throw new IllegalStateException(th);
            } catch (Throwable th2) {
                this.zze.zzh(zzbsoVar);
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbij
    public final void zza() {
        int i9 = zzbwa.zza;
        zzb();
    }
}
