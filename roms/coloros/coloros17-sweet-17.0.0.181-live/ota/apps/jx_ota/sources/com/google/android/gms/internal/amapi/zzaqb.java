package com.google.android.gms.internal.amapi;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzaqb extends zzaqc {
    final /* synthetic */ zzaqj zza;
    private int zzb;
    private final int zzc;

    public zzaqb(zzaqj zzaqjVar) {
        Objects.requireNonNull(zzaqjVar);
        this.zza = zzaqjVar;
        this.zzb = 0;
        this.zzc = zzaqjVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqe
    public final byte zza() {
        int i9 = this.zzb;
        if (i9 >= this.zzc) {
            throw new NoSuchElementException();
        }
        this.zzb = i9 + 1;
        return this.zza.zza(i9);
    }
}
