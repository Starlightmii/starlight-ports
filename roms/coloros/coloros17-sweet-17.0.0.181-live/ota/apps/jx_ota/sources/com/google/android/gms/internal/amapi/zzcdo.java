package com.google.android.gms.internal.amapi;

import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzcdo {
    private final zzcau zza;

    public /* synthetic */ zzcdo(zzcau zzcauVar, f fVar) {
        this.zza = zzcauVar;
    }

    public final /* synthetic */ zzaui zza() {
        List listZza = this.zza.zza();
        j.f(listZza, "getRolesList(...)");
        return new zzaui(listZza);
    }

    public final /* synthetic */ zzcbh zzb() {
        zzarm zzarmVarZzA = this.zza.zzA();
        j.f(zzarmVarZzA, "build(...)");
        return (zzcbh) zzarmVarZzA;
    }

    public final /* synthetic */ void zzc(zzaui zzauiVar, Iterable values) {
        j.g(zzauiVar, "<this>");
        j.g(values, "values");
        this.zza.zzb(values);
    }

    public final void zzd(zzcdy value) {
        j.g(value, "value");
        this.zza.zzc(value);
    }

    public final void zze(zzcay value) {
        j.g(value, "value");
        this.zza.zzd(value);
    }

    public final void zzf(zzcba value) {
        j.g(value, "value");
        this.zza.zze(value);
    }

    public final void zzg(zzcbg value) {
        j.g(value, "value");
        this.zza.zzf(value);
    }
}
