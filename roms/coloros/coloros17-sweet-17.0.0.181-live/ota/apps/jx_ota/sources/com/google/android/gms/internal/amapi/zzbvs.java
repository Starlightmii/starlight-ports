package com.google.android.gms.internal.amapi;

import com.google.common.base.Optional;
import com.google.common.base.y;
import com.google.common.collect.e4;
import com.google.common.collect.i4;
import com.google.common.collect.j4;
import com.google.common.collect.q0;
import com.google.common.collect.u6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzbvs extends zzazb {
    private static final Logger zzi = Logger.getLogger(zzbvs.class.getName());
    private static final int zzj = new Random().nextInt();
    protected boolean zzf;
    protected zzawi zzh;
    private final zzayr zzl;
    private List zzk = new ArrayList(0);
    protected final zzazd zzg = new zzbpi();

    public zzbvs(zzayr zzayrVar) {
        y.l(zzayrVar, "helper");
        this.zzl = zzayrVar;
        zzi.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "<init>", "Created");
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final zzbcf zza(zzayw zzaywVar) {
        zzbcf zzbcfVarZzh;
        zzi.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "acceptResolvedAddresses", "Received resolution result: {0}", zzaywVar);
        boolean z10 = true;
        try {
            this.zzf = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap(u6.l(zzaywVar.zze().size()));
            for (zzaxd zzaxdVar : zzaywVar.zze()) {
                zzayv zzayvVarZzc = zzaywVar.zzc();
                zzayvVarZzc.zza(Collections.singletonList(zzaxdVar));
                zzavd zzavdVarZza = zzavg.zza();
                zzavdVarZza.zzb(zzazb.zze, Boolean.TRUE);
                zzayvVarZzc.zzb(zzavdVarZza.zzc());
                zzayvVarZzc.zzc(null);
                linkedHashMap.put(new zzbvr(zzaxdVar), zzayvVarZzc.zzd());
            }
            if (linkedHashMap.isEmpty()) {
                zzbcfVarZzh = zzbcf.zzj.zzh("NameResolver returned no usable address. " + zzaywVar.toString());
                zzb(zzbcfVarZzh);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(u6.l(this.zzk.size()));
                for (zzbvq zzbvqVar : this.zzk) {
                    linkedHashMap2.put(zzbvqVar.zzg(), zzbvqVar);
                }
                zzbcfVarZzh = zzbcf.zza;
                ArrayList arrayList = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    zzbvq zzbvqVarZzg = (zzbvq) linkedHashMap2.remove(entry.getKey());
                    if (zzbvqVarZzg == null) {
                        zzbvqVarZzg = zzg(entry.getKey());
                    }
                    arrayList.add(zzbvqVarZzg);
                }
                int size = arrayList.isEmpty() ? 0 : (int) ((((long) zzj) & 4294967295L) % (((long) arrayList.size()) & 4294967295L));
                y.f("number to skip cannot be negative", size >= 0);
                e4 e4Var = new e4((Collection) arrayList, size);
                if (size < 0) {
                    z10 = false;
                }
                y.f("limit is negative", z10);
                Iterable[] iterableArr = {e4Var, new e4(arrayList, size)};
                for (int i9 = 0; i9 < 2; i9++) {
                    iterableArr[i9].getClass();
                }
                Optional.absent();
                q0 q0Var = new q0(iterableArr.length, iterableArr);
                j4 j4Var = new j4();
                j4Var.f6401b = i4.d;
                j4Var.c = q0Var;
                while (j4Var.hasNext()) {
                    zzbvq zzbvqVar2 = (zzbvq) j4Var.next();
                    zzayw zzaywVar2 = (zzayw) linkedHashMap.get(zzbvqVar2.zzg());
                    if (zzaywVar2 != null) {
                        zzbcf zzbcfVarZza = zzbvqVar2.zzc.zza(zzaywVar2);
                        if (!zzbcfVarZza.zzm()) {
                            zzbcfVarZzh = zzbcfVarZza;
                        }
                    }
                }
                this.zzk = arrayList;
                zzk();
                Iterator it = linkedHashMap2.values().iterator();
                while (it.hasNext()) {
                    ((zzbvq) it.next()).zzj();
                }
            }
            this.zzf = false;
            return zzbcfVarZzh;
        } catch (Throwable th) {
            this.zzf = false;
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzb(zzbcf zzbcfVar) {
        if (this.zzh != zzawi.READY) {
            this.zzl.zze(zzawi.TRANSIENT_FAILURE, new zzayq(zzayt.zzb(zzbcfVar)));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzazb
    public final void zzd() {
        zzi.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "shutdown", "Shutdown");
        Iterator it = this.zzk.iterator();
        while (it.hasNext()) {
            ((zzbvq) it.next()).zzj();
        }
        this.zzk.clear();
    }

    public final zzayr zzf() {
        return this.zzl;
    }

    public zzbvq zzg(Object obj) {
        throw null;
    }

    public final Collection zzh() {
        return this.zzk;
    }

    public final List zzi() {
        ArrayList arrayList = new ArrayList();
        for (zzbvq zzbvqVar : this.zzk) {
            if (zzbvqVar.zzb() == zzawi.READY) {
                arrayList.add(zzbvqVar);
            }
        }
        return arrayList;
    }

    public abstract void zzk();
}
