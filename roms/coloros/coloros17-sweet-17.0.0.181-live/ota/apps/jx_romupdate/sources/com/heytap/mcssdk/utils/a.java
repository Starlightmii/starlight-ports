package com.heytap.mcssdk.utils;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final String a = "file";
    private static final String b = "ro.crypto.type";

    private static String a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a() {
        return a.equals(a(b));
    }
}
