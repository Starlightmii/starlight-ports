package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.d0;
import com.google.common.base.e0;
import com.google.common.base.y;
import dc.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
final class zzbnv extends zzazj implements zzayc {
    static final Logger zza = Logger.getLogger(zzbnv.class.getName());
    static final zzbcf zzb;
    static final zzbcf zzc;
    private static final zzboh zzf;
    private static final zzaxx zzg;
    private static final zzays zzh;
    private static final zzavr zzi;
    private final zzavn zzA;
    private final List zzB;
    private zzbaq zzC;
    private boolean zzD;

    @Nullable
    private zzbnd zzE;
    private boolean zzF;
    private final Set zzG;

    @Nullable
    private Collection zzH;
    private final Object zzI;
    private final zzbjh zzJ;
    private final zzbnt zzK;
    private final AtomicBoolean zzL;
    private boolean zzM;
    private volatile boolean zzN;
    private final CountDownLatch zzO;
    private final zzbhm zzP;
    private final zzbhn zzQ;
    private final zzbhp zzR;
    private final zzavp zzS;
    private final zzaxt zzT;
    private final zzbno zzU;
    private zzboh zzV;

    @Nullable
    private final zzboh zzW;
    private boolean zzX;
    private final boolean zzY;
    private final zzbqk zzZ;
    private final long zzaa;
    private final long zzab;
    private final boolean zzac;
    private final zzboi zzad;
    private final zzbmv zzae;
    private final zzbpr zzaf;
    private final zzbad zzag;
    private int zzah;
    private final zzbkl zzai;
    final zzbco zzd;
    final zzblh zze;
    private final zzayd zzj;
    private final String zzk;
    private final zzbtl zzl;
    private final zzbar zzm;
    private final zzbai zzn;
    private final zzazd zzo;
    private final zzbie zzp;
    private final zzbnp zzq;
    private final Executor zzr;
    private final zzbom zzs;
    private final zzbmz zzt;
    private final zzbmz zzu;
    private final zzbtg zzv;
    private final zzaxc zzw;
    private final e0 zzx;
    private final long zzy;
    private final zzbii zzz;

    static {
        zzbcf zzbcfVar = zzbcf.zzj;
        zzbcfVar.zzh("Channel shutdownNow invoked");
        zzb = zzbcfVar.zzh("Channel shutdown invoked");
        zzc = zzbcfVar.zzh("Subchannel shutdown invoked");
        zzf = new zzboh(null, new HashMap(), new HashMap(), null, null, null);
        zzg = new zzbmn();
        zzh = new zzbmr();
        zzi = new zzbmt();
    }

