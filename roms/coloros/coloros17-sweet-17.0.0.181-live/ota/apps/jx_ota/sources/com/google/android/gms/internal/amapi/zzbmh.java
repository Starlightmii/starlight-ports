package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.d0;
import com.google.common.base.e0;
import com.google.common.base.y;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
final class zzbmh implements zzayc, zzbth {
    private final String zzA;
    private zzbkm zzB;
    private final zzayd zza;
    private final String zzb;
    private final zzblz zzc;
    private final zzbie zzd;
    private final ScheduledExecutorService zze;
    private final zzaxt zzf;
    private final zzbhn zzg;
    private final zzbad zzh;
    private final zzavp zzi;
    private final boolean zzj;
    private final List zzk;
    private final zzbco zzl;
    private final zzbma zzm;
    private volatile List zzn;
    private final d0 zzo;

    @Nullable
    private zzbcm zzp;

    @Nullable
    private zzbcm zzq;

    @Nullable
    private zzboj zzr;

    @Nullable
    private zzbig zzu;

    @Nullable
    private volatile zzboj zzv;
    private zzbcf zzx;
    private volatile zzavg zzy;
    private final zzbtf zzz;
    private final Collection zzs = new ArrayList();
    private final zzblh zzt = new zzblo(this);
    private volatile zzawj zzw = zzawj.zzb(zzawi.IDLE);

