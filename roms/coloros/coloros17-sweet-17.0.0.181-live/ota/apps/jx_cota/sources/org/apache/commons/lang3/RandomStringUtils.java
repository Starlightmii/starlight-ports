package org.apache.commons.lang3;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: loaded from: classes.dex */
public class RandomStringUtils {
    private static ThreadLocalRandom random() {
        return ThreadLocalRandom.current();
    }

    public static String randomAlphabetic(int i7) {
        return random(i7, true, false);
    }

    public static String randomAlphanumeric(int i7) {
        return random(i7, true, true);
    }

    public static String randomAscii(int i7) {
        return random(i7, 32, 127, false, false);
    }

    public static String randomGraph(int i7) {
        return random(i7, 33, 126, false, false);
    }

    public static String randomNumeric(int i7) {
        return random(i7, false, true);
    }

    public static String randomPrint(int i7) {
        return random(i7, 32, 126, false, false);
    }

    public static String random(int i7) {
        return random(i7, false, false);
    }

    public static String randomAlphabetic(int i7, int i10) {
        return randomAlphabetic(RandomUtils.nextInt(i7, i10));
    }

    public static String randomAlphanumeric(int i7, int i10) {
        return randomAlphanumeric(RandomUtils.nextInt(i7, i10));
    }

    public static String randomAscii(int i7, int i10) {
        return randomAscii(RandomUtils.nextInt(i7, i10));
    }

    public static String randomGraph(int i7, int i10) {
        return randomGraph(RandomUtils.nextInt(i7, i10));
    }

    public static String randomNumeric(int i7, int i10) {
        return randomNumeric(RandomUtils.nextInt(i7, i10));
    }

    public static String randomPrint(int i7, int i10) {
        return randomPrint(RandomUtils.nextInt(i7, i10));
    }

    public static String random(int i7, boolean z10, boolean z11) {
        return random(i7, 0, 0, z10, z11);
    }

    public static String random(int i7, char... cArr) {
        if (cArr == null) {
            return random(i7, 0, 0, false, false, null, random());
        }
        return random(i7, 0, cArr.length, false, false, cArr, random());
    }

    public static String random(int i7, int i10, int i11, boolean z10, boolean z11) {
        return random(i7, i10, i11, z10, z11, null, random());
    }

    public static String random(int i7, int i10, int i11, boolean z10, boolean z11, char... cArr) {
        return random(i7, i10, i11, z10, z11, cArr, random());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String random(int i7, int i10, int i11, boolean z10, boolean z11, char[] cArr, Random random) {
        char cNextInt;
        if (i7 == 0) {
            return "";
        }
        if (i7 >= 0) {
            if (cArr != 0 && cArr.length == 0) {
                throw new IllegalArgumentException("The chars array must not be empty");
            }
            if (i10 == 0 && i11 == 0) {
                if (cArr != 0) {
                    i11 = cArr.length;
                } else if (z10 || z11) {
                    i11 = 123;
                    i10 = 32;
                } else {
                    i11 = 1114111;
                }
            } else if (i11 <= i10) {
                throw new IllegalArgumentException("Parameter end (" + i11 + ") must be greater than start (" + i10 + ")");
            }
            if (cArr == 0 && ((z11 && i11 <= 48) || (z10 && i11 <= 65))) {
                throw new IllegalArgumentException(a0.c.l("Parameter end (", i11, ") must be greater then (48) for generating digits or greater then (65) for generating letters."));
            }
            StringBuilder sb = new StringBuilder(i7);
            int i12 = i11 - i10;
            while (true) {
                int i13 = i7 - 1;
                if (i7 != 0) {
                    if (cArr == 0) {
                        cNextInt = random.nextInt(i12) + i10;
                        int type = Character.getType(cNextInt);
                        if (type == 0 || type == 18 || type == 19) {
                        }
                    } else {
                        cNextInt = cArr[random.nextInt(i12) + i10];
                    }
                    int iCharCount = Character.charCount(cNextInt);
                    if (i13 != 0 || iCharCount <= 1) {
                        if ((z10 && Character.isLetter(cNextInt)) || ((z11 && Character.isDigit(cNextInt)) || (!z10 && !z11))) {
                            sb.appendCodePoint(cNextInt);
                            i7 = iCharCount == 2 ? i7 - 2 : i13;
                        }
                    }
                } else {
                    return sb.toString();
                }
            }
        } else {
            throw new IllegalArgumentException(a0.c.l("Requested random string length ", i7, " is less than 0."));
        }
    }

    public static String random(int i7, String str) {
        if (str == null) {
            return random(i7, 0, 0, false, false, null, random());
        }
        return random(i7, str.toCharArray());
    }
}
