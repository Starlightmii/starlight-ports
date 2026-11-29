package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbme implements zzboi {
    final zzbig zza;
    boolean zzb;
    final /* synthetic */ zzbmh zzc;

    public zzbme(zzbmh zzbmhVar, zzbig zzbigVar) {
        Objects.requireNonNull(zzbmhVar);
        this.zzc = zzbmhVar;
        this.zzb = false;
        this.zza = zzbigVar;
    }

    public static /* bridge */ /* synthetic */ String zzb(zzbme zzbmeVar, zzbbf zzbbfVar) {
        int iOrdinal;
        if (zzbbfVar == null || (iOrdinal = zzbbfVar.ordinal()) == 0) {
            return "none";
        }
        if (iOrdinal == 1) {
            return "integrity_only";
        }
        if (iOrdinal == 2) {
            return "privacy_and_integrity";
        }
        throw new IllegalArgumentException("Unknown SecurityLevel: ".concat(zzbbfVar.toString()));
    }

    public static /* bridge */ /* synthetic */ String zzc(zzbme zzbmeVar, zzavg zzavgVar, zzave zzaveVar) {
        String str = (String) zzavgVar.zzc(zzaveVar);
        return str == null ? "" : str;
    }

    @Override // com.google.android.gms.internal.amapi.zzboi
    public final zzavg zza(zzavg zzavgVar) {
        Iterator it = this.zzc.zzk.iterator();
        if (!it.hasNext()) {
            return zzavgVar;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzboi
    public final void zzd(boolean z10) {
        zzbmh.zzF(this.zzc, this.zza, z10);
    }

    @Override // com.google.android.gms.internal.amapi.zzboi
    public final void zze() {
        zzbmh zzbmhVar = this.zzc;
        zzbmhVar.zzi.zza(2, "READY");
        zzbco zzbcoVar = zzbmhVar.zzl;
        zzbcoVar.zzc(new zzbmb(this));
        zzbcoVar.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzboi
    public final void zzf(zzbcf zzbcfVar, zzbka zzbkaVar) {
        zzbmh zzbmhVar = this.zzc;
        zzbmhVar.zzi.zzb(2, "{0} SHUTDOWN with {1}", this.zza.zzc(), zzbmh.zzN(zzbcfVar));
        this.zzb = true;
        zzbco zzbcoVar = zzbmhVar.zzl;
        zzbcoVar.zzc(new zzbmc(this, zzbkaVar, zzbcfVar));
        zzbcoVar.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzboi
    public final void zzg() {
        y.p("transportShutdown() must be called before transportTerminated().", this.zzb);
        zzbmh zzbmhVar = this.zzc;
        zzavp zzavpVar = zzbmhVar.zzi;
        zzbig zzbigVar = this.zza;
        zzavpVar.zzb(2, "{0} Terminated", zzbigVar.zzc());
        zzbmhVar.zzf.zzh(zzbigVar);
        zzbmh.zzF(zzbmhVar, zzbigVar, false);
        Iterator it = zzbmhVar.zzk.iterator();
        if (it.hasNext()) {
            zzbigVar.zzt();
            throw null;
        }
        zzbco zzbcoVar = zzbmhVar.zzl;
        zzbcoVar.zzc(new zzbmd(this));
        zzbcoVar.zzb();
    }
}
