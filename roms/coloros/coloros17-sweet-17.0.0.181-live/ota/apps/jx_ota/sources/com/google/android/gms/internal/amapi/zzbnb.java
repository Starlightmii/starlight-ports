package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbnb implements Runnable {
    final /* synthetic */ zzbnv zza;

    public /* synthetic */ zzbnb(zzbnv zzbnvVar, zzbnu zzbnuVar) {
        Objects.requireNonNull(zzbnvVar);
        this.zza = zzbnvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbnv zzbnvVar = this.zza;
        if (zzbnvVar.zzE == null) {
            return;
        }
        zzbnv.zzU(zzbnvVar);
    }
}
