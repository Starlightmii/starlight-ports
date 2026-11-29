package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.heytap.backup.sdk.common.utils.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzbrh extends zzbao {
    private final boolean zza;
    private final zzazd zzb;

    public zzbrh(boolean z10, int i9, int i10, zzazd zzazdVar) {
        this.zza = z10;
        y.l(zzazdVar, "parser");
        this.zzb = zzazdVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbao
    public final zzbaj zza(Map map) {
        Object objZzd;
        zzbra zzbraVar;
        zzboh zzbohVar;
        Map mapZzj;
        try {
            zzbaj zzbajVarZzc = this.zzb.zzc(map);
            zzboe zzboeVar = null;
            if (zzbajVarZzc == null) {
                objZzd = null;
            } else {
                if (zzbajVarZzc.zzc() != null) {
                    return zzbaj.zzb(zzbajVarZzc.zzc());
                }
                objZzd = zzbajVarZzc.zzd();
            }
            boolean z10 = this.zza;
            if (!z10 || map == null || (mapZzj = zzbmj.zzj(map, "retryThrottling")) == null) {
                zzbraVar = null;
            } else {
                float fFloatValue = zzbmj.zzb(mapZzj, "maxTokens").floatValue();
                float fFloatValue2 = zzbmj.zzb(mapZzj, "tokenRatio").floatValue();
                y.p("maxToken should be greater than zero", fFloatValue > 0.0f);
                y.p("tokenRatio should be greater than zero", fFloatValue2 > 0.0f);
                zzbraVar = new zzbra(fFloatValue, fFloatValue2);
            }
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            Map mapZzj2 = map == null ? null : zzbmj.zzj(map, "healthCheckConfig");
            List<Map> listZzh = zzbmj.zzh(map, "methodConfig");
            if (listZzh == null) {
                zzbohVar = new zzboh(null, map2, map3, zzbraVar, objZzd, mapZzj2);
            } else {
                for (Map map4 : listZzh) {
                    zzboe zzboeVar2 = new zzboe(map4, z10, 5, 5);
                    List<Map> listZzh2 = zzbmj.zzh(map4, "name");
                    if (listZzh2 != null && !listZzh2.isEmpty()) {
                        for (Map map5 : listZzh2) {
                            String strZze = zzbmj.zze(map5, "service");
                            String strZze2 = zzbmj.zze(map5, Constants.MessagerConstants.METHOD_KEY);
                            if (y.C(strZze)) {
                                y.i(y.C(strZze2), "missing service name for method %s", strZze2);
                                y.i(zzboeVar == null, "Duplicate default method config in service config %s", map);
                                zzboeVar = zzboeVar2;
                            } else if (y.C(strZze2)) {
                                y.i(!map3.containsKey(strZze), "Duplicate service %s", strZze);
                                map3.put(strZze, zzboeVar2);
                            } else {
                                String strZzg = zzazz.zzg(strZze, strZze2);
                                y.i(!map2.containsKey(strZzg), "Duplicate method name %s", strZzg);
                                map2.put(strZzg, zzboeVar2);
                            }
                        }
                    }
                }
                zzbohVar = new zzboh(zzboeVar, map2, map3, zzbraVar, objZzd, mapZzj2);
            }
            return zzbaj.zza(zzbohVar);
        } catch (RuntimeException e3) {
            return zzbaj.zzb(zzbcf.zzc.zzh("failed to parse service config").zzg(e3));
        } catch (Throwable th) {
            return zzbaj.zzb(zzbcf.zzi.zzh("Unexpected error parsing service config").zzg(th));
        }
    }
}
