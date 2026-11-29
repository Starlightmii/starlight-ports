package com.google.android.gms.internal.amapi;

import com.google.common.base.e0;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public final class zzazg {
    private static final Logger zza = Logger.getLogger(zzazg.class.getName());
    private static zzazg zzb;
    private final LinkedHashSet zzc = new LinkedHashSet();
    private final LinkedHashMap zzd = new LinkedHashMap();

    public static synchronized zzazg zzb() {
        try {
            if (zzb == null) {
                zzazd.class.getClassLoader();
                List<zzazd> listZza = zzbca.zza(zzazd.class, Collections.singletonList(zzbpi.class.getDeclaredConstructor(null).newInstance(null)).iterator(), new e0() { // from class: com.google.android.gms.internal.amapi.zzaze
                    @Override // com.google.common.base.e0
                    public final Object get() {
                        return zzazg.zzc();
                    }
                }, new zzazf());
                zzb = new zzazg();
                for (zzazd zzazdVar : listZza) {
                    zza.logp(Level.FINE, "io.grpc.LoadBalancerRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(zzazdVar)));
                    zzb.zzd(zzazdVar);
                }
                zzb.zze();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzb;
    }

    public static List zzc() {
        ArrayList arrayList = new ArrayList();
        try {
            int i9 = zzbpi.zzb;
            arrayList.add(zzbpi.class);
        } catch (ClassNotFoundException e3) {
            zza.logp(Level.WARNING, "io.grpc.LoadBalancerRegistry", "getHardCodedClasses", "Unable to find pick-first LoadBalancer", (Throwable) e3);
        }
        try {
            int i10 = zzbvx.f5203a;
            arrayList.add(zzbvx.class);
        } catch (ClassNotFoundException e10) {
            zza.logp(Level.FINE, "io.grpc.LoadBalancerRegistry", "getHardCodedClasses", "Unable to find round-robin LoadBalancer", (Throwable) e10);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private final synchronized void zzd(zzazd zzazdVar) {
        zzazdVar.zze();
        this.zzc.add(zzazdVar);
    }

    private final synchronized void zze() {
        try {
            LinkedHashMap linkedHashMap = this.zzd;
            linkedHashMap.clear();
            for (zzazd zzazdVar : this.zzc) {
                String strZzd = zzazdVar.zzd();
                if (((zzazd) linkedHashMap.get(strZzd)) != null) {
                    zzazdVar.zzb();
                } else {
                    linkedHashMap.put(strZzd, zzazdVar);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public final synchronized zzazd zza(String str) {
        LinkedHashMap linkedHashMap;
        linkedHashMap = this.zzd;
        y.l(str, "policy");
        return (zzazd) linkedHashMap.get(str);
    }
}
