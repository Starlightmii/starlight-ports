package com.heytap.mcssdk.utils;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f5087a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f5088b = "Y29tLm5lYXJtZS5tY3M=";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f5089c = "";

    private static String a() {
        if (TextUtils.isEmpty(f5089c)) {
            f5089c = new String(com.heytap.mcssdk.a.a.b(f5088b));
        }
        byte[] bArrA = a(a(f5089c));
        return bArrA != null ? new String(bArrA, Charset.forName("UTF-8")) : "";
    }

    public static String b(String str) {
        boolean z10;
        String strC = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            strC = c.a(str, a());
            d.b("sdkDecrypt desDecrypt des data " + strC);
            z10 = true;
        } catch (Exception e10) {
            d.b("sdkDecrypt DES excepiton " + e10.toString());
            z10 = false;
        }
        if (TextUtils.isEmpty(strC) ? false : z10) {
            return strC;
        }
        try {
            strC = pa.d.c(str);
            f5087a = "AES";
            e.c().a(f5087a);
            d.b("sdkDecrypt desDecrypt aes data ".concat(strC));
            return strC;
        } catch (Exception e11) {
            d.b("sdkDecrypt AES excepiton " + e11.toString());
            return strC;
        }
    }

    public static String c(String str) {
        boolean z10;
        String strA = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            strA = pa.d.c(str);
            d.b("sdkDecrypt aesDecrypt aes data ".concat(strA));
            z10 = true;
        } catch (Exception e10) {
            d.b("sdkDecrypt AES excepiton " + e10.toString());
            z10 = false;
        }
        if (TextUtils.isEmpty(strA) ? false : z10) {
            return strA;
        }
        try {
            strA = c.a(str, a());
            f5087a = "DES";
            e.c().a(f5087a);
            d.b("sdkDecrypt aesDecrypt des data " + strA);
            return strA;
        } catch (Exception e11) {
            d.b("sdkDecrypt DES excepiton " + e11.toString());
            return strA;
        }
    }

    public static String d(String str) {
        d.b("sdkDecrypt start data " + str);
        if (TextUtils.isEmpty(f5087a)) {
            f5087a = e.c().b();
        }
        if ("DES".equals(f5087a)) {
            d.b("sdkDecrypt start DES");
            return b(str);
        }
        d.b("sdkDecrypt start AES");
        return c(str);
    }

    public static byte[] a(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    public static byte[] a(byte[] bArr) {
        int length = bArr.length % 2 == 0 ? bArr.length : bArr.length - 1;
        for (int i7 = 0; i7 < length; i7 += 2) {
            byte b10 = bArr[i7];
            int i10 = i7 + 1;
            bArr[i7] = bArr[i10];
            bArr[i10] = b10;
        }
        return bArr;
    }
}