    public zzbmh(zzayo zzayoVar, String str, String str2, zzbkl zzbklVar, zzbie zzbieVar, ScheduledExecutorService scheduledExecutorService, e0 e0Var, zzbco zzbcoVar, zzblz zzblzVar, zzaxt zzaxtVar, zzbhn zzbhnVar, zzbhp zzbhpVar, zzayd zzaydVar, zzavp zzavpVar, List list, String str3, zzbad zzbadVar) {
        List listZzd = zzayoVar.zzd();
        y.l(listZzd, "addressGroups");
        y.f("addressGroups is empty", !listZzd.isEmpty());
        zzL(listZzd, "addressGroups contains null entry");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(listZzd));
        this.zzn = listUnmodifiableList;
        this.zzm = new zzbma(listUnmodifiableList);
        this.zzb = str;
        this.zzd = zzbieVar;
        this.zze = scheduledExecutorService;
        this.zzo = (d0) e0Var.get();
        this.zzl = zzbcoVar;
        this.zzh = zzbadVar;
        this.zzc = zzblzVar;
        this.zzf = zzaxtVar;
        this.zzg = zzbhnVar;
        y.l(zzbhpVar, "channelTracer");
        y.l(zzaydVar, "logId");
        this.zza = zzaydVar;
        y.l(zzavpVar, "channelLogger");
        this.zzi = zzavpVar;
        this.zzk = list;
        this.zzj = ((Boolean) zzayoVar.zzc(zzazb.zzc)).booleanValue();
        this.zzA = str3;
        this.zzz = new zzbtf(zzbadVar);
    }

    public static /* bridge */ /* synthetic */ void zzC(zzbmh zzbmhVar) {
        zzbmhVar.zzl.zzd();
        zzbcm zzbcmVar = zzbmhVar.zzp;
        if (zzbcmVar != null) {
            zzbcmVar.zza();
            zzbmhVar.zzp = null;
            zzbmhVar.zzB = null;
        }
    }

    public static /* bridge */ /* synthetic */ void zzD(zzbmh zzbmhVar, zzawi zzawiVar) {
        zzbmhVar.zzl.zzd();
        zzbmhVar.zzM(zzawj.zzb(zzawiVar));
    }

    public static /* bridge */ /* synthetic */ void zzE(zzbmh zzbmhVar) {
        zzblu zzbluVar = new zzblu(zzbmhVar);
        zzbco zzbcoVar = zzbmhVar.zzl;
        zzbcoVar.zzc(zzbluVar);
        zzbcoVar.zzb();
    }

    public static /* bridge */ /* synthetic */ void zzF(zzbmh zzbmhVar, zzbig zzbigVar, boolean z10) {
        zzblv zzblvVar = new zzblv(zzbmhVar, zzbigVar, z10);
        zzbco zzbcoVar = zzbmhVar.zzl;
        zzbcoVar.zzc(zzblvVar);
        zzbcoVar.zzb();
    }

    public static /* bridge */ /* synthetic */ void zzG(zzbmh zzbmhVar, zzbcf zzbcfVar) {
        zzbco zzbcoVar = zzbmhVar.zzl;
        zzbcoVar.zzd();
        zzbmhVar.zzM(zzawj.zzc(zzbcfVar));
        if (zzbmhVar.zzj) {
            return;
        }
        if (zzbmhVar.zzB == null) {
            zzbmhVar.zzB = new zzbkm();
        }
        long jZza = zzbmhVar.zzB.zza();
        d0 d0Var = zzbmhVar.zzo;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jA = jZza - d0Var.a(timeUnit);
        zzbmhVar.zzi.zzb(2, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", zzN(zzbcfVar), Long.valueOf(jA));
        y.p("previous reconnectTask is not done", zzbmhVar.zzp == null);
        zzbmhVar.zzp = zzbcoVar.zza(new zzblp(zzbmhVar), jA, timeUnit, zzbmhVar.zze);
    }

    public static void zzH(zzbmh zzbmhVar) {
        zzaxn zzaxnVar;
        zzbco zzbcoVar = zzbmhVar.zzl;
        zzbcoVar.zzd();
        y.p("Should have no reconnectTask scheduled", zzbmhVar.zzp == null);
        zzbma zzbmaVar = zzbmhVar.zzm;
        if (zzbmaVar.zzf()) {
            d0 d0Var = zzbmhVar.zzo;
            d0Var.f6023b = 0L;
            d0Var.f6022a = false;
            d0Var.b();
        }
        SocketAddress socketAddressZzb = zzbmaVar.zzb();
        zzbmg zzbmgVar = null;
        if (socketAddressZzb instanceof zzaxn) {
            zzaxn zzaxnVar2 = (zzaxn) socketAddressZzb;
            zzaxnVar = zzaxnVar2;
            socketAddressZzb = zzaxnVar2.zzb();
        } else {
            zzaxnVar = null;
        }
        zzavg zzavgVarZza = zzbmaVar.zza();
        String str = (String) zzavgVarZza.zzc(zzaxd.zza);
        zzbid zzbidVar = new zzbid();
        if (str == null) {
            str = zzbmhVar.zzb;
        }
        zzbidVar.zzb(str);
        zzbidVar.zzc(zzavgVarZza);
        zzbidVar.zze(null);
        y.l(zzbmhVar.zzh, "metricRecorder");
        zzbidVar.zzd(zzaxnVar);
        zzbmf zzbmfVar = new zzbmf();
        zzbmfVar.zza = zzbmhVar.zza;
        zzbly zzblyVar = new zzbly(zzbmhVar.zzd.zza(socketAddressZzb, zzbidVar, zzbmfVar), zzbmhVar.zzg, zzbmgVar);
        zzbmfVar.zza = zzblyVar.zzc();
        zzbmhVar.zzf.zzc(zzblyVar);
        zzbmhVar.zzu = zzblyVar;
        zzbmhVar.zzs.add(zzblyVar);
        zzbcoVar.zzc(zzblyVar.zzf(new zzbme(zzbmhVar, zzblyVar)));
        zzbmhVar.zzi.zzb(2, "Started transport {0}", zzbmfVar.zza);
    }

    private static void zzL(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y.l(it.next(), str);
        }
    }

    private final void zzM(zzawj zzawjVar) {
        this.zzl.zzd();
        if (this.zzw.zza() != zzawjVar.zza()) {
            y.s(this.zzw.zza() != zzawi.SHUTDOWN, "Cannot transition out of SHUTDOWN to %s", zzawjVar.zza());
            if (this.zzj && zzawjVar.zza() == zzawi.TRANSIENT_FAILURE) {
                this.zzw = zzawj.zzb(zzawi.IDLE);
            } else {
                this.zzw = zzawjVar;
            }
            ((zzbnq) this.zzc).zza.zza(zzawjVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzN(zzbcf zzbcfVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(zzbcfVar.zzb());
        if (zzbcfVar.zzj() != null) {
            sb2.append("(");
            sb2.append(zzbcfVar.zzj());
            sb2.append(")");
        }
        if (zzbcfVar.zzk() != null) {
            sb2.append("[");
            sb2.append(zzbcfVar.zzk());
            sb2.append("]");
        }
        return sb2.toString();
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.d("logId", this.zza.zza());
        dVarE.b(this.zzn, "addressGroups");
        return dVarE.toString();
    }

    public final void zzI(zzbcf zzbcfVar) {
        zzblt zzbltVar = new zzblt(this, zzbcfVar);
        zzbco zzbcoVar = this.zzl;
        zzbcoVar.zzc(zzbltVar);
        zzbcoVar.zzb();
    }

    public final void zzJ(List list) {
        y.l(list, "newAddressGroups");
        zzL(list, "newAddressGroups contains null entry");
        y.f("newAddressGroups is empty", !list.isEmpty());
        zzbls zzblsVar = new zzbls(this, Collections.unmodifiableList(new ArrayList(list)));
        zzbco zzbcoVar = this.zzl;
        zzbcoVar.zzc(zzblsVar);
        zzbcoVar.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzayl
    public final zzayd zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzbth
    public final zzbib zzh() {
        zzboj zzbojVar = this.zzv;
        if (zzbojVar != null) {
            return zzbojVar;
        }
        zzbco zzbcoVar = this.zzl;
        zzbcoVar.zzc(new zzblq(this));
        zzbcoVar.zzb();
        return null;
    }
}
