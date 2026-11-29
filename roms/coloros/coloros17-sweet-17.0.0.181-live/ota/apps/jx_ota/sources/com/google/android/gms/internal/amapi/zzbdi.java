package com.google.android.gms.internal.amapi;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.w;
import androidx.lifecycle.y;

/* JADX INFO: loaded from: classes.dex */
final class zzbdi implements w {
    final /* synthetic */ zzbbg zza;

    public zzbdi(zzbbg zzbbgVar) {
        this.zza = zzbbgVar;
    }

    @Override // androidx.lifecycle.w
    public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            yVar.getLifecycle().b(this);
            ((zzbsi) this.zza).zzl();
        }
    }
}
