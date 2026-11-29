package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public final class zzjh {
    private static volatile zzazz zza;
    private static volatile zzbbx zzb;

    private zzjh() {
    }

    public static zzazz zza() {
        zzazz zzazzVarZzf = zza;
        if (zzazzVarZzf == null) {
            synchronized (zzjh.class) {
                try {
                    zzazzVarZzf = zza;
                    if (zzazzVarZzf == null) {
                        zzazv zzazvVarZza = zzazz.zza(null, null);
                        zzazvVarZza.zze(zzazx.UNARY);
                        zzazvVarZza.zza(zzazz.zzg("com.google.android.managementapi.commands.proto.wire.AmapiInitiatedCommandActionHandler", "CommandStatusChanged"));
                        zzazvVarZza.zzd(true);
                        zzazvVarZza.zzb(zzbuu.zza(zzkc.zzj()));
                        zzazvVarZza.zzc(zzbuu.zza(zzke.zzb()));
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

    public static final zzbbq zzb(zzjf zzjfVar) {
        zzbbx zzbbxVarZzc = zzb;
        if (zzbbxVarZzc == null) {
            synchronized (zzjh.class) {
                try {
                    zzbbxVarZzc = zzb;
                    if (zzbbxVarZzc == null) {
                        zzbbv zzbbvVarZza = zzbbx.zza("com.google.android.managementapi.commands.proto.wire.AmapiInitiatedCommandActionHandler");
                        zzbbvVarZza.zzb(zza());
                        zzbbxVarZzc = zzbbvVarZza.zzc();
                        zzb = zzbbxVarZzc;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        zzbbo zzbboVarZza = zzbbq.zza(zzbbxVarZzc);
        zzazz zzazzVarZza = zza();
        zzbbk zzbbkVarZza = zzbvm.zza(new zzjg(zzjfVar, 0));
        y.l(zzazzVarZza, "method must not be null");
        y.l(zzbbkVarZza, "handler must not be null");
        zzbboVarZza.zza(zzbbn.zzc(zzazzVarZza, zzbbkVarZza));
        return zzbboVarZza.zzb();
    }
}
