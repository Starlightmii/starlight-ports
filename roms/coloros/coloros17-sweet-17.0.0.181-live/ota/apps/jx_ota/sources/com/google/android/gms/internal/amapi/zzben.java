package com.google.android.gms.internal.amapi;

import android.os.IBinder;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzben extends zzber implements zzbsp {
    private final List zzg;
    private final zzbgv zzh;

    private zzben(zzbom zzbomVar, zzavg zzavgVar, List list, zzbfy zzbfyVar) {
        super(zzbomVar, zzavgVar, zzbfyVar, zzayd.zzb(zzben.class, "from ".concat(String.valueOf(zzavgVar.zzc(zzaxj.zza)))));
        this.zzh = new zzbgv();
        this.zzg = list;
    }

    public static zzben zzh(zzbom zzbomVar, zzavg zzavgVar, List list, zzbfy zzbfyVar, IBinder iBinder) {
        zzben zzbenVar = new zzben(zzbomVar, zzavgVar, list, zzbfyVar);
        synchronized (zzbenVar) {
            zzbenVar.zzG(zzbgc.zzb(iBinder, zzbenVar.zzv()));
        }
        return zzbenVar;
    }

    public final synchronized zzbcf zza(zzbsn zzbsnVar, String str, zzazu zzazuVar) {
        if (zzF()) {
            return zzbcf.zzj.zzh("transport is shutdown");
        }
        ((zzbsq) this.zzh.zza()).zzb(zzbsnVar, str, zzazuVar);
        return zzbcf.zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzber
    @Nullable
    public final zzbfi zzan(int i9) {
        return new zzbfe(this, this.zze, i9);
    }

    public final zzbtb zzd(String str, zzazu zzazuVar) {
        return zzbtb.zzc(this.zzg, str, zzazuVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbsp
    public final synchronized void zze() {
        zzB(zzbcf.zza, false);
    }

    @Override // com.google.android.gms.internal.amapi.zzbsp
    public final synchronized void zzf(zzbcf zzbcfVar) {
        zzB(zzbcfVar, true);
    }

    public final synchronized void zzg(zzbsq zzbsqVar) {
        this.zzh.zzb(zzbsqVar);
        if (!zzF()) {
            zzy();
            if (!zzF()) {
                zzH(3);
                zzavg zzavgVar = this.zze;
                zzbsqVar.zza(zzavgVar);
                this.zze = zzavgVar;
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzber
    public final void zzo(zzbcf zzbcfVar) {
    }

    @Override // com.google.android.gms.internal.amapi.zzber
    public final void zzp() {
        this.zzh.zzc(new zzbem());
    }
}
