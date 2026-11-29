package com.google.android.gms.internal.amapi;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class zzamy {
    public static String zza(String str, String str2, boolean z10) {
        if (str2.length() > 23) {
            int i9 = -1;
            for (int length = str2.length() - 1; length >= 0; length--) {
                char cCharAt = str2.charAt(length);
                if (cCharAt == '.' || cCharAt == '$') {
                    i9 = length;
                    break;
                }
            }
            str2 = str2.substring(i9 + 1);
        }
        String strConcat = "".concat(String.valueOf(str2));
        return strConcat.substring(0, Math.min(strConcat.length(), 23));
    }

    public static int zzb(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue >= Level.SEVERE.intValue()) {
            return 6;
        }
        if (iIntValue >= Level.WARNING.intValue()) {
            return 5;
        }
        if (iIntValue >= Level.INFO.intValue()) {
            return 4;
        }
        return iIntValue >= Level.FINE.intValue() ? 3 : 2;
    }
}
