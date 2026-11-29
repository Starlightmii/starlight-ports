package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzaeb {
    private static volatile zzazz zza;
    private static volatile zzazz zzb;
    private static volatile zzazz zzc;
    private static volatile zzazz zzd;
    private static volatile zzazz zze;
    private static volatile zzazz zzf;
    private static volatile zzazz zzg;
    private static volatile zzazz zzh;
    private static volatile zzazz zzi;
    private static volatile zzazz zzj;
    private static volatile zzazz zzk;
    private static volatile zzazz zzl;
    private static volatile zzazz zzm;
    private static volatile zzazz zzn;

    private zzaeb() {
    }

    public static zzazz zza() {
        zzazz zzazzVarZzf = zza;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zza;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "CreateSystemUpdate"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzaet.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzaik.zzd()));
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
        zzazz zzazzVarZzf = zzc;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zzc;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "GetSystemUpdate"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzaez.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzaik.zzd()));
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
        zzazz zzazzVarZzf = zzm;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zzm;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "GetUpdateControlState"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzafc.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzaiu.zzd()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zzm = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }

    public static zzazz zzd() {
        zzazz zzazzVarZzf = zzb;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zzb;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "ListSystemUpdates"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzafl.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzafo.zzb()));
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

    public static zzazz zze() {
        zzazz zzazzVarZzf = zzg;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zzg;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "ReportSystemUpdateAborted"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzagd.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzagg.zzc()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zzg = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }

    public static zzazz zzf() {
        zzazz zzazzVarZzf = zzf;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zzf;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "ReportSystemUpdateApplied"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzagj.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzagm.zzc()));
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

    public static zzazz zzg() {
        zzazz zzazzVarZzf = zzj;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zzj;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "ReportSystemUpdateAppliedWithOverride"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzagp.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzags.zzc()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zzj = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }

    public static zzazz zzh() {
        zzazz zzazzVarZzf = zzl;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zzl;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "ReportSystemUpdateApplyPrevented"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzagv.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzagy.zzc()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zzl = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }

    public static zzazz zzi() {
        zzazz zzazzVarZzf = zzk;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zzk;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "ReportSystemUpdateDownloadPrevented"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzahb.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzahe.zzc()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zzk = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }

    public static zzazz zzj() {
        zzazz zzazzVarZzf = zze;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zze;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "ReportSystemUpdateDownloaded"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzahh.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzahk.zzc()));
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

    public static zzazz zzk() {
        zzazz zzazzVarZzf = zzi;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zzi;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "ReportSystemUpdateDownloadedWithOverride"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzahn.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzahq.zzc()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zzi = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }

    public static zzazz zzl() {
        zzazz zzazzVarZzf = zzd;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zzd;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "ReportSystemUpdateDownloading"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzaht.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzahw.zzc()));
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

    public static zzazz zzm() {
        zzazz zzazzVarZzf = zzh;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zzh;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "ReportSystemUpdateDownloadingWithOverride"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzahz.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzaic.zzc()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zzh = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }

    public static zzazz zzn() {
        zzazz zzazzVarZzf = zzn;
        if (zzazzVarZzf == null) {
            synchronized (zzaeb.class) {
                try {
                    zzazzVarZzf = zzn;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.oemsystemupdate.proto.wire.CloudDpcHostedOemSystemUpdateService", "UpdateUpdateControlState"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzaiz.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzaiu.zzd()));
                        zzazzVarZzf = zzazvVarZza.zzf();
                        zzn = zzazzVarZzf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzazzVarZzf;
    }
}
