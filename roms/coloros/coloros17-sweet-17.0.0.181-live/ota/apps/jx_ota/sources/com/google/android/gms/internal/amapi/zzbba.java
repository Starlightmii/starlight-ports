package com.google.android.gms.internal.amapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class zzbba implements zzbbc {
    final int zza;
    final zzbbc[] zzb;
    private final int zzc;

    private zzbba(int i9, zzbbc[] zzbbcVarArr, int i10) {
        this.zza = i9;
        this.zzb = zzbbcVarArr;
        this.zzc = i10;
    }

    public static zzbbc zzd(zzbbc zzbbcVar, int i9, zzbbc zzbbcVar2, int i10, int i11) {
        int i12 = (i9 >>> i11) & 31;
        int i13 = (i10 >>> i11) & 31;
        int i14 = 1 << i12;
        int i15 = 1 << i13;
        if (i14 == i15) {
            zzbbc zzbbcVarZzd = zzd(zzbbcVar, i9, zzbbcVar2, i10, i11 + 5);
            return new zzbba(i14, new zzbbc[]{zzbbcVarZzd}, ((zzbba) zzbbcVarZzd).zzc);
        }
        zzbbc zzbbcVar3 = i12 > i13 ? zzbbcVar : zzbbcVar2;
        if (i12 > i13) {
            zzbbcVar = zzbbcVar2;
        }
        return new zzbba(i14 | i15, new zzbbc[]{zzbbcVar, zzbbcVar3}, zzbbcVar.zza() + zzbbcVar3.zza());
    }

    private final int zze(int i9) {
        return Integer.bitCount(this.zza & (i9 - 1));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CompressedIndex(");
        sb2.append("bitmap=" + Integer.toBinaryString(this.zza) + " ");
        for (zzbbc zzbbcVar : this.zzb) {
            sb2.append(zzbbcVar);
            sb2.append(" ");
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzbbc
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzbbc
    public final zzbbc zzb(Object obj, Object obj2, int i9, int i10) {
        int i11 = this.zza;
        int i12 = 1 << ((i9 >>> i10) & 31);
        int iZze = zze(i12);
        if ((i11 & i12) != 0) {
            zzbbc[] zzbbcVarArr = this.zzb;
            zzbbc[] zzbbcVarArr2 = (zzbbc[]) Arrays.copyOf(zzbbcVarArr, zzbbcVarArr.length);
            zzbbc zzbbcVarZzb = zzbbcVarArr[iZze].zzb(obj, obj2, i9, i10 + 5);
            zzbbcVarArr2[iZze] = zzbbcVarZzb;
            return new zzbba(i11, zzbbcVarArr2, (this.zzc + zzbbcVarZzb.zza()) - zzbbcVarArr[iZze].zza());
        }
        int i13 = i11 | i12;
        zzbbc[] zzbbcVarArr3 = this.zzb;
        int length = zzbbcVarArr3.length;
        zzbbc[] zzbbcVarArr4 = new zzbbc[length + 1];
        System.arraycopy(zzbbcVarArr3, 0, zzbbcVarArr4, 0, iZze);
        zzbbcVarArr4[iZze] = new zzbbb(obj, obj2);
        System.arraycopy(zzbbcVarArr3, iZze, zzbbcVarArr4, iZze + 1, length - iZze);
        return new zzbba(i13, zzbbcVarArr4, this.zzc + 1);
    }

    @Override // com.google.android.gms.internal.amapi.zzbbc
    public final Object zzc(Object obj, int i9, int i10) {
        int i11 = 1 << ((i9 >>> i10) & 31);
        if ((this.zza & i11) == 0) {
            return null;
        }
        return this.zzb[zze(i11)].zzc(obj, i9, i10 + 5);
    }
}
