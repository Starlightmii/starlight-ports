package com.heytap.nearx.tangramconfig.env;

/* JADX INFO: loaded from: classes.dex */
public class AreaEnv {
    private static final int KEY = 17;
    private static final int[] HTTPS = {121, 101, 101, 97, 98, 43, 62, 62};
    private static final int[] APPCONF = {124, 117, 97, 60, 112, 97, 97, 114, 126, 127, 119};
    private static final int[] HEYTAP = {121, 116, 104, 101, 112, 97};
    private static final int[] DOWNLOAD = {117, 126, 102, 127, 125, 126, 112, 117};
    private static final int[] COM = {114, 126, 124};
    private static final int[] DL = {117, 125};
    private static final int[] DOT = {63};
    private static final int[] S = {60, 52, 98};
    private static final int[] CN = {60, 114, 127};
    private static final int[] EU = {116, 100};
    private static final int[] EUEX = {116, 100, 116, 105};
    private static final int[] CLOUDCONF = {114, 125, 126, 100, 117, 114, 126, 127, 119};
    private static final int[] APP = {60, 112, 97, 97};
    private static final int[] HEYTAPMOBILE = {121, 116, 104, 101, 112, 97, 124, 126, 115, 120, 125, 116};

    public static final String cnUrl() {
        return "gn";
    }

    public static final String configUrl(String str) {
        if (str == null || str.isEmpty()) {
            int[] iArr = HTTPS;
            int[] iArr2 = CLOUDCONF;
            int[] iArr3 = APP;
            int[] iArr4 = DOT;
            return toString(iArr, iArr2, iArr3, iArr4, HEYTAPMOBILE, iArr4, COM);
        }
        if (toString(EUEX).equalsIgnoreCase(str)) {
            str = toString(EU);
        }
        String lowerCase = str.toLowerCase();
        int[] iArr5 = HTTPS;
        int[] iArr6 = CLOUDCONF;
        int[] iArr7 = APP;
        int[] iArr8 = S;
        int[] iArr9 = DOT;
        return String.format(toString(iArr5, iArr6, iArr7, iArr8, iArr9, HEYTAPMOBILE, iArr9, COM), lowerCase);
    }

    public static final String toString(int[]... iArr) {
        int length = iArr.length;
        int length2 = 0;
        for (int[] iArr2 : iArr) {
            length2 += iArr2.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            System.arraycopy(xor(iArr[i9]), 0, bArr, length3, iArr[i9].length);
            length3 += iArr[i9].length;
        }
        return new String(bArr);
    }

    private static byte[] xor(int[] iArr) {
        int length = iArr.length;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            bArr[i9] = (byte) (iArr[i9] ^ 17);
        }
        return bArr;
    }
}
