package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzcx {
    private static volatile zzazz zza;
    private static volatile zzazz zzb;
    private static volatile zzazz zzc;
    private static volatile zzazz zzd;
    private static volatile zzazz zze;
    private static volatile zzazz zzf;

    private zzcx() {
    }

    public static zzazz zza() {
        zzazz zzazzVarZzf = zzd;
        if (zzazzVarZzf == null) {
            synchronized (zzcx.class) {
                try {
                    zzazzVarZzf = zzd;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.accountsetup.proto.wire.CloudDpcAccountSetupService", "CancelAccountSetupAttempt"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzel.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzen.zzc()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zzd = zzazzVarZzf;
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
            synchronized (zzcx.class) {
                try {
                    zzazzVarZzf = zzb;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.accountsetup.proto.wire.CloudDpcAccountSetupService", "CompleteAuthentication"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzev.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzex.zzb()));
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

    public static zzazz zzc() {
        zzazz zzazzVarZzf = zze;
        if (zzazzVarZzf == null) {
            synchronized (zzcx.class) {
                try {
                    zzazzVarZzf = zze;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.accountsetup.proto.wire.CloudDpcAccountSetupService", "CompleteLaForgeAccountSetup"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzfd.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzff.zzb()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zze = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }

    public static zzazz zzd() {
        zzazz zzazzVarZzf = zzf;
        if (zzazzVarZzf == null) {
            synchronized (zzcx.class) {
                try {
                    zzazzVarZzf = zzf;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.accountsetup.proto.wire.CloudDpcAccountSetupService", "GetEnvironment"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzfj.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzfh.zzb()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zzf = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }

    public static zzazz zze() {
        zzazz zzazzVarZzf = zzc;
        if (zzazzVarZzf == null) {
            synchronized (zzcx.class) {
                try {
                    zzazzVarZzf = zzc;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.accountsetup.proto.wire.CloudDpcAccountSetupService", "ListAccountSetupAttempts"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzfl.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzfn.zzb()));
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

    public static zzazz zzf() {
        zzazz zzazzVarZzf = zza;
        if (zzazzVarZzf == null) {
            synchronized (zzcx.class) {
                try {
                    zzazzVarZzf = zza;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.accountsetup.proto.wire.CloudDpcAccountSetupService", "StartAccountSetup"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzfp.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzfr.zzc()));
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
