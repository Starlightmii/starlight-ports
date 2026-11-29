package com.google.android.gms.internal.amapi;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
final class zzaue {
    static {
        int i9 = zzapw.zza;
    }

    public static int zza(String str, byte[] bArr, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        char cCharAt;
        int length = str.length();
        int i14 = 0;
        while (true) {
            i11 = i9 + i10;
            if (i14 >= length || (i13 = i14 + i9) >= i11 || (cCharAt = str.charAt(i14)) >= 128) {
                break;
            }
            bArr[i13] = (byte) cCharAt;
            i14++;
        }
        if (i14 == length) {
            return i9 + length;
        }
        int i15 = i9 + i14;
        while (i14 < length) {
            char cCharAt2 = str.charAt(i14);
            if (cCharAt2 < 128 && i15 < i11) {
                bArr[i15] = (byte) cCharAt2;
                i15++;
            } else if (cCharAt2 < 2048 && i15 <= i11 - 2) {
                bArr[i15] = (byte) ((cCharAt2 >>> 6) | 960);
                bArr[i15 + 1] = (byte) ((cCharAt2 & '?') | 128);
                i15 += 2;
            } else {
                if ((cCharAt2 >= 55296 && cCharAt2 <= 57343) || i15 > i11 - 3) {
                    if (i15 > i11 - 4) {
                        if (cCharAt2 < 55296 || cCharAt2 > 57343 || ((i12 = i14 + 1) != str.length() && Character.isSurrogatePair(cCharAt2, str.charAt(i12)))) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        return zzaub.zza(str, bArr, i9, i10);
                    }
                    i14++;
                    if (i14 != str.length()) {
                        char cCharAt3 = str.charAt(i14);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int i16 = i15 + 3;
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i15] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i15 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            bArr[i15 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i15 += 4;
                            bArr[i16] = (byte) ((codePoint & 63) | 128);
                        }
                    }
                    return zzaub.zza(str, bArr, i9, i10);
                }
                bArr[i15] = (byte) ((cCharAt2 >>> '\f') | 480);
                bArr[i15 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                bArr[i15 + 2] = (byte) ((cCharAt2 & '?') | 128);
                i15 += 3;
            }
            i14++;
        }
        return i15;
    }

    public static int zzb(String str) {
        int length = str.length();
        int i9 = 0;
        int i10 = 0;
        while (i10 < length && str.charAt(i10) < 128) {
            i10++;
        }
        int i11 = length;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= 2048) {
                try {
                    int length2 = str.length();
                    while (i10 < length2) {
                        char cCharAt2 = str.charAt(i10);
                        if (cCharAt2 < 2048) {
                            i9 += (127 - cCharAt2) >>> 31;
                        } else {
                            i9 += 2;
                            if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                                if (Character.codePointAt(str, i10) < 65536) {
                                    throw new zzaud(i10, length2);
                                }
                                i10++;
                            }
                        }
                        i10++;
                    }
                    i11 += i9;
                    break;
                } catch (zzaud unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
            i11 += (127 - cCharAt) >>> 31;
            i10++;
        }
        if (i11 >= length) {
            return i11;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i11) + 4294967296L));
    }

    public static String zzc(byte[] bArr, int i9, int i10) throws zzasa {
        int i11;
        if (i10 == 0) {
            return "";
        }
        int length = bArr.length;
        if ((((length - i9) - i10) | i9 | i10) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i9), Integer.valueOf(i10)));
        }
        int i12 = i9 + i10;
        char[] cArr = new char[i10];
        int i13 = 0;
        while (i9 < i12) {
            byte b4 = bArr[i9];
            if (!zzaua.zzd(b4)) {
                break;
            }
            i9++;
            cArr[i13] = (char) b4;
            i13++;
        }
        int i14 = i13;
        while (i9 < i12) {
            int i15 = i9 + 1;
            byte b6 = bArr[i9];
            if (zzaua.zzd(b6)) {
                cArr[i14] = (char) b6;
                i14++;
                i9 = i15;
                while (i9 < i12) {
                    byte b10 = bArr[i9];
                    if (!zzaua.zzd(b10)) {
                        break;
                    }
                    i9++;
                    cArr[i14] = (char) b10;
                    i14++;
                }
            } else {
                if (b6 < -32) {
                    if (i15 >= i12) {
                        throw new zzasa("Protocol message had invalid UTF-8.");
                    }
                    i11 = i14 + 1;
                    i9 += 2;
                    zzaua.zzc(b6, bArr[i15], cArr, i14);
                } else if (b6 < -16) {
                    if (i15 >= i12 - 1) {
                        throw new zzasa("Protocol message had invalid UTF-8.");
                    }
                    i11 = i14 + 1;
                    int i16 = i9 + 2;
                    i9 += 3;
                    zzaua.zzb(b6, bArr[i15], bArr[i16], cArr, i14);
                } else {
                    if (i15 >= i12 - 2) {
                        throw new zzasa("Protocol message had invalid UTF-8.");
                    }
                    byte b11 = bArr[i15];
                    int i17 = i9 + 3;
                    byte b12 = bArr[i9 + 2];
                    i9 += 4;
                    zzaua.zza(b6, b11, b12, bArr[i17], cArr, i14);
                    i14 += 2;
                }
                i14 = i11;
            }
        }
        return new String(cArr, 0, i14);
    }

    public static boolean zzd(byte[] bArr, int i9, int i10) {
        while (i9 < i10 && bArr[i9] >= 0) {
            i9++;
        }
        if (i9 >= i10) {
            return true;
        }
        while (i9 < i10) {
            int i11 = i9 + 1;
            byte b4 = bArr[i9];
            if (b4 < 0) {
                if (b4 < -32) {
                    if (i11 < i10 && b4 >= -62) {
                        i9 += 2;
                        if (bArr[i11] > -65) {
                        }
                    }
                    return false;
                }
                if (b4 < -16) {
                    if (i11 < i10 - 1) {
                        int i12 = i9 + 2;
                        byte b6 = bArr[i11];
                        if (b6 <= -65 && ((b4 != -32 || b6 >= -96) && (b4 != -19 || b6 < -96))) {
                            i9 += 3;
                            if (bArr[i12] > -65) {
                            }
                        }
                    }
                    return false;
                }
                if (i11 < i10 - 2) {
                    int i13 = i9 + 2;
                    byte b10 = bArr[i11];
                    if (b10 <= -65) {
                        if ((((b10 + 112) + (b4 << 28)) >> 30) == 0) {
                            int i14 = i9 + 3;
                            if (bArr[i13] <= -65) {
                                i9 += 4;
                                if (bArr[i14] > -65) {
                                }
                            }
                        }
                    }
                }
                return false;
            }
            i9 = i11;
        }
        return true;
    }
}
