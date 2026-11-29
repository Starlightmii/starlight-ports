package com.google.android.gms.internal.amapi;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.u6;

/* JADX INFO: loaded from: classes.dex */
final class zzbtf {
    private static final zzazh zza;
    private static final zzazh zzb;
    private static final zzazh zzc;
    private static final zzazi zzd;
    private final zzbad zze;

    static {
        zzbab zzbabVarZzc = zzbab.zzc();
        zza = zzbabVarZzc.zza("grpc.subchannel.disconnections", "EXPERIMENTAL. Number of times the selected subchannel becomes disconnected", "{disconnection}", u6.M("grpc.target"), u6.M("grpc.lb.backend_service", "grpc.lb.locality", "grpc.disconnect_error"), false);
        zzb = zzbabVarZzc.zza("grpc.subchannel.connection_attempts_succeeded", "EXPERIMENTAL. Number of successful connection attempts", "{attempt}", u6.M("grpc.target"), u6.M("grpc.lb.backend_service", "grpc.lb.locality"), false);
        zzc = zzbabVarZzc.zza("grpc.subchannel.connection_attempts_failed", "EXPERIMENTAL. Number of failed connection attempts", "{attempt}", u6.M("grpc.target"), u6.M("grpc.lb.backend_service", "grpc.lb.locality"), false);
        zzd = zzbabVarZzc.zzb("grpc.subchannel.open_connections", "EXPERIMENTAL. Number of open connections.", "{connection}", u6.M("grpc.target"), u6.M("grpc.security_level", "grpc.lb.backend_service", "grpc.lb.locality"), false);
    }

    public zzbtf(zzbad zzbadVar) {
        this.zze = zzbadVar;
    }

    public final void zza(String str, String str2, String str3) {
        this.zze.zza(zzc, 1L, ImmutableList.of(str), ImmutableList.of(str2, str3));
    }

    public final void zzb(String str, String str2, String str3, String str4) {
        zzbad zzbadVar = this.zze;
        zzbadVar.zza(zzb, 1L, ImmutableList.of(str), ImmutableList.of(str2, str3));
        zzbadVar.zzb(zzd, 1L, ImmutableList.of(str), ImmutableList.of(str4, str2, str3));
    }

    public final void zzc(String str, String str2, String str3, String str4, String str5) {
        zzbad zzbadVar = this.zze;
        zzbadVar.zza(zza, 1L, ImmutableList.of(str), ImmutableList.of(str2, str3, str4));
        zzbadVar.zzb(zzd, -1L, ImmutableList.of(str), ImmutableList.of(str5, str2, str3));
    }
}
