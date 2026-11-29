package com.google.android.gms.internal.amapi;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.google.common.base.y;
import com.google.common.collect.ImmutableList;
import dc.a;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public final class zzbel implements zzbln, zzbft {
    private static final Logger zza = Logger.getLogger(zzbel.class.getName());
    private final zzbom zzb;
    private final zzbom zzc;
    private final ImmutableList zzd;
    private final zzbcv zze;
    private final zzbfu zzf;
    private final zzbdh zzg;
    private zzbsm zzh;
    private ScheduledExecutorService zzi;

    @Nullable
    private Executor zzj;
    private boolean zzk;
    private final zzbdd zzl;

    public zzbel(zzbei zzbeiVar, zzbek zzbekVar) {
        zzbcv zzbcvVar = zzbeiVar.zza;
        zzbcvVar.getClass();
        this.zze = zzbcvVar;
        zzbom zzbomVar = zzbeiVar.zzc;
        zzbomVar.getClass();
        this.zzc = zzbomVar;
        this.zzb = zzbeiVar.zzd;
        List list = zzbeiVar.zzb;
        y.l(list, "streamTracerFactories");
        this.zzd = ImmutableList.copyOf((Collection) list);
        zzbdq zzbdqVar = zzbeiVar.zze;
        Objects.requireNonNull(zzbdqVar);
        this.zzl = new zzbdd(zzbdqVar);
        this.zzg = zzbeiVar.zzf;
        this.zzf = new zzbfu(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzh() {
        this.zzc.zzb(this.zzj);
        this.zzj = null;
    }

    public final String toString() {
        return a.u("BinderServer[", String.valueOf(this.zze), "]");
    }

    @Override // com.google.android.gms.internal.amapi.zzbft
    public final synchronized boolean zza(int i9, Parcel parcel) {
        IBinder strongBinder;
        if (i9 == 1) {
            if (this.zzk) {
                zzbej.zza.zza(1, parcel);
                return false;
            }
            if (parcel.readInt() > 0 && (strongBinder = parcel.readStrongBinder()) != null) {
                zzbcv zzbcvVar = this.zze;
                int callingUid = Binder.getCallingUid();
                zzavd zzavdVarZza = zzavg.zza();
                zzavdVarZza.zzb(zzaxj.zzb, zzbcvVar);
                zzavdVarZza.zzb(zzaxj.zza, new zzbfb(callingUid));
                zzavdVarZza.zzb(zzber.zza, Integer.valueOf(callingUid));
                zzavdVarZza.zzb(zzber.zzb, zzbcvVar.zze());
                zzavdVarZza.zzb(zzber.zzc, this.zzg);
                zzbdd zzbddVar = this.zzl;
                Executor executor = this.zzj;
                y.l(executor, "Not started?");
                zzbey.zzc(zzavdVarZza, callingUid, zzbddVar, executor);
                zzben zzbenVarZzh = zzben.zzh(this.zzb, zzavdVarZza.zzc(), this.zzd, zzbgc.zzb, strongBinder);
                zzbenVarZzh.zzg(this.zzh.zza(zzbenVarZzh));
                return true;
            }
        }
        return false;
    }

    public final IBinder zzb() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzbln
    public final List zzc() {
        return ImmutableList.of(this.zze);
    }

    @Override // com.google.android.gms.internal.amapi.zzbln
    public final synchronized void zzf() {
        if (this.zzk) {
            return;
        }
        this.zzk = true;
        this.zzf.zzb(zzbej.zza);
        this.zzh.zzc();
        this.zzb.zzb(this.zzi);
        this.zzi = null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbln
    public final synchronized void zzg(zzbsm zzbsmVar) throws IOException {
        this.zzh = new zzbds(zzbsmVar, new zzbeh(this));
        this.zzi = (ScheduledExecutorService) this.zzb.zza();
        this.zzj = (Executor) this.zzc.zza();
    }
}
