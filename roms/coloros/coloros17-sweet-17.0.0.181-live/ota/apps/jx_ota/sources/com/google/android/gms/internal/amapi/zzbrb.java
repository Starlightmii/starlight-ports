package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
abstract class zzbrb implements zzbhy {
    private static final zzbcf zza;
    private static final Random zzb;
    private static final boolean zzc;
    static final zzazp zze;
    static final zzazp zzf;
    private zzbql zzA;
    private zzbql zzB;
    private long zzC;
    private zzbcf zzD;
    private boolean zzE;
    private final zzazz zzd;
    private final Executor zzg;
    private final ScheduledExecutorService zzi;
    private final zzazu zzj;

    @Nullable
    private final zzbrc zzk;

    @Nullable
    private final zzblg zzl;
    private final boolean zzm;
    private final zzbqk zzo;
    private final long zzp;
    private final long zzq;

    @Nullable
    private final zzbra zzr;
    private zzbqo zzx;
    private long zzy;
    private zzbia zzz;
    private final Executor zzh = new zzbco(new zzbps(this));
    private final Object zzn = new Object();
    private final zzbli zzs = new zzbli();
    private volatile zzbqq zzt = new zzbqq(new ArrayList(8), Collections.emptyList(), null, null, false, false, false, 0);
    private final AtomicBoolean zzu = new AtomicBoolean();
    private final AtomicInteger zzv = new AtomicInteger();
    private final AtomicInteger zzw = new AtomicInteger();

    static {
        zzazo zzazoVar = zzazu.zza;
        zze = zzazp.zzc("grpc-previous-rpc-attempts", zzazoVar);
        zzf = zzazp.zzc("grpc-retry-pushback-ms", zzazoVar);
        zza = zzbcf.zzb.zzh("Stream thrown away because RetriableStream committed");
        zzb = new Random();
        Charset charset = zzblf.zza;
        zzc = zzayb.zza("GRPC_EXPERIMENTAL_XDS_RLS_LB", true);
    }

    public zzbrb(zzazz zzazzVar, zzazu zzazuVar, zzbqk zzbqkVar, long j2, long j3, Executor executor, ScheduledExecutorService scheduledExecutorService, @Nullable zzbrc zzbrcVar, @Nullable zzblg zzblgVar, @Nullable zzbra zzbraVar) {
        this.zzd = zzazzVar;
        this.zzo = zzbqkVar;
        this.zzp = j2;
        this.zzq = j3;
        this.zzg = executor;
        this.zzi = scheduledExecutorService;
        this.zzj = zzazuVar;
        this.zzk = zzbrcVar;
        if (zzbrcVar != null) {
            this.zzC = zzbrcVar.zzb;
        }
        this.zzl = zzblgVar;
        y.f("Should not provide both retryPolicy and hedgingPolicy", zzbrcVar == null || zzblgVar == null);
        this.zzm = zzblgVar != null;
        this.zzr = zzbraVar;
    }

    public static /* bridge */ /* synthetic */ void zzV(zzbrb zzbrbVar, zzbqz zzbqzVar) {
        Runnable runnableZzaf = zzbrbVar.zzaf(zzbqzVar);
        if (runnableZzaf != null) {
            zzbrbVar.zzg.execute(runnableZzaf);
        }
    }

