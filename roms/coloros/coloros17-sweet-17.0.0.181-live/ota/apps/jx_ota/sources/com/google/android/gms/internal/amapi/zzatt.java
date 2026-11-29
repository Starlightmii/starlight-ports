package com.google.android.gms.internal.amapi;

import androidx.view.e;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class zzatt {
    private static final zzatt zza = new zzatt(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzatt(int i9, int[] iArr, Object[] objArr, boolean z10) {
        this.zze = -1;
        this.zzb = i9;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z10;
    }

    public static zzatt zzc() {
        return zza;
    }

    public static zzatt zze(zzatt zzattVar, zzatt zzattVar2) {
        int i9 = zzattVar.zzb + zzattVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzattVar.zzc, i9);
        System.arraycopy(zzattVar2.zzc, 0, iArrCopyOf, zzattVar.zzb, zzattVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzattVar.zzd, i9);
        System.arraycopy(zzattVar2.zzd, 0, objArrCopyOf, zzattVar.zzb, zzattVar2.zzb);
        return new zzatt(i9, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzatt zzf() {
        return new zzatt(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i9) {
        int[] iArr = this.zzc;
        if (i9 > iArr.length) {
            int i10 = this.zzb;
            int i11 = (i10 / 2) + i10;
            if (i11 >= i9) {
                i9 = i11;
            }
            if (i9 < 8) {
                i9 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i9);
            this.zzd = Arrays.copyOf(this.zzd, i9);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzatt)) {
            return false;
        }
        zzatt zzattVar = (zzatt) obj;
        int i9 = this.zzb;
        if (i9 == zzattVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzattVar.zzc;
            for (int i10 = 0; i10 < i9; i10++) {
                if (iArr[i10] == iArr2[i10]) {
                }
            }
            Object[] objArr = this.zzd;
            Object[] objArr2 = zzattVar.zzd;
            int i11 = this.zzb;
            for (int i12 = 0; i12 < i11; i12++) {
                if (objArr[i12].equals(objArr2[i12])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i9 = this.zzb;
        int i10 = i9 + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i11 = 17;
        for (int i12 = 0; i12 < i9; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        int i13 = ((i10 * 31) + i11) * 31;
        Object[] objArr = this.zzd;
        int i14 = this.zzb;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return i13 + iHashCode;
    }

    public final int zza() {
        int iZzy;
        int iZzz;
        int iZzy2;
        int i9 = this.zze;
        if (i9 != -1) {
            return i9;
        }
        int iD = 0;
        for (int i10 = 0; i10 < this.zzb; i10++) {
            int i11 = this.zzc[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 == 2) {
                        int i14 = i12 << 3;
                        zzaqj zzaqjVar = (zzaqj) this.zzd[i10];
                        int iZzy3 = zzaqt.zzy(i14);
                        int iZzd = zzaqjVar.zzd();
                        iD = e.d(iZzd, iZzd, iZzy3, iD);
                    } else if (i13 == 3) {
                        int iZzy4 = zzaqt.zzy(i12 << 3);
                        iZzy = iZzy4 + iZzy4;
                        iZzz = ((zzatt) this.zzd[i10]).zza();
                    } else {
                        if (i13 != 5) {
                            throw new IllegalStateException(new zzarz("Protocol message tag had invalid wire type."));
                        }
                        ((Integer) this.zzd[i10]).getClass();
                        iZzy2 = zzaqt.zzy(i12 << 3) + 4;
                    }
                } else {
                    ((Long) this.zzd[i10]).getClass();
                    iZzy2 = zzaqt.zzy(i12 << 3) + 8;
                }
                iD = iZzy2 + iD;
            } else {
                int i15 = i12 << 3;
                long jLongValue = ((Long) this.zzd[i10]).longValue();
                iZzy = zzaqt.zzy(i15);
                iZzz = zzaqt.zzz(jLongValue);
            }
            iD = iZzz + iZzy + iD;
        }
        this.zze = iD;
        return iD;
    }

    public final int zzb() {
        int i9 = this.zze;
        if (i9 != -1) {
            return i9;
        }
        int iC = 0;
        for (int i10 = 0; i10 < this.zzb; i10++) {
            int i11 = this.zzc[i10] >>> 3;
            zzaqj zzaqjVar = (zzaqj) this.zzd[i10];
            int iZzy = zzaqt.zzy(8);
            int iZzy2 = zzaqt.zzy(i11) + zzaqt.zzy(16);
            int iZzy3 = zzaqt.zzy(24);
            int iZzd = zzaqjVar.zzd();
            iC += iZzy + iZzy + iZzy2 + e.c(iZzd, iZzd, iZzy3);
        }
        this.zze = iC;
        return iC;
    }

    public final zzatt zzd(zzatt zzattVar) {
        if (zzattVar.equals(zza)) {
            return this;
        }
        zzg();
        int i9 = this.zzb + zzattVar.zzb;
        zzm(i9);
        System.arraycopy(zzattVar.zzc, 0, this.zzc, this.zzb, zzattVar.zzb);
        System.arraycopy(zzattVar.zzd, 0, this.zzd, this.zzb, zzattVar.zzb);
        this.zzb = i9;
        return this;
    }

    public final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zzi(StringBuilder sb2, int i9) {
        for (int i10 = 0; i10 < this.zzb; i10++) {
            zzast.zzb(sb2, i9, String.valueOf(this.zzc[i10] >>> 3), this.zzd[i10]);
        }
    }

    public final void zzj(int i9, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i10 = this.zzb;
        iArr[i10] = i9;
        this.zzd[i10] = obj;
        this.zzb = i10 + 1;
    }

    public final void zzk(zzauh zzauhVar) throws IOException {
        for (int i9 = 0; i9 < this.zzb; i9++) {
            zzauhVar.zzx(this.zzc[i9] >>> 3, this.zzd[i9]);
        }
    }

    public final void zzl(zzauh zzauhVar) throws IOException {
        if (this.zzb != 0) {
            for (int i9 = 0; i9 < this.zzb; i9++) {
                int i10 = this.zzc[i9];
                Object obj = this.zzd[i9];
                int i11 = i10 & 7;
                int i12 = i10 >>> 3;
                if (i11 == 0) {
                    zzauhVar.zzt(i12, ((Long) obj).longValue());
                } else if (i11 == 1) {
                    zzauhVar.zzm(i12, ((Long) obj).longValue());
                } else if (i11 == 2) {
                    zzauhVar.zzd(i12, (zzaqj) obj);
                } else if (i11 == 3) {
                    zzauhVar.zzG(i12);
                    ((zzatt) obj).zzl(zzauhVar);
                    zzauhVar.zzh(i12);
                } else {
                    if (i11 != 5) {
                        throw new RuntimeException(new zzarz("Protocol message tag had invalid wire type."));
                    }
                    zzauhVar.zzk(i12, ((Integer) obj).intValue());
                }
            }
        }
    }

    private zzatt() {
        this(0, new int[8], new Object[8], true);
    }
}
