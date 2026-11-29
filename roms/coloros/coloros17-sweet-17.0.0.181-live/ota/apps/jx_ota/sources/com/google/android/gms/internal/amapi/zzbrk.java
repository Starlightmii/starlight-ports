package com.google.android.gms.internal.amapi;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
final class zzbrk extends zzbrj {
    private final AtomicIntegerFieldUpdater zza;

    public /* synthetic */ zzbrk(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, zzbrm zzbrmVar) {
        super(null);
        this.zza = atomicIntegerFieldUpdater;
    }

    @Override // com.google.android.gms.internal.amapi.zzbrj
    public final void zza(zzbrn zzbrnVar, int i9) {
        this.zza.set(zzbrnVar, 0);
    }

    @Override // com.google.android.gms.internal.amapi.zzbrj
    public final boolean zzb(zzbrn zzbrnVar, int i9, int i10) {
        return this.zza.compareAndSet(zzbrnVar, 0, -1);
    }
}
