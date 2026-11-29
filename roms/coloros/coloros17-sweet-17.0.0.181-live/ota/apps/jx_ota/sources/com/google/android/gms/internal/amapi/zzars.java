package com.google.android.gms.internal.amapi;

import java.util.AbstractList;

/* JADX INFO: loaded from: classes.dex */
public final class zzars extends AbstractList {
    private final zzarq zza;
    private final zzarr zzb;

    public zzars(zzarq zzarqVar, zzarr zzarrVar) {
        this.zza = zzarqVar;
        this.zzb = zzarrVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        return this.zzb.zza(this.zza.zze(i9));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }
}
