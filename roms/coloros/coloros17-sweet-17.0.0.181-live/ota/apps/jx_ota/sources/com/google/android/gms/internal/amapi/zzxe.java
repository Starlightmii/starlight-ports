package com.google.android.gms.internal.amapi;

import kotlin.Result;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.g;

/* JADX INFO: loaded from: classes.dex */
public final class zzxe implements zzo {
    final /* synthetic */ g zza;

    public zzxe(g gVar) {
        this.zza = gVar;
    }

    private final void zzh(zzxk zzxkVar) {
        g gVar = this.zza;
        if (gVar.a()) {
            if (!(zzxkVar instanceof zzxh) || ((zzxh) zzxkVar).zza() != zzy.PLAY_STORE_SELF_UPDATE_TIMEOUT) {
                gVar.resumeWith(Result.m48constructorimpl(zzxkVar));
            } else {
                zzxf.zzb.zzb("Phonesky update timed out");
                gVar.resumeWith(Result.m48constructorimpl(zzxj.zza));
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zza(zzz step) {
        j.g(step, "step");
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzb(zzy error) {
        j.g(error, "error");
        zzajh zzajhVar = zzxf.zzb;
        error.toString();
        zzajhVar.zzd("Phonesky update failed with error: ".concat(String.valueOf(error)));
        zzh(new zzxh(error, null));
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzc(float f3) {
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzd(zzz step) {
        j.g(step, "step");
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zze(zzy statusCode) {
        j.g(statusCode, "statusCode");
        zzajh zzajhVar = zzxf.zzb;
        statusCode.toString();
        zzajhVar.zzd("Phonesky update failed with error: ".concat(String.valueOf(statusCode)));
        zzh(new zzxh(statusCode, null));
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzf(zzy statusCode, Throwable throwable) {
        j.g(statusCode, "statusCode");
        j.g(throwable, "throwable");
        zzajh zzajhVar = zzxf.zzb;
        statusCode.toString();
        zzajhVar.zze("Phonesky update failed with error: ".concat(String.valueOf(statusCode)), throwable);
        zzh(new zzxh(statusCode, throwable));
    }

    @Override // com.google.android.gms.internal.amapi.zzo
    public final void zzg() {
        zzh(zzxi.zza);
    }
}
