package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzbz extends zzcc {
    public static final zzbz zza = new zzbz();
    public static final l zzb = zzby.zza;
    public static final l zzc = zzbw.zza;
    public static final l zzd = zzbx.zza;

    private zzbz() {
    }

    @Override // com.google.android.gms.internal.amapi.zzcc
    public final void zza(zzef from, zzcp to) {
        j.g(from, "from");
        j.g(to, "to");
        if (from.zzv()) {
            zzdx zzdxVarZzd = from.zzd();
            j.f(zzdxVarZzd, "getAddedAccountInformation(...)");
            zzcj zzcjVarZza = zzci.zza(zzcs.zzb());
            String strZzh = zzdxVarZzd.zzh();
            j.f(strZzh, "getUserId(...)");
            zzcjVarZza.zze(strZzh);
            String strZze = zzdxVarZzd.zze();
            j.f(strZze, "getDeviceId(...)");
            zzcjVarZza.zzc(strZze);
            String strZzg = zzdxVarZzd.zzg();
            j.f(strZzg, "getEmailAddress(...)");
            zzcjVarZza.zzd(strZzg);
            zzcjVarZza.zzb(zzcq.USER_AUTHENTICATED);
            to.zzb(zzcjVarZza.zza());
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzcc
    public final void zzb(zzef from, zzcp to) {
        j.g(from, "from");
        j.g(to, "to");
        if (from.zzz()) {
            zzee zzeeVarZzi = from.zzi();
            j.f(zzeeVarZzi, "getLaforgeAccountInformation(...)");
            zzcj zzcjVarZza = zzci.zza(zzcs.zzb());
            String strZzg = zzeeVarZzi.zzg();
            j.f(strZzg, "getUserId(...)");
            zzcjVarZza.zze(strZzg);
            String strZzd = zzeeVarZzi.zzd();
            j.f(strZzd, "getDeviceId(...)");
            zzcjVarZza.zzc(strZzd);
            zzcjVarZza.zzb(zzcq.ANONYMOUS);
            to.zzb(zzcjVarZza.zza());
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzcc
    public final void zzc(zzcv from, zzdy to) {
        j.g(from, "from");
        j.g(to, "to");
        zzcs zzcsVarZzg = from.zzg();
        j.f(zzcsVarZzg, "getAddedAccount(...)");
        int iOrdinal = zzcsVarZzg.zza().ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                return;
            }
            zzed builder = zzee.zza();
            j.g(builder, "builder");
            String strZzh = zzcsVarZzg.zzh();
            j.f(strZzh, "getUserId(...)");
            builder.zzb(strZzh);
            String strZze = zzcsVarZzg.zze();
            j.f(strZze, "getDeviceId(...)");
            builder.zza(strZze);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            to.zzf((zzee) zzarmVarZzA);
            return;
        }
        zzdw builder2 = zzdx.zzb();
        j.g(builder2, "builder");
        String strZzh2 = zzcsVarZzg.zzh();
        j.f(strZzh2, "getUserId(...)");
        builder2.zzd(strZzh2);
        String strZze2 = zzcsVarZzg.zze();
        j.f(strZze2, "getDeviceId(...)");
        builder2.zzb(strZze2);
        String strZzg = zzcsVarZzg.zzg();
        j.f(strZzg, "getEmailAddress(...)");
        builder2.zzc(strZzg);
        zzdv value = zzdv.USER_AUTHENTICATED;
        j.g(value, "value");
        builder2.zza(value);
        zzarm zzarmVarZzA2 = builder2.zzA();
        j.f(zzarmVarZzA2, "build(...)");
        to.zzb((zzdx) zzarmVarZzA2);
    }
}
