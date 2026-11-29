package com.platform.usercenter.common.util;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class AcXORUtils {
    public static String encrypt(String str) {
        return encrypt(str, 8);
    }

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
}
