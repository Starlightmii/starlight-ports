package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbhh extends zzazd {
    private final zzazg zza;
    private final zzazd zzb;

    public zzbhh(zzazg zzazgVar, String str) {
        y.l(zzazgVar, "registry");
        this.zza = zzazgVar;
        zzazd zzazdVarZza = zzazgVar.zza("pick_first");
        if (zzazdVarZza == null) {
            zzbcf zzbcfVarZzh = zzbcf.zzi.zzh("Could not find policy 'pick_first'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
            zzazdVarZza = new zzbkr(zzawi.TRANSIENT_FAILURE, new zzayq(zzayt.zzb(zzbcfVarZzh)), zzbcfVarZzh);
        }
        this.zzb = zzazdVarZza;
    }

    @Override // com.google.android.gms.internal.amapi.zzayp
    public final /* synthetic */ zzazb zza(zzayr zzayrVar) {
        return new zzbhg(this, zzayrVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final int zzb() {
        return 5;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    @Override // com.google.android.gms.internal.amapi.zzazd
    @Nullable
    public final zzbaj zzc(Map map) {
        List<zzbsr> listUnmodifiableList;
        String strZze;
        if (map != null) {
            try {
                ArrayList arrayList = new ArrayList();
                if (map.containsKey("loadBalancingConfig")) {
                    arrayList.addAll(zzbmj.zzh(map, "loadBalancingConfig"));
                }
                if (arrayList.isEmpty() && (strZze = zzbmj.zze(map, "loadBalancingPolicy")) != null) {
                    arrayList.add(Collections.singletonMap(strZze.toLowerCase(Locale.ROOT), Collections.emptyMap()));
                }
                List<Map> listUnmodifiableList2 = Collections.unmodifiableList(arrayList);
                if (listUnmodifiableList2 == null) {
                    listUnmodifiableList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Map map2 : listUnmodifiableList2) {
                        if (map2.size() != 1) {
                            throw new RuntimeException("There are " + map2.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + String.valueOf(map2));
                        }
                        String str = (String) ((Map.Entry) map2.entrySet().iterator().next()).getKey();
                        arrayList2.add(new zzbsr(str, zzbmj.zzj(map2, str)));
                    }
                    listUnmodifiableList = Collections.unmodifiableList(arrayList2);
                }
            } catch (RuntimeException e3) {
                return zzbaj.zzb(zzbcf.zzc.zzh("can't parse load balancer configuration").zzg(e3));
            }
        } else {
            listUnmodifiableList = null;
        }
        if (listUnmodifiableList == null || listUnmodifiableList.isEmpty()) {
            return null;
        }
        zzazg zzazgVar = this.zza;
        ArrayList arrayList3 = new ArrayList();
        for (zzbsr zzbsrVar : listUnmodifiableList) {
            String strZza = zzbsrVar.zza();
            zzazd zzazdVarZza = zzazgVar.zza(strZza);
            if (zzazdVarZza != null) {
                if (!arrayList3.isEmpty()) {
                    Logger.getLogger(zzbst.class.getName()).logp(Level.FINEST, "io.grpc.internal.ServiceConfigUtil", "selectLbPolicyFromList", "{0} specified by Service Config are not available", arrayList3);
                }
                zzbaj zzbajVarZzc = zzazdVarZza.zzc(zzbsrVar.zzb());
                return zzbajVarZzc.zzc() == null ? zzbaj.zza(new zzbss(zzazdVarZza, zzbajVarZzc.zzd())) : zzbajVarZzc;
            }
            arrayList3.add(strZza);
        }
        return zzbaj.zzb(zzbcf.zzc.zzh("None of " + arrayList3.toString() + " specified by Service Config are available."));
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final String zzd() {
        return "auto_configured_internal";
    }

    @Override // com.google.android.gms.internal.amapi.zzazd
    public final boolean zze() {
        return true;
    }
}
