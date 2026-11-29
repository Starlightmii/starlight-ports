package com.google.android.gms.internal.amapi;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzaki implements zzaks, zzalo {
    private static final String zza = new String();
    private final Level zzb;
    private final long zzc;
    private zzakh zzd;
    private zzakm zze;
    private zzalb zzf;
    private zzams zzg;
    private Object[] zzh;

    public zzaki(Level level, boolean z10) {
        long jZzb = zzamq.zzb();
        this.zzd = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = null;
        this.zzh = null;
        zzaog.zza(level, "level");
        this.zzb = level;
        this.zzc = jZzb;
    }

    public abstract zzaoc zza();

    public boolean zzb(zzakn zzaknVar) {
        zzakh zzakhVar = this.zzd;
        if (zzakhVar != null) {
            if (zzaknVar != null) {
                zzalb zzalbVarZzc = zzalb.zzc(zzalb.zzc(zzajw.zza(zzakhVar, zzaknVar, this.zzc), zzajt.zza(this.zzd, zzaknVar)), zzale.zza(this.zzd, zzaknVar));
                this.zzf = zzalbVarZzc;
                if (zzalbVarZzc == zzalb.zzc) {
                    return false;
                }
            }
            zzakh zzakhVar2 = this.zzd;
            zzakv zzakvVar = zzakg.zzi;
            zzalg zzalgVar = (zzalg) zzakhVar2.zzc(zzakvVar);
            if (zzalgVar != null) {
                zzakh zzakhVar3 = this.zzd;
                if (zzakhVar3 != null) {
                    zzakhVar3.zzf(zzakvVar);
                }
                zzalu zzaluVarZzi = zzi();
                zzakv zzakvVar2 = zzakg.zza;
                zzm(zzakvVar2, new zzakq((Throwable) zzaluVarZzi.zzc(zzakvVar2), zzalgVar, zzaof.zzb(zzaki.class, zzalgVar.zza(), 1)));
            }
        }
        return true;
    }

    public abstract zzajr zzc();

    public abstract zzaks zzd();

    @Override // com.google.android.gms.internal.amapi.zzalo
    public final long zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzalo
    public final zzakm zzf() {
        zzakm zzakmVar = this.zze;
        if (zzakmVar != null) {
            return zzakmVar;
        }
        throw new IllegalStateException("cannot request log site information prior to postProcess()");
    }

    @Override // com.google.android.gms.internal.amapi.zzaks
    public final zzaks zzg(Throwable th) {
        zzakv zzakvVar = zzakg.zza;
        zzaog.zza(zzakvVar, "metadata key");
        zzm(zzakvVar, th);
        return zzd();
    }

    @Override // com.google.android.gms.internal.amapi.zzaks
    public final zzaks zzh(String str, String str2, int i9, String str3) {
        zzakm zzakmVar = zzakm.zza;
        zzakk zzakkVar = new zzakk("com/google/frameworks/client/data/android/binder/IoGrpcInterop$ServerLifecycle", "get", 76, "IoGrpcInterop.java", null);
        if (this.zze == null) {
            this.zze = zzakkVar;
        }
        return zzd();
    }

    @Override // com.google.android.gms.internal.amapi.zzalo
    public final zzalu zzi() {
        zzakh zzakhVar = this.zzd;
        return zzakhVar != null ? zzakhVar : zzalu.zzg();
    }

    @Override // com.google.android.gms.internal.amapi.zzalo
    public final zzams zzj() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.amapi.zzalo
    public final Object zzk() {
        zzaog.zzd(this.zzg == null, "cannot get literal argument if a template context exists");
        Object[] objArr = this.zzh;
        if (objArr != null) {
            return objArr[0];
        }
        throw new IllegalStateException("cannot get literal argument before calling log()");
    }

    @Override // com.google.android.gms.internal.amapi.zzalo
    public final Level zzl() {
        return this.zzb;
    }

    public final void zzm(zzakv zzakvVar, Object obj) {
        if (this.zzd == null) {
            this.zzd = new zzakh();
        }
        this.zzd.zze(zzakvVar, obj);
    }

    @Override // com.google.android.gms.internal.amapi.zzaks
    public final void zzn(String str, Object obj) {
        zzakh zzakhVar;
        if (this.zze == null) {
            this.zze = zzamq.zzg().zza(zzaki.class, 1);
        }
        zzakn zzaknVarZzb = this.zze;
        if (zzaknVarZzb != zzakm.zza) {
            zzakh zzakhVar2 = this.zzd;
            if (zzakhVar2 != null && zzakhVar2.zza() > 0) {
                zzaog.zza(zzaknVarZzb, "logSiteKey");
                int iZza = zzakhVar2.zza();
                for (int i9 = 0; i9 < iZza; i9++) {
                    if (zzakg.zzf.equals(zzakhVar2.zzb(i9))) {
                        Object objZzd = zzakhVar2.zzd(i9);
                        zzaknVarZzb = objZzd instanceof zzakt ? ((zzakt) objZzd).zzb() : zzalf.zza(zzaknVarZzb, objZzd);
                    }
                }
            }
        } else {
            zzaknVarZzb = null;
        }
        boolean zZzb = zzb(zzaknVarZzb);
        zzalb zzalbVar = this.zzf;
        if (zzalbVar != null) {
            int iZza2 = zzakz.zza(zzalbVar, zzaknVarZzb, this.zzd);
            if (zZzb && iZza2 > 0 && (zzakhVar = this.zzd) != null) {
                zzakhVar.zze(zzakg.zze, Integer.valueOf(iZza2));
            }
            zZzb &= iZza2 >= 0;
        }
        if (zZzb) {
            this.zzh = new Object[]{obj};
            if (zza != "Unable to start server %s") {
                this.zzg = new zzams(zza(), "Unable to start server %s");
            }
            zzant zzantVarZzk = zzamq.zzk();
            if (!zzantVarZzk.zze()) {
                zzalu zzaluVarZzi = zzi();
                zzakv zzakvVar = zzakg.zzh;
                zzant zzantVar = (zzant) zzaluVarZzi.zzc(zzakvVar);
                if (zzantVar != null) {
                    zzantVarZzk = zzantVarZzk.zzb(zzantVar);
                }
                zzm(zzakvVar, zzantVarZzk);
            }
            zzc().zzd(this);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzalo
    public final boolean zzo() {
        zzakh zzakhVar = this.zzd;
        return zzakhVar != null && Boolean.TRUE.equals(zzakhVar.zzc(zzakg.zzg));
    }

    @Override // com.google.android.gms.internal.amapi.zzalo
    public final Object[] zzp() {
        zzaog.zzd(this.zzg != null, "cannot get arguments unless a template context exists");
        Object[] objArr = this.zzh;
        if (objArr != null) {
            return objArr;
        }
        throw new IllegalStateException("cannot get arguments before calling log()");
    }
}
