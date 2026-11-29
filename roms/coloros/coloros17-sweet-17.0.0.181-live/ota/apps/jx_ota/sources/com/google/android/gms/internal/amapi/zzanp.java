package com.google.android.gms.internal.amapi;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzanp implements Iterator {
    final /* synthetic */ zzanq zza;
    private int zzb;

    public zzanp(zzanq zzanqVar) {
        Objects.requireNonNull(zzanqVar);
        this.zza = zzanqVar;
        this.zzb = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i9 = this.zzb;
        zzanq zzanqVar = this.zza;
        return i9 < zzanqVar.zza() - zzanqVar.zzb();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i9 = this.zzb;
        zzanq zzanqVar = this.zza;
        if (i9 >= zzanqVar.zza() - zzanqVar.zzb()) {
            throw new NoSuchElementException();
        }
        Object obj = zzanqVar.zzb.zzb[zzanqVar.zzb() + i9];
        this.zzb = i9 + 1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
