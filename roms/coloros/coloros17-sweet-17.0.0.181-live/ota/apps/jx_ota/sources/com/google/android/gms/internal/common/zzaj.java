package com.google.android.gms.internal.common;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzaj extends zzah {
    static final zzah zza = new zzaj(new Object[0], 0);
    public final transient int c;
    final transient Object[] zzb;

    public zzaj(Object[] objArr, int i9) {
        this.zzb = objArr;
        this.c = i9;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        hg.c.X(i9, this.c);
        Object obj = this.zzb[i9];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final Object[] zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final int zzd() {
        return this.c;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.common.zzah, com.google.android.gms.internal.common.zzac
    public final int zzg(Object[] objArr, int i9) {
        Object[] objArr2 = this.zzb;
        int i10 = this.c;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }
}
