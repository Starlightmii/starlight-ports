package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
class zzeb extends zzea {
    protected final byte[] zza;

    public zzeb(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.auth.zzee
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzee) || zzd() != ((zzee) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzeb)) {
            return obj.equals(this);
        }
        zzeb zzebVar = (zzeb) obj;
        int iZzj = zzj();
        int iZzj2 = zzebVar.zzj();
        if (iZzj != 0 && iZzj2 != 0 && iZzj != iZzj2) {
            return false;
        }
        int iZzd = zzd();
        if (iZzd > zzebVar.zzd()) {
            throw new IllegalArgumentException("Length too large: " + iZzd + zzd());
        }
        if (iZzd > zzebVar.zzd()) {
            throw new IllegalArgumentException(androidx.view.e.g(iZzd, "Ran off end of other: 0, ", zzebVar.zzd(), ", "));
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zzebVar.zza;
        zzebVar.zzc();
        int i9 = 0;
        int i10 = 0;
        while (i9 < iZzd) {
            if (bArr[i9] != bArr2[i10]) {
                return false;
            }
            i9++;
            i10++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.auth.zzee
    public byte zza(int i9) {
        return this.zza[i9];
    }

    @Override // com.google.android.gms.internal.auth.zzee
    public byte zzb(int i9) {
        return this.zza[i9];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.auth.zzee
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.auth.zzee
    public final int zze(int i9, int i10, int i11) {
        byte[] bArr = this.zza;
        byte[] bArr2 = n.f5216a;
        for (int i12 = 0; i12 < i11; i12++) {
            i9 = (i9 * 31) + bArr[i12];
        }
        return i9;
    }

    @Override // com.google.android.gms.internal.auth.zzee
    public final zzee zzf(int i9, int i10) {
        int iZzi = zzee.zzi(0, i10, zzd());
        return iZzi == 0 ? zzee.zzb : new zzdy(this.zza, 0, iZzi);
    }

    @Override // com.google.android.gms.internal.auth.zzee
    public final String zzg(Charset charset) {
        return new String(this.zza, 0, zzd(), charset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.zzee
    public final boolean zzh() {
        int iA;
        int iZzd = zzd();
        byte[] bArr = this.zza;
        s.f5219a.getClass();
        int i9 = 0;
        while (i9 < iZzd && bArr[i9] >= 0) {
            i9++;
        }
        if (i9 >= iZzd) {
            iA = 0;
            break;
        }
        while (true) {
            if (i9 >= iZzd) {
                iA = 0;
                break;
            }
            int i10 = i9 + 1;
            iA = bArr[i9];
            if (iA < 0) {
                if (iA >= -32) {
                    if (iA >= -16) {
                        if (i10 < iZzd - 2) {
                            int i11 = i9 + 2;
                            int i12 = bArr[i10];
                            if (i12 <= -65) {
                                if ((((i12 + 112) + (iA << 28)) >> 30) == 0) {
                                    int i13 = i9 + 3;
                                    if (bArr[i11] <= -65) {
                                        i9 += 4;
                                        if (bArr[i13] > -65) {
                                        }
                                    }
                                }
                            }
                            iA = -1;
                            break;
                        }
                        iA = s.a(i10, bArr, iZzd);
                        break;
                    }
                    if (i10 < iZzd - 1) {
                        int i14 = i9 + 2;
                        char c = bArr[i10];
                        if (c <= -65 && ((iA != -32 || c >= -96) && (iA != -19 || c < -96))) {
                            i9 += 3;
                            if (bArr[i14] > -65) {
                            }
                        }
                        iA = -1;
                        break;
                    }
                    iA = s.a(i10, bArr, iZzd);
                    break;
                }
                if (i10 >= iZzd) {
                    break;
                }
                if (iA >= -62) {
                    i9 += 2;
                    if (bArr[i10] > -65) {
                    }
                }
                iA = -1;
                break;
            }
            i9 = i10;
        }
        return iA == 0;
    }
}
