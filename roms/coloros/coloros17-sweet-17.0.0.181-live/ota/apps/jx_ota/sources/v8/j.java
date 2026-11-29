package v8;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f13404a = {79, 112, 108, 117, 115, 68, 82, 83, 79, 112, 101, 110, 73, 68, 75, 101};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile w8.b f13405b;

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str) || str.length() < 10 || "0000".equals(str)) {
            return;
        }
        h(context).f("cache_duid", d(str));
    }

    public static void b(Context context, String str) {
        if (TextUtils.isEmpty(str) || str.length() < 10 || "0000".equals(str)) {
            return;
        }
        h(context).f("cache_ouid", d(str));
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("ENC:")) {
            return str;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.substring(4), 2);
            byte[] bArr = new byte[bArrDecode.length];
            for (int i9 = 0; i9 < bArrDecode.length; i9++) {
                bArr[i9] = (byte) (bArrDecode[i9] ^ f13404a[i9 % 16]);
            }
            return new String(bArr, StandardCharsets.UTF_8);
        } catch (Exception unused) {
            return str;
        }
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            byte[] bArr = new byte[bytes.length];
            for (int i9 = 0; i9 < bytes.length; i9++) {
                bArr[i9] = (byte) (bytes[i9] ^ f13404a[i9 % 16]);
            }
            return "ENC:" + Base64.encodeToString(bArr, 2);
        } catch (Exception unused) {
            return str;
        }
    }

    public static String e(Context context) {
        w8.b bVarH = h(context);
        String strC = bVarH.c("cache_duid", "");
        String strC2 = c(strC);
        if (!TextUtils.isEmpty(strC) && !strC.startsWith("ENC:")) {
            bVarH.f("cache_duid", d(strC2));
        }
        return strC2;
    }

    public static String f(Context context) {
        w8.b bVarH = h(context);
        String strC = bVarH.c("cache_ouid", "");
        String strC2 = c(strC);
        if (!TextUtils.isEmpty(strC) && !strC.startsWith("ENC:")) {
            bVarH.f("cache_ouid", d(strC2));
        }
        return strC2;
    }

    public static PackageInfo g(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e3) {
            d.d(5, "DrsAppUtils", "get package info error", e3);
            return null;
        } catch (Throwable th) {
            d.d(5, "DrsAppUtils", "get package info throwable", th);
            return null;
        }
    }

    public static w8.b h(Context context) {
        if (f13405b == null) {
            synchronized (j.class) {
                try {
                    if (f13405b == null) {
                        f13405b = w8.b.a(context, "drs_sdk_storage");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f13405b;
    }

    public static Context i(Context context) {
        String str = null;
        try {
            str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "ro.crypto.type");
        } catch (Exception unused) {
        }
        boolean zEquals = "file".equals(str);
        d.j("StorageContextUtils", "isFbe:" + zEquals);
        return zEquals ? context.createDeviceProtectedStorageContext() : context;
    }

    public static String j(Context context) {
        PackageInfo packageInfoG = g(context);
        return (packageInfoG == null || TextUtils.isEmpty(packageInfoG.versionName)) ? "" : packageInfoG.versionName;
    }
}
