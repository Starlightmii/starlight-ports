package ub;

import android.content.Context;
import android.os.SystemProperties;
import android.provider.Settings;
import androidx.appcompat.app.j;
import ic.f;
import n8.l;
import sc.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static String a() {
        return SystemProperties.get("ro.custom.define.version");
    }

    public static String b() {
        String str = SystemProperties.get("ro.build.custom.version.ota");
        if (str == null) {
            return str;
        }
        try {
            if (str.isEmpty() || !str.contains("_")) {
                return str;
            }
            String[] strArrSplit = str.split("_");
            return strArrSplit.length == 4 ? strArrSplit[1] : str;
        } catch (Exception e3) {
            l.c("EnterpriseUtil", "Exception:" + e3.toString());
            return str;
        }
    }

    public static String c() {
        return SystemProperties.get("ro.build.custom.version.ota");
    }

    public static String d(Context context, String str) {
        return (String) new f(context).l(str, "verifyCode");
    }

    public static boolean e() {
        j jVar = (j) c.q().f13066a;
        return jVar != null && jVar.isShowing();
    }

    public static boolean f(Context context) {
        return context != null && Settings.Secure.getInt(context.getContentResolver(), "ota_enable_config_custom", -1) == 0;
    }
}
