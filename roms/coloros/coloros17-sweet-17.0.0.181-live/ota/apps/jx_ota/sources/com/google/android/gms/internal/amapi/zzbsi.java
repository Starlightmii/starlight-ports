package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class zzbsi extends zzbbg implements zzayc {
    private static final Logger zzb = Logger.getLogger(zzbsi.class.getName());
    private static final zzbso zzc = new zzbry(null);
    private final zzayd zzd;
    private final zzbom zze;
    private Executor zzf;
    private final zzaxk zzg;
    private final zzaxk zzh;
    private final List zzi;
    private final zzbbl[] zzj;
    private final long zzk;
    private boolean zzl;
    private boolean zzm;
    private zzbcf zzn;
    private boolean zzo;
    private boolean zzp;
    private final zzbln zzq;
    private final Object zzr;
    private boolean zzs;
    private final Set zzt;
    private final zzawu zzu;
    private final zzaxc zzv;
    private final zzawf zzw;
    private final zzaxt zzx;
    private final zzbhn zzy;
    private final zzawx zzz;

    public zzbsi(zzbsl zzbslVar, zzbln zzblnVar, zzawu zzawuVar) {
        List listUnmodifiableList;
        Object obj = new Object();
        this.zzr = obj;
        this.zzt = new HashSet();
        zzbom zzbomVar = zzbslVar.zzf;
        y.l(zzbomVar, "executorPool");
        this.zze = zzbomVar;
        zzblm zzblmVarZzb = zzbslVar.zza.zzb();
        y.l(zzblmVarZzb, "registryBuilder");
        this.zzg = zzblmVarZzb;
        zzaxk zzaxkVar = zzbslVar.zze;
        y.l(zzaxkVar, "fallbackRegistry");
        this.zzh = zzaxkVar;
        y.l(zzblnVar, "transportServer");
        this.zzq = zzblnVar;
        synchronized (obj) {
            listUnmodifiableList = Collections.unmodifiableList(zzblnVar.zzc());
        }
        this.zzd = zzayd.zzc("Server", String.valueOf(listUnmodifiableList));
        y.l(zzawuVar, "rootContext");
        this.zzu = zzawuVar.zzp();
        this.zzv = zzbslVar.zzg;
        this.zzw = zzbslVar.zzh;
        this.zzi = Collections.unmodifiableList(new ArrayList(zzbslVar.zzb));
        List list = zzbslVar.zzc;
        this.zzj = (zzbbl[]) list.toArray(new zzbbl[list.size()]);
        this.zzk = zzbslVar.zzi;
        zzaxt zzaxtVar = zzbslVar.zzk;
        this.zzx = zzaxtVar;
        this.zzy = new zzbhn(zzbtg.zza);
        zzawx zzawxVar = zzbslVar.zzj;
        y.l(zzawxVar, "ticker");
        this.zzz = zzawxVar;
        zzaxtVar.zze(this);
    }

    public static /* bridge */ /* synthetic */ void zzw(zzbsi zzbsiVar, zzbsp zzbspVar) {
        synchronized (zzbsiVar.zzr) {
            try {
                if (!zzbsiVar.zzt.remove(zzbspVar)) {
                    throw new AssertionError("Transport already removed");
                }
                zzbsiVar.zzx.zzk(zzbsiVar, zzbspVar);
                zzbsiVar.zzz();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzz() {
        Object obj = this.zzr;
        synchronized (obj) {
            try {
                if (this.zzm && this.zzt.isEmpty() && this.zzs) {
                    if (this.zzp) {
                        throw new AssertionError("Server already terminated");
                    }
                    this.zzp = true;
                    this.zzx.zzj(this);
                    Executor executor = this.zzf;
                    if (executor != null) {
                        this.zze.zzb(executor);
                        this.zzf = null;
                    }
                    obj.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.d("logId", this.zzd.zza());
        dVarE.b(this.zzq, "transportServer");
        return dVarE.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzayl
    public final zzayd zzc() {
        return this.zzd;
    }

    public final zzbsi zzl() {
        synchronized (this.zzr) {
            try {
                if (!this.zzm) {
                    this.zzm = true;
                    boolean z10 = this.zzl;
                    if (!z10) {
                        this.zzs = true;
                        zzz();
                    }
                    if (z10) {
                        this.zzq.zzf();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzbcf zzbcfVarZzh = zzbcf.zzj.zzh("Server shutdownNow invoked");
        synchronized (this.zzr) {
            try {
                if (this.zzn == null) {
                    this.zzn = zzbcfVarZzh;
                    ArrayList arrayList = new ArrayList(this.zzt);
                    boolean z11 = this.zzo;
                    if (z11) {
                        int size = arrayList.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            ((zzbsp) arrayList.get(i9)).zzf(zzbcfVarZzh);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public final zzbsi zzm() throws IOException {
        synchronized (this.zzr) {
            y.p("Already started", !this.zzl);
            y.p("Shutting down", !this.zzm);
            this.zzq.zzg(new zzbrz(this, null));
            Executor executor = (Executor) this.zze.zza();
            y.l(executor, "executor");
            this.zzf = executor;
            this.zzl = true;
        }
        return this;
    }
}
