package com.google.android.gms.internal.amapi;

import android.content.Context;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import r.e;

/* JADX INFO: loaded from: classes.dex */
public final class zzbeg implements zzbie {
    final Context zza;
    final zzbdc zzb;
    final Executor zzc;
    final zzbom zzd;
    final zzbom zze;
    final zzbdn zzf;
    final zzbda zzg;
    final zzbdh zzh;
    ScheduledExecutorService zzi;
    Executor zzj;
    final zzbfy zzk;
    private boolean zzl;

    public zzbeg(zzbee zzbeeVar, zzbef zzbefVar) {
        Context context = zzbeeVar.zza;
        context.getClass();
        this.zza = context;
        zzbdc zzbdcVar = zzbeeVar.zzc;
        zzbdcVar.getClass();
        this.zzb = zzbdcVar;
        this.zzc = e.a(context);
        zzbom zzbomVar = zzbeeVar.zzd;
        zzbomVar.getClass();
        this.zzd = zzbomVar;
        zzbom zzbomVar2 = zzbeeVar.zzb;
        zzbomVar2.getClass();
        this.zze = zzbomVar2;
        zzbdn zzbdnVar = zzbeeVar.zze;
        zzbdnVar.getClass();
        this.zzf = zzbdnVar;
        zzbda zzbdaVar = zzbeeVar.zzf;
        zzbdaVar.getClass();
        this.zzg = zzbdaVar;
        zzbdh zzbdhVar = zzbeeVar.zzg;
        zzbdhVar.getClass();
        this.zzh = zzbdhVar;
        zzbfy zzbfyVar = zzbeeVar.zzh;
        zzbfyVar.getClass();
        this.zzk = zzbfyVar;
        this.zzi = (ScheduledExecutorService) zzbomVar.zza();
        this.zzj = (Executor) zzbomVar2.zza();
    }

    @Override // com.google.android.gms.internal.amapi.zzbie, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.zzl = true;
        this.zzd.zzb(this.zzi);
        this.zzi = null;
        this.zze.zzb(this.zzj);
        this.zzj = null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbie
    public final /* bridge */ /* synthetic */ zzbig zza(SocketAddress socketAddress, zzbid zzbidVar, zzavp zzavpVar) {
        if (this.zzl) {
            throw new IllegalStateException("The transport factory is closed.");
        }
        return new zzbed(this, (zzbcv) socketAddress, zzbidVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbie
    public final ScheduledExecutorService zzb() {
        return this.zzi;
    }
}
