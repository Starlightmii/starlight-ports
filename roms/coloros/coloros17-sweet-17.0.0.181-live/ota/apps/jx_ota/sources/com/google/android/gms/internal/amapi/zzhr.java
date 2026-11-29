package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzhr extends zzhi {
    public static final zzhr zza = new zzhr();
    public static final l zzb = zzhm.zza;

    private zzhr() {
    }

    @Override // com.google.android.gms.internal.amapi.zzhi
    public final void zza(zzks from, zzip to) {
        j.g(from, "from");
        j.g(to, "to");
    }

    @Override // com.google.android.gms.internal.amapi.zzhi
    public final void zzb(zzks from, zzip to) {
        j.g(from, "from");
        j.g(to, "to");
        to.zzb(from.zzc().zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzhi
    public final void zzc(zzks from, zzip to) {
        j.g(from, "from");
        j.g(to, "to");
        to.zzc(from.zzd().zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzhi
    public final void zzd(zzks from, zzip to) {
        j.g(from, "from");
        j.g(to, "to");
        to.zzd(from.zze().zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzhi
    public final void zze(zzks from, zzip to) {
        j.g(from, "from");
        j.g(to, "to");
        to.zze(from.zzg().zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzhi
    public final void zzf(zzjb from, zzkh to) {
        j.g(from, "from");
        j.g(to, "to");
        zzkk zzkkVarZzb = zzkl.zzb();
        zzkkVarZzb.zza(from.zzc());
        to.zzc(zzkkVarZzb);
    }

    @Override // com.google.android.gms.internal.amapi.zzhi
    public final void zzg(zzjb from, zzkh to) {
        j.g(from, "from");
        j.g(to, "to");
        zzkm zzkmVarZzb = zzkn.zzb();
        zzkmVarZzb.zza(from.zzd());
        to.zze(zzkmVarZzb);
    }

    @Override // com.google.android.gms.internal.amapi.zzhi
    public final void zzh(zzjb from, zzkh to) {
        j.g(from, "from");
        j.g(to, "to");
        zzko zzkoVarZzb = zzkp.zzb();
        zzkoVarZzb.zza(from.zze());
        to.zzf(zzkoVarZzb);
    }

    @Override // com.google.android.gms.internal.amapi.zzhi
    public final void zzi(zzjb from, zzkh to) {
        j.g(from, "from");
        j.g(to, "to");
        zzkq zzkqVarZzb = zzkr.zzb();
        zzkqVarZzb.zza(from.zzg());
        to.zzg(zzkqVarZzb);
    }
}
