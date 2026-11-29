package com.google.android.gms.internal.amapi;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzami extends AbstractSet {
    final /* synthetic */ zzamk zza;

    public zzami(zzamk zzamkVar) {
        Objects.requireNonNull(zzamkVar);
        this.zza = zzamkVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzamh(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.zzd;
    }
}
