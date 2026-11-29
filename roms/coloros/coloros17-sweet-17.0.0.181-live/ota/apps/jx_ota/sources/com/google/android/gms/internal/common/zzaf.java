package com.google.android.gms.internal.common;

/* JADX INFO: loaded from: classes.dex */
final class zzaf extends zzah {
    public final transient zzah c;

    public zzaf(zzah zzahVar) {
        this.c = zzahVar;
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.c.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i9) {
        zzah zzahVar = this.c;
        hg.c.X(i9, zzahVar.size());
        return zzahVar.get((zzahVar.size() - 1) - i9);
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final int indexOf(Object obj) {
        zzah zzahVar = this.c;
        int iLastIndexOf = zzahVar.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (zzahVar.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final int lastIndexOf(Object obj) {
        zzah zzahVar = this.c;
        int iIndexOf = zzahVar.indexOf(obj);
        if (iIndexOf >= 0) {
            return (zzahVar.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final boolean zzf() {
        return this.c.zzf();
    }

    @Override // com.google.android.gms.internal.common.zzah
    public final zzah zzh() {
        return this.c;
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    /* JADX INFO: renamed from: zzi */
    public final zzah subList(int i9, int i10) {
        zzah zzahVar = this.c;
        hg.c.Y(i9, i10, zzahVar.size());
        return zzahVar.subList(zzahVar.size() - i10, zzahVar.size() - i9).zzh();
    }
}
