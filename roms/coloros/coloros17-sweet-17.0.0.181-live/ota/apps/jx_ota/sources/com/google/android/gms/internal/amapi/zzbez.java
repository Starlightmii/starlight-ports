package com.google.android.gms.internal.amapi;

import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nullable;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@NotThreadSafe
final class zzbez extends InputStream {

    @Nullable
    private byte[][] zza;

    @Nullable
    private byte[] zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private boolean zzf;

    public zzbez(byte[] bArr) {
        this.zza = null;
        int length = bArr.length;
        this.zzb = length <= 0 ? null : bArr;
        this.zze = length;
    }

    private final void zza() {
        int i9 = this.zzc + 1;
        this.zzc = i9;
        this.zzd = 0;
        byte[][] bArr = this.zza;
        if (bArr == null || i9 >= bArr.length) {
            this.zzb = null;
        } else {
            this.zzb = bArr[i9];
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.zze;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.zzf) {
            return;
        }
        this.zzf = true;
        byte[][] bArr = this.zza;
        if (bArr != null) {
            for (byte[] bArr2 : bArr) {
                zzbfa.zza(bArr2);
            }
        } else {
            byte[] bArr3 = this.zzb;
            if (bArr3 != null) {
                zzbfa.zza(bArr3);
            }
        }
        this.zzb = null;
        this.zza = null;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] bArr = this.zzb;
        if (bArr == null) {
            return -1;
        }
        int i9 = this.zzd;
        int i10 = i9 + 1;
        this.zzd = i10;
        byte b4 = bArr[i9];
        this.zze--;
        if (i10 == bArr.length) {
            zza();
        }
        return b4;
    }

    public zzbez(byte[][] bArr, int i9) {
        this.zza = bArr;
        this.zze = i9;
        if (bArr.length > 0) {
            this.zzb = bArr[0];
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i9, int i10) throws IOException {
        int i11 = i10;
        while (true) {
            byte[] bArr2 = this.zzb;
            if (bArr2 == null) {
                break;
            }
            int[] iArr = {i11, bArr2.length - this.zzd, this.zze};
            int i12 = iArr[0];
            for (int i13 = 1; i13 < 3; i13++) {
                int i14 = iArr[i13];
                if (i14 < i12) {
                    i12 = i14;
                }
            }
            System.arraycopy(this.zzb, this.zzd, bArr, i9, i12);
            i9 += i12;
            i11 -= i12;
            this.zze -= i12;
            if (i11 == 0) {
                int i15 = this.zzd + i12;
                this.zzd = i15;
                if (i15 != this.zzb.length) {
                    break;
                }
                zza();
                break;
            }
            zza();
        }
        int i16 = i10 - i11;
        if (i16 > 0 || this.zze > 0) {
            return i16;
        }
        return -1;
    }
}
