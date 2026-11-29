package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
final class zzbvl implements zzbbk {
    private final zzbvj zza;

    public zzbvl(zzbvj zzbvjVar, boolean z10) {
        this.zza = zzbvjVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbbk
    public final zzbbi zza(zzbbj zzbbjVar, zzazu zzazuVar) {
        y.f("asyncUnaryRequestCall is only for clientSendsOneMessage methods", zzbbjVar.zzb().zzb().zza());
        zzbvg zzbvgVar = new zzbvg(zzbbjVar, false);
        zzbbjVar.zzd(2);
        return new zzbvk(this, zzbvgVar, zzbbjVar);
    }
}