    public zzbnv(zzbob zzbobVar, zzbie zzbieVar, zzbtl zzbtlVar, zzbar zzbarVar, zzbkl zzbklVar, zzbom zzbomVar, e0 e0Var, List list, zzbtg zzbtgVar) {
        zzbnu zzbnuVar;
        zzbco zzbcoVar = new zzbco(new zzbms(this));
        this.zzd = zzbcoVar;
        this.zzz = new zzbii();
        this.zzG = new HashSet(16, 0.75f);
        this.zzI = new Object();
        zzbnu zzbnuVar2 = null;
        this.zzK = new zzbnt(this, zzbnuVar2);
        this.zzL = new AtomicBoolean(false);
        this.zzO = new CountDownLatch(1);
        this.zzah = 1;
        this.zzV = zzf;
        this.zzX = false;
        this.zzZ = new zzbqk();
        int i9 = zzawz.zza;
        this.zzad = new zzbmy(this, zzbnuVar2);
        this.zze = new zzbna(this, zzbnuVar2);
        this.zzae = new zzbmv(this, null);
        String str = zzbobVar.zzh;
        y.l(str, "target");
        this.zzk = str;
        zzayd zzaydVarZzc = zzayd.zzc("Channel", str);
        this.zzj = zzaydVarZzc;
        y.l(zzbtgVar, "timeProvider");
        this.zzv = zzbtgVar;
        zzbom zzbomVar2 = zzbobVar.zzd;
        y.l(zzbomVar2, "executorPool");
        this.zzs = zzbomVar2;
        Executor executor = (Executor) zzbomVar2.zza();
        y.l(executor, "executor");
        this.zzr = executor;
        zzbom zzbomVar3 = zzbobVar.zze;
        y.l(zzbomVar3, "offloadExecutorPool");
        zzbmz zzbmzVar = new zzbmz(zzbomVar3);
        this.zzu = zzbmzVar;
        zzbhl zzbhlVar = new zzbhl(zzbieVar, null, zzbmzVar);
        this.zzp = zzbhlVar;
        zzbnp zzbnpVar = new zzbnp(zzbhlVar.zzb(), zzbnuVar2);
        this.zzq = zzbnpVar;
        zzbhp zzbhpVar = new zzbhp(zzaydVarZzc, 0, zzbtgVar.zza(), a.u("Channel for '", str, "'"));
        this.zzR = zzbhpVar;
        zzbho zzbhoVar = new zzbho(zzbhpVar, zzbtgVar);
        this.zzS = zzbhoVar;
        zzbbe zzbbeVar = zzblf.zzi;
        boolean z10 = zzbobVar.zzn;
        this.zzac = z10;
        zzbhh zzbhhVar = new zzbhh(zzazg.zzb(), zzbobVar.zzj);
        this.zzo = zzbhhVar;
        y.l(zzbtlVar, "targetUri");
        this.zzl = zzbtlVar;
        y.l(zzbarVar, "nameResolverProvider");
        this.zzm = zzbarVar;
        zzbrh zzbrhVar = new zzbrh(z10, 5, 5, zzbhhVar);
        zzbok zzbokVar = new zzbok(zzbobVar.zzq, zzbab.zzc());
        this.zzag = zzbokVar;
        zzbag zzbagVarZzb = zzbai.zzb();
        zzbagVarZzb.zze(443);
        zzbagVarZzb.zzi(zzbbeVar);
        zzbagVarZzb.zzl(zzbcoVar);
        zzbagVarZzb.zzj(zzbnpVar);
        zzbagVarZzb.zzk(zzbrhVar);
        zzbagVarZzb.zzd(zzbhoVar);
        zzbagVarZzb.zzh(zzbmzVar);
        zzbagVarZzb.zzf(zzbokVar);
        zzbagVarZzb.zzg(zzbobVar.zzf);
        IdentityHashMap identityHashMap = zzbobVar.zzi;
        if (identityHashMap != null) {
            for (Map.Entry entry : identityHashMap.entrySet()) {
                zzbagVarZzb.zzc((zzbah) entry.getKey(), entry.getValue());
            }
        }
        zzbai zzbaiVarZzm = zzbagVarZzb.zzm();
        this.zzn = zzbaiVarZzm;
        this.zzC = zzp(zzbtlVar, null, zzbarVar, zzbaiVarZzm);
        y.l(zzbomVar, "balancerRpcExecutorPool");
        this.zzt = new zzbmz(zzbomVar);
        zzbjh zzbjhVar = new zzbjh(this.zzr, this.zzd);
        this.zzJ = zzbjhVar;
        zzbjhVar.zzf(this.zzad);
        this.zzai = zzbklVar;
        Map map = zzbobVar.zzp;
        if (map != null) {
            zzbaj zzbajVarZza = zzbrhVar.zza(map);
            y.s(zzbajVarZza.zzc() == null, "Default config is invalid: %s", zzbajVarZza.zzc());
            zzboh zzbohVar = (zzboh) zzbajVarZza.zzd();
            this.zzW = zzbohVar;
            this.zzae.zza = zzbohVar.zzc();
            zzbnuVar = null;
        } else {
            zzbnuVar = null;
            this.zzW = null;
        }
        this.zzY = true;
        zzbno zzbnoVar = new zzbno(this, this.zzC.zza(), zzbnuVar);
        this.zzU = zzbnoVar;
        this.zzA = zzavv.zza(zzbnoVar, list);
        this.zzB = new ArrayList(zzbobVar.zzg);
        y.l(e0Var, "stopwatchSupplier");
        this.zzx = e0Var;
        long j2 = zzbobVar.zzm;
        if (j2 == -1) {
            this.zzy = -1L;
        } else {
            y.h(j2 >= zzbob.zzb, "invalid idleTimeoutMillis %s", j2);
            this.zzy = zzbobVar.zzm;
        }
        this.zzaf = new zzbpr(new zzbnb(this, null), this.zzd, this.zzp.zzb(), new d0());
        zzaxc zzaxcVar = zzbobVar.zzk;
        y.l(zzaxcVar, "decompressorRegistry");
        this.zzw = zzaxcVar;
        y.l(zzbobVar.zzl, "compressorRegistry");
        this.zzab = 16777216L;
        this.zzaa = 1048576L;
        zzbmp zzbmpVar = new zzbmp(this, zzbtgVar);
        this.zzP = zzbmpVar;
        this.zzQ = zzbmpVar.zza();
        zzaxt zzaxtVar = zzbobVar.zzo;
        zzaxtVar.getClass();
        this.zzT = zzaxtVar;
        zzaxtVar.zzd(this);
    }

    public static /* bridge */ /* synthetic */ Executor zzN(zzbnv zzbnvVar, zzavm zzavmVar) {
        Executor executorZzn = zzavmVar.zzn();
        return executorZzn == null ? zzbnvVar.zzr : executorZzn;
    }

    public static /* bridge */ /* synthetic */ void zzU(zzbnv zzbnvVar) {
        zzbnvVar.zzam(true);
        zzbjh zzbjhVar = zzbnvVar.zzJ;
        zzbjhVar.zzl(null);
        zzbnvVar.zzS.zza(2, "Entering IDLE state");
        zzbnvVar.zzz.zza(zzawi.IDLE);
        if (zzbnvVar.zze.zzd(zzbnvVar.zzI, zzbjhVar)) {
            zzbnvVar.zzaa();
        }
    }

