package com.google.android.gms.internal.amapi;

import android.annotation.SuppressLint;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.n;
import kotlin.collections.p;
import kotlin.collections.x;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzss {
    public static final /* synthetic */ int zza = 0;
    private static final zzajh zzb = zzajg.zza("WifiNetworkRemover");

    public static final void zza(zztu wifiNetworkRemovalData, String migrationAttemptName, zzaji firelogFlowLogger, WifiManager wifiManager) throws zzsr {
        Set setN0;
        zzbya zzbyaVar;
        boolean z10;
        zzbya zzbyaVar2;
        j.g(wifiNetworkRemovalData, "wifiNetworkRemovalData");
        j.g(migrationAttemptName, "migrationAttemptName");
        j.g(firelogFlowLogger, "firelogFlowLogger");
        Map mapZzc = zzc(wifiManager);
        zzbxx zzbxxVarZzc = zzbyc.zzc();
        zzbxxVarZzc.zzb(wifiNetworkRemovalData.zzd());
        boolean z11 = false;
        zzbxxVarZzc.zzc(mapZzc == null);
        List<zzvf> listZzc = wifiNetworkRemovalData.zzc();
        j.d(listZzc);
        if (listZzc.isEmpty()) {
            zzb.zzb("No Wi-Fi network to remove.");
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z12 = false;
        for (zzvf zzvfVar : listZzc) {
            if (linkedHashSet.add(Integer.valueOf(zzvfVar.zza()))) {
                if (z12) {
                    zzb.zzb("Skipped removing Wi-Fi network with SSID ".concat(String.valueOf(zzvfVar.zzd())));
                    zzbyaVar2 = zzbya.SKIPPED_REMAINING_ON_FAILURE;
                    z10 = true;
                } else {
                    try {
                        if (wifiManager.removeNetwork(zzvfVar.zza())) {
                            zzb.zzb("Removed Wi-Fi network with SSID ".concat(String.valueOf(zzvfVar.zzd())));
                            zzbyaVar2 = zzbya.REMOVAL_SUCCEEDED;
                            z10 = false;
                        } else {
                            zzb.zzd("Failure to remove Wi-Fi network with SSID ".concat(String.valueOf(zzvfVar.zzd())));
                            z12 = !wifiNetworkRemovalData.zzd();
                            zzbyaVar = (mapZzc == null || mapZzc.containsKey(Integer.valueOf(zzvfVar.zza()))) ? zzbya.REMOVAL_FAILED_WITH_UNKNOWN_REASON : zzbya.REMOVAL_FAILED_NOT_CALLER_CONFIGURED;
                        }
                    } catch (Exception e3) {
                        zzb.zze("Unknown exception while trying to remove network!", e3);
                    }
                }
                zzcda zzcdaVarZza = zzccz.zza(zzbyb.zzc());
                zzcdaVarZza.zzb(zzvfVar.zza());
                String strZzd = zzvfVar.zzd();
                j.f(strZzd, "getSsid(...)");
                zzcdaVarZza.zzd(strZzd);
                zzcdaVarZza.zzc(zzbyaVar2);
                zzbxxVarZzc.zza(zzcdaVarZza.zza());
                z12 = z10;
            } else {
                zzbyaVar = zzbya.SKIPPED_DUPLICATE;
            }
            zzbya zzbyaVar3 = zzbyaVar;
            z10 = z12;
            zzbyaVar2 = zzbyaVar3;
            zzcda zzcdaVarZza2 = zzccz.zza(zzbyb.zzc());
            zzcdaVarZza2.zzb(zzvfVar.zza());
            String strZzd2 = zzvfVar.zzd();
            j.f(strZzd2, "getSsid(...)");
            zzcdaVarZza2.zzd(strZzd2);
            zzcdaVarZza2.zzc(zzbyaVar2);
            zzbxxVarZzc.zza(zzcdaVarZza2.zza());
            z12 = z10;
        }
        if (mapZzc != null) {
            Set setKeySet = mapZzc.keySet();
            j.g(setKeySet, "<this>");
            if (linkedHashSet.isEmpty()) {
                setN0 = n.N0(setKeySet);
            } else {
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                for (Object obj : setKeySet) {
                    if (!linkedHashSet.contains(obj)) {
                        linkedHashSet2.add(obj);
                    }
                }
                setN0 = linkedHashSet2;
            }
            if (setN0.isEmpty()) {
                zzb.zzb("Verified all caller configured networks removed.");
            } else {
                zzb.zzd("Skipped to remove " + setN0.size() + " caller configured networks not passed for removal.");
                Iterator it = setN0.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    zzcda zzcdaVarZza3 = zzccz.zza(zzbyb.zzc());
                    zzcdaVarZza3.zzb(iIntValue);
                    String str = (String) mapZzc.get(Integer.valueOf(iIntValue));
                    if (str == null) {
                        str = "";
                    }
                    zzcdaVarZza3.zzd(str);
                    zzcdaVarZza3.zzc(zzbya.SKIPPED_NOT_PASSED_FOR_REMOVAL);
                    zzbxxVarZzc.zza(zzcdaVarZza3.zza());
                }
            }
        }
        zzarm zzarmVarZzA = zzbxxVarZzc.zzA();
        j.f(zzarmVarZzA, "build(...)");
        zzbyc zzbycVar = (zzbyc) zzarmVarZzA;
        zzccs zzccsVarZza = zzccr.zza(zzbyd.zzc());
        zzccsVarZza.zzd(zzcek.MIGRATION_EVENT_TYPE_CONFIGURED_NETWORK_REMOVAL);
        zzccsVarZza.zzf(migrationAttemptName);
        zzccsVarZza.zzb(zzcdy.API_LAYER_WIRE);
        if (z12) {
            zzccu zzccuVarZza = zzcct.zza(zzbxs.zzc());
            zzccuVarZza.zzb(zzcem.MIGRATION_FAILURE_REASON_CONFIGURED_NETWORK_REMOVAL_FAILED);
            zzccsVarZza.zze(zzccuVarZza.zza());
            z11 = true;
        } else {
            zzccsVarZza.zzi(zzccx.zza(zzbxw.zzc()).zza());
        }
        zzccsVarZza.zzj(zzbycVar);
        zzbyd zzbydVarZza = zzccsVarZza.zza();
        zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
        zzbwlVarZza.zzn(zzcei.DPC_MIGRATION_EVENT);
        zzbwlVarZza.zzm(zzbydVarZza);
        firelogFlowLogger.zzc(zzbwlVarZza.zza());
        if (z11) {
            throw new zzsr();
        }
    }

    private static final List zzb(Map map, WifiManager wifiManager) {
        ArrayList arrayList;
        if (map != null) {
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                String str = (String) entry.getValue();
                zztq zztqVarZza = zztp.zza(zzvf.zzb());
                zztqVarZza.zzb(iIntValue);
                zztqVarZza.zzc(str);
                arrayList.add(zztqVarZza.zza());
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? EmptyList.INSTANCE : arrayList;
    }

    @SuppressLint({"MissingPermission"})
    private static final Map zzc(WifiManager wifiManager) {
        try {
            List<WifiConfiguration> callerConfiguredNetworks = wifiManager.getCallerConfiguredNetworks();
            if (callerConfiguredNetworks.isEmpty()) {
                zzb.zzb("No caller configured Wi-Fi networks.");
            }
            List<WifiConfiguration> list = callerConfiguredNetworks;
            int iO0 = x.o0(p.u0(list));
            if (iO0 < 16) {
                iO0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iO0);
            for (WifiConfiguration wifiConfiguration : list) {
                Pair pair = new Pair(Integer.valueOf(wifiConfiguration.networkId), wifiConfiguration.SSID);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        } catch (Exception unused) {
            zzb.zzd("Unable to fetch caller configured Wi-Fi networks.");
            return null;
        }
    }
}
