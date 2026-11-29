package com.google.android.gms.internal.amapi;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzku {
    private static final zzazp zza;
    private static final zzazp zzb;
    private static final zzazp zzc;
    private static final zzazp zzd;
    private static final zzazp zze;
    private static final zzazp zzf;
    private static final zzazp zzg;
    private static final zzazp zzh;

    static {
        zzazo zzazoVar = zzazu.zza;
        zzazp zzazpVarZzc = zzazp.zzc("unified_update_control_state_required", zzazoVar);
        j.f(zzazpVarZzc, "of(...)");
        zza = zzazpVarZzc;
        zzazp zzazpVarZzc2 = zzazp.zzc("transferOwnershipFailure", zzazoVar);
        j.f(zzazpVarZzc2, "of(...)");
        zzb = zzazpVarZzc2;
        zzazp zzazpVarZzc3 = zzazp.zzc("configuredNetworkRemovalFailure", zzazoVar);
        j.f(zzazpVarZzc3, "of(...)");
        zzc = zzazpVarZzc3;
        zzazp zzazpVarZzc4 = zzazp.zzc("accountSetupInvalidEnrollmentToken", zzazoVar);
        j.f(zzazpVarZzc4, "of(...)");
        zzd = zzazpVarZzc4;
        zzazp zzazpVarZzc5 = zzazp.zzc("accountSetupInvalidAdminComponent", zzazoVar);
        j.f(zzazpVarZzc5, "of(...)");
        zze = zzazpVarZzc5;
        zzazp zzazpVarZzc6 = zzazp.zzc("accountSetupInvalidNotificationReceiverComponent", zzazoVar);
        j.f(zzazpVarZzc6, "of(...)");
        zzf = zzazpVarZzc6;
        zzazp zzazpVarZzc7 = zzazp.zzc("accountSetupAttemptAlreadyInProgress", zzazoVar);
        j.f(zzazpVarZzc7, "of(...)");
        zzg = zzazpVarZzc7;
        zzazp zzazpVarZzc8 = zzazp.zzc("invalid_state_transition", zzazoVar);
        j.f(zzazpVarZzc8, "of(...)");
        zzh = zzazpVarZzc8;
    }

    public static final zzazp zza() {
        return zzg;
    }

    public static final zzazp zzb() {
        return zze;
    }

    public static final zzazp zzc() {
        return zzd;
    }

    public static final zzazp zzd() {
        return zzf;
    }

    public static final zzazp zze() {
        return zzc;
    }

    public static final zzazp zzf() {
        return zzh;
    }

    public static final zzazp zzg() {
        return zzb;
    }

    public static final zzazp zzh() {
        return zza;
    }
}
