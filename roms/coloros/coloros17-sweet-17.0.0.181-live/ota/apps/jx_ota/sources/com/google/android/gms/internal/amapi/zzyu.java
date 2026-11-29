package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzyu {
    private static volatile zzazz zza;
    private static volatile zzazz zzb;

    private zzyu() {
    }

    public static zzazz zza() {
        zzazz zzazzVarZzf = zza;
        if (zzazzVarZzf == null) {
            synchronized (zzyu.class) {
                try {
                    zzazzVarZzf = zza;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.environment.proto.wire.ClientEnvironmentHandler", "GetEnvironment"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzzn.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzzb.zze()));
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
            synchronized (zzyu.class) {
                try {
                    zzazzVarZzf = zzb;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.environment.proto.wire.ClientEnvironmentHandler", "PrepareEnvironment"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzzp.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzzr.zzc()));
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
}
