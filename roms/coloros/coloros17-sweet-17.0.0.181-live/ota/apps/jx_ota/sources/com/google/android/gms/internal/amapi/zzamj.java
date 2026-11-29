package com.google.android.gms.internal.amapi;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzamj implements Iterator {
    final /* synthetic */ zzamk zza;
    private final zzakv zzb;
    private int zzc;
    private int zzd;

    public /* synthetic */ zzamj(zzamk zzamkVar, zzakv zzakvVar, int i9, zzamm zzammVar) {
        Objects.requireNonNull(zzamkVar);
        this.zza = zzamkVar;
        this.zzb = zzakvVar;
        int i10 = i9 & 31;
        this.zzc = i10;
        this.zzd = i9 >>> (i10 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzc >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objZze = this.zzb.zze(this.zza.zzj(this.zzc));
        int i9 = this.zzd;
        if (i9 != 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i9) + 1;
            this.zzd >>>= iNumberOfTrailingZeros;
            this.zzc += iNumberOfTrailingZeros;
        } else {
            this.zzc = -1;
        }
        return objZze;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
