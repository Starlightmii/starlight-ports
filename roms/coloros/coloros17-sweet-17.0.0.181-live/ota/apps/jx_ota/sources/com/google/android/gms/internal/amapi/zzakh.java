package com.google.android.gms.internal.amapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class zzakh extends zzalu {
    private Object[] zza = new Object[8];
    private int zzb = 0;

    private final int zzh(zzakv zzakvVar) {
        for (int i9 = 0; i9 < this.zzb; i9++) {
            if (this.zza[i9 + i9].equals(zzakvVar)) {
                return i9;
            }
        }
        return -1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Metadata{");
        for (int i9 = 0; i9 < this.zzb; i9++) {
            sb2.append(" '");
            sb2.append(zzb(i9));
            sb2.append("': ");
            sb2.append(zzd(i9));
        }
        sb2.append(" }");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzalu
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzalu
    public final zzakv zzb(int i9) {
        if (i9 < this.zzb) {
            return (zzakv) this.zza[i9 + i9];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.amapi.zzalu
    public final Object zzc(zzakv zzakvVar) {
        int iZzh = zzh(zzakvVar);
        if (iZzh != -1) {
            return zzakvVar.zze(this.zza[iZzh + iZzh + 1]);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.amapi.zzalu
    public final Object zzd(int i9) {
        if (i9 < this.zzb) {
            return this.zza[i9 + i9 + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    public final void zze(zzakv zzakvVar, Object obj) {
        int iZzh;
        if (!zzakvVar.zzi() && (iZzh = zzh(zzakvVar)) != -1) {
            zzaog.zza(obj, "metadata value");
            this.zza[iZzh + iZzh + 1] = obj;
            return;
        }
        int i9 = this.zzb + 1;
        Object[] objArr = this.zza;
        int length = objArr.length;
        if (i9 + i9 > length) {
            this.zza = Arrays.copyOf(objArr, length + length);
        }
        Object[] objArr2 = this.zza;
        int i10 = this.zzb;
        zzaog.zza(zzakvVar, "metadata key");
        objArr2[i10 + i10] = zzakvVar;
        Object[] objArr3 = this.zza;
        int i11 = this.zzb;
        zzaog.zza(obj, "metadata value");
        objArr3[i11 + i11 + 1] = obj;
        this.zzb++;
    }

    public final void zzf(zzakv zzakvVar) {
        int i9;
        int iZzh = zzh(zzakvVar);
        if (iZzh >= 0) {
            int i10 = iZzh + iZzh;
            int i11 = i10 + 2;
            while (true) {
                i9 = this.zzb;
                if (i11 >= i9 + i9) {
                    break;
                }
                Object obj = this.zza[i11];
                if (!obj.equals(zzakvVar)) {
                    Object[] objArr = this.zza;
                    objArr[i10] = obj;
                    objArr[i10 + 1] = objArr[i11 + 1];
                    i10 += 2;
                }
                i11 += 2;
            }
            this.zzb = i9 - ((i11 - i10) >> 1);
            while (i10 < i11) {
                this.zza[i10] = null;
                i10++;
            }
        }
    }
}
