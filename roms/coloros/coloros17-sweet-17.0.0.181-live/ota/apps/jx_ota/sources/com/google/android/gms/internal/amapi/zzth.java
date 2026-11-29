package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzth {
    private static volatile zzazz zza;
    private static volatile zzbbx zzb;

    private zzth() {
    }

    public static zzazz zza() {
        zzazz zzazzVarZzf = zza;
        if (zzazzVarZzf == null) {
            synchronized (zzth.class) {
                try {
                    zzazzVarZzf = zza;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.dpcmigration.proto.wire.AmapiDpcMigrationHandler", "DpcMigrationAttemptChanged"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zztx.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zztz.zzb()));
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

    public static zzbbx zzb() {
        zzbbx zzbbxVarZzc = zzb;
        if (zzbbxVarZzc == null) {
            synchronized (zzth.class) {
                try {
                    zzbbxVarZzc = zzb;
                    if (zzbbxVarZzc == null) {
                        zzbbv zzbbvVarZza = zzbbx.zza("com.google.android.managementapi.dpcmigration.proto.wire.AmapiDpcMigrationHandler");
                        zzbbvVarZza.zzb(zza());
                        zzbbxVarZzc = zzbbvVarZza.zzc();
                        zzb = zzbbxVarZzc;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzbbxVarZzc;
    }
}
