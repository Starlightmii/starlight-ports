package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zztk {
    private static volatile zzazz zza;
    private static volatile zzazz zzb;
    private static volatile zzazz zzc;

    private zztk() {
    }

    public static zzazz zza() {
        zzazz zzazzVarZzf = zzb;
        if (zzazzVarZzf == null) {
            synchronized (zztk.class) {
                try {
                    zzazzVarZzf = zzb;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.dpcmigration.proto.wire.ClientDpcMigrationHandler", "GetDpcMigrationAttempt"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzub.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzud.zzc()));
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

    public static zzazz zzb() {
        zzazz zzazzVarZzf = zzc;
        if (zzazzVarZzf == null) {
            synchronized (zztk.class) {
                try {
                    zzazzVarZzf = zzc;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.dpcmigration.proto.wire.ClientDpcMigrationHandler", "ListDpcMigrationAttempts"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzuf.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzuh.zzb()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zzc = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }

    public static zzazz zzc() {
        zzazz zzazzVarZzf = zza;
        if (zzazzVarZzf == null) {
            synchronized (zztk.class) {
                try {
                    zzazzVarZzf = zza;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.dpcmigration.proto.wire.ClientDpcMigrationHandler", "StartDpcMigration"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzuj.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzvd.zzc()));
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
}
