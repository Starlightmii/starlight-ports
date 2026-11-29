package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzyo {
    private static volatile zzazz zza;
    private static volatile zzazz zzb;
    private static volatile zzbbx zzc;

    private zzyo() {
    }

    public static zzazz zza() {
        zzazz zzazzVarZzf = zza;
        if (zzazzVarZzf == null) {
            synchronized (zzyo.class) {
                try {
                    zzazzVarZzf = zza;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.environment.proto.wire.AmapiEnvironmentHandler", "EnvironmentUpdated"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzzj.zzb()));
                        zzazvVarZza.zzc(zzbuu.zza(zzzl.zzb()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zza = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }

    public static zzazz zzb() {
        zzazz zzazzVarZzf = zzb;
        if (zzazzVarZzf == null) {
            synchronized (zzyo.class) {
                try {
                    zzazzVarZzf = zzb;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.environment.proto.wire.AmapiEnvironmentHandler", "OnEnvironmentEvent"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzzf.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzzh.zzb()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zzb = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }

    public static zzbbx zzc() {
        zzbbx zzbbxVarZzc = zzc;
        if (zzbbxVarZzc == null) {
            synchronized (zzyo.class) {
                try {
                    zzbbxVarZzc = zzc;
                    if (zzbbxVarZzc == null) {
                        zzbbv zzbbvVarZza = zzbbx.zza("com.google.android.managementapi.environment.proto.wire.AmapiEnvironmentHandler");
                        zzbbvVarZza.zzb(zza());
                        zzbbvVarZza.zzb(zzb());
                        zzbbxVarZzc = zzbbvVarZza.zzc();
                        zzc = zzbbxVarZzc;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzbbxVarZzc;
    }
}
