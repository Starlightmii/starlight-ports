package okio;

import androidx.view.e;
import com.allawn.cryptography.entity.CertParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import sf.b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0011\u001a'\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0080\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0013\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u0016\u001a\u00020\u0011*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a;\u0010\u0019\u001a\u00020\u0011*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0017\u001a;\u0010\u001a\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a;\u0010\u001c\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001b\u001a;\u0010\u001d\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010 \u001a\u00020\u00188\u0000X\u0080T¢\u0006\u0006\n\u0004\b \u0010!\"\u0014\u0010\"\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010$\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b$\u0010#\"\u0014\u0010%\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b%\u0010#\"\u0014\u0010&\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b&\u0010#\"\u0014\u0010'\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b'\u0010#\"\u0014\u0010(\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b(\u0010#\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"}, d2 = {"", "", "beginIndex", "endIndex", "", "size", "(Ljava/lang/String;II)J", "utf8Size", "codePoint", "", "isIsoControl", "(I)Z", "", "byte", "isUtf8Continuation", "(B)Z", "Lkotlin/Function1;", "Lkotlin/n;", "yield", "processUtf8Bytes", "(Ljava/lang/String;IILsf/b;)V", "", "processUtf8CodePoints", "([BIILsf/b;)V", "", "processUtf16Chars", "process2Utf8Bytes", "([BIILsf/b;)I", "process3Utf8Bytes", "process4Utf8Bytes", "REPLACEMENT_BYTE", "B", "REPLACEMENT_CHARACTER", CertParameters.COUNTRY, "REPLACEMENT_CODE_POINT", "I", "HIGH_SURROGATE_HEADER", "LOG_SURROGATE_HEADER", "MASK_2BYTES", "MASK_3BYTES", "MASK_4BYTES", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class Utf8 {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = 65533;
    public static final int REPLACEMENT_CODE_POINT = 65533;

    public static final boolean isIsoControl(int i9) {
        return (i9 >= 0 && i9 < 32) || (127 <= i9 && i9 < 160);
    }

    public static final boolean isUtf8Continuation(byte b4) {
        return (b4 & 192) == 128;
    }

    public static final int process2Utf8Bytes(byte[] bArr, int i9, int i10, b yield) {
        j.g(bArr, "<this>");
        j.g(yield, "yield");
        int i11 = i9 + 1;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i10 <= i11) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b4 = bArr[i9];
        byte b6 = bArr[i11];
        if ((b6 & 192) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        int i12 = (b6 ^ 3968) ^ (b4 << 6);
        if (i12 < 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        yield.invoke(Integer.valueOf(i12));
        return 2;
    }

    public static final int process3Utf8Bytes(byte[] bArr, int i9, int i10, b yield) {
        j.g(bArr, "<this>");
        j.g(yield, "yield");
        int i11 = i9 + 2;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i10 <= i11) {
            yield.invoke(numValueOf);
            int i12 = i9 + 1;
            return (i10 <= i12 || (bArr[i12] & 192) != 128) ? 1 : 2;
        }
        byte b4 = bArr[i9];
        byte b6 = bArr[i9 + 1];
        if ((b6 & 192) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b10 = bArr[i11];
        if ((b10 & 192) != 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        int i13 = ((b10 ^ (-123008)) ^ (b6 << 6)) ^ (b4 << 12);
        if (i13 < 2048) {
            yield.invoke(numValueOf);
            return 3;
        }
        if (55296 > i13 || i13 >= 57344) {
            yield.invoke(Integer.valueOf(i13));
            return 3;
        }
        yield.invoke(numValueOf);
        return 3;
    }

    public static final int process4Utf8Bytes(byte[] bArr, int i9, int i10, b yield) {
        j.g(bArr, "<this>");
        j.g(yield, "yield");
        int i11 = i9 + 3;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i10 <= i11) {
            yield.invoke(numValueOf);
            int i12 = i9 + 1;
            if (i10 <= i12 || (bArr[i12] & 192) != 128) {
                return 1;
            }
            int i13 = i9 + 2;
            return (i10 <= i13 || (bArr[i13] & 192) != 128) ? 2 : 3;
        }
        byte b4 = bArr[i9];
        byte b6 = bArr[i9 + 1];
        if ((b6 & 192) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b10 = bArr[i9 + 2];
        if ((b10 & 192) != 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        byte b11 = bArr[i11];
        if ((b11 & 192) != 128) {
            yield.invoke(numValueOf);
            return 3;
        }
        int i14 = (((b11 ^ 3678080) ^ (b10 << 6)) ^ (b6 << 12)) ^ (b4 << 18);
        if (i14 > 1114111) {
            yield.invoke(numValueOf);
            return 4;
        }
        if (55296 <= i14 && i14 < 57344) {
            yield.invoke(numValueOf);
            return 4;
        }
        if (i14 < 65536) {
            yield.invoke(numValueOf);
            return 4;
        }
        yield.invoke(Integer.valueOf(i14));
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    public static final void processUtf16Chars(byte[] bArr, int i9, int i10, b yield) {
        j.g(bArr, "<this>");
        j.g(yield, "yield");
        while (i9 < i10) {
            byte b4 = bArr[i9];
            if (b4 >= 0) {
                yield.invoke(Character.valueOf((char) b4));
                i9++;
                while (i9 < i10) {
                    byte b6 = bArr[i9];
                    if (b6 < 0) {
                        break;
                    }
                    i9++;
                    yield.invoke(Character.valueOf((char) b6));
                }
            } else {
                int i11 = 2;
                if ((b4 >> 5) == -2) {
                    int i12 = i9 + 1;
                    if (i10 > i12) {
                        byte b10 = bArr[i12];
                        if ((b10 & 192) == 128) {
                            int i13 = (b4 << 6) ^ (b10 ^ 3968);
                            yield.invoke(Character.valueOf(i13 < 128 ? (char) REPLACEMENT_CODE_POINT : (char) i13));
                        }
                        i9 += i11;
                    }
                    yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                    i11 = 1;
                    i9 += i11;
                } else if ((b4 >> 4) == -2) {
                    int i14 = i9 + 2;
                    if (i10 <= i14) {
                        yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                        int i15 = i9 + 1;
                        if (i10 <= i15 || (bArr[i15] & 192) != 128) {
                            i11 = 1;
                        }
                    } else {
                        byte b11 = bArr[i9 + 1];
                        if ((b11 & 192) == 128) {
                            byte b12 = bArr[i14];
                            if ((b12 & 192) == 128) {
                                int i16 = (b4 << 12) ^ ((b12 ^ (-123008)) ^ (b11 << 6));
                                yield.invoke(Character.valueOf((i16 >= 2048 && (55296 > i16 || i16 >= 57344)) ? (char) i16 : (char) REPLACEMENT_CODE_POINT));
                                i11 = 3;
                            } else {
                                yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                            }
                        } else {
                            yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                            i11 = 1;
                        }
                    }
                    i9 += i11;
                } else if ((b4 >> 3) == -2) {
                    int i17 = i9 + 3;
                    if (i10 <= i17) {
                        yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                        int i18 = i9 + 1;
                        if (i10 <= i18 || (bArr[i18] & 192) != 128) {
                            i11 = 1;
                        } else {
                            int i19 = i9 + 2;
                            if (i10 > i19 && (bArr[i19] & 192) == 128) {
                                i11 = 3;
                            }
                        }
                    } else {
                        byte b13 = bArr[i9 + 1];
                        if ((b13 & 192) == 128) {
                            byte b14 = bArr[i9 + 2];
                            if ((b14 & 192) == 128) {
                                byte b15 = bArr[i17];
                                if ((b15 & 192) == 128) {
                                    int i20 = (b4 << 18) ^ (((b15 ^ 3678080) ^ (b14 << 6)) ^ (b13 << 12));
                                    if (i20 <= 1114111 && ((55296 > i20 || i20 >= 57344) && i20 >= 65536 && i20 != 65533)) {
                                        yield.invoke(Character.valueOf((char) ((i20 >>> 10) + HIGH_SURROGATE_HEADER)));
                                        yield.invoke(Character.valueOf((char) ((i20 & 1023) + LOG_SURROGATE_HEADER)));
                                    } else {
                                        yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                    }
                                    i11 = 4;
                                } else {
                                    yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                    i11 = 3;
                                }
                            } else {
                                yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                            }
                        } else {
                            yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                            i11 = 1;
                        }
                    }
                    i9 += i11;
                } else {
                    yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                    i9++;
                }
            }
        }
    }

    public static final void processUtf8Bytes(String str, int i9, int i10, b yield) {
        int i11;
        char cCharAt;
        j.g(str, "<this>");
        j.g(yield, "yield");
        while (i9 < i10) {
            char cCharAt2 = str.charAt(i9);
            if (j.i(cCharAt2, 128) < 0) {
                yield.invoke(Byte.valueOf((byte) cCharAt2));
                i9++;
                while (i9 < i10 && j.i(str.charAt(i9), 128) < 0) {
                    yield.invoke(Byte.valueOf((byte) str.charAt(i9)));
                    i9++;
                }
            } else {
                if (j.i(cCharAt2, 2048) < 0) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> 6) | 192)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (55296 > cCharAt2 || cCharAt2 >= 57344) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> '\f') | 224)));
                    yield.invoke(Byte.valueOf((byte) (((cCharAt2 >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (j.i(cCharAt2, 56319) > 0 || i10 <= (i11 = i9 + 1) || 56320 > (cCharAt = str.charAt(i11)) || cCharAt >= 57344) {
                    yield.invoke(Byte.valueOf(REPLACEMENT_BYTE));
                } else {
                    int iCharAt = (str.charAt(i11) + (cCharAt2 << '\n')) - 56613888;
                    yield.invoke(Byte.valueOf((byte) ((iCharAt >> 18) | 240)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 12) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((iCharAt & 63) | 128)));
                    i9 += 2;
                }
                i9++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    public static final void processUtf8CodePoints(byte[] bArr, int i9, int i10, b yield) {
        j.g(bArr, "<this>");
        j.g(yield, "yield");
        while (i9 < i10) {
            byte b4 = bArr[i9];
            if (b4 >= 0) {
                yield.invoke(Integer.valueOf(b4));
                i9++;
                while (i9 < i10) {
                    byte b6 = bArr[i9];
                    if (b6 < 0) {
                        break;
                    }
                    i9++;
                    yield.invoke(Integer.valueOf(b6));
                }
            } else {
                int i11 = 2;
                if ((b4 >> 5) == -2) {
                    int i12 = i9 + 1;
                    if (i10 > i12) {
                        byte b10 = bArr[i12];
                        if ((b10 & 192) == 128) {
                            int i13 = (b4 << 6) ^ (b10 ^ 3968);
                            yield.invoke(i13 < 128 ? Integer.valueOf(REPLACEMENT_CODE_POINT) : Integer.valueOf(i13));
                        }
                        i9 += i11;
                    }
                    yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                    i11 = 1;
                    i9 += i11;
                } else if ((b4 >> 4) == -2) {
                    int i14 = i9 + 2;
                    if (i10 <= i14) {
                        yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                        int i15 = i9 + 1;
                        if (i10 <= i15 || (bArr[i15] & 192) != 128) {
                            i11 = 1;
                        }
                    } else {
                        byte b11 = bArr[i9 + 1];
                        if ((b11 & 192) == 128) {
                            byte b12 = bArr[i14];
                            if ((b12 & 192) == 128) {
                                int i16 = (b4 << 12) ^ ((b12 ^ (-123008)) ^ (b11 << 6));
                                yield.invoke((i16 >= 2048 && (55296 > i16 || i16 >= 57344)) ? Integer.valueOf(i16) : Integer.valueOf(REPLACEMENT_CODE_POINT));
                                i11 = 3;
                            } else {
                                yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            }
                        } else {
                            yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            i11 = 1;
                        }
                    }
                    i9 += i11;
                } else if ((b4 >> 3) == -2) {
                    int i17 = i9 + 3;
                    if (i10 <= i17) {
                        yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                        int i18 = i9 + 1;
                        if (i10 <= i18 || (bArr[i18] & 192) != 128) {
                            i11 = 1;
                        } else {
                            int i19 = i9 + 2;
                            if (i10 > i19 && (bArr[i19] & 192) == 128) {
                                i11 = 3;
                            }
                        }
                    } else {
                        byte b13 = bArr[i9 + 1];
                        if ((b13 & 192) == 128) {
                            byte b14 = bArr[i9 + 2];
                            if ((b14 & 192) == 128) {
                                byte b15 = bArr[i17];
                                if ((b15 & 192) == 128) {
                                    int i20 = (b4 << 18) ^ (((b15 ^ 3678080) ^ (b14 << 6)) ^ (b13 << 12));
                                    yield.invoke((i20 <= 1114111 && (55296 > i20 || i20 >= 57344) && i20 >= 65536) ? Integer.valueOf(i20) : Integer.valueOf(REPLACEMENT_CODE_POINT));
                                    i11 = 4;
                                } else {
                                    yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                                    i11 = 3;
                                }
                            } else {
                                yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            }
                        } else {
                            yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            i11 = 1;
                        }
                    }
                    i9 += i11;
                } else {
                    yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                    i9++;
                }
            }
        }
    }

    public static final long size(String str) {
        j.g(str, "<this>");
        return size$default(str, 0, 0, 3, null);
    }

    public static /* synthetic */ long size$default(String str, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = str.length();
        }
        return size(str, i9, i10);
    }

    public static final long size(String str, int i9) {
        j.g(str, "<this>");
        return size$default(str, i9, 0, 2, null);
    }

    public static final long size(String str, int i9, int i10) {
        int i11;
        j.g(str, "<this>");
        if (i9 < 0) {
            throw new IllegalArgumentException(e.f(i9, "beginIndex < 0: ").toString());
        }
        if (i10 >= i9) {
            if (i10 > str.length()) {
                StringBuilder sbR = e.r(i10, "endIndex > string.length: ", " > ");
                sbR.append(str.length());
                throw new IllegalArgumentException(sbR.toString().toString());
            }
            long j2 = 0;
            while (i9 < i10) {
                char cCharAt = str.charAt(i9);
                if (cCharAt < 128) {
                    j2++;
                } else {
                    if (cCharAt < 2048) {
                        i11 = 2;
                    } else if (cCharAt < 55296 || cCharAt > 57343) {
                        i11 = 3;
                    } else {
                        int i12 = i9 + 1;
                        char cCharAt2 = i12 < i10 ? str.charAt(i12) : (char) 0;
                        if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                            j2++;
                            i9 = i12;
                        } else {
                            j2 += (long) 4;
                            i9 += 2;
                        }
                    }
                    j2 += (long) i11;
                }
                i9++;
            }
            return j2;
        }
        throw new IllegalArgumentException(e.g(i10, "endIndex < beginIndex: ", i9, " < ").toString());
    }
}
