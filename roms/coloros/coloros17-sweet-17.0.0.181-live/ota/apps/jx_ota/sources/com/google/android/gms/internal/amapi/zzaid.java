package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaid {
    private static volatile zzazz zza;
    private static volatile zzazz zzb;
    private static volatile zzazz zzc;
    private static volatile zzbbx zzd;

    private zzaid() {
    }

    public static zzazz zza() {
        zzazz zzazzVarZzf = zzc;
        if (zzazzVarZzf == null) {
            synchronized (zzaid.class) {
                try {
                    zzazzVarZzf = zzc;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.SdkHostedOemSystemUpdateService", "GetUpdateControlState"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzaew.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzaiu.zzd()));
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

    public static zzazz zzb() {
        zzazz zzazzVarZzf = zzb;
        if (zzazzVarZzf == null) {
            synchronized (zzaid.class) {
                try {
                    zzazzVarZzf = zzb;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.SdkHostedOemSystemUpdateService", "ListPendingSystemUpdates"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzaff.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzafi.zzc()));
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
        zzazz zzazzVarZzf = zza;
        if (zzazzVarZzf == null) {
            synchronized (zzaid.class) {
                try {
                    zzazzVarZzf = zza;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.SdkHostedOemSystemUpdateService", "NotifySystemUpdatesChanged"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzafr.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzafu.zzc()));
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

    public static zzbbx zzd() {
        zzbbx zzbbxVarZzc = zzd;
        if (zzbbxVarZzc == null) {
            synchronized (zzaid.class) {
                try {
                    zzbbxVarZzc = zzd;
                    if (zzbbxVarZzc == null) {
                        zzbbv zzbbvVarZza = zzbbx.zza("com.google.android.managementapi.oemsystemupdate.proto.wire.SdkHostedOemSystemUpdateService");
                        zzbbvVarZza.zzb(zzc());
                        zzbbvVarZza.zzb(zzb());
                        zzbbvVarZza.zzb(zza());
                        zzbbxVarZzc = zzbbvVarZza.zzc();
                        zzd = zzbbxVarZzc;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzbbxVarZzc;
    }
}
