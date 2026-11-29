package com.google.android.gms.internal.amapi;

import androidx.view.e;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class zzapz extends zzapv implements RandomAccess, zzart, zzasz {
    private static final boolean[] zza;
    private boolean[] zzb;
    private int zzc;

    static {
        boolean[] zArr = new boolean[0];
        zza = zArr;
        new zzapz(zArr, 0, false);
    }

    public zzapz() {
        this(zza, 0, true);
    }

    private static int zzg(int i9) {
        return Math.max(((i9 * 3) / 2) + 1, 10);
    }

    private final String zzh(int i9) {
        return e.g(i9, "Index:", this.zzc, ", Size:");
    }

    private final void zzi(int i9) {
        if (i9 < 0 || i9 >= this.zzc) {
            throw new IndexOutOfBoundsException(zzh(i9));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i9, Object obj) {
        int i10;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zza();
        if (i9 < 0 || i9 > (i10 = this.zzc)) {
            throw new IndexOutOfBoundsException(zzh(i9));
        }
        int i11 = i9 + 1;
        boolean[] zArr = this.zzb;
        int length = zArr.length;
        if (i10 < length) {
            System.arraycopy(zArr, i9, zArr, i11, i10 - i9);
        } else {
            boolean[] zArr2 = new boolean[zzg(length)];
            System.arraycopy(this.zzb, 0, zArr2, 0, i9);
            System.arraycopy(this.zzb, i9, zArr2, i11, this.zzc - i9);
            this.zzb = zArr2;
        }
        this.zzb[i9] = zBooleanValue;
        this.zzc++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zza();
        collection.getClass();
        if (!(collection instanceof zzapz)) {
            return super.addAll(collection);
        }
        zzapz zzapzVar = (zzapz) collection;
        int i9 = zzapzVar.zzc;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.zzc;
        if (CborTagType.MAX_VALUE - i10 < i9) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i9;
        boolean[] zArr = this.zzb;
        if (i11 > zArr.length) {
            this.zzb = Arrays.copyOf(zArr, i11);
        }
        System.arraycopy(zzapzVar.zzb, 0, this.zzb, this.zzc, zzapzVar.zzc);
        this.zzc = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzapz)) {
            return super.equals(obj);
        }
        zzapz zzapzVar = (zzapz) obj;
        if (this.zzc != zzapzVar.zzc) {
            return false;
        }
        boolean[] zArr = zzapzVar.zzb;
        for (int i9 = 0; i9 < this.zzc; i9++) {
            if (this.zzb[i9] != zArr[i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i9) {
        zzi(i9);
        return Boolean.valueOf(this.zzb[i9]);
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iZza = 1;
        for (int i9 = 0; i9 < this.zzc; i9++) {
            iZza = (iZza * 31) + zzaru.zza(this.zzb[i9]);
        }
        return iZza;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i9 = this.zzc;
        for (int i10 = 0; i10 < i9; i10++) {
            if (this.zzb[i10] == zBooleanValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i9) {
        zza();
        zzi(i9);
        boolean[] zArr = this.zzb;
        boolean z10 = zArr[i9];
        int i10 = this.zzc;
        if (i9 < i10 - 1) {
            System.arraycopy(zArr, i9 + 1, zArr, i9, (i10 - i9) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i9, int i10) {
        zza();
        if (i10 < i9) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.zzb;
        System.arraycopy(zArr, i10, zArr, i9, this.zzc - i10);
        this.zzc -= i10 - i9;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i9, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zza();
        zzi(i9);
        boolean[] zArr = this.zzb;
        boolean z10 = zArr[i9];
        zArr[i9] = zBooleanValue;
        return Boolean.valueOf(z10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzart
    public final /* bridge */ /* synthetic */ zzart zzd(int i9) {
        if (i9 >= this.zzc) {
            return new zzapz(i9 == 0 ? zza : Arrays.copyOf(this.zzb, i9), this.zzc, true);
        }
        throw new IllegalArgumentException();
    }

    public final void zze(boolean z10) {
        zza();
        int i9 = this.zzc;
        int length = this.zzb.length;
        if (i9 == length) {
            boolean[] zArr = new boolean[zzg(length)];
            System.arraycopy(this.zzb, 0, zArr, 0, this.zzc);
            this.zzb = zArr;
        }
        boolean[] zArr2 = this.zzb;
        int i10 = this.zzc;
        this.zzc = i10 + 1;
        zArr2[i10] = z10;
    }

    public final boolean zzf(int i9) {
        zzi(i9);
        return this.zzb[i9];
    }

    private zzapz(boolean[] zArr, int i9, boolean z10) {
        super(z10);
        this.zzb = zArr;
        this.zzc = i9;
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zze(((Boolean) obj).booleanValue());
        return true;
    }
}
