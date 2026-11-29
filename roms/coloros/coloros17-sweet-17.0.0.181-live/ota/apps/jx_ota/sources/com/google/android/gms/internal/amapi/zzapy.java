package com.google.android.gms.internal.amapi;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzapy {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i9, zzapx zzapxVar) throws zzasa {
        int iZzi = zzi(bArr, i9, zzapxVar);
        int i10 = zzapxVar.zza;
        if (i10 < 0) {
            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i10 > bArr.length - iZzi) {
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i10 == 0) {
            zzapxVar.zzc = zzaqj.zza;
            return iZzi;
        }
        zzapxVar.zzc = zzaqj.zzl(bArr, iZzi, i10);
        return iZzi + i10;
    }

    public static int zzb(byte[] bArr, int i9) {
        int i10 = bArr[i9] & 255;
        int i11 = bArr[i9 + 1] & 255;
        int i12 = bArr[i9 + 2] & 255;
        return ((bArr[i9 + 3] & 255) << 24) | (i11 << 8) | i10 | (i12 << 16);
    }

    public static int zzc(zzate zzateVar, byte[] bArr, int i9, int i10, int i11, zzapx zzapxVar) throws IOException {
        Object objZze = zzateVar.zze();
        int iZzm = zzm(objZze, zzateVar, bArr, i9, i10, i11, zzapxVar);
        zzateVar.zzf(objZze);
        zzapxVar.zzc = objZze;
        return iZzm;
    }

    public static int zzd(zzate zzateVar, byte[] bArr, int i9, int i10, zzapx zzapxVar) throws IOException {
        Object objZze = zzateVar.zze();
        int iZzn = zzn(objZze, zzateVar, bArr, i9, i10, zzapxVar);
        zzateVar.zzf(objZze);
        zzapxVar.zzc = objZze;
        return iZzn;
    }

    public static int zze(zzate zzateVar, int i9, byte[] bArr, int i10, int i11, zzart zzartVar, zzapx zzapxVar) throws IOException {
        int iZzd = zzd(zzateVar, bArr, i10, i11, zzapxVar);
        zzartVar.add(zzapxVar.zzc);
        while (iZzd < i11) {
            int iZzi = zzi(bArr, iZzd, zzapxVar);
            if (i9 != zzapxVar.zza) {
                break;
            }
            iZzd = zzd(zzateVar, bArr, iZzi, i11, zzapxVar);
            zzartVar.add(zzapxVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i9, zzart zzartVar, zzapx zzapxVar) throws IOException {
        zzarn zzarnVar = (zzarn) zzartVar;
        int iZzi = zzi(bArr, i9, zzapxVar);
        int i10 = zzapxVar.zza + iZzi;
        while (iZzi < i10) {
            iZzi = zzi(bArr, iZzi, zzapxVar);
            zzarnVar.zzh(zzapxVar.zza);
        }
        if (iZzi == i10) {
            return iZzi;
        }
        throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzg(byte[] bArr, int i9, zzapx zzapxVar) throws zzasa {
        int iZzi = zzi(bArr, i9, zzapxVar);
        int i10 = zzapxVar.zza;
        if (i10 < 0) {
            throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i10 == 0) {
            zzapxVar.zzc = "";
            return iZzi;
        }
        zzapxVar.zzc = zzaue.zzc(bArr, iZzi, i10);
        return iZzi + i10;
    }

    public static int zzh(int i9, byte[] bArr, int i10, int i11, zzatt zzattVar, zzapx zzapxVar) throws zzasa {
        if ((i9 >>> 3) == 0) {
            throw new zzasa("Protocol message contained an invalid tag (zero).");
        }
        int i12 = i9 & 7;
        if (i12 == 0) {
            int iZzl = zzl(bArr, i10, zzapxVar);
            zzattVar.zzj(i9, Long.valueOf(zzapxVar.zzb));
            return iZzl;
        }
        if (i12 == 1) {
            zzattVar.zzj(i9, Long.valueOf(zzp(bArr, i10)));
            return i10 + 8;
        }
        if (i12 == 2) {
            int iZzi = zzi(bArr, i10, zzapxVar);
            int i13 = zzapxVar.zza;
            if (i13 < 0) {
                throw new zzasa("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i13 > bArr.length - iZzi) {
                throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i13 == 0) {
                zzattVar.zzj(i9, zzaqj.zza);
            } else {
                zzattVar.zzj(i9, zzaqj.zzl(bArr, iZzi, i13));
            }
            return iZzi + i13;
        }
        if (i12 != 3) {
            if (i12 != 5) {
                throw new zzasa("Protocol message contained an invalid tag (zero).");
            }
            zzattVar.zzj(i9, Integer.valueOf(zzb(bArr, i10)));
            return i10 + 4;
        }
        int i14 = (i9 & (-8)) | 4;
        zzatt zzattVarZzf = zzatt.zzf();
        int i15 = zzapxVar.zze + 1;
        zzapxVar.zze = i15;
        zzq(i15);
        int i16 = 0;
        while (i10 < i11) {
            int iZzi2 = zzi(bArr, i10, zzapxVar);
            i16 = zzapxVar.zza;
            if (i16 == i14) {
                i10 = iZzi2;
                break;
            }
            i10 = zzh(i16, bArr, iZzi2, i11, zzattVarZzf, zzapxVar);
        }
        zzapxVar.zze--;
        if (i10 > i11 || i16 != i14) {
            throw new zzasa("Failed to parse the message.");
        }
        zzattVar.zzj(i9, zzattVarZzf);
        return i10;
    }

    public static int zzi(byte[] bArr, int i9, zzapx zzapxVar) {
        int i10 = i9 + 1;
        byte b4 = bArr[i9];
        if (b4 < 0) {
            return zzj(b4, bArr, i10, zzapxVar);
        }
        zzapxVar.zza = b4;
        return i10;
    }

    public static int zzj(int i9, byte[] bArr, int i10, zzapx zzapxVar) {
        byte b4 = bArr[i10];
        int i11 = i10 + 1;
        int i12 = i9 & 127;
        if (b4 >= 0) {
            zzapxVar.zza = i12 | (b4 << 7);
            return i11;
        }
        int i13 = i12 | ((b4 & 127) << 7);
        int i14 = i10 + 2;
        byte b6 = bArr[i11];
        if (b6 >= 0) {
            zzapxVar.zza = i13 | (b6 << 14);
            return i14;
        }
        int i15 = i13 | ((b6 & 127) << 14);
        int i16 = i10 + 3;
        byte b10 = bArr[i14];
        if (b10 >= 0) {
            zzapxVar.zza = i15 | (b10 << 21);
            return i16;
        }
        int i17 = i15 | ((b10 & 127) << 21);
        int i18 = i10 + 4;
        byte b11 = bArr[i16];
        if (b11 >= 0) {
            zzapxVar.zza = i17 | (b11 << 28);
            return i18;
        }
        int i19 = i17 | ((b11 & 127) << 28);
        while (true) {
            int i20 = i18 + 1;
            if (bArr[i18] >= 0) {
                zzapxVar.zza = i19;
                return i20;
            }
            i18 = i20;
        }
    }

    public static int zzk(int i9, byte[] bArr, int i10, int i11, zzart zzartVar, zzapx zzapxVar) {
        zzarn zzarnVar = (zzarn) zzartVar;
        int iZzi = zzi(bArr, i10, zzapxVar);
        zzarnVar.zzh(zzapxVar.zza);
        while (iZzi < i11) {
            int iZzi2 = zzi(bArr, iZzi, zzapxVar);
            if (i9 != zzapxVar.zza) {
                break;
            }
            iZzi = zzi(bArr, iZzi2, zzapxVar);
            zzarnVar.zzh(zzapxVar.zza);
        }
        return iZzi;
    }

    public static int zzl(byte[] bArr, int i9, zzapx zzapxVar) {
        long j2 = bArr[i9];
        int i10 = i9 + 1;
        if (j2 >= 0) {
            zzapxVar.zzb = j2;
            return i10;
        }
        int i11 = i9 + 2;
        byte b4 = bArr[i10];
        long j3 = (j2 & 127) | (((long) (b4 & 127)) << 7);
        int i12 = 7;
        while (b4 < 0) {
            int i13 = i11 + 1;
            byte b6 = bArr[i11];
            i12 += 7;
            j3 |= ((long) (b6 & 127)) << i12;
            b4 = b6;
            i11 = i13;
        }
        zzapxVar.zzb = j3;
        return i11;
    }

    public static int zzm(Object obj, zzate zzateVar, byte[] bArr, int i9, int i10, int i11, zzapx zzapxVar) throws IOException {
        zzasu zzasuVar = (zzasu) zzateVar;
        int i12 = zzapxVar.zze + 1;
        zzapxVar.zze = i12;
        zzq(i12);
        int iZzc = zzasuVar.zzc(obj, bArr, i9, i10, i11, zzapxVar);
        zzapxVar.zze--;
        zzapxVar.zzc = obj;
        return iZzc;
    }

    public static int zzn(Object obj, zzate zzateVar, byte[] bArr, int i9, int i10, zzapx zzapxVar) throws IOException {
        int iZzj = i9 + 1;
        int i11 = bArr[i9];
        if (i11 < 0) {
            iZzj = zzj(i11, bArr, iZzj, zzapxVar);
            i11 = zzapxVar.zza;
        }
        int i12 = iZzj;
        if (i11 < 0 || i11 > i10 - i12) {
            throw new zzasa("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i13 = zzapxVar.zze + 1;
        zzapxVar.zze = i13;
        zzq(i13);
        int i14 = i11 + i12;
        zzateVar.zzi(obj, bArr, i12, i14, zzapxVar);
        zzapxVar.zze--;
        zzapxVar.zzc = obj;
        return i14;
    }

    public static int zzo(int i9, byte[] bArr, int i10, int i11, zzapx zzapxVar) throws zzasa {
        if ((i9 >>> 3) == 0) {
            throw new zzasa("Protocol message contained an invalid tag (zero).");
        }
        int i12 = i9 & 7;
        if (i12 == 0) {
            return zzl(bArr, i10, zzapxVar);
        }
        if (i12 == 1) {
            return i10 + 8;
        }
        if (i12 == 2) {
            return zzi(bArr, i10, zzapxVar) + zzapxVar.zza;
        }
        if (i12 != 3) {
            if (i12 == 5) {
                return i10 + 4;
            }
            throw new zzasa("Protocol message contained an invalid tag (zero).");
        }
        int i13 = (i9 & (-8)) | 4;
        int i14 = 0;
        while (i10 < i11) {
            i10 = zzi(bArr, i10, zzapxVar);
            i14 = zzapxVar.zza;
            if (i14 == i13) {
                break;
            }
            i10 = zzo(i14, bArr, i10, i11, zzapxVar);
        }
        if (i10 > i11 || i14 != i13) {
            throw new zzasa("Failed to parse the message.");
        }
        return i10;
    }

    public static long zzp(byte[] bArr, int i9) {
        return (((long) bArr[i9]) & 255) | ((((long) bArr[i9 + 1]) & 255) << 8) | ((((long) bArr[i9 + 2]) & 255) << 16) | ((((long) bArr[i9 + 3]) & 255) << 24) | ((((long) bArr[i9 + 4]) & 255) << 32) | ((((long) bArr[i9 + 5]) & 255) << 40) | ((((long) bArr[i9 + 6]) & 255) << 48) | ((((long) bArr[i9 + 7]) & 255) << 56);
    }

    private static void zzq(int i9) throws zzasa {
        if (i9 >= zzb) {
            throw new zzasa("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
