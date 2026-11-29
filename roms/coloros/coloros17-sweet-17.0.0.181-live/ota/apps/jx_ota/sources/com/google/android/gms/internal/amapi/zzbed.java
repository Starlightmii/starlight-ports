package com.google.android.gms.internal.amapi;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import com.google.common.base.h0;
import com.google.common.base.y;
import com.google.common.util.concurrent.d0;
import com.google.common.util.concurrent.t0;
import com.google.common.util.concurrent.w;
import com.oplus.drs.statistics.DataTypeConstants;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public final class zzbed extends zzber implements zzbig, zzbdt {
    private final zzbom zzg;
    private final Executor zzh;
    private final zzbdn zzi;
    private final zzbdu zzj;
    private final AtomicInteger zzk;
    private final long zzl;
    private final zzbgq zzm;
    private final boolean zzn;

    @Nullable
    private zzboi zzo;
    private int zzp;
    private ScheduledFuture zzq;
    private final zzbeb zzr;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.google.android.gms.internal.amapi.zzbdy] */
    public zzbed(zzbeg zzbegVar, zzbcv zzbcvVar, zzbid zzbidVar) {
        zzbom zzbomVar = zzbegVar.zzd;
        zzavg zzavgVarZza = zzbidVar.zza();
        Context context = zzbegVar.zza;
        zzbdh zzbdhVar = zzbegVar.zzh;
        zzavd zzavdVarZza = zzavg.zza();
        zzavdVarZza.zzb(zzbkx.zza, zzbbf.NONE);
        zzavdVarZza.zzb(zzbkx.zzb, zzavgVarZza);
        zzavdVarZza.zzb(zzaxj.zzb, zzbcv.zzd(context, context.getClass()));
        zzavdVarZza.zzb(zzaxj.zza, zzbcvVar);
        zzavdVarZza.zzb(zzber.zzc, zzbdhVar);
        super(zzbomVar, zzavdVarZza.zzc(), zzbegVar.zzk, zzayd.zzb(zzbed.class, zzbegVar.zza.getClass().getSimpleName() + "->" + String.valueOf(zzbcvVar)));
        this.zzp = DataTypeConstants.USER_ACTION;
        zzbom zzbomVar2 = zzbegVar.zze;
        this.zzg = zzbomVar2;
        this.zzi = zzbegVar.zzf;
        this.zzh = (Executor) zzbomVar2.zza();
        this.zzl = 60000L;
        Boolean bool = (Boolean) zzbidVar.zza().zzc(zzbcw.zzc);
        this.zzn = bool != null ? bool.booleanValue() : false;
        this.zzr = new zzbeb(this, null);
        this.zzk = new AtomicInteger();
        this.zzm = new zzbgq(h0.f6027a, new Object(this) { // from class: com.google.android.gms.internal.amapi.zzbdy
        });
        this.zzj = new zzbgu(zzbegVar.zzc, zzbegVar.zza, zzbegVar.zzb, zzbcvVar.zza(), zzbcvVar.zzb(), zzbegVar.zzg.zza(), this);
    }

    private final d0 zzJ(final int i9) {
        zzbdn zzbdnVar = this.zzi;
        if (zzbdnVar instanceof zzbcx) {
            return ((zzbcx) zzbdnVar).zzb(i9);
        }
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.amapi.zzbdv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzi.zza(i9);
            }
        };
        Executor executor = this.zzh;
        t0 t0Var = new t0(callable);
        executor.execute(t0Var);
        return t0Var;
    }

    private static zzbhy zzK(zzbcf zzbcfVar, zzavg zzavgVar, zzazu zzazuVar, zzavz[] zzavzVarArr) {
        zzbtb.zzb(zzavzVarArr, zzavgVar, zzazuVar).zzf();
        return new zzbkn(zzbcfVar, zzbhz.PROCESSED, zzavzVarArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzL(zzbcf zzbcfVar) {
        if (zzI(2)) {
            if (!zzbcfVar.zzm()) {
                zzB(zzbcfVar, true);
                return;
            }
            zzbed zzbedVar = this.zzr.zza;
            zzbedVar.zzH(3);
            zzboi zzboiVar = zzbedVar.zzo;
            zzavg zzavgVar = zzbedVar.zze;
            zzboiVar.zza(zzavgVar);
            zzbedVar.zze = zzavgVar;
            zzbedVar.zzo.zze();
            ScheduledFuture scheduledFuture = zzbedVar.zzq;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                zzbedVar.zzq = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzM(Throwable th) {
        zzB(zzbcf.zzi.zzh("Could not evaluate SecurityPolicy").zzg(th), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzN(zzbcf zzbcfVar) {
        if (zzI(2)) {
            if (zzbcfVar.zzm()) {
                this.zzj.zzb();
            } else {
                zzB(zzbcfVar, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzO() {
        if (zzI(2)) {
            this.zzq = null;
            long j2 = this.zzl;
            zzB(zzbcf.zzd.zzh("Connect timeout " + j2 + "ms lapsed"), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzP() {
        try {
            if (zzI(1)) {
                zzH(2);
                try {
                    if (this.zzn) {
                        d0 d0VarZzJ = zzJ(this.zzj.zza().applicationInfo.uid);
                        zzu(d0VarZzJ);
                        w.a(d0VarZzJ, new zzbdz(this), this.zzh);
                    } else {
                        this.zzj.zzb();
                    }
                    this.zzq = zzv().schedule(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbdw
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zzO();
                        }
                    }, this.zzl, TimeUnit.MILLISECONDS);
                } catch (zzbcg e3) {
                    zzB(e3.zzb(), true);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ void zzi(zzbed zzbedVar, int i9) {
        d0 d0VarZzJ = zzbedVar.zzJ(i9);
        zzbedVar.zzu(d0VarZzJ);
        w.a(d0VarZzJ, new zzbea(zzbedVar), zzbedVar.zzh);
    }

    @Override // com.google.android.gms.internal.amapi.zzbdt
    public final synchronized void zza(IBinder iBinder) {
        this.zzr.zza.zzz(zzbgc.zzb(iBinder, this.zzh));
    }

    @Override // com.google.android.gms.internal.amapi.zzbdt
    public final synchronized void zzb(zzbcf zzbcfVar) {
        zzB(zzbcfVar, true);
    }

    @Override // com.google.android.gms.internal.amapi.zzbib
    public final synchronized zzbhy zze(zzazz zzazzVar, zzazu zzazuVar, zzavm zzavmVar, zzavz[] zzavzVarArr) {
        try {
            if (!zzI(3)) {
                return zzK(zzF() ? this.zzf : zzbcf.zzi.zzh("newStream() before transportReady()"), this.zze, zzazuVar, zzavzVarArr);
            }
            int i9 = this.zzp;
            int i10 = i9 + 1;
            this.zzp = i10;
            if (i10 == 16777215) {
                this.zzp = DataTypeConstants.USER_ACTION;
            }
            zzbtb zzbtbVarZzb = zzbtb.zzb(zzavzVarArr, this.zze, zzazuVar);
            zzbfd zzbfdVar = new zzbfd(this, this.zze, i9, !Boolean.TRUE.equals(zzavmVar.zzl(zzblf.zzj)));
            if (this.zzd.putIfAbsent(Integer.valueOf(i9), zzbfdVar) != null) {
                zzbcf zzbcfVarZzh = zzbcf.zzi.zzh("Clashing call IDs");
                zzB(zzbcfVarZzh, true);
                return zzK(zzbcfVarZzh, this.zze, zzazuVar, zzavzVarArr);
            }
            if (zzbfdVar.zze() && this.zzk.getAndIncrement() == 0) {
                this.zzo.zzd(true);
            }
            zzbgd zzbgdVar = new zzbgd(this, i9, zzazzVar, zzazuVar, zzbtbVarZzb);
            if (zzazzVar.zzb().zza()) {
                return new zzbgw(zzbfdVar, zzbgdVar, this.zze);
            }
            return new zzbfw(zzbfdVar, zzbgdVar, this.zze);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzboj
    public final synchronized Runnable zzf(zzboi zzboiVar) {
        zzboiVar.getClass();
        this.zzo = zzboiVar;
        return new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbdx
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzP();
            }
        };
    }

    @Override // com.google.android.gms.internal.amapi.zzber
    public final void zzm(Parcel parcel) {
        this.zzm.zza(parcel.readInt());
    }

    @Override // com.google.android.gms.internal.amapi.zzber
    public final void zzn(Parcel parcel) {
        if (zzI(2)) {
            if (parcel.readInt() != 1) {
                zzB(zzbcf.zzj.zzh("Wire format version mismatch"), true);
                return;
            }
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                zzB(zzbcf.zzj.zzh("Malformed SETUP_TRANSPORT data"), true);
                return;
            }
            if (!zzG(zzbgc.zzb(strongBinder, this.zzh))) {
                zzB(zzbcf.zzj.zzh("Failed to observe outgoing binder"), true);
                return;
            }
            zzbed zzbedVar = this.zzr.zza;
            int callingUid = Binder.getCallingUid();
            zzbedVar.zzw(callingUid);
            zzavd zzavdVarZzb = zzbedVar.zze.zzb();
            zzavdVarZzb.zzb(zzber.zza, Integer.valueOf(callingUid));
            zzavdVarZzb.zzb(zzbkx.zza, callingUid == Process.myUid() ? zzbbf.PRIVACY_AND_INTEGRITY : zzbbf.INTEGRITY);
            zzbedVar.zze = zzavdVarZzb.zzc();
            zzi(zzbedVar, callingUid);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzber
    public final void zzo(zzbcf zzbcfVar) {
        this.zzo.zzf(zzbcfVar, zzbta.UNKNOWN);
    }

    @Override // com.google.android.gms.internal.amapi.zzber
    public final void zzp() {
        if (this.zzk.getAndSet(0) > 0) {
            this.zzo.zzd(false);
        }
        ScheduledFuture scheduledFuture = this.zzq;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.zzq = null;
        }
        ((zzbgu) this.zzj).zze(zzbcf.zzb);
        this.zzo.zzg();
    }

    @Override // com.google.android.gms.internal.amapi.zzber
    public final void zzq() {
        super.zzq();
        this.zzg.zzb(this.zzh);
    }

    @Override // com.google.android.gms.internal.amapi.zzboj
    public final synchronized void zzr(zzbcf zzbcfVar) {
        y.l(zzbcfVar, "reason");
        zzB(zzbcfVar, false);
    }

    @Override // com.google.android.gms.internal.amapi.zzber
    public final void zzs(zzbfi zzbfiVar) {
        if (zzbfiVar.zze() && this.zzk.decrementAndGet() == 0) {
            this.zzo.zzd(false);
        }
        zzC(zzbfiVar.zzc);
    }
}
