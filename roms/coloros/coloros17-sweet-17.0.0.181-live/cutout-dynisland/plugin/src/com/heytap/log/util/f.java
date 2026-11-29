package com.heytap.log.util;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final HashMap b = new HashMap();
    public SharedPreferences a;

    public static f a() {
        f fVar;
        String str = "share_data";
        int i = 0;
        while (true) {
            if (i >= 10) {
                str = "SPUtil";
                break;
            }
            if (!Character.isWhitespace("share_data".charAt(i))) {
                break;
            }
            i++;
        }
        HashMap map = b;
        f fVar2 = (f) map.get(str);
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f.class) {
            try {
                fVar = (f) map.get(str);
                if (fVar == null) {
                    fVar = new f();
                    fVar.a = a.f.getSharedPreferences(str, 4);
                    map.put(str, fVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public final int b(String str, int i) {
        if ("maxTimePerDay".equalsIgnoreCase(str) && !TextUtils.isEmpty(a.b)) {
            str = str + "_" + a.b;
        }
        return this.a.getInt(str, i);
    }

    public final long c(String str) {
        if (("lastCheckTime".equalsIgnoreCase(str) || "hasCheckTimes".equalsIgnoreCase(str)) && !TextUtils.isEmpty(a.b)) {
            str = str + "_" + a.b;
        }
        return this.a.getLong(str, -1L);
    }

    public final String d(String str) {
        return this.a.getString(str, "");
    }

    public final void e(long j, String str) {
        if (("hasCheckTimes".equalsIgnoreCase(str) || "lastCheckTime".equalsIgnoreCase(str)) && !TextUtils.isEmpty(a.b)) {
            str = str + "_" + a.b;
        }
        this.a.edit().putLong(str, j).apply();
    }

    public final void f(String str, String str2) {
        g.a(new com.heytap.log.strategy.a(this, str, str2));
    }
}
