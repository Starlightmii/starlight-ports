package com.google.android.gms.internal.amapi;

import java.net.SocketAddress;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class zzbls implements Runnable {
    final /* synthetic */ List zza;
    final /* synthetic */ zzbmh zzb;

    public zzbls(zzbmh zzbmhVar, List list) {
        this.zza = list;
        Objects.requireNonNull(zzbmhVar);
        this.zzb = zzbmhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzboj zzbojVar;
        zzbmh zzbmhVar = this.zzb;
        SocketAddress socketAddressZzb = zzbmhVar.zzm.zzb();
        zzbma zzbmaVar = zzbmhVar.zzm;
        List list = this.zza;
        zzbmaVar.zze(list);
        zzbmhVar.zzn = list;
        zzawi zzawiVarZza = zzbmhVar.zzw.zza();
        zzawi zzawiVar = zzawi.READY;
        if ((zzawiVarZza != zzawiVar && zzbmhVar.zzw.zza() != zzawi.CONNECTING) || zzbmhVar.zzm.zzh(socketAddressZzb)) {
            zzbojVar = null;
        } else if (zzbmhVar.zzw.zza() == zzawiVar) {
            zzbojVar = zzbmhVar.zzv;
            zzbmhVar.zzv = null;
            zzbmhVar.zzm.zzd();
            zzbmh.zzD(zzbmhVar, zzawi.IDLE);
        } else {
            zzbmhVar.zzu.zzr(zzbcf.zzj.zzh("InternalSubchannel closed pending transport due to address change"));
            zzbmhVar.zzu = null;
            zzbmhVar.zzm.zzd();
            zzbmh.zzH(zzbmhVar);
            zzbojVar = null;
        }
        if (zzbojVar != null) {
            if (zzbmhVar.zzq != null) {
                zzbmhVar.zzr.zzr(zzbcf.zzj.zzh("InternalSubchannel closed transport early due to address change"));
                zzbmhVar.zzq.zza();
                zzbmhVar.zzq = null;
                zzbmhVar.zzr = null;
            }
            zzbmhVar.zzr = zzbojVar;
            zzbmhVar.zzq = zzbmhVar.zzl.zza(new zzblr(this), 5L, TimeUnit.SECONDS, zzbmhVar.zze);
        }
    }
}
