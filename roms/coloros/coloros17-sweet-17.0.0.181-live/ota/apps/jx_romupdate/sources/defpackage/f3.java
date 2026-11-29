package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class f3 {
    public static final List c = Arrays.asList("com.oplus.romupdate.url", "com.oplus.romupdate.pubkey", "com.oplus.romupdate.pubkey_ver", "com.oplus.romupdate.is_exp", "com.oplus.romupdate.is_log_print_limit");
    public static volatile f3 d;
    public Context a;
    public HashMap b;

    public static f3 c(Context context) {
        if (d == null) {
            synchronized (f3.class) {
                try {
                    if (d == null) {
                        f3 f3Var = new f3();
                        f3Var.b = new HashMap();
                        f3Var.a = context.getApplicationContext();
                        VarHandle.storeStoreFence();
                        d = f3Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public final void a(Object obj, String str) {
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("pref_appfeature", 0);
        if (obj instanceof Integer) {
            sharedPreferences.edit().putInt(str, ((Integer) obj).intValue()).apply();
            return;
        }
        if (obj instanceof Boolean) {
            sharedPreferences.edit().putBoolean(str, ((Boolean) obj).booleanValue()).apply();
            return;
        }
        if (obj instanceof String) {
            sharedPreferences.edit().putString(str, (String) obj).apply();
            return;
        }
        if (obj instanceof Float) {
            sharedPreferences.edit().putFloat(str, ((Float) obj).floatValue()).apply();
            return;
        }
        if (obj instanceof Long) {
            sharedPreferences.edit().putLong(str, ((Long) obj).longValue()).apply();
        } else {
            if (obj == null) {
                sharedPreferences.edit().putString(str, null).apply();
                return;
            }
            nb.b("AppFeature", "backup failed. not support type: " + obj.getClass());
        }
    }

    public final boolean b(String str) {
        boolean z;
        HashMap map = this.b;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj == null) {
                return false;
            }
            return ((Boolean) obj).booleanValue();
        }
        boolean zBooleanValue = ((Boolean) f(Boolean.FALSE, str)).booleanValue();
        String strB = j3.b(this.a.getContentResolver(), str, "boolean");
        if (strB != null) {
            try {
                z = Boolean.parseBoolean(strB);
            } catch (Exception e) {
                Log.i("AppFeatureProviderUtils", "getBoolean error:" + e.toString());
                z = zBooleanValue;
            }
        } else {
            z = zBooleanValue;
        }
        if (zBooleanValue != z) {
            a(Boolean.valueOf(z), str);
        }
        map.put(str, Boolean.valueOf(z));
        return z;
    }

    public final String d(String str) {
        String str2;
        HashMap map = this.b;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            return obj == null ? "" : (String) obj;
        }
        String str3 = (String) f("", str);
        String strB = j3.b(this.a.getContentResolver(), str, "String");
        if (strB == null) {
            str2 = strB;
            str2 = str3;
        }
        str2 = strB;
        if (!str3.equals(str2)) {
            a(str2, str);
        }
        map.put(str, str2);
        return str2;
    }

    public final boolean e() {
        boolean zB = b("com.oplus.romupdate.is_log_print_limit");
        nb.a("AppFeature", "isLogPrintLimit: " + zB);
        return zB;
    }

    public final Object f(Object obj, String str) {
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("pref_appfeature", 0);
        if (obj instanceof Integer) {
            return Integer.valueOf(sharedPreferences.getInt(str, ((Integer) obj).intValue()));
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof String) {
            String string = sharedPreferences.getString(str, (String) obj);
            if (string == null) {
                return null;
            }
            return string;
        }
        if (obj instanceof Float) {
            return Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
        }
        nb.b("AppFeature", "backup failed. not support type: " + obj.getClass());
        return obj;
    }
}
