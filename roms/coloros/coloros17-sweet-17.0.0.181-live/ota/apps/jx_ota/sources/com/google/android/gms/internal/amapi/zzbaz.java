package com.google.android.gms.internal.amapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class zzbaz implements zzbbc {
    private final Object[] zza;
    private final Object[] zzb;

    private zzbaz(Object[] objArr, Object[] objArr2) {
        this.zza = objArr;
        this.zzb = objArr2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CollisionLeaf(");
        int i9 = 0;
        while (true) {
            Object[] objArr = this.zzb;
            if (i9 >= objArr.length) {
                sb2.append(")");
                return sb2.toString();
            }
            sb2.append("(key=");
            sb2.append(this.zza[i9]);
            sb2.append(" value=");
            sb2.append(objArr[i9]);
            sb2.append(") ");
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbbc
    public final int zza() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.amapi.zzbbc
    public final zzbbc zzb(Object obj, Object obj2, int i9, int i10) {
        int length;
        Object[] objArr = this.zza;
        int i11 = 0;
        int iHashCode = objArr[0].hashCode();
        if (iHashCode != i9) {
            return zzbba.zzd(new zzbbb(obj, obj2), i9, this, iHashCode, i10);
        }
        while (true) {
            length = objArr.length;
            if (i11 >= length) {
                i11 = -1;
                break;
            }
            if (objArr[i11] == obj) {
                break;
            }
            i11++;
        }
        if (i11 != -1) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            Object[] objArrCopyOf2 = Arrays.copyOf(this.zzb, length);
            objArrCopyOf[i11] = obj;
            objArrCopyOf2[i11] = obj2;
            return new zzbaz(objArrCopyOf, objArrCopyOf2);
        }
        int i12 = length + 1;
        Object[] objArr2 = this.zzb;
        Object[] objArrCopyOf3 = Arrays.copyOf(objArr, i12);
        Object[] objArrCopyOf4 = Arrays.copyOf(objArr2, i12);
        objArrCopyOf3[length] = obj;
        objArrCopyOf4[length] = obj2;
        return new zzbaz(objArrCopyOf3, objArrCopyOf4);
    }

    @Override // com.google.android.gms.internal.amapi.zzbbc
    public final Object zzc(Object obj, int i9, int i10) {
        int i11 = 0;
        while (true) {
            Object[] objArr = this.zza;
            if (i11 >= objArr.length) {
                return null;
            }
            if (objArr[i11] == obj) {
                return this.zzb[i11];
            }
            i11++;
        }
    }

    public zzbaz(Object obj, Object obj2, Object obj3, Object obj4) {
        this(new Object[]{obj, obj3}, new Object[]{obj2, obj4});
    }
}
