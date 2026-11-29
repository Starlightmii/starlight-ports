package com.google.android.gms.internal.amapi;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzamn {
    private static final zzamn zza = new zzamg();

    public /* synthetic */ zzamn(zzamm zzammVar) {
    }

    public static zzamn zzh(zzalu zzaluVar, zzalu zzaluVar2) {
        int iZza = zzaluVar2.zza();
        if (iZza == 0) {
            return zza;
        }
        zzamm zzammVar = null;
        return iZza <= 28 ? new zzamk(zzaluVar, zzaluVar2, zzammVar) : new zzaml(zzaluVar, zzaluVar2, zzammVar);
    }

    public abstract int zza();

    public abstract Set zzb();

    public abstract void zzc(zzamc zzamcVar, Object obj);
}
