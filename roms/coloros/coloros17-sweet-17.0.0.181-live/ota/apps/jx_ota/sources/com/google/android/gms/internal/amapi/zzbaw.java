package com.google.android.gms.internal.amapi;

import com.google.common.base.e0;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public final class zzbaw {
    private static final Logger zza = Logger.getLogger(zzbaw.class.getName());
    private static zzbaw zzb;
    private String zzc;
    private final LinkedHashSet zzd;
    private ImmutableMap zze;

    public zzbaw() {
        new zzbat(this, null);
        this.zzc = "unknown";
        this.zzd = new LinkedHashSet();
        this.zze = ImmutableMap.of();
    }

    public static synchronized zzbaw zzb() {
        try {
            if (zzb == null) {
                zzbar.class.getClassLoader();
                List<zzbar> listZza = zzbca.zza(zzbar.class, Collections.singletonList(zzbkk.class.getDeclaredConstructor(null).newInstance(null)).iterator(), new e0() { // from class: com.google.android.gms.internal.amapi.zzbas
                    @Override // com.google.common.base.e0
                    public final Object get() {
                        return zzbaw.zzd();
                    }
                }, new zzbau(null));
                if (listZza.isEmpty()) {
                    zza.logp(Level.WARNING, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                }
                zzb = new zzbaw();
                for (zzbar zzbarVar : listZza) {
                    zza.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(zzbarVar)));
                    zzb.zzg(zzbarVar);
                }
                zzb.zzh();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzb;
    }

    public static List zzd() {
        ArrayList arrayList = new ArrayList();
        try {
            int i9 = zzbkk.f5202a;
            arrayList.add(zzbkk.class);
        } catch (ClassNotFoundException e3) {
            zza.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getHardCodedClasses", "Unable to find DNS NameResolver", (Throwable) e3);
        }
        try {
            arrayList.add(zzbfs.class);
        } catch (ClassNotFoundException e10) {
            zza.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getHardCodedClasses", "Unable to find IntentNameResolverProvider", (Throwable) e10);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private final synchronized void zzg(zzbar zzbarVar) {
        zzbarVar.zzf();
        this.zzd.add(zzbarVar);
    }

    private final synchronized void zzh() {
        try {
            HashMap map = new HashMap();
            String strZzc = "unknown";
            int iZzd = Integer.MIN_VALUE;
            for (zzbar zzbarVar : this.zzd) {
                String strZzc2 = zzbarVar.zzc();
                zzbar zzbarVar2 = (zzbar) map.get(strZzc2);
                if (zzbarVar2 != null) {
                    if (zzbarVar2.zzd() < zzbarVar.zzd()) {
                        map.put(strZzc2, zzbarVar);
                    }
                } else {
                    map.put(strZzc2, zzbarVar);
                }
                if (iZzd < zzbarVar.zzd()) {
                    iZzd = zzbarVar.zzd();
                    strZzc = zzbarVar.zzc();
                }
            }
            this.zze = ImmutableMap.copyOf((Map) map);
            this.zzc = strZzc;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final zzbar zza(String str) {
        if (str == null) {
            return null;
        }
        return (zzbar) zze().get(str.toLowerCase(Locale.US));
    }

    public final synchronized String zzc() {
        return this.zzc;
    }

    public final synchronized Map zze() {
        return this.zze;
    }

    public final synchronized void zzf(zzbar zzbarVar) {
        zzg(zzbarVar);
        zzh();
    }
}
