package com.heytap.log.util;

import android.text.TextUtils;
import android.util.Base64;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final ConcurrentHashMap a = new ConcurrentHashMap(16);
    public static final String b = a("T1BQTw==");
    public static final String c = a("b3Bwbw==");
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;

    static {
        a("T3Bwbw==");
        d = a("UmVhbG1l");
        a("cmVhbG1l");
        e = a("T25lUGx1cw==");
        f = a("b25lcGx1cw==");
        a("Q29sb3JPUw==");
        a("Q09MT1JPUw==");
        a("Y29sb3Jvcw==");
        a("Y29sb3JPUw==");
        a("Y29sb3I=");
        a("Q29sb3JCdWlsZA==");
        g = a("T3BsdXNPUw==");
        h = a("SHlkcm9nZW4gT1Mg");
        i = a("T3h5Z2VuIE9TIA==");
    }

    public static String a(String str) {
        ConcurrentHashMap concurrentHashMap = a;
        String str2 = (String) concurrentHashMap.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String str3 = new String(Base64.decode(str.getBytes(), 0));
        concurrentHashMap.put(str, str3);
        return str3;
    }
}
