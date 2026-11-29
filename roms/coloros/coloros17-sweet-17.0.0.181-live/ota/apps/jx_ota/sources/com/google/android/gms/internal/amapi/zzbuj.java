package com.google.android.gms.internal.amapi;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.channels.h;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: classes.dex */
public final class zzbuj extends zzbbi {
    final /* synthetic */ w0 zza;
    final /* synthetic */ h zzb;
    final /* synthetic */ zzbbj zzc;
    final /* synthetic */ zzbuf zzd;
    private boolean zze = true;

    public zzbuj(w0 w0Var, h hVar, zzbbj zzbbjVar, zzbuf zzbufVar) {
        this.zza = w0Var;
        this.zzb = hVar;
        this.zzc = zzbbjVar;
        this.zzd = zzbufVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zza() {
        w0 w0Var = this.zza;
        CancellationException cancellationException = new CancellationException("Cancellation received from client");
        cancellationException.initCause(null);
        w0Var.b(cancellationException);
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zzc() {
        this.zzb.f(null);
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zzd(Object obj) throws zzbcg {
        if (this.zze) {
            Object objU = this.zzb.u(obj);
            boolean z10 = objU instanceof k;
            this.zze = !z10;
            if (z10) {
                Throwable thA = l.a(objU);
                if (!(thA instanceof CancellationException)) {
                    throw new zzbcg(zzbcf.zzi.zzh("onMessage should never be called when requestsChannel is unready").zzg(thA), null);
                }
            }
        }
        if (this.zze) {
            return;
        }
        this.zzc.zzd(1);
    }

    @Override // com.google.android.gms.internal.amapi.zzbbi
    public final void zze() throws Throwable {
        this.zzd.zzb();
    }
}
