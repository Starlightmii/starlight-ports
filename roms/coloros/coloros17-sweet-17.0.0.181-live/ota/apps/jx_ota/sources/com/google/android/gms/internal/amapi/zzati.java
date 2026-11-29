package com.google.android.gms.internal.amapi;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzati implements Iterator {
    final /* synthetic */ zzatl zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    public /* synthetic */ zzati(zzatl zzatlVar, zzatk zzatkVar) {
        Objects.requireNonNull(zzatlVar);
        this.zza = zzatlVar;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzc.entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i9 = this.zzb + 1;
        zzatl zzatlVar = this.zza;
        if (i9 >= zzatlVar.zzb) {
            return !zzatlVar.zzc.isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i9 = this.zzb + 1;
        this.zzb = i9;
        zzatl zzatlVar = this.zza;
        return i9 < zzatlVar.zzb ? (zzath) zzatlVar.zza[i9] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzc = false;
        zzatl zzatlVar = this.zza;
        zzatlVar.zzo();
        int i9 = this.zzb;
        if (i9 >= zzatlVar.zzb) {
            zza().remove();
        } else {
            this.zzb = i9 - 1;
            zzatlVar.zzm(i9);
        }
    }
}
