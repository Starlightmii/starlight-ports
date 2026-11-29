package com.google.android.gms.internal.amapi;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzanq extends AbstractSet {
    final int zza;
    final /* synthetic */ zzanr zzb;

    public zzanq(zzanr zzanrVar, int i9) {
        Objects.requireNonNull(zzanrVar);
        this.zzb = zzanrVar;
        this.zza = i9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.zzb.zzb, zzb(), zza(), obj, this.zza == -1 ? zzanr.zza : zzant.zza) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzanp(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return zza() - zzb();
    }

    public final int zza() {
        return this.zzb.zzc[this.zza + 1];
    }

    public final int zzb() {
        int i9 = this.zza;
        if (i9 == -1) {
            return 0;
        }
        return this.zzb.zzc[i9];
    }

    public final Object zzc(int i9) {
        return this.zzb.zzb[zzb() + i9];
    }
}
