package com.google.common.base;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements w {
    public static String a(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i9 = 0; i9 < 4; i9++) {
            cArr[5 - i9] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public int b(String str) {
        int i9 = 0;
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (d(str.charAt(i10))) {
                i9++;
            }
        }
        return i9;
    }

    public int c(int i9, String str) {
        int length = str.length();
        y.m(i9, length);
        while (i9 < length) {
            if (d(str.charAt(i9))) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    public abstract boolean d(char c);
}
