package n8;

import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.ota.OTAApplication;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f11877a = SystemProperties.getInt("debug.ota.log.level", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f11878b;
    public static final String c;
    public static volatile String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile String f11879e;

    static {
        f11878b = SystemProperties.getBoolean("persist.sys.assert.panic", false) || SystemProperties.getBoolean("persist.sys.alwayson.enable", false);
        c = OTAApplication.f7927f;
    }

    public static void a(int i9, String str, String str2) {
        if (!f11878b || f11877a < i9) {
            return;
        }
        Log.d(c, dc.a.e(str, ": ", str2));
    }

    public static void b(String str) {
        if (f11878b) {
            Log.d(c, str);
        }
    }

    public static void c(String str, String str2) {
        if (f11878b) {
            Log.d(c, str + ": " + str2);
        }
    }

    public static void d(String str, String str2) {
        if (f11878b) {
            Log.e(c, str + ": " + str2);
        }
    }

    public static void e(String str, String str2, Exception exc) {
        if (f11878b) {
            Log.e(c, dc.a.e(str, ":", str2), exc);
        }
    }

    public static void f(String str) {
        if (f11878b) {
            Log.i(c, str);
        }
    }

    public static void g(String str, String str2) {
        if (f11878b) {
            Log.i(c, dc.a.e(str, ": ", str2));
        }
    }

    public static void h(String str, String str2, HashMap map) {
        if (f11878b) {
            try {
                if (!hd.b.f9641s) {
                    String strX = h.x();
                    String strReplace = str2.replace(strX, g.v0(strX));
                    String strF = com.oplus.ota.shelf.g.f();
                    if (!"new".equals(strF)) {
                        strReplace = strReplace.replace(strF, g.v0(strF));
                    }
                    String strI = com.oplus.ota.shelf.g.i();
                    str2 = strReplace.replace(strI, g.v0(strI));
                    if (map != null && !map.isEmpty()) {
                        Iterator it = map.keySet().iterator();
                        while (it.hasNext()) {
                            String string = it.next().toString();
                            if (!TextUtils.isEmpty(string)) {
                                str2 = str2.replace(string, (String) map.get(string));
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(d)) {
                    int length = d.length();
                    str2 = str2.replace(d, d.substring(0, length / 4) + "******" + d.substring((length / 4) * 3));
                }
                if (!TextUtils.isEmpty(f11879e)) {
                    int length2 = f11879e.length();
                    str2 = str2.replace(f11879e, f11879e.substring(0, length2 / 4) + "******" + f11879e.substring((length2 / 4) * 3));
                }
                str2 = str2.replaceFirst("https:.*?\\.zip", "******").replaceFirst("https:.*?\\.zip", "******");
            } catch (Exception e3) {
                d(str, e3.toString());
            }
            Log.d(c, str + ": " + str2);
        }
    }

    public static void i(String str, String str2) {
        if (f11878b) {
            Log.w(c, dc.a.e(str, ": ", str2));
        }
    }
}
