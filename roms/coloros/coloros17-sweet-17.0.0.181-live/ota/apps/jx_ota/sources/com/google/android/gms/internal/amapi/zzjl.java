package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzjl {
    private static volatile zzazz zza;
    private static volatile zzazz zzb;

    private zzjl() {
    }

    public static zzjj zza(zzavn zzavnVar) {
        return (zzjj) zzbuv.zzb(new zzji(), zzavnVar, zzavm.zza);
    }

    public static zzazz zzb() {
        zzazz zzazzVarZzf = zzb;
        if (zzazzVarZzf == null) {
            synchronized (zzjl.class) {
                try {
                    zzazzVarZzf = zzb;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.commands.proto.wire.ClientInitiatedCommandActionHandler", "GetCommand"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzkg.zzc()));
                        zzazvVarZza.zzc(zzbuu.zza(zzkc.zzj()));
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
            synchronized (zzjl.class) {
                try {
                    zzazzVarZzf = zza;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.commands.proto.wire.ClientInitiatedCommandActionHandler", "IssueCommand"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzks.zzi()));
                        zzazvVarZza.zzc(zzbuu.zza(zzkc.zzj()));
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
