package com.google.android.gms.internal.amapi;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class zzaxt {
    private static final zzaxt zza;
    private final ConcurrentNavigableMap zzb = new ConcurrentSkipListMap();
    private final ConcurrentNavigableMap zzc = new ConcurrentSkipListMap();
    private final ConcurrentMap zzd = new ConcurrentHashMap();
    private final ConcurrentMap zze = new ConcurrentHashMap();
    private final ConcurrentMap zzf = new ConcurrentHashMap();

    static {
        Logger.getLogger(zzaxt.class.getName());
        zza = new zzaxt();
    }

    public static long zza(zzayl zzaylVar) {
        return zzaylVar.zzc().zza();
    }

    public static zzaxt zzb() {
        return zza;
    }

    private static void zzm(Map map, zzayc zzaycVar) {
    }

    private static void zzn(Map map, zzayc zzaycVar) {
    }

    public final void zzc(zzayc zzaycVar) {
        zzm(this.zze, zzaycVar);
    }

    public final void zzd(zzayc zzaycVar) {
        zzm(this.zzc, zzaycVar);
    }

    public final void zze(zzayc zzaycVar) {
        zzm(this.zzb, zzaycVar);
    }

    public final void zzf(zzayc zzaycVar, zzayc zzaycVar2) {
        zzm((zzaxr) this.zzf.get(Long.valueOf(zza(zzaycVar))), zzaycVar2);
    }

    public final void zzg(zzayc zzaycVar) {
        zzm(this.zzd, zzaycVar);
    }

    public final void zzh(zzayc zzaycVar) {
        zzn(this.zze, zzaycVar);
    }

    public final void zzi(zzayc zzaycVar) {
        zzn(this.zzc, zzaycVar);
    }

    public final void zzj(zzayc zzaycVar) {
        zzn(this.zzb, zzaycVar);
    }

    public final void zzk(zzayc zzaycVar, zzayc zzaycVar2) {
        zzn((zzaxr) this.zzf.get(Long.valueOf(zza(zzaycVar))), zzaycVar2);
    }

    public final void zzl(zzayc zzaycVar) {
        zzn(this.zzd, zzaycVar);
    }
}
