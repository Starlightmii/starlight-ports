package com.heytap.mcssdk.utils;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class CryptoUtil {
    private static final int DEFAULT_RADIX = 16;
    public static final String DES_KEY = "com.nearme.mcs";

    public static String desDecrypt(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return DESUtil.decrypt(str, getDesKey());
            } catch (Exception e3) {
                LogUtil.e("desDecrypt-" + e3.getMessage());
            }
        }
        return "";
    }

    public static String desEncrypt(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return DESUtil.encrypt(str, getDesKey());
            } catch (Exception e3) {
                LogUtil.e("desEncrypt-" + e3.getMessage());
            }
        }
        return "";
    }

    private static String getDesKey() {
        byte[] bArrSwapBytes = swapBytes(getUTF8Bytes(DES_KEY));
        return bArrSwapBytes != null ? new String(bArrSwapBytes, Charset.forName("UTF-8")) : "";
    }

    public static byte[] getUTF8Bytes(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    public static String parseByte2HexStr(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b4 : bArr) {
            String hexString = Integer.toHexString(b4 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            sb2.append(hexString.toUpperCase(Locale.getDefault()));
        }
        return sb2.toString();
    }

    public static byte[] parseHexStr2Byte(String str) {
        if (str.length() <= 0) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i9 = 0; i9 < str.length() / 2; i9++) {
            int i10 = i9 * 2;
            int i11 = i10 + 1;
            bArr[i9] = (byte) ((Integer.parseInt(str.substring(i10, i11), 16) * 16) + Integer.parseInt(str.substring(i11, i10 + 2), 16));
        }
        return bArr;
    }

    public static byte[] swapBytes(byte[] bArr) {
        int length = bArr.length % 2 == 0 ? bArr.length : bArr.length - 1;
        for (int i9 = 0; i9 < length; i9 += 2) {
            byte b4 = bArr[i9];
            int i10 = i9 + 1;
            bArr[i9] = bArr[i10];
            bArr[i10] = b4;
        }
        return bArr;
    }
}
