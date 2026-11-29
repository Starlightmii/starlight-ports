package com.platform.usercenter.common.util;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes2.dex */
public class AcMD5Util {
    static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final String TAG = "AcMD5Util";

    private static String hex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        int i9 = 0;
        for (byte b4 : bArr) {
            int i10 = i9 + 1;
            char[] cArr2 = HEX_DIGITS;
            cArr[i9] = cArr2[(b4 >> 4) & 15];
            i9 += 2;
            cArr[i10] = cArr2[b4 & 15];
        }
        return new String(cArr);
    }

    public static String md5Hex(String str) {
        if (str == null) {
            AcLogUtil.e(TAG, "md5Hex s is null");
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            if (bArrDigest != null && bArrDigest.length > 0) {
                return hex(bArrDigest);
            }
            return null;
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e3) {
            AcLogUtil.e(TAG, "md5Hex e=" + e3);
            return str;
        }
    }
}
