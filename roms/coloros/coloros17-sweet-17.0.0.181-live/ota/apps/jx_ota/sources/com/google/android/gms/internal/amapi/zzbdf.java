package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzbdf extends zzaxi {
    private final zzbsl zza;
    private final zzbei zzb;
    private boolean zzc;

    private zzbdf(zzbcv zzbcvVar, zzbdg zzbdgVar) {
        zzbei zzbeiVar = new zzbei();
        this.zzb = zzbeiVar;
        zzbeiVar.zzb(zzbcvVar);
        zzbsl zzbslVar = new zzbsl(new zzbde(this, zzbdgVar));
        this.zza = zzbslVar;
        zzbslVar.zzf(false);
        zzbslVar.zzg(false);
    }

    public static zzbdf zze(zzbcv zzbcvVar, zzbdg zzbdgVar) {
        return new zzbdf(zzbcvVar, zzbdgVar);
    }

    public static /* synthetic */ zzbln zzg(zzbdf zzbdfVar, zzbdg zzbdgVar, List list, zzbad zzbadVar) {
        zzbei zzbeiVar = zzbdfVar.zzb;
        zzbeiVar.zzd(list);
        zzbel zzbelVarZze = zzbeiVar.zze();
        zzbdgVar.zzb(zzbelVarZze.zzb());
        return zzbelVarZze;
    }

    @Override // com.google.android.gms.internal.amapi.zzaxi, com.google.android.gms.internal.amapi.zzbbh
    public final zzbbg zza() {
        y.p("BinderServerBuilder can only be used to build one server instance.", !this.zzc);
        this.zzc = true;
        zzbey.zzb(this);
        zzbei zzbeiVar = this.zzb;
        zzbsl zzbslVar = this.zza;
        zzbeiVar.zza(zzbslVar.zzb());
        return zzbslVar.zza();
    }

    @Override // com.google.android.gms.internal.amapi.zzaxi
    public final zzbbh zzc() {
        return this.zza;
    }

    public final zzbdf zzf(zzbdq zzbdqVar) {
        this.zzb.zzc(zzbdqVar);
        return this;
    }
}
