package com.google.android.gms.internal.amapi;

import androidx.view.e;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class zzaqq extends zzaqt {
    private final byte[] zzc;
    private final int zzd;
    private int zze;

    public zzaqq(byte[] bArr, int i9, int i10) {
        super(null);
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int i11 = i9 + i10;
        int length = bArr.length;
        if ((i9 | i10 | (length - i11)) >= 0) {
            this.zzc = bArr;
            this.zze = i9;
            this.zzd = i11;
        } else {
            Locale locale = Locale.US;
            StringBuilder sbT = e.t("Array range is invalid. Buffer.length=", length, ", offset=", i9, ", length=");
            sbT.append(i10);
            throw new IllegalArgumentException(sbT.toString());
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final int zza() {
        return this.zzd - this.zze;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzb(byte b4) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i9 = this.zze;
        try {
            int i10 = i9 + 1;
            try {
                this.zzc[i9] = b4;
                this.zze = i10;
            } catch (IndexOutOfBoundsException e3) {
                indexOutOfBoundsException = e3;
                i9 = i10;
                throw new zzaqr(i9, this.zzd, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e10) {
            indexOutOfBoundsException = e10;
        }
    }

    public final void zzc(byte[] bArr, int i9, int i10) throws IOException {
        try {
            System.arraycopy(bArr, i9, this.zzc, this.zze, i10);
            this.zze += i10;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzaqr(this.zze, this.zzd, i10, e3);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzd(int i9, boolean z10) throws IOException {
        zzu(i9 << 3);
        zzb(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zze(byte[] bArr, int i9, int i10) throws IOException {
        zzu(i10);
        zzc(bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzf(int i9, zzaqj zzaqjVar) throws IOException {
        zzu((i9 << 3) | 2);
        zzg(zzaqjVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzg(zzaqj zzaqjVar) throws IOException {
        zzu(zzaqjVar.zzd());
        zzaqjVar.zzh(this);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzh(int i9, int i10) throws IOException {
        zzu((i9 << 3) | 5);
        zzi(i10);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzi(int i9) throws IOException {
        int i10 = this.zze;
        try {
            byte[] bArr = this.zzc;
            bArr[i10] = (byte) i9;
            bArr[i10 + 1] = (byte) (i9 >> 8);
            bArr[i10 + 2] = (byte) (i9 >> 16);
            bArr[i10 + 3] = (byte) (i9 >> 24);
            this.zze = i10 + 4;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzaqr(i10, this.zzd, 4, e3);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzj(int i9, long j2) throws IOException {
        zzu((i9 << 3) | 1);
        zzk(j2);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzk(long j2) throws IOException {
        int i9 = this.zze;
        try {
            byte[] bArr = this.zzc;
            bArr[i9] = (byte) j2;
            bArr[i9 + 1] = (byte) (j2 >> 8);
            bArr[i9 + 2] = (byte) (j2 >> 16);
            bArr[i9 + 3] = (byte) (j2 >> 24);
            bArr[i9 + 4] = (byte) (j2 >> 32);
            bArr[i9 + 5] = (byte) (j2 >> 40);
            bArr[i9 + 6] = (byte) (j2 >> 48);
            bArr[i9 + 7] = (byte) (j2 >> 56);
            this.zze = i9 + 8;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzaqr(i9, this.zzd, 8, e3);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzl(int i9, int i10) throws IOException {
        zzu(i9 << 3);
        zzm(i10);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzm(int i9) throws IOException {
        if (i9 >= 0) {
            zzu(i9);
        } else {
            zzw(i9);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzn(zzasr zzasrVar) throws IOException {
        zzu(zzasrVar.zzar());
        zzasrVar.zzaM(this);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzo(int i9, zzasr zzasrVar) throws IOException {
        zzu(11);
        zzt(2, i9);
        zzu(26);
        zzn(zzasrVar);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzp(int i9, zzaqj zzaqjVar) throws IOException {
        zzu(11);
        zzt(2, i9);
        zzf(3, zzaqjVar);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzq(int i9, String str) throws IOException {
        zzu((i9 << 3) | 2);
        zzr(str);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzr(String str) throws IOException {
        int i9 = this.zze;
        try {
            int iZzy = zzaqt.zzy(str.length() * 3);
            int iZzy2 = zzaqt.zzy(str.length());
            if (iZzy2 != iZzy) {
                zzu(zzaue.zzb(str));
                byte[] bArr = this.zzc;
                int i10 = this.zze;
                this.zze = zzaue.zza(str, bArr, i10, bArr.length - i10);
                return;
            }
            int i11 = i9 + iZzy2;
            this.zze = i11;
            byte[] bArr2 = this.zzc;
            int iZza = zzaue.zza(str, bArr2, i11, bArr2.length - i11);
            this.zze = i9;
            zzu((iZza - i9) - iZzy2);
            this.zze = iZza;
        } catch (IndexOutOfBoundsException e3) {
            throw new zzaqr(e3);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzs(int i9, int i10) throws IOException {
        zzu((i9 << 3) | i10);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzt(int i9, int i10) throws IOException {
        zzu(i9 << 3);
        zzu(i10);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzu(int i9) throws IOException {
        int i10;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i11 = this.zze;
        while ((i9 & (-128)) != 0) {
            try {
                i10 = i11 + 1;
                try {
                    this.zzc[i11] = (byte) (i9 | 128);
                    i9 >>>= 7;
                    i11 = i10;
                } catch (IndexOutOfBoundsException e3) {
                    indexOutOfBoundsException = e3;
                    i11 = i10;
                    throw new zzaqr(i11, this.zzd, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e10) {
                indexOutOfBoundsException = e10;
                throw new zzaqr(i11, this.zzd, 1, indexOutOfBoundsException);
            }
        }
        i10 = i11 + 1;
        this.zzc[i11] = (byte) i9;
        this.zze = i10;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzv(int i9, long j2) throws IOException {
        zzu(i9 << 3);
        zzw(j2);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqt
    public final void zzw(long j2) throws IOException {
        int i9;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.zze;
        if (!zzaqt.zzc || this.zzd - i10 < 10) {
            while ((j2 & (-128)) != 0) {
                try {
                    int i11 = i10 + 1;
                    try {
                        this.zzc[i10] = (byte) (((int) j2) | 128);
                        j2 >>>= 7;
                        i10 = i11;
                    } catch (IndexOutOfBoundsException e3) {
                        e = e3;
                        i10 = i11;
                        indexOutOfBoundsException = e;
                        throw new zzaqr(i10, this.zzd, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e10) {
                    e = e10;
                }
            }
            i9 = i10 + 1;
            try {
                this.zzc[i10] = (byte) j2;
            } catch (IndexOutOfBoundsException e11) {
                indexOutOfBoundsException = e11;
                i10 = i9;
                throw new zzaqr(i10, this.zzd, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j2 & (-128)) != 0) {
                zzatz.zzn(this.zzc, i10, (byte) (((int) j2) | 128));
                j2 >>>= 7;
                i10++;
            }
            i9 = i10 + 1;
            zzatz.zzn(this.zzc, i10, (byte) j2);
        }
        this.zze = i9;
    }
}
