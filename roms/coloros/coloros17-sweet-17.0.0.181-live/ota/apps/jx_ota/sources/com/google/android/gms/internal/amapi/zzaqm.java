package com.google.android.gms.internal.amapi;

import androidx.view.e;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzaqm extends zzaqo {
    private final InputStream zzf;
    private final byte[] zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    public /* synthetic */ zzaqm(InputStream inputStream, int i9, zzaqn zzaqnVar) {
        super(null);
        this.zzm = CborTagType.MAX_VALUE;
        this.zzf = inputStream;
        this.zzg = new byte[4096];
        this.zzh = 0;
        this.zzj = 0;
        this.zzl = 0;
    }

    private final void zzD() {
        int i9 = this.zzh + this.zzi;
        this.zzh = i9;
        int i10 = this.zzl + i9;
        int i11 = this.zzm;
        if (i10 <= i11) {
            this.zzi = 0;
            return;
        }
        int i12 = i10 - i11;
        this.zzi = i12;
        this.zzh = i9 - i12;
    }

    private final void zzQ(int i9) throws IOException {
        if (zzR(i9)) {
            return;
        }
        if (i9 <= (this.zzd - this.zzl) - this.zzj) {
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzasa("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    private final boolean zzR(int i9) throws IOException {
        int i10 = this.zzj;
        int i11 = i10 + i9;
        int i12 = this.zzh;
        if (i11 <= i12) {
            throw new IllegalStateException(e.h(i9, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i13 = this.zzd;
        int i14 = this.zzl;
        if (i9 > (i13 - i14) - i10 || i14 + i10 + i9 > this.zzm) {
            return false;
        }
        if (i10 > 0) {
            if (i12 > i10) {
                byte[] bArr = this.zzg;
                System.arraycopy(bArr, i10, bArr, 0, i12 - i10);
            }
            i14 = this.zzl + i10;
            this.zzl = i14;
            i12 = this.zzh - i10;
            this.zzh = i12;
            this.zzj = 0;
        }
        try {
            int i15 = this.zzf.read(this.zzg, i12, Math.min(4096 - i12, (this.zzd - i14) - i12));
            if (i15 != 0 && i15 >= -1 && i15 <= 4096) {
                if (i15 <= 0) {
                    return false;
                }
                this.zzh += i15;
                zzD();
                return this.zzh >= i9 || zzR(i9);
            }
            throw new IllegalStateException(String.valueOf(this.zzf.getClass()) + "#read(byte[]) returned invalid result: " + i15 + "\nThe InputStream implementation is buggy.");
        } catch (zzasa e3) {
            e3.zza();
            throw e3;
        }
    }

    private final byte[] zzS(int i9, boolean z10) throws IOException {
        byte[] bArrZzT = zzT(i9);
        if (bArrZzT != null) {
            return bArrZzT;
        }
        int i10 = this.zzj;
        int i11 = this.zzh;
        int i12 = i11 - i10;
        this.zzl += i11;
        this.zzj = 0;
        this.zzh = 0;
        List<byte[]> listZzu = zzu(i9 - i12);
        byte[] bArr = new byte[i9];
        System.arraycopy(this.zzg, i10, bArr, 0, i12);
        for (byte[] bArr2 : listZzu) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i12, length);
            i12 += length;
        }
        return bArr;
    }

    private final byte[] zzT(int i9) throws IOException {
        if (i9 == 0) {
            return zzaru.zza;
        }
        int i10 = this.zzl;
        int i11 = this.zzj;
        int i12 = i10 + i11 + i9;
        if (i12 - this.zzd > 0) {
            throw new zzasa("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i13 = this.zzm;
        if (i12 > i13) {
            zzt((i13 - i10) - i11);
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = this.zzh - i11;
        int i15 = i9 - i14;
        if (i15 >= 4096) {
            try {
                if (i15 > this.zzf.available()) {
                    return null;
                }
            } catch (zzasa e3) {
                e3.zza();
                throw e3;
            }
        }
        byte[] bArr = new byte[i9];
        System.arraycopy(this.zzg, i11, bArr, 0, i14);
        this.zzl += this.zzh;
        this.zzj = 0;
        this.zzh = 0;
        while (i14 < i9) {
            try {
                int i16 = this.zzf.read(bArr, i14, i9 - i14);
                if (i16 == -1) {
                    throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.zzl += i16;
                i14 += i16;
            } catch (zzasa e10) {
                e10.zza();
                throw e10;
            }
        }
        return bArr;
    }

    private final List zzu(int i9) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i9 > 0) {
            int iMin = Math.min(i9, 4096);
            byte[] bArr = new byte[iMin];
            int i10 = 0;
            while (i10 < iMin) {
                try {
                    int i11 = this.zzf.read(bArr, i10, iMin - i10);
                    if (i11 == -1) {
                        throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    this.zzl += i11;
                    i10 += i11;
                } catch (zzasa e3) {
                    e3.zza();
                    throw e3;
                }
            }
            i9 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final String zzA() throws IOException {
        byte[] bArrZzS;
        int iZzj = zzj();
        int i9 = this.zzj;
        int i10 = this.zzh;
        if (iZzj <= i10 - i9 && iZzj > 0) {
            bArrZzS = this.zzg;
            this.zzj = i9 + iZzj;
        } else {
            if (iZzj == 0) {
                return "";
            }
            if (iZzj < 0) {
                throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i9 = 0;
            if (iZzj <= i10) {
                zzQ(iZzj);
                bArrZzS = this.zzg;
                this.zzj = iZzj;
            } else {
                bArrZzS = zzS(iZzj, false);
            }
        }
        return zzaue.zzc(bArrZzS, i9, iZzj);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final void zzB(int i9) throws zzasa {
        if (this.zzk != i9) {
            throw new zzasa("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final void zzC(int i9) {
        this.zzm = i9;
        zzD();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final boolean zzE() throws IOException {
        return this.zzj == this.zzh && !zzR(1);
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final boolean zzF() throws IOException {
        return zzl() != 0;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final boolean zzG(int i9) throws IOException {
        int i10 = i9 & 7;
        int i11 = 0;
        if (i10 == 0) {
            if (this.zzh - this.zzj < 10) {
                while (i11 < 10) {
                    if (zza() < 0) {
                        i11++;
                    }
                }
                throw new zzasa("CodedInputStream encountered a malformed varint.");
            }
            while (i11 < 10) {
                byte[] bArr = this.zzg;
                int i12 = this.zzj;
                this.zzj = i12 + 1;
                if (bArr[i12] < 0) {
                    i11++;
                }
            }
            throw new zzasa("CodedInputStream encountered a malformed varint.");
            return true;
        }
        if (i10 == 1) {
            zzt(8);
            return true;
        }
        if (i10 == 2) {
            zzt(zzj());
            return true;
        }
        if (i10 == 3) {
            zzP();
            zzB(((i9 >>> 3) << 3) | 4);
            return true;
        }
        if (i10 == 4) {
            zzO();
            return false;
        }
        if (i10 != 5) {
            throw new zzarz("Protocol message tag had invalid wire type.");
        }
        zzt(4);
        return true;
    }

    public final byte zza() throws IOException {
        if (this.zzj == this.zzh) {
            zzQ(1);
        }
        byte[] bArr = this.zzg;
        int i9 = this.zzj;
        this.zzj = i9 + 1;
        return bArr[i9];
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final double zzb() throws IOException {
        return Double.longBitsToDouble(zzk());
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final float zzc() throws IOException {
        return Float.intBitsToFloat(zzi());
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzd() {
        return this.zzl + this.zzj;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zze(int i9) throws zzasa {
        if (i9 < 0) {
            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i10 = this.zzl + this.zzj + i9;
        if (i10 < 0) {
            throw new zzasa("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i11 = this.zzm;
        if (i10 > i11) {
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzm = i10;
        zzD();
        return i11;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzf() throws IOException {
        return zzj();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzg() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzh() throws IOException {
        return zzj();
    }

    public final int zzi() throws IOException {
        int i9 = this.zzj;
        if (this.zzh - i9 < 4) {
            zzQ(4);
            i9 = this.zzj;
        }
        byte[] bArr = this.zzg;
        this.zzj = i9 + 4;
        return (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24);
    }

    public final int zzj() throws IOException {
        int i9;
        int i10 = this.zzj;
        int i11 = this.zzh;
        if (i11 != i10) {
            byte[] bArr = this.zzg;
            int i12 = i10 + 1;
            byte b4 = bArr[i10];
            if (b4 >= 0) {
                this.zzj = i12;
                return b4;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                int i14 = (bArr[i12] << 7) ^ b4;
                if (i14 < 0) {
                    i9 = i14 ^ (-128);
                } else {
                    int i15 = i10 + 3;
                    int i16 = (bArr[i13] << 14) ^ i14;
                    if (i16 >= 0) {
                        i9 = i16 ^ 16256;
                    } else {
                        int i17 = i10 + 4;
                        int i18 = i16 ^ (bArr[i15] << 21);
                        if (i18 < 0) {
                            i9 = (-2080896) ^ i18;
                        } else {
                            i15 = i10 + 5;
                            byte b6 = bArr[i17];
                            int i19 = (i18 ^ (b6 << 28)) ^ 266354560;
                            if (b6 < 0) {
                                i17 = i10 + 6;
                                if (bArr[i15] < 0) {
                                    i15 = i10 + 7;
                                    if (bArr[i17] < 0) {
                                        i17 = i10 + 8;
                                        if (bArr[i15] < 0) {
                                            i15 = i10 + 9;
                                            if (bArr[i17] < 0) {
                                                int i20 = i10 + 10;
                                                if (bArr[i15] >= 0) {
                                                    i13 = i20;
                                                    i9 = i19;
                                                }
                                            }
                                        }
                                    }
                                }
                                i9 = i19;
                            }
                            i9 = i19;
                        }
                        i13 = i17;
                    }
                    i13 = i15;
                }
                this.zzj = i13;
                return i9;
            }
        }
        return (int) zzs();
    }

    public final long zzk() throws IOException {
        int i9 = this.zzj;
        if (this.zzh - i9 < 8) {
            zzQ(8);
            i9 = this.zzj;
        }
        byte[] bArr = this.zzg;
        this.zzj = i9 + 8;
        long j2 = bArr[i9];
        long j3 = (((long) bArr[i9 + 1]) & 255) << 8;
        long j4 = bArr[i9 + 2];
        long j10 = bArr[i9 + 3];
        long j11 = bArr[i9 + 4];
        long j12 = bArr[i9 + 5];
        long j13 = bArr[i9 + 6];
        long j14 = (j2 & 255) | j3 | ((j4 & 255) << 16) | ((j10 & 255) << 24);
        long j15 = j12 & 255;
        return ((((long) bArr[i9 + 7]) & 255) << 56) | ((j13 & 255) << 48) | j14 | ((j11 & 255) << 32) | (j15 << 40);
    }

    public final long zzl() throws IOException {
        long j2;
        long j3;
        long j4;
        int i9 = this.zzj;
        int i10 = this.zzh;
        if (i10 != i9) {
            byte[] bArr = this.zzg;
            int i11 = i9 + 1;
            byte b4 = bArr[i9];
            if (b4 >= 0) {
                this.zzj = i11;
                return b4;
            }
            if (i10 - i11 >= 9) {
                int i12 = i9 + 2;
                int i13 = (bArr[i11] << 7) ^ b4;
                if (i13 < 0) {
                    j2 = i13 ^ (-128);
                } else {
                    int i14 = i9 + 3;
                    int i15 = (bArr[i12] << 14) ^ i13;
                    if (i15 >= 0) {
                        j2 = i15 ^ 16256;
                    } else {
                        int i16 = i9 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            long j10 = (-2080896) ^ i17;
                            i12 = i16;
                            j2 = j10;
                        } else {
                            i14 = i9 + 5;
                            long j11 = (((long) bArr[i16]) << 28) ^ ((long) i17);
                            if (j11 >= 0) {
                                j2 = j11 ^ 266354560;
                            } else {
                                i12 = i9 + 6;
                                long j12 = (((long) bArr[i14]) << 35) ^ j11;
                                if (j12 < 0) {
                                    j4 = -34093383808L;
                                } else {
                                    int i18 = i9 + 7;
                                    long j13 = j12 ^ (((long) bArr[i12]) << 42);
                                    if (j13 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i12 = i9 + 8;
                                        j12 = j13 ^ (((long) bArr[i18]) << 49);
                                        if (j12 < 0) {
                                            j4 = -558586000294016L;
                                        } else {
                                            i18 = i9 + 9;
                                            j13 = j12 ^ (((long) bArr[i12]) << 56);
                                            if (j13 >= 0) {
                                                j3 = 71499008037633920L;
                                            } else {
                                                i12 = i9 + 10;
                                                long j14 = j13 ^ (((long) bArr[i18]) << 63);
                                                if (j14 >= 0) {
                                                    j2 = j14 ^ (-9151873028817141888L);
                                                }
                                            }
                                        }
                                    }
                                    j2 = j13 ^ j3;
                                    i12 = i18;
                                }
                                j2 = j12 ^ j4;
                            }
                        }
                    }
                    i12 = i14;
                }
                this.zzj = i12;
                return j2;
            }
        }
        return zzs();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzm() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzn() throws IOException {
        return zzaqo.zzH(zzj());
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzo() throws IOException {
        if (zzE()) {
            this.zzk = 0;
            return 0;
        }
        int iZzj = zzj();
        this.zzk = iZzj;
        if ((iZzj >>> 3) != 0) {
            return iZzj;
        }
        throw new zzasa("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzp() throws IOException {
        return zzj();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final long zzq() throws IOException {
        return zzk();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final long zzr() throws IOException {
        return zzl();
    }

    public final long zzs() throws IOException {
        long j2 = 0;
        for (int i9 = 0; i9 < 64; i9 += 7) {
            byte bZza = zza();
            j2 |= ((long) (bZza & 127)) << i9;
            if ((bZza & 128) == 0) {
                return j2;
            }
        }
        throw new zzasa("CodedInputStream encountered a malformed varint.");
    }

    public final void zzt(int i9) throws IOException {
        int i10 = this.zzh;
        int i11 = this.zzj;
        int i12 = i10 - i11;
        if (i9 <= i12 && i9 >= 0) {
            this.zzj = i11 + i9;
            return;
        }
        if (i9 < 0) {
            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i13 = this.zzl;
        int i14 = i13 + i11;
        int i15 = this.zzm;
        if (i14 + i9 > i15) {
            zzt((i15 - i13) - i11);
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzl = i14;
        this.zzh = 0;
        this.zzj = 0;
        while (i12 < i9) {
            try {
                long j2 = i9 - i12;
                try {
                    long jSkip = this.zzf.skip(j2);
                    if (jSkip < 0 || jSkip > j2) {
                        throw new IllegalStateException(String.valueOf(this.zzf.getClass()) + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i12 += (int) jSkip;
                    }
                } catch (zzasa e3) {
                    e3.zza();
                    throw e3;
                }
            } catch (Throwable th) {
                this.zzl += i12;
                zzD();
                throw th;
            }
        }
        this.zzl += i12;
        zzD();
        if (i12 >= i9) {
            return;
        }
        int i16 = this.zzh;
        int i17 = i16 - this.zzj;
        this.zzj = i16;
        zzQ(1);
        while (true) {
            int i18 = i9 - i17;
            int i19 = this.zzh;
            if (i18 <= i19) {
                this.zzj = i18;
                return;
            } else {
                i17 += i19;
                this.zzj = i19;
                zzQ(1);
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final long zzv() throws IOException {
        return zzk();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final long zzw() throws IOException {
        return zzaqo.zzJ(zzl());
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final long zzx() throws IOException {
        return zzl();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final zzaqj zzy() throws IOException {
        int iZzj = zzj();
        int i9 = this.zzh;
        int i10 = this.zzj;
        if (iZzj <= i9 - i10 && iZzj > 0) {
            zzaqj zzaqjVarZzm = zzaqj.zzm(this.zzg, i10, iZzj, false);
            this.zzj += iZzj;
            return zzaqjVarZzm;
        }
        if (iZzj == 0) {
            return zzaqj.zza;
        }
        if (iZzj < 0) {
            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrZzT = zzT(iZzj);
        if (bArrZzT != null) {
            return zzaqj.zzm(bArrZzT, 0, bArrZzT.length, false);
        }
        int i11 = this.zzj;
        int i12 = this.zzh;
        int i13 = i12 - i11;
        this.zzl += i12;
        this.zzj = 0;
        this.zzh = 0;
        List<byte[]> listZzu = zzu(iZzj - i13);
        byte[] bArr = new byte[iZzj];
        System.arraycopy(this.zzg, i11, bArr, 0, i13);
        for (byte[] bArr2 : listZzu) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i13, length);
            i13 += length;
        }
        try {
            return zzaqj.zzn(bArr, false);
        } catch (zzasa e3) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e3);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final String zzz() throws IOException {
        int iZzj = zzj();
        if (iZzj > 0) {
            int i9 = this.zzh;
            int i10 = this.zzj;
            if (iZzj <= i9 - i10) {
                String str = new String(this.zzg, i10, iZzj, StandardCharsets.UTF_8);
                this.zzj += iZzj;
                return str;
            }
        }
        if (iZzj == 0) {
            return "";
        }
        if (iZzj < 0) {
            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (iZzj > this.zzh) {
            return new String(zzS(iZzj, false), StandardCharsets.UTF_8);
        }
        zzQ(iZzj);
        String str2 = new String(this.zzg, this.zzj, iZzj, StandardCharsets.UTF_8);
        this.zzj += iZzj;
        return str2;
    }
}
