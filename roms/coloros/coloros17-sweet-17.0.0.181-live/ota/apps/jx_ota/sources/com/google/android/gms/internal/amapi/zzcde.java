package com.google.android.gms.internal.amapi;

import java.util.List;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzcde {
    private final zzbyq zza;

    public final /* synthetic */ zzaui zza() {
        List listZza = this.zza.zza();
        j.f(listZza, "getSecurityPoliciesList(...)");
        return new zzaui(listZza);
    }

    public final /* synthetic */ zzbyt zzb() {
        zzarm zzarmVarZzA = this.zza.zzA();
        j.f(zzarmVarZzA, "build(...)");
        return (zzbyt) zzarmVarZzA;
    }

    public final /* synthetic */ void zzc(zzaui zzauiVar, Iterable values) {
        j.g(zzauiVar, "<this>");
        j.g(values, "values");
        this.zza.zzb(values);
    }
}
