package com.google.android.gms.internal.amapi;

import android.content.Context;
import android.content.ServiceConnection;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzwi implements b {
    final /* synthetic */ Context zza;
    final /* synthetic */ ServiceConnection zzb;

    public zzwi(Context context, ServiceConnection serviceConnection) {
        this.zza = context;
        this.zzb = serviceConnection;
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        try {
            this.zza.unbindService(this.zzb);
        } catch (IllegalArgumentException e3) {
            zzwk.zzc.zze("Service was not bound or already unbound", e3);
        }
        return n.f10928a;
    }
}
