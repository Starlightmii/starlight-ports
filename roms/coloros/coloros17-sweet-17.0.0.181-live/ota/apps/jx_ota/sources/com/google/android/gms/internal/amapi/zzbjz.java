package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.heytap.mcssdk.mode.Message;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class zzbjz implements zzbhy {
    private volatile boolean zzb;
    private zzbia zzc;
    private zzbhy zzd;
    private zzbcf zze;
    private zzbjy zzg;
    private long zzh;
    private long zzi;
    private List zzf = new ArrayList();
    private List zzj = new ArrayList();
    private final String zza = "connecting_and_lb";

    public zzbjz(String str) {
    }

    private final void zzo(Runnable runnable) {
        y.p("May only be called after start", this.zzc != null);
        synchronized (this) {
            try {
                if (this.zzb) {
                    runnable.run();
                } else {
                    this.zzf.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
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
            java.util.List r1 = r3.zzf     // Catch: java.lang.Throwable -> L1d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L1f
            r0 = 0
            r3.zzf = r0     // Catch: java.lang.Throwable -> L1d
            r0 = 1
            r3.zzb = r0     // Catch: java.lang.Throwable -> L1d
            com.google.android.gms.internal.amapi.zzbjy r0 = r3.zzg     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1c
            r0.zzb()
        L1c:
            return
        L1d:
            r0 = move-exception
            goto L3d
        L1f:
            java.util.List r1 = r3.zzf     // Catch: java.lang.Throwable -> L1d
            r3.zzf = r0     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            java.util.Iterator r0 = r1.iterator()
        L28:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L28
        L38:
            r1.clear()
            r0 = r1
            goto L5
        L3d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.amapi.zzbjz.zzp():void");
    }

    private final void zzq(zzbia zzbiaVar) {
        Iterator it = this.zzj.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.zzj = null;
        this.zzd.zzl(zzbiaVar);
    }

    private final void zzv(zzbhy zzbhyVar) {
        zzbhy zzbhyVar2 = this.zzd;
        y.s(zzbhyVar2 == null, "realStream already set to %s", zzbhyVar2);
        this.zzd = zzbhyVar;
        this.zzi = System.nanoTime();
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public void zza(zzbli zzbliVar) {
        synchronized (this) {
            try {
                if (this.zzc == null) {
                    return;
                }
                if (this.zzd != null) {
                    zzbliVar.zzb(this.zza + "_delay", (this.zzi - this.zzh) + "ns");
                    this.zzd.zza(zzbliVar);
                } else {
                    zzbliVar.zzb(this.zza + "_delay", (System.nanoTime() - this.zzh) + "ns");
                    zzbliVar.zza("was_still_waiting");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public void zzb(zzbcf zzbcfVar) {
        boolean z10 = false;
        y.p("May only be called after start", this.zzc != null);
        y.l(zzbcfVar, "reason");
        synchronized (this) {
            try {
                if (this.zzd == null) {
                    zzv(zzbol.zza);
                    this.zze = zzbcfVar;
                } else {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            zzo(new zzbjs(this, zzbcfVar));
            return;
        }
        zzp();
        zzr(zzbcfVar);
        this.zzc.zzd(zzbcfVar, zzbhz.PROCESSED, new zzazu());
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzc() {
        y.p("May only be called after start", this.zzc != null);
        if (this.zzb) {
            this.zzd.zzc();
        } else {
            zzo(new zzbjr(this));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzd() {
        y.p("May only be called after start", this.zzc != null);
        zzo(new zzbjt(this));
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zze() {
        y.p("May only be called before start", this.zzc == null);
        this.zzj.add(new zzbjj(this));
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzf(int i9) {
        y.p("May only be called after start", this.zzc != null);
        if (this.zzb) {
            this.zzd.zzf(i9);
        } else {
            zzo(new zzbji(this, i9));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzg(zzawe zzaweVar) {
        y.p("May only be called before start", this.zzc == null);
        y.l(zzaweVar, "compressor");
        this.zzj.add(new zzbjk(this, zzaweVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzh(zzawz zzawzVar) {
        y.p("May only be called before start", this.zzc == null);
        this.zzj.add(new zzbjo(this, zzawzVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzi(zzaxc zzaxcVar) {
        y.p("May only be called before start", this.zzc == null);
        y.l(zzaxcVar, "decompressorRegistry");
        this.zzj.add(new zzbjl(this, zzaxcVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzj(int i9) {
        y.p("May only be called before start", this.zzc == null);
        this.zzj.add(new zzbjm(this, i9));
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzk(int i9) {
        y.p("May only be called before start", this.zzc == null);
        this.zzj.add(new zzbjn(this, i9));
    }

    @Override // com.google.android.gms.internal.amapi.zzbhy
    public final void zzl(zzbia zzbiaVar) {
        zzbcf zzbcfVar;
        boolean z10;
        y.l(zzbiaVar, "listener");
        y.p("already started", this.zzc == null);
        synchronized (this) {
            try {
                zzbcfVar = this.zze;
                z10 = this.zzb;
                if (!z10) {
                    zzbjy zzbjyVar = new zzbjy(zzbiaVar);
                    this.zzg = zzbjyVar;
                    zzbiaVar = zzbjyVar;
                }
                this.zzc = zzbiaVar;
                this.zzh = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zzbcfVar != null) {
            zzbiaVar.zzd(zzbcfVar, zzbhz.PROCESSED, new zzazu());
        } else if (z10) {
            zzq(zzbiaVar);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final void zzm(InputStream inputStream) {
        y.p("May only be called after start", this.zzc != null);
        y.l(inputStream, Message.MESSAGE);
        if (this.zzb) {
            this.zzd.zzm(inputStream);
        } else {
            zzo(new zzbjq(this, inputStream));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbtc
    public final boolean zzn() {
        if (this.zzb) {
            return this.zzd.zzn();
        }
        return false;
    }

    public void zzr(zzbcf zzbcfVar) {
    }

    public final Runnable zzt(zzbhy zzbhyVar) {
        synchronized (this) {
            try {
                if (this.zzd == null) {
                    y.l(zzbhyVar, "stream");
                    zzv(zzbhyVar);
                    zzbia zzbiaVar = this.zzc;
                    if (zzbiaVar == null) {
                        this.zzf = null;
                        this.zzb = true;
                    }
                    if (zzbiaVar != null) {
                        zzq(zzbiaVar);
                        return new zzbjp(this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return null;
    }
}
