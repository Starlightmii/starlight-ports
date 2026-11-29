package com.google.android.gms.internal.amapi;

import com.google.common.annotations.GoogleInternal;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzamq {

    @GoogleInternal
    private static String zza = "com.google.android.gms.internal.amapi.zzamw";

    @GoogleInternal
    private static String zzb = "com.google.common.flogger.backend.google.GooglePlatform";
    private static String zzc = "com.google.common.flogger.backend.system.DefaultPlatform";
    private static final String[] zzd = {"com.google.android.gms.internal.amapi.zzamw", "com.google.common.flogger.backend.google.GooglePlatform", "com.google.common.flogger.backend.system.DefaultPlatform"};

    public static int zza() {
        return zzaoi.zza();
    }

    public static long zzb() {
        return zzamo.zza.zzc();
    }

    public static zzalq zzd(String str) {
        return zzamo.zza.zze(str);
    }

    public static zzalu zzf() {
        return zzi().zza();
    }

    public static zzamp zzg() {
        return zzamo.zza.zzh();
    }

    public static zzanh zzi() {
        return zzamo.zza.zzj();
    }

    public static zzant zzk() {
        return zzi().zzc();
    }

    public static String zzl() {
        return zzamo.zza.zzm();
    }

    public static boolean zzn(String str, Level level, boolean z10) {
        zzi().zzd(str, level, z10);
        return false;
    }

    public long zzc() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    public abstract zzalq zze(String str);

    public abstract zzamp zzh();

    public zzanh zzj() {
        return zzanh.zze();
    }

    public abstract String zzm();
}
