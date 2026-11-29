package com.google.android.gms.internal.amapi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbjh implements zzboj {
    private final Executor zzc;
    private final zzbco zzd;
    private Runnable zze;
    private Runnable zzf;
    private Runnable zzg;
    private zzboi zzh;
    private final zzayd zza = zzayd.zzb(zzbjh.class, null);
    private final Object zzb = new Object();

    @Nonnull
    private Collection zzi = new LinkedHashSet();
    private volatile zzbjf zzj = new zzbjf();

    public zzbjh(Executor executor, zzbco zzbcoVar) {
        this.zzc = executor;
        this.zzd = zzbcoVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzayl
    public final zzayd zzc() {
        return this.zza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.google.android.gms.internal.amapi.zzbhy] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.google.android.gms.internal.amapi.zzbkn] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.android.gms.internal.amapi.zzbhy] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.google.android.gms.internal.amapi.zzbje, java.lang.Object] */
    @Override // com.google.android.gms.internal.amapi.zzbib
    public final zzbhy zze(zzazz zzazzVar, zzazu zzazuVar, zzavm zzavmVar, zzavz[] zzavzVarArr) {
        ?? zzbknVar;
        zzayt zzaytVarZza;
        zzbjf zzbjfVar;
        int size;
        try {
            zzbpj zzbpjVar = new zzbpj(zzazzVar, zzazuVar, zzavmVar, new zzbon(zzavzVarArr));
            zzbjf zzbjfVar2 = this.zzj;
            while (true) {
                zzbcf zzbcfVar = zzbjfVar2.zzb;
                if (zzbcfVar == null) {
                    zzayy zzayyVar = zzbjfVar2.zza;
                    zzbjg zzbjgVar = null;
                    if (zzayyVar != null) {
                        zzaytVarZza = zzayyVar.zza(zzbpjVar);
                        zzavm zzavmVarZza = zzbpjVar.zza();
                        zzbib zzbibVarZzb = zzblf.zzb(zzaytVarZza, zzavmVarZza.zzo());
                        if (zzbibVarZzb != null) {
                            zzbknVar = zzbibVarZzb.zze(zzbpjVar.zzc(), zzbpjVar.zzb(), zzavmVarZza, zzavzVarArr);
                            break;
                        }
                    } else {
                        zzaytVarZza = null;
                    }
                    Object obj = this.zzb;
                    synchronized (obj) {
                        try {
                            zzbjfVar = this.zzj;
                            if (zzbjfVar2 == zzbjfVar) {
                                zzbknVar = new zzbje(this, zzbpjVar, zzavzVarArr, zzbjgVar);
                                if (zzbpjVar.zza().zzo() && zzaytVarZza != null && zzaytVarZza.zzg()) {
                                    ((zzbje) zzbknVar).zze = zzaytVarZza.zzf();
                                }
                                this.zzi.add(zzbknVar);
                                synchronized (obj) {
                                    size = this.zzi.size();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (size == 1) {
                        this.zzd.zzc(this.zze);
                    }
                    for (zzavz zzavzVar : zzavzVarArr) {
                    }
                    break;
                }
                zzbknVar = new zzbkn(zzbcfVar, zzbhz.PROCESSED, zzavzVarArr);
                break;
                zzbjfVar2 = zzbjfVar;
            }
            this.zzd.zzb();
            return zzbknVar;
        } catch (Throwable th2) {
            this.zzd.zzb();
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzboj
    public final Runnable zzf(zzboi zzboiVar) {
        this.zzh = zzboiVar;
        this.zze = new zzbja(this, zzboiVar);
        this.zzf = new zzbjb(this, zzboiVar);
        this.zzg = new zzbjc(this, zzboiVar);
        return null;
    }

    public final void zzl(@Nullable zzayy zzayyVar) {
        Runnable runnable;
        synchronized (this.zzb) {
            this.zzj = this.zzj.zza(zzayyVar);
            if (zzayyVar != null && zzm()) {
                ArrayList arrayList = new ArrayList(this.zzi);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    zzbje zzbjeVar = (zzbje) arrayList.get(i9);
                    zzayt zzaytVarZza = zzayyVar.zza(zzbjeVar.zzb);
                    zzavm zzavmVarZza = zzbjeVar.zzb.zza();
                    if (zzavmVarZza.zzo() && zzaytVarZza.zzg()) {
                        zzbjeVar.zze = zzaytVarZza.zzf();
                    }
                    zzbib zzbibVarZzb = zzblf.zzb(zzaytVarZza, zzavmVarZza.zzo());
                    if (zzbibVarZzb != null) {
                        Executor executorZzn = this.zzc;
                        if (zzavmVarZza.zzn() != null) {
                            executorZzn = zzavmVarZza.zzn();
                        }
                        Runnable runnableZzp = zzbje.zzp(zzbjeVar, zzbibVarZzb, null);
                        if (runnableZzp != null) {
                            executorZzn.execute(runnableZzp);
                        }
                        arrayList2.add(zzbjeVar);
                    }
                }
                synchronized (this.zzb) {
                    try {
                        if (zzm()) {
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                this.zzi.remove((zzbje) it.next());
                            }
                            if (this.zzi.isEmpty()) {
                                this.zzi = new LinkedHashSet();
                            }
                            if (!zzm()) {
                                zzbco zzbcoVar = this.zzd;
                                zzbcoVar.zzc(this.zzf);
                                if (this.zzj.zzb != null && (runnable = this.zzg) != null) {
                                    zzbcoVar.zzc(runnable);
                                    this.zzg = null;
                                }
                            }
                            this.zzd.zzb();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final boolean zzm() {
        boolean z10;
        synchronized (this.zzb) {
            z10 = !this.zzi.isEmpty();
        }
        return z10;
    }

    @Override // com.google.android.gms.internal.amapi.zzboj
    public final void zzr(zzbcf zzbcfVar) {
        Runnable runnable;
        synchronized (this.zzb) {
            try {
                if (this.zzj.zzb != null) {
                    return;
                }
                this.zzj = this.zzj.zzb(zzbcfVar);
                zzbco zzbcoVar = this.zzd;
                zzbcoVar.zzc(new zzbjd(this, zzbcfVar));
                if (!zzm() && (runnable = this.zzg) != null) {
                    zzbcoVar.zzc(runnable);
                    this.zzg = null;
                }
                this.zzd.zzb();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
