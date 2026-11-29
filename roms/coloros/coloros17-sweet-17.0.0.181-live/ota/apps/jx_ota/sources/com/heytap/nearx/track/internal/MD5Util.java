package com.heytap.nearx.track.internal;

import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
class MD5Util {
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final String TAG = "MD5Util";
    private static MessageDigest sMessagedigest;

    static {
        sMessagedigest = null;
        try {
            sMessagedigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused) {
        }
    }

    private MD5Util() {
    }

    private static void appendHexPair(byte b4, StringBuffer stringBuffer) {
        char[] cArr = HEX_DIGITS;
        char c = cArr[(b4 & 240) >> 4];
        char c4 = cArr[b4 & 15];
        stringBuffer.append(c);
        stringBuffer.append(c4);
    }

    private static String bufferToHex(byte[] bArr) {
        return bufferToHex(bArr, 0, bArr.length);
    }

    public static String getMD5String(String str) {
        return TextUtils.isEmpty(str) ? "" : getMD5String(str.getBytes());
    }

    private static String bufferToHex(byte[] bArr, int i9, int i10) {
        StringBuffer stringBuffer = new StringBuffer(i10 * 2);
        int i11 = i10 + i9;
        while (i9 < i11) {
            appendHexPair(bArr[i9], stringBuffer);
            i9++;
        }
        return stringBuffer.toString();
    }

    private static String getMD5String(byte[] bArr) {
        sMessagedigest.update(bArr);
        return bufferToHex(sMessagedigest.digest());
    }
}