    public static /* bridge */ /* synthetic */ void zzV(zzbnv zzbnvVar) {
        if (!zzbnvVar.zzN && zzbnvVar.zzL.get() && zzbnvVar.zzG.isEmpty()) {
            zzbnvVar.zzS.zza(2, "Terminated");
            zzbnvVar.zzT.zzi(zzbnvVar);
            zzbnvVar.zzs.zzb(zzbnvVar.zzr);
            zzbnvVar.zzt.zzb();
            zzbnvVar.zzu.zzb();
            zzbnvVar.zzp.close();
            zzbnvVar.zzN = true;
            zzbnvVar.zzO.countDown();
        }
    }

    public static /* bridge */ /* synthetic */ void zzW(zzbnv zzbnvVar) {
        zzbnvVar.zzd.zzd();
        if (zzbnvVar.zzD) {
            zzbnvVar.zzC.zzb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzal() {
        long j2 = this.zzy;
        if (j2 == -1) {
            return;
        }
        this.zzaf.zzi(j2, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzam(boolean z10) {
        this.zzd.zzd();
        if (z10) {
            y.p("nameResolver is not started", this.zzD);
            y.p("lbHelper is null", this.zzE != null);
        }
        zzbaq zzbaqVar = this.zzC;
        if (zzbaqVar != null) {
            zzbaqVar.zzc();
            this.zzD = false;
            if (z10) {
                this.zzC = zzp(this.zzl, null, this.zzm, this.zzn);
            } else {
                this.zzC = null;
            }
        }
        zzbnd zzbndVar = this.zzE;
        if (zzbndVar != null) {
            zzbndVar.zza.zzd();
            this.zzE = null;
        }
    }

    public static zzbaq zzp(zzbtl zzbtlVar, @Nullable String str, zzbar zzbarVar, zzbai zzbaiVar) {
        zzbaq zzbaqVarZza = zzbtlVar.zza(zzbarVar, zzbaiVar);
        if (zzbaqVarZza != null) {
            return new zzbrg(zzbaqVarZza, new zzbhj(new zzbkl(), zzbaiVar.zzh(), zzbaiVar.zze()), zzbaiVar.zze());
        }
        throw new IllegalArgumentException("cannot create a NameResolver for ".concat(String.valueOf(zzbtlVar)));
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.d("logId", this.zzj.zza());
        dVarE.b(this.zzk, "target");
        return dVarE.toString();
    }

    public final zzbnv zzB() {
        this.zzS.zza(1, "shutdown() called");
        if (!this.zzL.compareAndSet(false, true)) {
            return this;
        }
        zzbco zzbcoVar = this.zzd;
        zzbcoVar.zzc(new zzbmq(this));
        zzbcoVar.zzb();
        zzbno zzbnoVar = this.zzU;
        zzbco zzbcoVar2 = zzbnoVar.zza.zzd;
        zzbcoVar2.zzc(new zzbnh(zzbnoVar));
        zzbcoVar2.zzb();
        zzbcoVar.zzc(new zzbmo(this));
        zzbcoVar.zzb();
        return this;
    }

    @Override // com.google.android.gms.internal.amapi.zzavn
    public final zzavr zza(zzazz zzazzVar, zzavm zzavmVar) {
        return this.zzA.zza(zzazzVar, zzavmVar);
    }

    public final void zzaa() {
        this.zzd.zzd();
        if (this.zzL.get() || this.zzF) {
            return;
        }
        if (this.zze.zze()) {
            this.zzaf.zzh(false);
        } else {
            zzal();
        }
        if (this.zzE == null) {
            this.zzS.zza(2, "Exiting idle mode");
            zzbnd zzbndVar = new zzbnd(this, null);
            zzbndVar.zza = new zzbhg((zzbhh) this.zzo, zzbndVar);
            this.zzE = zzbndVar;
            this.zzz.zza(zzawi.CONNECTING);
            this.zzC.zzd(new zzbnf(this, zzbndVar, this.zzC));
            this.zzD = true;
        }
    }

    public final void zzab(Throwable th) {
        if (this.zzF) {
            return;
        }
        this.zzF = true;
        try {
            this.zzaf.zzh(true);
            zzam(false);
        } finally {
            this.zzJ.zzl(new zzayq(zzayt.zza(zzbcf.zzi.zzh("Panic! This is a bug!").zzg(th))));
            this.zzU.zzg(null);
            this.zzS.zza(4, "PANIC! Entering TRANSIENT_FAILURE");
            this.zzz.zza(zzawi.TRANSIENT_FAILURE);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzavn
    public final String zzb() {
        return this.zzA.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzayl
    public final zzayd zzc() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.amapi.zzazj
    public final /* bridge */ /* synthetic */ zzazj zzd() {
        zzB();
        return this;
    }
}
