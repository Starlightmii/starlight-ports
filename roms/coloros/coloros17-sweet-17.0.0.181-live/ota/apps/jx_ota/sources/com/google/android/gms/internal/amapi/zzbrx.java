package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class zzbrx implements zzbso {
    private final Executor zza;
    private final Executor zzb;
    private final zzawm zzc;
    private final zzbsn zzd;
    private zzbso zze;

    public zzbrx(Executor executor, Executor executor2, zzbsn zzbsnVar, zzawm zzawmVar, zzbwb zzbwbVar) {
        this.zza = executor;
        this.zzb = executor2;
        this.zzd = zzbsnVar;
        this.zzc = zzawmVar;
    }

    public static /* bridge */ /* synthetic */ zzbso zzd(zzbrx zzbrxVar) {
        zzbso zzbsoVar = zzbrxVar.zze;
        if (zzbsoVar != null) {
            return zzbsoVar;
        }
        throw new IllegalStateException("listener unset");
    }

    @Override // com.google.android.gms.internal.amapi.zzbso
    public final void zzb(zzbcf zzbcfVar) {
        int i9 = zzbwa.zza;
        if (!zzbcfVar.zzm()) {
            Throwable thZzk = zzbcfVar.zzk();
            if (thZzk == null) {
                thZzk = zzayj.zza(zzbcf.zzb.zzh("RPC cancelled"), null);
            }
            this.zzb.execute(new zzbrs(this.zzc, thZzk));
        }
        this.zza.execute(new zzbrt(this, zzbwa.zza(), zzbcfVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbso
    public final void zzc() {
        this.zza.execute(new zzbru(this, zzbwa.zza()));
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzf(zzbtd zzbtdVar) {
        this.zza.execute(new zzbrv(this, zzbwa.zza(), zzbtdVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzg() {
        this.zza.execute(new zzbrw(this, zzbwa.zza()));
    }

    public final void zzh(zzbso zzbsoVar) {
        y.l(zzbsoVar, "listener must not be null");
        y.p("Listener already set", this.zze == null);
        this.zze = zzbsoVar;
    }
}
