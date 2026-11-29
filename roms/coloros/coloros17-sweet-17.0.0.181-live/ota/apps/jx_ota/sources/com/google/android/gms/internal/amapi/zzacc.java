package com.google.android.gms.internal.amapi;

import com.google.common.base.l;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
final class zzacc extends l {
    public static final zzacc zza = new zzacc();

    private zzacc() {
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzaik wire = (zzaik) obj;
        j.g(wire, "wire");
        zzadt zzadtVarZza = wire.zza();
        j.f(zzadtVarZza, "getSystemUpdate(...)");
        return zzadtVarZza;
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzadt model = (zzadt) obj;
        j.g(model, "model");
        zzaim zzaimVarZza = zzail.zza(zzaik.zzb());
        zzaimVarZza.zzb(model);
        return zzaimVarZza.zza();
    }
}
