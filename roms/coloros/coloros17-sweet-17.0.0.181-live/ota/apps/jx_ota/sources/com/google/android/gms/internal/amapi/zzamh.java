package com.google.android.gms.internal.amapi;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzamh implements Iterator {
    final /* synthetic */ zzami zza;
    private int zzb;

    public zzamh(zzami zzamiVar) {
        Objects.requireNonNull(zzamiVar);
        this.zza = zzamiVar;
        this.zzb = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zza.zza.zzd;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        zzamk zzamkVar = this.zza.zza;
        int[] iArr = zzamkVar.zzc;
        int i9 = this.zzb;
        this.zzb = i9 + 1;
        return zzamkVar.zzi(iArr[i9] & 31);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
