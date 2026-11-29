package com.google.android.gms.internal.amapi;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class zzamk extends zzamn {
    private final zzalu zza;
    private final zzalu zzb;
    private final int[] zzc;
    private final int zzd;

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    public /* synthetic */ zzamk(zzalu zzaluVar, zzalu zzaluVar2, zzamm zzammVar) {
        super(null);
        this.zza = zzaluVar;
        this.zzb = zzaluVar2;
        int iZza = zzaluVar2.zza();
        zzaog.zzc(iZza <= 28, "metadata size too large");
        int[] iArr = new int[iZza];
        this.zzc = iArr;
        long j2 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < iArr.length) {
            zzakv zzakvVarZzi = zzi(i9);
            long jZzc = zzakvVarZzi.zzc() | j2;
            if (jZzc == j2) {
                int i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        i11 = -1;
                        break;
                    } else if (zzakvVarZzi.equals(zzi(iArr[i11] & 31))) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 != -1) {
                    iArr[i11] = zzakvVarZzi.zzi() ? iArr[i11] | (1 << (i9 + 4)) : i9;
                } else {
                    iArr[i10] = i9;
                    i10++;
                }
            } else {
                iArr[i10] = i9;
                i10++;
            }
            i9++;
            j2 = jZzc;
        }
        this.zzd = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzakv zzi(int i9) {
        zzalu zzaluVar = this.zza;
        int iZza = zzaluVar.zza();
        return i9 >= iZza ? this.zzb.zzb(i9 - iZza) : zzaluVar.zzb(i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzj(int i9) {
        zzalu zzaluVar = this.zza;
        int iZza = zzaluVar.zza();
        return i9 >= iZza ? this.zzb.zzd(i9 - iZza) : zzaluVar.zzd(i9);
    }

    @Override // com.google.android.gms.internal.amapi.zzamn
    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.amapi.zzamn
    public final Set zzb() {
        return new zzami(this);
    }

    @Override // com.google.android.gms.internal.amapi.zzamn
    public final void zzc(zzamc zzamcVar, Object obj) {
        for (int i9 = 0; i9 < this.zzd; i9++) {
            int i10 = this.zzc[i9];
            zzakv zzakvVarZzi = zzi(i10 & 31);
            if (zzakvVarZzi.zzi()) {
                zzamcVar.zzb(zzakvVarZzi, new zzamj(this, zzakvVarZzi, i10, null), obj);
            } else {
                zzamcVar.zza(zzakvVarZzi, zzakvVarZzi.zze(zzj(i10)), obj);
            }
        }
    }
}
