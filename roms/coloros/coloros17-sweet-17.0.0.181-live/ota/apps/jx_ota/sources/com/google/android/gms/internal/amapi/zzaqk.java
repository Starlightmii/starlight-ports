package com.google.android.gms.internal.amapi;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
abstract class zzaqk extends zzaqo {
    private final byte[] zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private final int zzj;
    private int zzk;
    private int zzl;

    public /* synthetic */ zzaqk(byte[] bArr, int i9, int i10, boolean z10, zzaqn zzaqnVar) {
        super(null);
        this.zzl = CborTagType.MAX_VALUE;
        this.zzf = bArr;
        this.zzg = i10 + i9;
        this.zzi = i9;
        this.zzj = i9;
    }

    private final void zzQ() {
        int i9 = this.zzg + this.zzh;
        this.zzg = i9;
        int i10 = i9 - this.zzj;
        int i11 = this.zzl;
        if (i10 <= i11) {
            this.zzh = 0;
            return;
        }
        int i12 = i10 - i11;
        this.zzh = i12;
        this.zzg = i9 - i12;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final String zzA() throws IOException {
        int iZzk = zzk();
        if (iZzk > 0) {
            int i9 = this.zzg;
            int i10 = this.zzi;
            if (iZzk <= i9 - i10) {
                String strZzc = zzaue.zzc(this.zzf, i10, iZzk);
                this.zzi += iZzk;
                return strZzc;
            }
        }
        if (iZzk == 0) {
            return "";
        }
        if (iZzk <= 0) {
            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final void zzB(int i9) throws zzasa {
        if (this.zzk != i9) {
            throw new zzasa("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final void zzC(int i9) {
        this.zzl = i9;
        zzQ();
    }

    public final void zzD(int i9) throws IOException {
        if (i9 >= 0) {
            int i10 = this.zzg;
            int i11 = this.zzi;
            if (i9 <= i10 - i11) {
                this.zzi = i11 + i9;
                return;
            }
        }
        if (i9 >= 0) {
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final boolean zzE() throws IOException {
        return this.zzi == this.zzg;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final boolean zzF() throws IOException {
        return zzt() != 0;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final boolean zzG(int i9) throws IOException {
        int i10 = i9 & 7;
        int i11 = 0;
        if (i10 == 0) {
            if (this.zzg - this.zzi < 10) {
                while (i11 < 10) {
                    if (zza() < 0) {
                        i11++;
                    }
                }
                throw new zzasa("CodedInputStream encountered a malformed varint.");
            }
            while (i11 < 10) {
                byte[] bArr = this.zzf;
                int i12 = this.zzi;
                this.zzi = i12 + 1;
                if (bArr[i12] < 0) {
                    i11++;
                }
            }
            throw new zzasa("CodedInputStream encountered a malformed varint.");
            return true;
        }
        if (i10 == 1) {
            zzD(8);
            return true;
        }
        if (i10 == 2) {
            zzD(zzk());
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
        zzD(4);
        return true;
    }

    public final byte zza() throws IOException {
        int i9 = this.zzi;
        if (i9 == this.zzg) {
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.zzf;
        this.zzi = i9 + 1;
        return bArr[i9];
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final double zzb() throws IOException {
        return Double.longBitsToDouble(zzs());
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final float zzc() throws IOException {
        return Float.intBitsToFloat(zzi());
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzd() {
        return this.zzi - this.zzj;
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zze(int i9) throws zzasa {
        if (i9 < 0) {
            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i10 = (this.zzi - this.zzj) + i9;
        if (i10 < 0) {
            throw new zzasa("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i11 = this.zzl;
        if (i10 > i11) {
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzl = i10;
        zzQ();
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
        int i9 = this.zzi;
        if (this.zzg - i9 < 4) {
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.zzf;
        this.zzi = i9 + 4;
        return (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24);
    }

    public abstract int zzj() throws IOException;

    public abstract int zzk() throws IOException;

    public final int zzl() throws IOException {
        int i9;
        int i10 = this.zzi;
        int i11 = this.zzg;
        if (i11 != i10) {
            byte[] bArr = this.zzf;
            int i12 = i10 + 1;
            byte b4 = bArr[i10];
            if (b4 >= 0) {
                this.zzi = i12;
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
                this.zzi = i13;
                return i9;
            }
        }
        return (int) zzu();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzm() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzn() throws IOException {
        return zzaqo.zzH(zzk());
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzo() throws IOException {
        if (zzE()) {
            this.zzk = 0;
            return 0;
        }
        int iZzk = zzk();
        this.zzk = iZzk;
        if ((iZzk >>> 3) != 0) {
            return iZzk;
        }
        throw new zzasa("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final int zzp() throws IOException {
        return zzk();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final long zzq() throws IOException {
        return zzs();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final long zzr() throws IOException {
        return zzt();
    }

    public final long zzs() throws IOException {
        int i9 = this.zzi;
        if (this.zzg - i9 < 8) {
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.zzf;
        this.zzi = i9 + 8;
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

    public final long zzt() throws IOException {
        long j2;
        long j3;
        long j4;
        int i9 = this.zzi;
        int i10 = this.zzg;
        if (i10 != i9) {
            byte[] bArr = this.zzf;
            int i11 = i9 + 1;
            byte b4 = bArr[i9];
            if (b4 >= 0) {
                this.zzi = i11;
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
                this.zzi = i12;
                return j2;
            }
        }
        return zzu();
    }

    public final long zzu() throws IOException {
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

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final long zzv() throws IOException {
        return zzs();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final long zzw() throws IOException {
        return zzaqo.zzJ(zzt());
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final long zzx() throws IOException {
        return zzt();
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final zzaqj zzy() throws IOException {
        int iZzk = zzk();
        if (iZzk > 0) {
            int i9 = this.zzg;
            int i10 = this.zzi;
            if (iZzk <= i9 - i10) {
                zzaqj zzaqjVarZzm = zzaqj.zzm(this.zzf, i10, iZzk, false);
                this.zzi += iZzk;
                return zzaqjVarZzm;
            }
        }
        if (iZzk == 0) {
            return zzaqj.zza;
        }
        if (iZzk > 0) {
            int i11 = this.zzg;
            int i12 = this.zzi;
            if (iZzk <= i11 - i12) {
                int i13 = iZzk + i12;
                this.zzi = i13;
                return zzaqj.zzn(Arrays.copyOfRange(this.zzf, i12, i13), false);
            }
        }
        if (iZzk <= 0) {
            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.amapi.zzaqo
    public final String zzz() throws IOException {
        int iZzk = zzk();
        if (iZzk > 0) {
            int i9 = this.zzg;
            int i10 = this.zzi;
            if (iZzk <= i9 - i10) {
                String str = new String(this.zzf, i10, iZzk, StandardCharsets.UTF_8);
                this.zzi += iZzk;
                return str;
            }
        }
        if (iZzk == 0) {
            return "";
        }
        if (iZzk < 0) {
            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
