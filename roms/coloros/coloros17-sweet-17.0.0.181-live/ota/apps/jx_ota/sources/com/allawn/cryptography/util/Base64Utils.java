package com.allawn.cryptography.util;

import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public class Base64Utils {
    public static byte[] decodeFromString(String str) {
        return Base64.decode(str, 2);
    }

    public static String encodeToString(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }
}
