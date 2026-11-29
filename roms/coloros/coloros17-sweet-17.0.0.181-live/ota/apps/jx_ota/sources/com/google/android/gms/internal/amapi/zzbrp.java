package com.google.android.gms.internal.amapi;

import com.google.common.base.f0;
import com.google.common.base.y;
import com.google.common.util.concurrent.w;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
final class zzbrp implements zzbso {
    private final zzbrq zza;
    private final zzbbi zzb;
    private final zzawm zzc;

    public zzbrp(zzbrq zzbrqVar, zzbbi zzbbiVar, zzawm zzawmVar) {
        y.l(zzbrqVar, "call");
        this.zza = zzbrqVar;
        y.l(zzbbiVar, "listener must not be null");
        this.zzb = zzbbiVar;
        y.l(zzawmVar, "context");
        this.zzc = zzawmVar;
        zzawmVar.zzg(new zzbro(this), w.b());
    }

    @Override // com.google.android.gms.internal.amapi.zzbso
    public final void zzb(zzbcf zzbcfVar) {
        int i9 = zzbwa.zza;
        zzbrq zzbrqVar = this.zza;
        zzbwb unused = zzbrqVar.zzd;
        zzbci zzbciVarZza = null;
        try {
            if (zzbcfVar.zzm()) {
                this.zzb.zzb();
            } else {
                zzbrqVar.zzi = true;
                this.zzb.zza();
                zzbciVarZza = zzayj.zza(zzbcf.zzb.zzh("RPC cancelled"), null);
            }
        } finally {
            this.zzc.zzj(null);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbso
    public final void zzc() {
        int i9 = zzbwa.zza;
        zzbrq zzbrqVar = this.zza;
        zzbwb unused = zzbrqVar.zzd;
        if (zzbrqVar.zzi) {
            return;
        }
        this.zzb.zzc();
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzf(zzbtd zzbtdVar) {
        int i9 = zzbwa.zza;
        zzbrq zzbrqVar = this.zza;
        zzbwb unused = zzbrqVar.zzd;
        if (zzbrqVar.zzi) {
            zzblf.zzd(zzbtdVar);
            return;
        }
        while (true) {
            try {
                InputStream inputStreamZzg = zzbtdVar.zzg();
                if (inputStreamZzg == null) {
                    return;
                }
                try {
                    this.zzb.zzd(zzbrqVar.zzc.zze(inputStreamZzg));
                    inputStreamZzg.close();
                } catch (Throwable th) {
                    zzblf.zze(inputStreamZzg);
                    throw th;
                }
            } catch (Throwable th2) {
                zzblf.zzd(zzbtdVar);
                Object obj = f0.f6026a;
                if (th2 instanceof RuntimeException) {
                    throw ((RuntimeException) th2);
                }
                if (!(th2 instanceof Error)) {
                    throw new RuntimeException(th2);
                }
                throw ((Error) th2);
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzg() {
        int i9 = zzbwa.zza;
        zzbrq zzbrqVar = this.zza;
        zzbwb unused = zzbrqVar.zzd;
        if (zzbrqVar.zzi) {
            return;
        }
        this.zzb.zze();
    }
}
