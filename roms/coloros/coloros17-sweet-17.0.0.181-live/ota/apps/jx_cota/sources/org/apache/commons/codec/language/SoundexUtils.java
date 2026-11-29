package org.apache.commons.codec.language;

import java.util.Locale;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes.dex */
final class SoundexUtils {
    public static String clean(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            if (Character.isLetter(str.charAt(i10))) {
                cArr[i7] = str.charAt(i10);
                i7++;
            }
        }
        return i7 == length ? str.toUpperCase(Locale.ENGLISH) : new String(cArr, 0, i7).toUpperCase(Locale.ENGLISH);
    }

    public static int difference(StringEncoder stringEncoder, String str, String str2) {
        return differenceEncoded(stringEncoder.encode(str), stringEncoder.encode(str2));
    }

    public static int differenceEncoded(String str, String str2) {
        if (str == null || str2 == null) {
            return 0;
        }
        int iMin = Math.min(str.length(), str2.length());
        int i7 = 0;
        for (int i10 = 0; i10 < iMin; i10++) {
            if (str.charAt(i10) == str2.charAt(i10)) {
                i7++;
            }
        }
        return i7;
    }
}
