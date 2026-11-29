package com.google.android.gms.internal.amapi;

import androidx.view.e;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class zzasf extends zzapv implements RandomAccess, zzart, zzasz {
    private static final long[] zza;
    private long[] zzb;
    private int zzc;

    static {
        long[] jArr = new long[0];
        zza = jArr;
        new zzasf(jArr, 0, false);
    }

    public zzasf() {
        this(zza, 0, true);
    }

    private static int zzh(int i9) {
        return Math.max(((i9 * 3) / 2) + 1, 10);
    }

    private final String zzi(int i9) {
        return e.g(i9, "Index:", this.zzc, ", Size:");
    }

    private final void zzj(int i9) {
        if (i9 < 0 || i9 >= this.zzc) {
            throw new IndexOutOfBoundsException(zzi(i9));
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i9, Object obj) {
        int i10;
        long jLongValue = ((Long) obj).longValue();
        zza();
        if (i9 < 0 || i9 > (i10 = this.zzc)) {
            throw new IndexOutOfBoundsException(zzi(i9));
        }
        int i11 = i9 + 1;
        long[] jArr = this.zzb;
        int length = jArr.length;
        if (i10 < length) {
            System.arraycopy(jArr, i9, jArr, i11, i10 - i9);
        } else {
            long[] jArr2 = new long[zzh(length)];
            System.arraycopy(this.zzb, 0, jArr2, 0, i9);
            System.arraycopy(this.zzb, i9, jArr2, i11, this.zzc - i9);
            this.zzb = jArr2;
        }
        this.zzb[i9] = jLongValue;
        this.zzc++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zza();
        collection.getClass();
        if (!(collection instanceof zzasf)) {
            return super.addAll(collection);
        }
        zzasf zzasfVar = (zzasf) collection;
        int i9 = zzasfVar.zzc;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.zzc;
        if (CborTagType.MAX_VALUE - i10 < i9) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i9;
        long[] jArr = this.zzb;
        if (i11 > jArr.length) {
            this.zzb = Arrays.copyOf(jArr, i11);
        }
        System.arraycopy(zzasfVar.zzb, 0, this.zzb, this.zzc, zzasfVar.zzc);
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
        if (!(obj instanceof zzasf)) {
            return super.equals(obj);
        }
        zzasf zzasfVar = (zzasf) obj;
        if (this.zzc != zzasfVar.zzc) {
            return false;
        }
        long[] jArr = zzasfVar.zzb;
        for (int i9 = 0; i9 < this.zzc; i9++) {
            if (this.zzb[i9] != jArr[i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i9) {
        zzj(i9);
        return Long.valueOf(this.zzb[i9]);
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i9 = 1;
        for (int i10 = 0; i10 < this.zzc; i10++) {
            long j2 = this.zzb[i10];
            byte[] bArr = zzaru.zza;
            i9 = (i9 * 31) + ((int) (j2 ^ (j2 >>> 32)));
        }
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i9 = this.zzc;
        for (int i10 = 0; i10 < i9; i10++) {
            if (this.zzb[i10] == jLongValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i9) {
        zza();
        zzj(i9);
        long[] jArr = this.zzb;
        long j2 = jArr[i9];
        int i10 = this.zzc;
        if (i9 < i10 - 1) {
            System.arraycopy(jArr, i9 + 1, jArr, i9, (i10 - i9) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i9, int i10) {
        zza();
        if (i10 < i9) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.zzb;
        System.arraycopy(jArr, i10, jArr, i9, this.zzc - i10);
        this.zzc -= i10 - i9;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i9, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        zza();
        zzj(i9);
        long[] jArr = this.zzb;
        long j2 = jArr[i9];
        jArr[i9] = jLongValue;
        return Long.valueOf(j2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzart
    public final /* bridge */ /* synthetic */ zzart zzd(int i9) {
        if (i9 >= this.zzc) {
            return new zzasf(i9 == 0 ? zza : Arrays.copyOf(this.zzb, i9), this.zzc, true);
        }
        throw new IllegalArgumentException();
    }

    public final long zze(int i9) {
        zzj(i9);
        return this.zzb[i9];
    }

    public final void zzf(long j2) {
        zza();
        int i9 = this.zzc;
        int length = this.zzb.length;
        if (i9 == length) {
            long[] jArr = new long[zzh(length)];
            System.arraycopy(this.zzb, 0, jArr, 0, this.zzc);
            this.zzb = jArr;
        }
        long[] jArr2 = this.zzb;
        int i10 = this.zzc;
        this.zzc = i10 + 1;
        jArr2[i10] = j2;
    }

    public final void zzg(int i9) {
        int length = this.zzb.length;
        if (i9 <= length) {
            return;
        }
        if (length == 0) {
            this.zzb = new long[Math.max(i9, 10)];
            return;
        }
        while (length < i9) {
            length = zzh(length);
        }
        this.zzb = Arrays.copyOf(this.zzb, length);
    }

    private zzasf(long[] jArr, int i9, boolean z10) {
        super(z10);
        this.zzb = jArr;
        this.zzc = i9;
    }

    @Override // com.google.android.gms.internal.amapi.zzapv, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzf(((Long) obj).longValue());
        return true;
    }
}
