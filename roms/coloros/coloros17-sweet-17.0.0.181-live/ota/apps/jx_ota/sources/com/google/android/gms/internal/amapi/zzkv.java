package com.google.android.gms.internal.amapi;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.e3;
import com.google.common.collect.h9;
import g5.a;
import g5.d;
import g5.e;
import g5.f;
import g5.g;
import g5.h;

/* JADX INFO: loaded from: classes.dex */
public final class zzkv {
    public static zzlf zza(h hVar) {
        zzld zzldVarZza = zzlf.zza();
        ImmutableMap immutableMap = ((e) hVar).f9149a;
        e3 e3Var = new e3(4);
        h9 it = immutableMap.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            f fVar = (f) immutableMap.get(str);
            if (fVar != null) {
                zzlg zzlgVarZzg = zzlh.zzg();
                d dVar = fVar.f9150a;
                switch (dVar.b() - 1) {
                    case 1:
                        zzlgVarZzg.zza(dVar.a().booleanValue());
                        break;
                    case 2:
                        zzlgVarZzg.zzg(dVar.h());
                        break;
                    case 3:
                        zzlgVarZzg.zze(dVar.f().intValue());
                        break;
                    case 4:
                        zzlgVarZzg.zzf(dVar.g().longValue());
                        break;
                    case 5:
                        zzlgVarZzg.zzd(dVar.e().floatValue());
                        break;
                    case 6:
                        zzlgVarZzg.zzc(dVar.d().doubleValue());
                        break;
                    case 7:
                        zzlgVarZzg.zzb(zza(dVar.c()));
                        break;
                }
                e3Var.g(str, (zzlh) zzlgVarZzg.zzA());
            }
        }
        zzldVarZza.zza(e3Var.b(true));
        return (zzlf) zzldVarZza.zzA();
    }

    public static zzlk zzb(a aVar) {
        zzlj zzljVar;
        zzli zzliVarZza = zzlk.zza();
        switch (((g) aVar).f9151a.ordinal()) {
            case 1:
                zzljVar = zzlj.COMPANION_APP;
                break;
            case 2:
                zzljVar = zzlj.MOBILE_THREAT_DEFENSE_ENDPOINT_DETECTION_RESPONSE;
                break;
            case 3:
                zzljVar = zzlj.IDENTITY_PROVIDER;
                break;
            case 4:
                zzljVar = zzlj.SECURITY_TOOL;
                break;
            case 5:
                zzljVar = zzlj.DEVICE_POLICY_CONTROLLER;
                break;
            case 6:
                zzljVar = zzlj.KIOSK;
                break;
            case 7:
                zzljVar = zzlj.SYSTEM_HEALTH_MONITORING;
                break;
            default:
                zzljVar = zzlj.ROLE_TYPE_UNSPECIFIED;
                break;
        }
        zzliVarZza.zza(zzljVar);
        return (zzlk) zzliVarZza.zzA();
    }
}