    public static /* bridge */ /* synthetic */ void zzY(zzbrb zzbrbVar, Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            zzbrbVar.zzai();
            return;
        }
        Object obj = zzbrbVar.zzn;
        synchronized (obj) {
            try {
                zzbql zzbqlVar = zzbrbVar.zzB;
                if (zzbqlVar == null) {
                    return;
                }
                Future futureZza = zzbqlVar.zza();
                zzbql zzbqlVar2 = new zzbql(obj);
                zzbrbVar.zzB = zzbqlVar2;
                if (futureZza != null) {
                    futureZza.cancel(false);
                }
                zzbqlVar2.zzb(zzbrbVar.zzi.schedule(new zzbqn(zzbrbVar, zzbqlVar2), num.intValue(), TimeUnit.MILLISECONDS));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public final zzbqz zzae(int i9, boolean z10, boolean z11) {
        AtomicInteger atomicInteger;
        int i10;
        do {
            atomicInteger = this.zzw;
            i10 = atomicInteger.get();
            if (i10 < 0) {
                return null;
            }
        } while (!atomicInteger.compareAndSet(i10, i10 + 1));
        zzbqz zzbqzVar = new zzbqz(i9);
        zzbqf zzbqfVar = new zzbqf(this, new zzbqj(this, zzbqzVar));
        zzazu zzazuVar = this.zzj;
        zzazu zzazuVar2 = new zzazu();
        zzazuVar2.zze(zzazuVar);
        if (i9 > 0) {
            zzazuVar2.zzf(zze, String.valueOf(i9));
        }
        zzbqzVar.zza = zzp(zzazuVar2, zzbqfVar, i9, z10, z11);
        return zzbqzVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public final Runnable zzaf(zzbqz zzbqzVar) {
        List list;
        boolean z10;
        Collection collectionEmptyList;
        Future future;
        Future future2;
        synchronized (this.zzn) {
            try {
                if (this.zzt.zzf != null) {
                    return null;
                }
                Collection collection = this.zzt.zzc;
                zzbqq zzbqqVar = this.zzt;
                y.p("Already committed", zzbqqVar.zzf == null);
                List list2 = zzbqqVar.zzb;
                if (zzbqqVar.zzc.contains(zzbqzVar)) {
                    list = null;
                    collectionEmptyList = Collections.singleton(zzbqzVar);
                    z10 = true;
                } else {
                    list = list2;
                    z10 = false;
                    collectionEmptyList = Collections.emptyList();
                }
                this.zzt = new zzbqq(list, collectionEmptyList, zzbqqVar.zzd, zzbqzVar, zzbqqVar.zzg, z10, zzbqqVar.zzh, zzbqqVar.zze);
                this.zzo.zza(-this.zzy);
                zzbql zzbqlVar = this.zzA;
                boolean z11 = zzbqlVar == null;
                boolean z12 = zzbqlVar != null ? zzbqlVar.zzc : false;
                boolean z13 = !z11;
                if (z11) {
                    future = null;
                } else {
                    Future futureZza = zzbqlVar.zza();
                    this.zzA = null;
                    future = futureZza;
                }
                zzbql zzbqlVar2 = this.zzB;
                if (zzbqlVar2 != null) {
                    Future futureZza2 = zzbqlVar2.zza();
                    this.zzB = null;
                    future2 = futureZza2;
                } else {
                    future2 = null;
                }
                return new zzbpu(this, collection, zzbqzVar, z13, future, z12, future2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzag(zzbqi zzbqiVar) {
        Collection collection;
        synchronized (this.zzn) {
            try {
                if (!this.zzt.zza) {
                    this.zzt.zzb.add(zzbqiVar);
                }
                collection = this.zzt.zzc;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zzbqiVar.zza((zzbqz) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        r2 = r3.size();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008d, code lost:
    
        if (r5 >= r2) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
    
        r7 = (com.google.android.gms.internal.amapi.zzbqi) r3.get(r5);
        r7.zza(r10);
        r4 = r4 | (r7 instanceof com.google.android.gms.internal.amapi.zzbqp);
        r7 = r9.zzt;
        r8 = r7.zzf;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009f, code lost:
    
        if (r8 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a1, code lost:
    
        if (r8 != r10) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a3, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a7, code lost:
    
        if (r7.zzg == false) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzah(com.google.android.gms.internal.amapi.zzbqz r10) {
        /*
            r9 = this;
            r0 = 0
            r1 = 0
            r2 = r0
            r4 = r2
            r3 = r1
        L5:
            java.lang.Object r5 = r9.zzn
            monitor-enter(r5)
            com.google.android.gms.internal.amapi.zzbqq r6 = r9.zzt     // Catch: java.lang.Throwable -> L12
            com.google.android.gms.internal.amapi.zzbqz r7 = r6.zzf     // Catch: java.lang.Throwable -> L12
            if (r7 == 0) goto L15
            if (r7 == r10) goto L15
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            goto L37
        L12:
            r9 = move-exception
            goto Lac
        L15:
            boolean r7 = r6.zzg     // Catch: java.lang.Throwable -> L12
            if (r7 == 0) goto L1b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            goto L37
        L1b:
            java.util.List r7 = r6.zzb     // Catch: java.lang.Throwable -> L12
            int r8 = r7.size()     // Catch: java.lang.Throwable -> L12
            if (r2 != r8) goto L61
            com.google.android.gms.internal.amapi.zzbqq r0 = r6.zzc(r10)     // Catch: java.lang.Throwable -> L12
            r9.zzt = r0     // Catch: java.lang.Throwable -> L12
            boolean r0 = r9.zzn()     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L31
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L31:
            com.google.android.gms.internal.amapi.zzbqg r1 = new com.google.android.gms.internal.amapi.zzbqg     // Catch: java.lang.Throwable -> L12
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
        L37:
            if (r1 == 0) goto L44
            java.util.concurrent.Executor r9 = r9.zzh
            com.google.android.gms.internal.amapi.zzbco r9 = (com.google.android.gms.internal.amapi.zzbco) r9
            r9.zzc(r1)
            r9.zzb()
            return
        L44:
            if (r4 != 0) goto L50
            com.google.android.gms.internal.amapi.zzbhy r0 = r10.zza
            com.google.android.gms.internal.amapi.zzbqy r1 = new com.google.android.gms.internal.amapi.zzbqy
            r1.<init>(r9, r10)
            r0.zzl(r1)
        L50:
            com.google.android.gms.internal.amapi.zzbhy r0 = r10.zza
            com.google.android.gms.internal.amapi.zzbqq r1 = r9.zzt
            com.google.android.gms.internal.amapi.zzbqz r1 = r1.zzf
            if (r1 != r10) goto L5b
            com.google.android.gms.internal.amapi.zzbcf r9 = r9.zzD
            goto L5d
        L5b:
            com.google.android.gms.internal.amapi.zzbcf r9 = com.google.android.gms.internal.amapi.zzbrb.zza
        L5d:
            r0.zzb(r9)
            return
        L61:
            boolean r6 = r10.zzb     // Catch: java.lang.Throwable -> L12
            if (r6 == 0) goto L67
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L67:
            int r6 = r2 + 128
            int r8 = r7.size()     // Catch: java.lang.Throwable -> L12
            int r6 = java.lang.Math.min(r6, r8)     // Catch: java.lang.Throwable -> L12
            if (r3 != 0) goto L7d
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L12
            java.util.List r2 = r7.subList(r2, r6)     // Catch: java.lang.Throwable -> L12
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L12
            goto L87
        L7d:
            r3.clear()     // Catch: java.lang.Throwable -> L12
            java.util.List r2 = r7.subList(r2, r6)     // Catch: java.lang.Throwable -> L12
            r3.addAll(r2)     // Catch: java.lang.Throwable -> L12
        L87:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            int r2 = r3.size()
            r5 = r0
        L8d:
            if (r5 >= r2) goto La9
            java.lang.Object r7 = r3.get(r5)
            com.google.android.gms.internal.amapi.zzbqi r7 = (com.google.android.gms.internal.amapi.zzbqi) r7
            r7.zza(r10)
            boolean r7 = r7 instanceof com.google.android.gms.internal.amapi.zzbqp
            r4 = r4 | r7
            com.google.android.gms.internal.amapi.zzbqq r7 = r9.zzt
            com.google.android.gms.internal.amapi.zzbqz r8 = r7.zzf
            if (r8 == 0) goto La3
            if (r8 != r10) goto La9
        La3:
            boolean r7 = r7.zzg
            int r5 = r5 + 1
            if (r7 == 0) goto L8d
        La9:
            r2 = r6
            goto L5
        Lac:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.amapi.zzbrb.zzah(com.google.android.gms.internal.amapi.zzbqz):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzai() {
        Future future;
        synchronized (this.zzn) {
            try {
                zzbql zzbqlVar = this.zzB;
                future = null;
                if (zzbqlVar != null) {
                    Future futureZza = zzbqlVar.zza();
                    this.zzB = null;
                    future = futureZza;
                }
                this.zzt = this.zzt.zzb();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaj(zzbcf zzbcfVar, zzbhz zzbhzVar, zzazu zzazuVar) {
        this.zzx = new zzbqo(zzbcfVar, zzbhzVar, zzazuVar);
        if (this.zzw.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            zzbco zzbcoVar = (zzbco) this.zzh;
            zzbcoVar.zzc(new zzbqh(this, zzbcfVar, zzbhzVar, zzazuVar));
            zzbcoVar.zzb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzak(zzbqq zzbqqVar) {
        return zzbqqVar.zzf == null && zzbqqVar.zze < this.zzl.zza && !zzbqqVar.zzh;
    }

    public static long zzv(long j2) {
        return (long) (j2 * (zzc ? (zzb.nextDouble() * 0.4d) + 0.8d : zzb.nextDouble()));
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zza(zzbli zzbliVar) {
        zzbqq zzbqqVar;
        synchronized (this.zzn) {
            zzbliVar.zzb("closed", this.zzs);
            zzbqqVar = this.zzt;
        }
        zzbqz zzbqzVar = zzbqqVar.zzf;
        if (zzbqzVar != null) {
            zzbli zzbliVar2 = new zzbli();
            zzbqzVar.zza.zza(zzbliVar2);
            zzbliVar.zzb("committed", zzbliVar2);
            return;
        }
        zzbli zzbliVar3 = new zzbli();
        for (zzbqz zzbqzVar2 : zzbqqVar.zzc) {
            zzbli zzbliVar4 = new zzbli();
            zzbqzVar2.zza.zza(zzbliVar4);
            zzbliVar3.zza(zzbliVar4);
        }
        zzbliVar.zzb("open", zzbliVar3);
    }

    public final void zzaa(Object obj) {
        zzbqq zzbqqVar = this.zzt;
        if (zzbqqVar.zza) {
            zzbqqVar.zzf.zza.zzm(this.zzd.zzc(obj));
        } else {
            zzag(new zzbqe(this, obj));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzb(zzbcf zzbcfVar) {
        zzbqz zzbqzVar;
        zzbqz zzbqzVar2 = new zzbqz(0);
        zzbqzVar2.zza = new zzbol();
        Runnable runnableZzaf = zzaf(zzbqzVar2);
        if (runnableZzaf != null) {
            synchronized (this.zzn) {
                this.zzt = this.zzt.zzc(zzbqzVar2);
            }
            runnableZzaf.run();
            zzaj(zzbcfVar, zzbhz.PROCESSED, new zzazu());
            return;
        }
        synchronized (this.zzn) {
            try {
                if (this.zzt.zzc.contains(this.zzt.zzf)) {
                    zzbqzVar = this.zzt.zzf;
                } else {
                    this.zzD = zzbcfVar;
                    zzbqzVar = null;
                }
                zzbqq zzbqqVar = this.zzt;
                this.zzt = new zzbqq(zzbqqVar.zzb, zzbqqVar.zzc, zzbqqVar.zzd, zzbqqVar.zzf, true, zzbqqVar.zza, zzbqqVar.zzh, zzbqqVar.zze);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zzbqzVar != null) {
            zzbqzVar.zza.zzb(zzbcfVar);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzc() {
        zzbqq zzbqqVar = this.zzt;
        if (zzbqqVar.zza) {
            zzbqqVar.zzf.zza.zzc();
        } else {
            zzag(new zzbpy(this));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzd() {
        zzag(new zzbpz(this));
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zze() {
        zzag(new zzbqc(this));
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzf(int i9) {
        zzbqq zzbqqVar = this.zzt;
        if (zzbqqVar.zza) {
            zzbqqVar.zzf.zza.zzf(i9);
        } else {
            zzag(new zzbqd(this, i9));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzg(zzawe zzaweVar) {
        zzag(new zzbpv(this, zzaweVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzh(zzawz zzawzVar) {
        zzag(new zzbpw(this, zzawzVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzi(zzaxc zzaxcVar) {
        zzag(new zzbpx(this, zzaxcVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzj(int i9) {
        zzag(new zzbqa(this, i9));
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzk(int i9) {
        zzag(new zzbqb(this, i9));
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzl(zzbia zzbiaVar) {
        zzbql zzbqlVar;
        zzbra zzbraVar;
        this.zzz = zzbiaVar;
        zzbcf zzbcfVarZzo = zzo();
        if (zzbcfVarZzo != null) {
            zzb(zzbcfVarZzo);
            return;
        }
        synchronized (this.zzn) {
            this.zzt.zzb.add(new zzbqp(this));
        }
        zzbqz zzbqzVarZzae = zzae(0, false, false);
        if (zzbqzVarZzae == null) {
            return;
        }
        if (this.zzm) {
            Object obj = this.zzn;
            synchronized (obj) {
                try {
                    this.zzt = this.zzt.zza(zzbqzVarZzae);
                    zzbqlVar = null;
                    if (zzak(this.zzt) && ((zzbraVar = this.zzr) == null || zzbraVar.zza())) {
                        zzbqlVar = new zzbql(obj);
                        this.zzB = zzbqlVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (zzbqlVar != null) {
                zzbqlVar.zzb(this.zzi.schedule(new zzbqn(this, zzbqlVar), this.zzl.zzb, TimeUnit.NANOSECONDS));
            }
        }
        zzah(zzbqzVarZzae);
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzm(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final boolean zzn() {
        Iterator it = this.zzt.zzc.iterator();
        while (it.hasNext()) {
            if (((zzbqz) it.next()).zza.zzn()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public abstract zzbcf zzo();

    public abstract zzbhy zzp(zzazu zzazuVar, zzavw zzavwVar, int i9, boolean z10, boolean z11);

    public abstract void zzq();
}
