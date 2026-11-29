package com.google.android.gms.internal.amapi;

import kotlin.jvm.internal.j;
import kotlinx.coroutines.channels.h;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.l;

/* JADX INFO: loaded from: classes.dex */
public final class zzbtr extends zzavq {
    final /* synthetic */ h zza;
    final /* synthetic */ zzbuf zzb;

    public zzbtr(h hVar, zzbuf zzbufVar) {
        this.zza = hVar;
        this.zzb = zzbufVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzavq
    public final void zza(zzbcf status, zzazu trailersMetadata) {
        j.g(status, "status");
        j.g(trailersMetadata, "trailersMetadata");
        this.zza.f(status.zzm() ? null : new zzbcg(status, trailersMetadata));
    }

    @Override // com.google.android.gms.internal.amapi.zzavq
    public final void zzc(Object obj) throws Throwable {
        Object objU = this.zza.u(obj);
        if (objU instanceof k) {
            Throwable thA = l.a(objU);
            if (thA != null) {
                throw thA;
            }
            throw new AssertionError("onMessage should never be called until responses is ready");
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzavq
    public final void zzd() throws Throwable {
        this.zzb.zzb();
    }
}
