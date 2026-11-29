package com.google.android.gms.internal.amapi;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public class zzawu {
    static final Logger zza = Logger.getLogger(zzawu.class.getName());
    public static final zzawu zzb = new zzawu();
    final zzawm zzc;
    final zzbbc zzd;
    final int zze;

    private zzawu() {
        this.zzc = null;
        this.zzd = null;
        this.zze = 0;
    }

    private static void zzd(int i9) {
        if (i9 == 1000) {
            zza.logp(Level.SEVERE, "io.grpc.Context", "validateGeneration", "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000", (Throwable) new Exception());
        }
    }

    public static zzawq zzn(String str, Object obj) {
        return new zzawq("grpc-kotlin-coroutine-context", obj);
    }

    public static zzawu zzo() {
        zzawu zzawuVarZza = zzawr.zza.zza();
        return zzawuVarZza == null ? zzb : zzawuVarZza;
    }

    public static Object zzr(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException((String) obj2);
    }

    public zzawu zza() {
        zzawu zzawuVarZzb = zzawr.zza.zzb(this);
        return zzawuVarZzb == null ? zzb : zzawuVarZzb;
    }

    public zzawz zzb() {
        zzawm zzawmVar = this.zzc;
        if (zzawmVar == null) {
            return null;
        }
        return zzawmVar.zzb();
    }

    public Throwable zzc() {
        zzawm zzawmVar = this.zzc;
        if (zzawmVar == null) {
            return null;
        }
        return zzawmVar.zzc();
    }

    public void zzg(zzawn zzawnVar, Executor executor) {
        zzr(executor, "executor");
        zzawm zzawmVar = this.zzc;
        if (zzawmVar == null) {
            return;
        }
        zzawmVar.zzs(new zzawp(executor, zzawnVar, this));
    }

    public void zzh(zzawu zzawuVar) {
        zzr(zzawuVar, "toAttach");
        zzawr.zza.zzc(this, zzawuVar);
    }

    public void zzi(zzawn zzawnVar) {
        zzawm zzawmVar = this.zzc;
        if (zzawmVar == null) {
            return;
        }
        zzawmVar.zzt(zzawnVar, this);
    }

    public boolean zzk() {
        zzawm zzawmVar = this.zzc;
        if (zzawmVar == null) {
            return false;
        }
        return zzawmVar.zzk();
    }

    public final zzawm zzl() {
        return new zzawm(this, null);
    }

    public final zzawm zzm(zzawz zzawzVar, ScheduledExecutorService scheduledExecutorService) {
        zzr(scheduledExecutorService, "scheduler");
        zzawz zzawzVarZzb = zzb();
        boolean z10 = true;
        if (zzawzVarZzb != null && zzawzVarZzb.compareTo(zzawzVar) <= 0) {
            z10 = false;
            zzawzVar = zzawzVarZzb;
        }
        zzawm zzawmVar = new zzawm(this, zzawzVar, null);
        if (z10) {
            zzawm.zzf(zzawmVar, zzawzVar, scheduledExecutorService);
        }
        return zzawmVar;
    }

    public final zzawu zzp() {
        return new zzawu(this.zzd, this.zze + 1);
    }

    public final zzawu zzq(zzawq zzawqVar, Object obj) {
        zzbbc zzbbcVar = this.zzd;
        return new zzawu(this, zzbbcVar == null ? new zzbbb(zzawqVar, obj) : zzbbcVar.zzb(zzawqVar, obj, zzawqVar.hashCode(), 0));
    }

    private zzawu(zzawu zzawuVar, zzbbc zzbbcVar) {
        this.zzc = zzawuVar instanceof zzawm ? (zzawm) zzawuVar : zzawuVar.zzc;
        this.zzd = zzbbcVar;
        int i9 = zzawuVar.zze + 1;
        this.zze = i9;
        zzd(i9);
    }

    private zzawu(zzbbc zzbbcVar, int i9) {
        this.zzc = null;
        this.zzd = zzbbcVar;
        this.zze = i9;
        zzd(i9);
    }
}
