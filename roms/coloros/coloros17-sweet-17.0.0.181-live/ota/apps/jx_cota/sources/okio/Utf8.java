package okio;

import a0.c;
import ja.l;
import ka.i;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes.dex */
public final class Utf8 {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = 65533;
    public static final int REPLACEMENT_CODE_POINT = 65533;

    public static final boolean isIsoControl(int i7) {
        if (i7 < 0 || i7 >= 32) {
            return 127 <= i7 && i7 < 160;
        }
        return true;
    }

    public static final boolean isUtf8Continuation(byte b10) {
        return (b10 & 192) == 128;
    }

    public static final int process2Utf8Bytes(byte[] bArr, int i7, int i10, l lVar) {
        i.e(bArr, "<this>");
        i.e(lVar, "yield");
        int i11 = i7 + 1;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i10 <= i11) {
            lVar.invoke(numValueOf);
            return 1;
        }
        byte b10 = bArr[i7];
        byte b11 = bArr[i11];
        if ((b11 & 192) != 128) {
            lVar.invoke(numValueOf);
            return 1;
        }
        int i12 = (b11 ^ 3968) ^ (b10 << 6);
        if (i12 < 128) {
            lVar.invoke(numValueOf);
            return 2;
        }
        lVar.invoke(Integer.valueOf(i12));
        return 2;
    }

    public static final int process3Utf8Bytes(byte[] bArr, int i7, int i10, l lVar) {
        i.e(bArr, "<this>");
        i.e(lVar, "yield");
        int i11 = i7 + 2;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i10 <= i11) {
            lVar.invoke(numValueOf);
            int i12 = i7 + 1;
            return (i10 <= i12 || (bArr[i12] & 192) != 128) ? 1 : 2;
        }
        byte b10 = bArr[i7];
        byte b11 = bArr[i7 + 1];
        if ((b11 & 192) != 128) {
            lVar.invoke(numValueOf);
            return 1;
        }
        byte b12 = bArr[i11];
        if ((b12 & 192) != 128) {
            lVar.invoke(numValueOf);
            return 2;
        }
        int i13 = ((b12 ^ (-123008)) ^ (b11 << 6)) ^ (b10 << ConstantPoolEntry.CP_NameAndType);
        if (i13 < 2048) {
            lVar.invoke(numValueOf);
            return 3;
        }
        if (55296 > i13 || i13 >= 57344) {
            lVar.invoke(Integer.valueOf(i13));
            return 3;
        }
        lVar.invoke(numValueOf);
        return 3;
    }

    public static final int process4Utf8Bytes(byte[] bArr, int i7, int i10, l lVar) {
        i.e(bArr, "<this>");
        i.e(lVar, "yield");
        int i11 = i7 + 3;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i10 <= i11) {
            lVar.invoke(numValueOf);
            int i12 = i7 + 1;
            if (i10 <= i12 || (bArr[i12] & 192) != 128) {
                return 1;
            }
            int i13 = i7 + 2;
            return (i10 <= i13 || (bArr[i13] & 192) != 128) ? 2 : 3;
        }
        byte b10 = bArr[i7];
        byte b11 = bArr[i7 + 1];
        if ((b11 & 192) != 128) {
            lVar.invoke(numValueOf);
            return 1;
        }
        byte b12 = bArr[i7 + 2];
        if ((b12 & 192) != 128) {
            lVar.invoke(numValueOf);
            return 2;
        }
        byte b13 = bArr[i11];
        if ((b13 & 192) != 128) {
            lVar.invoke(numValueOf);
            return 3;
        }
        int i14 = (((b13 ^ 3678080) ^ (b12 << 6)) ^ (b11 << ConstantPoolEntry.CP_NameAndType)) ^ (b10 << 18);
        if (i14 > 1114111) {
            lVar.invoke(numValueOf);
            return 4;
        }
        if (55296 <= i14 && i14 < 57344) {
            lVar.invoke(numValueOf);
            return 4;
        }
        if (i14 < 65536) {
            lVar.invoke(numValueOf);
            return 4;
        }
        lVar.invoke(Integer.valueOf(i14));
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    public static final void processUtf16Chars(byte[] bArr, int i7, int i10, l lVar) {
        i.e(bArr, "<this>");
        i.e(lVar, "yield");
        while (i7 < i10) {
            byte b10 = bArr[i7];
            if (b10 >= 0) {
                lVar.invoke(Character.valueOf((char) b10));
                i7++;
                while (i7 < i10) {
                    byte b11 = bArr[i7];
                    if (b11 < 0) {
                        break;
                    }
                    i7++;
                    lVar.invoke(Character.valueOf((char) b11));
                }
            } else {
                int i11 = 2;
                if ((b10 >> 5) == -2) {
                    int i12 = i7 + 1;
                    if (i10 > i12) {
                        byte b12 = bArr[i12];
                        if ((b12 & 192) == 128) {
                            int i13 = (b10 << 6) ^ (b12 ^ 3968);
                            lVar.invoke(Character.valueOf(i13 < 128 ? (char) REPLACEMENT_CODE_POINT : (char) i13));
                        }
                        i7 += i11;
                    }
                    lVar.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                    i11 = 1;
                    i7 += i11;
                } else if ((b10 >> 4) == -2) {
                    int i14 = i7 + 2;
                    if (i10 <= i14) {
                        lVar.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                        int i15 = i7 + 1;
                        if (i10 <= i15 || (bArr[i15] & 192) != 128) {
                            i11 = 1;
                        }
                    } else {
                        byte b13 = bArr[i7 + 1];
                        if ((b13 & 192) == 128) {
                            byte b14 = bArr[i14];
                            if ((b14 & 192) == 128) {
                                int i16 = (b10 << ConstantPoolEntry.CP_NameAndType) ^ ((b14 ^ (-123008)) ^ (b13 << 6));
                                lVar.invoke(Character.valueOf((i16 >= 2048 && (55296 > i16 || i16 >= 57344)) ? (char) i16 : (char) REPLACEMENT_CODE_POINT));
                                i11 = 3;
                            } else {
                                lVar.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                            }
                        } else {
                            lVar.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                            i11 = 1;
                        }
                    }
                    i7 += i11;
                } else if ((b10 >> 3) == -2) {
                    int i17 = i7 + 3;
                    if (i10 <= i17) {
                        lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                        int i18 = i7 + 1;
                        if (i10 <= i18 || (bArr[i18] & 192) != 128) {
                            i11 = 1;
                        } else {
                            int i19 = i7 + 2;
                            if (i10 > i19 && (bArr[i19] & 192) == 128) {
                                i11 = 3;
                            }
                        }
                    } else {
                        byte b15 = bArr[i7 + 1];
                        if ((b15 & 192) == 128) {
                            byte b16 = bArr[i7 + 2];
                            if ((b16 & 192) == 128) {
                                byte b17 = bArr[i17];
                                if ((b17 & 192) == 128) {
                                    int i20 = (b10 << 18) ^ (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << ConstantPoolEntry.CP_NameAndType));
                                    if (i20 <= 1114111 && ((55296 > i20 || i20 >= 57344) && i20 >= 65536 && i20 != 65533)) {
                                        lVar.invoke(Character.valueOf((char) ((i20 >>> 10) + HIGH_SURROGATE_HEADER)));
                                        lVar.invoke(Character.valueOf((char) ((i20 & 1023) + LOG_SURROGATE_HEADER)));
                                    } else {
                                        lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                    }
                                    i11 = 4;
                                } else {
                                    lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                    i11 = 3;
                                }
                            } else {
                                lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                            }
                        } else {
                            lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                            i11 = 1;
                        }
                    }
                    i7 += i11;
                } else {
                    lVar.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                    i7++;
                }
            }
        }
    }

    public static final void processUtf8Bytes(String str, int i7, int i10, l lVar) {
        int i11;
        char cCharAt;
        i.e(str, "<this>");
        i.e(lVar, "yield");
        while (i7 < i10) {
            char cCharAt2 = str.charAt(i7);
            if (i.f(cCharAt2, 128) < 0) {
                lVar.invoke(Byte.valueOf((byte) cCharAt2));
                i7++;
                while (i7 < i10 && i.f(str.charAt(i7), 128) < 0) {
                    lVar.invoke(Byte.valueOf((byte) str.charAt(i7)));
                    i7++;
                }
            } else {
                if (i.f(cCharAt2, 2048) < 0) {
                    lVar.invoke(Byte.valueOf((byte) ((cCharAt2 >> 6) | 192)));
                    lVar.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (55296 > cCharAt2 || cCharAt2 >= 57344) {
                    lVar.invoke(Byte.valueOf((byte) ((cCharAt2 >> '\f') | 224)));
                    lVar.invoke(Byte.valueOf((byte) (((cCharAt2 >> 6) & 63) | 128)));
                    lVar.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (i.f(cCharAt2, 56319) > 0 || i10 <= (i11 = i7 + 1) || 56320 > (cCharAt = str.charAt(i11)) || cCharAt >= 57344) {
                    lVar.invoke(Byte.valueOf(REPLACEMENT_BYTE));
                } else {
                    int iCharAt = (str.charAt(i11) + (cCharAt2 << '\n')) - 56613888;
                    lVar.invoke(Byte.valueOf((byte) ((iCharAt >> 18) | 240)));
                    lVar.invoke(Byte.valueOf((byte) (((iCharAt >> 12) & 63) | 128)));
                    lVar.invoke(Byte.valueOf((byte) (((iCharAt >> 6) & 63) | 128)));
                    lVar.invoke(Byte.valueOf((byte) ((iCharAt & 63) | 128)));
                    i7 += 2;
                }
                i7++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    public static final void processUtf8CodePoints(byte[] bArr, int i7, int i10, l lVar) {
        i.e(bArr, "<this>");
        i.e(lVar, "yield");
        while (i7 < i10) {
            byte b10 = bArr[i7];
            if (b10 >= 0) {
                lVar.invoke(Integer.valueOf(b10));
                i7++;
                while (i7 < i10) {
                    byte b11 = bArr[i7];
                    if (b11 < 0) {
                        break;
                    }
                    i7++;
                    lVar.invoke(Integer.valueOf(b11));
                }
            } else {
                int i11 = 2;
                if ((b10 >> 5) == -2) {
                    int i12 = i7 + 1;
                    if (i10 > i12) {
                        byte b12 = bArr[i12];
                        if ((b12 & 192) == 128) {
                            int i13 = (b10 << 6) ^ (b12 ^ 3968);
                            lVar.invoke(i13 < 128 ? Integer.valueOf(REPLACEMENT_CODE_POINT) : Integer.valueOf(i13));
                        }
                        i7 += i11;
                    }
                    lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                    i11 = 1;
                    i7 += i11;
                } else if ((b10 >> 4) == -2) {
                    int i14 = i7 + 2;
                    if (i10 <= i14) {
                        lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                        int i15 = i7 + 1;
                        if (i10 <= i15 || (bArr[i15] & 192) != 128) {
                            i11 = 1;
                        }
                    } else {
                        byte b13 = bArr[i7 + 1];
                        if ((b13 & 192) == 128) {
                            byte b14 = bArr[i14];
                            if ((b14 & 192) == 128) {
                                int i16 = (b10 << ConstantPoolEntry.CP_NameAndType) ^ ((b14 ^ (-123008)) ^ (b13 << 6));
                                lVar.invoke((i16 >= 2048 && (55296 > i16 || i16 >= 57344)) ? Integer.valueOf(i16) : Integer.valueOf(REPLACEMENT_CODE_POINT));
                                i11 = 3;
                            } else {
                                lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            }
                        } else {
                            lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            i11 = 1;
                        }
                    }
                    i7 += i11;
                } else if ((b10 >> 3) == -2) {
                    int i17 = i7 + 3;
                    if (i10 <= i17) {
                        lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                        int i18 = i7 + 1;
                        if (i10 <= i18 || (bArr[i18] & 192) != 128) {
                            i11 = 1;
                        } else {
                            int i19 = i7 + 2;
                            if (i10 > i19 && (bArr[i19] & 192) == 128) {
                                i11 = 3;
                            }
                        }
                    } else {
                        byte b15 = bArr[i7 + 1];
                        if ((b15 & 192) == 128) {
                            byte b16 = bArr[i7 + 2];
                            if ((b16 & 192) == 128) {
                                byte b17 = bArr[i17];
                                if ((b17 & 192) == 128) {
                                    int i20 = (b10 << 18) ^ (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << ConstantPoolEntry.CP_NameAndType));
                                    lVar.invoke((i20 <= 1114111 && (55296 > i20 || i20 >= 57344) && i20 >= 65536) ? Integer.valueOf(i20) : Integer.valueOf(REPLACEMENT_CODE_POINT));
                                    i11 = 4;
                                } else {
                                    lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                                    i11 = 3;
                                }
                            } else {
                                lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            }
                        } else {
                            lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            i11 = 1;
                        }
                    }
                    i7 += i11;
                } else {
                    lVar.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                    i7++;
                }
            }
        }
    }

    public static final long size(String str) {
        i.e(str, "<this>");
        return size$default(str, 0, 0, 3, null);
    }

    public static /* synthetic */ long size$default(String str, int i7, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i7 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = str.length();
        }
        return size(str, i7, i10);
    }

    public static final long size(String str, int i7) {
        i.e(str, "<this>");
        return size$default(str, i7, 0, 2, null);
    }

    public static final long size(String str, int i7, int i10) {
        int i11;
        i.e(str, "<this>");
        if (i7 < 0) {
            throw new IllegalArgumentException(a.f(i7, "beginIndex < 0: ").toString());
        }
        if (i10 >= i7) {
            if (i10 > str.length()) {
                StringBuilder sbS = c.s("endIndex > string.length: ", i10, " > ");
                sbS.append(str.length());
                throw new IllegalArgumentException(sbS.toString().toString());
            }
            long j = 0;
            while (i7 < i10) {
                char cCharAt = str.charAt(i7);
                if (cCharAt < 128) {
                    j++;
                } else {
                    if (cCharAt < 2048) {
                        i11 = 2;
                    } else if (cCharAt < 55296 || cCharAt > 57343) {
                        i11 = 3;
                    } else {
                        int i12 = i7 + 1;
                        char cCharAt2 = i12 < i10 ? str.charAt(i12) : (char) 0;
                        if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                            j++;
                            i7 = i12;
                        } else {
                            j += (long) 4;
                            i7 += 2;
                        }
                    }
                    j += (long) i11;
                }
                i7++;
            }
            return j;
        }
        throw new IllegalArgumentException(a.i("endIndex < beginIndex: ", i10, i7, " < ").toString());
    }
}
