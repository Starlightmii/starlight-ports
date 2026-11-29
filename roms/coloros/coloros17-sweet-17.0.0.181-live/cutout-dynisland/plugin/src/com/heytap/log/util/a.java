package com.heytap.log.util;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.utrace.utils.SystemSettingsUtilsKt;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static String b = "";
    public static int c = 0;
    public static String d = "";
    public static Context e;
    public static Context f;
    public static String g;
    public static final Object a = new Object();
    public static final HashSet h = new HashSet(Arrays.asList("DZ", "EG", "AE", "BH", "OM", "QA", "KE", "MA", "TN", "SA", "NG", "UA", "AU", "NZ", "JP", "TW", "SG", "TH", "MY", "KH", "PH", "PK", "LK", "BD", "NP", "MM", "HK", "LK", "ZA", "NP", "KZ", "MX", "PE", "CL", "VN", "ID"));
    public static final int[] i = {82, 95};
    public static final int[] j = {88, 95};
    public static final int k = 1001;
    public static boolean l = false;

    /* JADX WARN: Code duplicated, block: B:24:0x00ac  */
    public static String a() {
        String strD;
        String country;
        String strI = c.i();
        if (TextUtils.isEmpty(strI) || !strI.trim().equalsIgnoreCase(d.f)) {
            String strG = g("persist.sys.oplus.region", "");
            if (TextUtils.isEmpty(strG)) {
                strG = g("persist.sys." + d.c + ".region", "");
            }
            String str = TextUtils.isEmpty(strG) ? "" : strG;
            if ("oc".equalsIgnoreCase(str)) {
                if (e.getPackageManager().hasSystemFeature(d.c + ".version.exp")) {
                    strD = str;
                } else {
                    strD = d();
                }
            } else {
                strD = str;
            }
            Log.d("HLog_AppUtil", "reloadRegionValue mRegion = " + strD + " tempRegion = " + strG);
            country = strD;
        } else {
            country = g("persist.sys.oplus.region", "");
            if (country.isEmpty()) {
                country = g("persist.sys.oem.region", d());
                if ("OverSeas".equalsIgnoreCase(country)) {
                    country = e.getResources().getConfiguration().locale.getCountry();
                    if (d().equalsIgnoreCase(country)) {
                        country = "OC";
                    }
                }
            }
        }
        if (TextUtils.isEmpty(country)) {
            country = e.getResources().getConfiguration().locale.getCountry();
            if (d().equalsIgnoreCase(country)) {
                country = d();
            }
            if (TextUtils.isEmpty(country)) {
                country = d();
            }
            Log.d("HLog_AppUtil", "autoRegionValue = " + country);
        }
        return country;
    }

    public static int b(Context context) {
        if (-1 == c && context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    c = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
                }
            } catch (Throwable th) {
                Log.e("HLog_AppUtil", "getAppVersionCode : " + th.toString());
            }
        }
        return c;
    }

    public static String c(Context context) {
        if (TextUtils.isEmpty(d) && context != null) {
            try {
                d = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e2) {
                Log.e("HLog_AppUtil", "getAppVersionName : " + e2.toString());
            }
        }
        return d;
    }

    public static String d() {
        return c.m(i);
    }

    public static boolean e() {
        boolean z = Boolean.parseBoolean(g("persist.sys.assert.panic", "false"));
        boolean z2 = Boolean.parseBoolean(g(SystemSettingsUtilsKt.LOG_ON_MKT, "false"));
        if (z || z2) {
            l = true;
            return true;
        }
        l = false;
        return false;
    }

    public static String f(Context context) {
        try {
            String strK = k(e);
            String packageName = context.getPackageName();
            if (TextUtils.isEmpty(strK) || strK.equals(packageName)) {
                return "main";
            }
            int iIndexOf = strK.indexOf(":");
            if (iIndexOf <= 0 || iIndexOf >= strK.length() - 1) {
                return strK.replace('.', '_');
            }
            String strSubstring = strK.substring(iIndexOf + 1);
            int iLastIndexOf = strSubstring.lastIndexOf(":");
            if (iLastIndexOf > 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            int iIndexOf2 = strSubstring.indexOf(".");
            if (iIndexOf2 > 0) {
                strSubstring = strSubstring.substring(0, iIndexOf2);
            }
            if (!strSubstring.isEmpty()) {
                strK = strSubstring;
            }
            return strK.replace('.', '_');
        } catch (Exception unused) {
            return "main";
        }
    }

    public static String g(String str, String str2) {
        Class<?> cls;
        Object objInvoke = null;
        try {
            cls = Class.forName("android.os.SystemProperties");
        } catch (Throwable unused) {
            cls = null;
        }
        Class[] clsArr = {String.class, String.class};
        Object[] objArr = {str, str2};
        if (cls != null && !TextUtils.isEmpty("get")) {
            try {
                Method methodF = c.f(cls, "get", clsArr);
                if (methodF != null) {
                    methodF.setAccessible(true);
                    objInvoke = methodF.invoke(null, objArr);
                }
            } catch (Throwable unused2) {
            }
        }
        return (String) objInvoke;
    }

    public static boolean h() {
        String strD = d();
        if (TextUtils.isEmpty(g)) {
            String strI = c.i();
            if (TextUtils.isEmpty(strI) || !strI.trim().equalsIgnoreCase(d.f)) {
                String strG = g("persist.sys.oplus.region", "");
                if (TextUtils.isEmpty(strG)) {
                    strG = g("persist.sys." + d.c + ".region", "");
                }
                if (!TextUtils.isEmpty(strG)) {
                    g = strG;
                }
                if ("oc".equalsIgnoreCase(g)) {
                    if (!e.getPackageManager().hasSystemFeature(d.c + ".version.exp")) {
                        g = d();
                    }
                }
                Log.d("HLog_AppUtil", "reloadRegionValue mRegion = " + g + " tempRegion = " + strG);
            } else {
                String strG2 = g("persist.sys.oplus.region", "");
                g = strG2;
                if (strG2.isEmpty()) {
                    String strG3 = g("persist.sys.oem.region", d());
                    g = strG3;
                    if ("OverSeas".equalsIgnoreCase(strG3)) {
                        String country = e.getResources().getConfiguration().locale.getCountry();
                        if (d().equalsIgnoreCase(country)) {
                            g = "OC";
                        } else {
                            g = country;
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(g)) {
                String country2 = e.getResources().getConfiguration().locale.getCountry();
                if (d().equalsIgnoreCase(country2)) {
                    g = d();
                } else {
                    g = country2;
                }
                if (TextUtils.isEmpty(g)) {
                    g = d();
                }
                Log.d("HLog_AppUtil", "reloadRegionValue 兜底mRegion = " + g);
            }
        }
        if (e()) {
            Log.d("HLog", c.l("getRegion = " + g));
        }
        return !strD.equalsIgnoreCase(g);
    }

    public static boolean i() {
        int i2;
        try {
            Context context = e;
            i2 = context != null ? context.getApplicationInfo().uid : 0;
        } catch (Throwable th) {
            Log.e("HLog_AppUtil", "getAppUid : " + th.toString());
        }
        return i2 < k;
    }

    public static String j(Context context) {
        String str = b;
        if (str != null) {
            return str;
        }
        synchronized (a) {
            try {
                String str2 = b;
                if (str2 != null) {
                    return str2;
                }
                if (context == null) {
                    return str2;
                }
                String strK = k(context);
                b = strK;
                return strK;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String k(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        Iterator<ActivityManager.RunningAppProcessInfo> it = (runningAppProcesses == null || runningAppProcesses.isEmpty()) ? null : runningAppProcesses.iterator();
        if (it == null) {
            return null;
        }
        while (it.hasNext()) {
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next != null && next.pid == Process.myPid()) {
                return next.processName;
            }
        }
        return null;
    }

    public static void l(Context context) {
        if (context != null) {
            if (context.getApplicationContext() != null) {
                e = context.getApplicationContext();
            } else if (context instanceof Application) {
                e = context;
            }
        }
    }
}
