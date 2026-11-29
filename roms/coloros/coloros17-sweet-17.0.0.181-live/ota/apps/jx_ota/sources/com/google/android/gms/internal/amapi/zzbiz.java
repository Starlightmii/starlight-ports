package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class zzbiz extends zzavr {
    private static final Logger zza = Logger.getLogger(zzbiz.class.getName());
    private static final zzavr zzb = new zzbis();

    @Nullable
    private final ScheduledFuture zzc;
    private final Executor zzd;
    private final zzawu zze;
    private volatile boolean zzf;
    private zzavq zzg;
    private zzazu zzh;
    private zzavr zzi;
    private zzbcf zzj;
    private List zzk = new ArrayList();
    private zzbiy zzl;

    public zzbiz(Executor executor, ScheduledExecutorService scheduledExecutorService, @Nullable zzawz zzawzVar) {
        ScheduledFuture<?> scheduledFutureSchedule;
        String str;
        long jZzb;
        y.l(executor, "callExecutor");
        this.zzd = executor;
        y.l(scheduledExecutorService, "scheduler");
        zzawu zzawuVarZzo = zzawu.zzo();
        this.zze = zzawuVarZzo;
        zzawz zzawzVarZzb = zzawuVarZzo.zzb();
        if (zzawzVar == null || !(zzawzVarZzb == null || zzawzVar.zzh(zzawzVarZzb))) {
            if (zzawzVarZzb != null) {
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                long jZzb2 = zzawzVarZzb.zzb(timeUnit);
                Logger logger = zza;
                Level level = Level.FINE;
                if (logger.isLoggable(level)) {
                    Locale locale = Locale.US;
                    StringBuilder sb2 = new StringBuilder("Call timeout set to '" + jZzb2 + "' ns, due to context deadline.");
                    if (zzawzVar == null) {
                        sb2.append(" Explicit call timeout was not set.");
                    } else {
                        sb2.append(" Explicit call timeout was '" + zzawzVar.zzb(timeUnit) + "' ns.");
                    }
                    logger.logp(level, "io.grpc.internal.DelayedClientCall", "scheduleDeadlineIfNeeded", sb2.toString());
                }
                str = "Context";
                jZzb = jZzb2;
            } else {
                scheduledFutureSchedule = null;
            }
            this.zzc = scheduledFutureSchedule;
        }
        jZzb = zzawzVar.zzb(TimeUnit.NANOSECONDS);
        str = "CallOptions";
        scheduledFutureSchedule = scheduledExecutorService.schedule(new zzbim(this, jZzb, str), jZzb, TimeUnit.NANOSECONDS);
        this.zzc = scheduledFutureSchedule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzn(zzbcf zzbcfVar, boolean z10) {
        zzavq zzavqVar;
        boolean z11;
        synchronized (this) {
            try {
                if (this.zzi == null) {
                    zzr(zzb);
                    zzavqVar = this.zzg;
                    this.zzj = zzbcfVar;
                    z11 = false;
                } else {
                    if (z10) {
                        return;
                    }
                    zzavqVar = null;
                    z11 = true;
                }
                if (z11) {
                    zzo(new zzbio(this, zzbcfVar));
                } else {
                    if (zzavqVar != null) {
                        this.zzd.execute(new zzbit(this, zzavqVar, zzbcfVar));
                    }
                    zzq(zzavqVar);
                    zzp();
                }
                zzm();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzo(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.zzf) {
                    runnable.run();
                } else {
                    this.zzk.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzp() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List r1 = r3.zzk     // Catch: java.lang.Throwable -> L24
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L26
            r0 = 0
            r3.zzk = r0     // Catch: java.lang.Throwable -> L24
            r0 = 1
            r3.zzf = r0     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.amapi.zzbiy r0 = r3.zzl     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L23
            java.util.concurrent.Executor r1 = r3.zzd
            com.google.android.gms.internal.amapi.zzbin r2 = new com.google.android.gms.internal.amapi.zzbin
            r2.<init>(r3, r0)
            r1.execute(r2)
        L23:
            return
        L24:
            r0 = move-exception
            goto L44
        L26:
            java.util.List r1 = r3.zzk     // Catch: java.lang.Throwable -> L24
            r3.zzk = r0     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            java.util.Iterator r0 = r1.iterator()
        L2f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L2f
        L3f:
            r1.clear()
            r0 = r1
            goto L5
        L44:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.amapi.zzbiz.zzp():void");
    }

    private final void zzq(final zzavq zzavqVar) {
        final zzazu zzazuVar = this.zzh;
        this.zzh = null;
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbik
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzi.zze(zzavqVar, zzazuVar);
            }
        };
        zzawu zzawuVar = this.zze;
        zzawu zzawuVarZza = zzawuVar.zza();
        try {
            runnable.run();
        } finally {
            zzawuVar.zzh(zzawuVarZza);
        }
    }

    private final void zzr(zzavr zzavrVar) {
        zzavr zzavrVar2 = this.zzi;
        y.s(zzavrVar2 == null, "realCall already set to %s", zzavrVar2);
        ScheduledFuture scheduledFuture = this.zzc;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.zzi = zzavrVar;
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zzi, "realCall");
        return dVarE.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final void zza(@Nullable String str, @Nullable Throwable th) {
        zzbcf zzbcfVar = zzbcf.zzb;
        zzbcf zzbcfVarZzh = str != null ? zzbcfVar.zzh(str) : zzbcfVar.zzh("Call cancelled without message");
        if (th != null) {
            zzbcfVarZzh = zzbcfVarZzh.zzg(th);
        }
        zzn(zzbcfVarZzh, false);
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final void zzb() {
        zzo(new zzbir(this));
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final void zzc(int i9) {
        if (this.zzf) {
            this.zzi.zzc(i9);
        } else {
            zzo(new zzbiq(this, i9));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final void zzd(Object obj) {
        if (this.zzf) {
            this.zzi.zzd(obj);
        } else {
            zzo(new zzbip(this, obj));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final void zze(zzavq zzavqVar, zzazu zzazuVar) {
        zzbcf zzbcfVar;
        boolean z10;
        y.l(zzazuVar, "headers");
        y.p("already started", this.zzg == null);
        synchronized (this) {
            try {
                y.l(zzavqVar, "listener");
                this.zzg = zzavqVar;
                zzbcfVar = this.zzj;
                z10 = this.zzf;
                if (!z10) {
                    zzbiy zzbiyVar = new zzbiy(zzavqVar);
                    this.zzl = zzbiyVar;
                    this.zzh = zzazuVar;
                    zzavqVar = zzbiyVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zzbcfVar != null) {
            this.zzd.execute(new zzbit(this, zzavqVar, zzbcfVar));
        } else if (z10) {
            this.zzi.zze(zzavqVar, zzazuVar);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzavr
    public final boolean zzf() {
        if (this.zzf) {
            return this.zzi.zzf();
        }
        return false;
    }

    public final Runnable zzi(zzavr zzavrVar) {
        synchronized (this) {
            try {
                if (this.zzi == null) {
                    y.l(zzavrVar, "call");
                    zzr(zzavrVar);
                    zzbiy zzbiyVar = this.zzl;
                    if (zzbiyVar != null) {
                        zzq(zzbiyVar);
                        return new zzbil(this, this.zze);
                    }
                    this.zzk = null;
                    this.zzf = true;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void zzm() {
    }
}
