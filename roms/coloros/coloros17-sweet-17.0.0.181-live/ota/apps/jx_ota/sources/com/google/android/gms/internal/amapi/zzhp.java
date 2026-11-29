package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzhp extends zzhg {
    public static final zzhp zza = new zzhp();
    public static final l zzb = zzho.zza;
    public static final l zzc = zzhn.zza;

    private zzhp() {
    }

    @Override // com.google.android.gms.internal.amapi.zzhg
    public final void zza(zzkc from, zzhu to) {
        j.g(from, "from");
        j.g(to, "to");
        to.zze(from.zzc().zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzhg
    public final void zzb(zzkc from, zzhu to) {
        j.g(from, "from");
        j.g(to, "to");
        to.zzf(from.zze().zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzhg
    public final void zzc(zzkc from, zzhu to) {
        j.g(from, "from");
        j.g(to, "to");
        to.zzg(from.zzg().zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzhg
    public final void zzd(zzkc from, zzhu to) {
        j.g(from, "from");
        j.g(to, "to");
        to.zzi(from.zzd().zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzhg
    public final void zze(zzim from, zzjo to) {
        j.g(from, "from");
        j.g(to, "to");
        zzjv zzjvVarZzb = zzjw.zzb();
        zzjvVarZzb.zza(from.zzc());
        to.zze(zzjvVarZzb);
    }

    @Override // com.google.android.gms.internal.amapi.zzhg
    public final void zzf(zzim from, zzjo to) {
        j.g(from, "from");
        j.g(to, "to");
        zzjx zzjxVarZzb = zzjy.zzb();
        zzjxVarZzb.zza(from.zze());
        to.zzf(zzjxVarZzb);
    }

    @Override // com.google.android.gms.internal.amapi.zzhg
    public final void zzg(zzim from, zzjo to) {
        j.g(from, "from");
        j.g(to, "to");
        zzka.zzb().zza(from.zzg());
    }

    @Override // com.google.android.gms.internal.amapi.zzhg
    public final void zzh(zzim from, zzjo to) {
        j.g(from, "from");
        j.g(to, "to");
        zzjv zzjvVarZzb = zzjw.zzb();
        zzjvVarZzb.zza(from.zzd());
        to.zzh(zzjvVarZzb);
    }
}
