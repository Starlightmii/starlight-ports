package org.apache.commons.compress.harmony.unpack200;

/* JADX INFO: loaded from: classes.dex */
public final class SegmentUtils {
    public static int countArgs(String str) {
        return countArgs(str, 1);
    }

    public static int countBit16(int[] iArr) {
        int i7 = 0;
        for (int i10 : iArr) {
            if ((i10 & IcTuple.NESTED_CLASS_FLAG) != 0) {
                i7++;
            }
        }
        return i7;
    }

    public static int countInvokeInterfaceArgs(String str) {
        return countArgs(str, 2);
    }

    public static int countMatches(long[] jArr, IMatcher iMatcher) {
        int i7 = 0;
        for (long j : jArr) {
            if (iMatcher.matches(j)) {
                i7++;
            }
        }
        return i7;
    }

    public static int countArgs(String str, int i7) {
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(41);
        if (iIndexOf == -1 || iIndexOf2 == -1 || iIndexOf2 < iIndexOf) {
            throw new IllegalArgumentException("No arguments");
        }
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = iIndexOf + 1; i11 < iIndexOf2; i11++) {
            char cCharAt = str.charAt(i11);
            if (z10 && cCharAt == ';') {
                z10 = false;
                z11 = false;
            } else if (!z10 && cCharAt == 'L') {
                i10++;
                z10 = true;
            } else if (cCharAt == '[') {
                z11 = true;
            } else if (!z10) {
                if (z11) {
                    i10++;
                    z11 = false;
                } else {
                    i10 = (cCharAt == 'D' || cCharAt == 'J') ? i10 + i7 : i10 + 1;
                }
            }
        }
        return i10;
    }

    public static int countBit16(long[] jArr) {
        int i7 = 0;
        for (long j : jArr) {
            if ((j & 65536) != 0) {
                i7++;
            }
        }
        return i7;
    }

    public static int countBit16(long[][] jArr) {
        int i7 = 0;
        for (long[] jArr2 : jArr) {
            for (long j : jArr2) {
                if ((j & 65536) != 0) {
                    i7++;
                }
            }
        }
        return i7;
    }

    public static int countMatches(long[][] jArr, IMatcher iMatcher) {
        int iCountMatches = 0;
        for (long[] jArr2 : jArr) {
            iCountMatches += countMatches(jArr2, iMatcher);
        }
        return iCountMatches;
    }
}
