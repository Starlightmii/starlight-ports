package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbor implements Runnable {
    final /* synthetic */ zzbpb zza;

    public zzbor(zzbpb zzbpbVar) {
        Objects.requireNonNull(zzbpbVar);
        this.zza = zzbpbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbpb zzbpbVar = this.zza;
        zzbpbVar.zzo = null;
        if (zzbpbVar.zzl.zzg()) {
            zzbpbVar.zzc();
        }
    }
}
