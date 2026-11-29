package com.platform.usercenter.tools.algorithm;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class XORUtils {
    public static String encrypt(String str, int i9) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        for (int i10 = 0; i10 < length; i10++) {
            bytes[i10] = (byte) (bytes[i10] ^ i9);
        }
        return new String(bytes);
    }

    public byte[] decrypt(byte[] bArr) {
        for (int length = bArr.length - 1; length > 0; length--) {
            bArr[length] = (byte) (bArr[length] ^ bArr[length - 1]);
        }
        bArr[0] = (byte) (bArr[0] ^ 18);
        return bArr;
    }

    public byte[] encrypt(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte b4 = 18;
        for (int i9 = 0; i9 < length; i9++) {
            b4 = (byte) (b4 ^ bArr[i9]);
            bArr[i9] = b4;
        }
        return bArr;
    }
}
