package com.google.android.gms.internal.amapi;

import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
final class zzaua {
    public static /* bridge */ /* synthetic */ void zza(byte b4, byte b6, byte b10, byte b11, char[] cArr, int i9) throws zzasa {
        if (!zze(b6)) {
            if ((((b6 + 112) + (b4 << 28)) >> 30) == 0 && !zze(b10) && !zze(b11)) {
                int i10 = ((b4 & 7) << 18) | ((b6 & Utf8.REPLACEMENT_BYTE) << 12) | ((b10 & Utf8.REPLACEMENT_BYTE) << 6) | (b11 & Utf8.REPLACEMENT_BYTE);
                cArr[i9] = (char) ((i10 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                cArr[i9 + 1] = (char) ((i10 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                return;
            }
        }
        throw new zzasa("Protocol message had invalid UTF-8.");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:12:0x0016 A[PHI: r2
      0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    public static /* bridge */ /* synthetic */ void zzb(byte b4, byte b6, byte b10, char[] cArr, int i9) throws zzasa {
        if (!zze(b6)) {
            if (b4 != -32) {
                if (b4 != -19) {
                    if (!zze(b10)) {
                        cArr[i9] = (char) (((b4 & 15) << 12) | ((b6 & Utf8.REPLACEMENT_BYTE) << 6) | (b10 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                } else if (b6 < -96) {
                    b4 = -19;
                    if (!zze(b10)) {
                        cArr[i9] = (char) (((b4 & 15) << 12) | ((b6 & Utf8.REPLACEMENT_BYTE) << 6) | (b10 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                }
            } else if (b6 >= -96) {
                b4 = -32;
                if (b4 != -19) {
                    if (!zze(b10)) {
                        cArr[i9] = (char) (((b4 & 15) << 12) | ((b6 & Utf8.REPLACEMENT_BYTE) << 6) | (b10 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                } else if (b6 < -96) {
                    b4 = -19;
                    if (!zze(b10)) {
                        cArr[i9] = (char) (((b4 & 15) << 12) | ((b6 & Utf8.REPLACEMENT_BYTE) << 6) | (b10 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                }
            }
        }
        throw new zzasa("Protocol message had invalid UTF-8.");
    }

    public static /* bridge */ /* synthetic */ void zzc(byte b4, byte b6, char[] cArr, int i9) throws zzasa {
        if (b4 < -62 || zze(b6)) {
            throw new zzasa("Protocol message had invalid UTF-8.");
        }
        cArr[i9] = (char) (((b4 & 31) << 6) | (b6 & Utf8.REPLACEMENT_BYTE));
    }

    public static /* bridge */ /* synthetic */ boolean zzd(byte b4) {
        return b4 >= 0;
    }

    private static boolean zze(byte b4) {
        return b4 > -65;
    }
}
