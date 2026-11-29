package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.heytap.backup.sdk.common.utils.Constants;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class zzbns extends zzbhe {
    final zzayo zza;
    final zzayd zzb;
    final zzbho zzc;
    final zzbhp zzd;
    List zze;
    zzbmh zzf;
    boolean zzg;
    boolean zzh;
    zzbcm zzi;
    final /* synthetic */ zzbnv zzj;

    public zzbns(zzbnv zzbnvVar, zzayo zzayoVar) {
        Objects.requireNonNull(zzbnvVar);
        this.zzj = zzbnvVar;
        y.l(zzayoVar, Constants.MessagerConstants.ARGS_KEY);
        this.zze = zzayoVar.zzd();
        this.zza = zzayoVar;
        zzayd zzaydVarZzc = zzayd.zzc("Subchannel", zzbnvVar.zzb());
        this.zzb = zzaydVarZzc;
        zzbhp zzbhpVar = new zzbhp(zzaydVarZzc, 0, zzbnvVar.zzv.zza(), "Subchannel for ".concat(String.valueOf(zzayoVar.zzd())));
        this.zzd = zzbhpVar;
        this.zzc = new zzbho(zzbhpVar, zzbnvVar.zzv);
    }

    public final String toString() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzayx
    public final Object zza() {
        y.p("Subchannel is not started", this.zzg);
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzayx
    public final void zzb() {
        this.zzj.zzd.zzd();
        y.p("not started", this.zzg);
        if (this.zzh) {
            return;
        }
        this.zzf.zzh();
    }

    @Override // com.google.android.gms.internal.amapi.zzayx
    public final void zzc() {
        zzbcm zzbcmVar;
        zzbnv zzbnvVar = this.zzj;
        zzbco zzbcoVar = zzbnvVar.zzd;
        zzbcoVar.zzd();
        if (this.zzf == null) {
            this.zzh = true;
            return;
        }
        if (!this.zzh) {
            this.zzh = true;
        } else {
            if (!zzbnvVar.zzM || (zzbcmVar = this.zzi) == null) {
                return;
            }
            zzbcmVar.zza();
            this.zzi = null;
        }
        if (zzbnvVar.zzM) {
            this.zzf.zzI(zzbnv.zzb);
        } else {
            this.zzi = zzbcoVar.zza(new zzbmk(new zzbnr(this)), 5L, TimeUnit.SECONDS, zzbnvVar.zzp.zzb());
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzayx
    public final void zzd(zzayz zzayzVar) {
        zzbnv zzbnvVar = this.zzj;
        zzbco zzbcoVar = zzbnvVar.zzd;
        zzbcoVar.zzd();
        y.p("already started", !this.zzg);
        y.p("already shutdown", !this.zzh);
        y.p("Channel is being terminated", !zzbnvVar.zzM);
        this.zzg = true;
        zzbmh zzbmhVar = new zzbmh(this.zza, zzbnvVar.zzb(), null, zzbnvVar.zzai, zzbnvVar.zzp, zzbnvVar.zzp.zzb(), zzbnvVar.zzx, zzbcoVar, new zzbnq(this, zzayzVar), zzbnvVar.zzT, zzbnvVar.zzP.zza(), this.zzd, this.zzb, this.zzc, zzbnvVar.zzB, zzbnvVar.zzk, zzbnvVar.zzE.zzb.zzag);
        zzbhp zzbhpVar = zzbnvVar.zzR;
        zzaxo zzaxoVar = new zzaxo();
        zzaxoVar.zza("Child Subchannel started");
        zzaxoVar.zzb(zzaxp.CT_INFO);
        zzaxoVar.zzd(zzbnvVar.zzv.zza());
        zzaxoVar.zzc(zzbmhVar);
        zzbhpVar.zzc(zzaxoVar.zze());
        this.zzf = zzbmhVar;
        zzbnvVar.zzT.zzg(zzbmhVar);
        zzbnvVar.zzG.add(zzbmhVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzayx
    public final void zze(List list) {
        this.zzj.zzd.zzd();
        this.zze = list;
        this.zzf.zzJ(list);
    }
}
