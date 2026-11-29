package v8;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Context f13376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f13377b;
    public static String c;
    public static final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f13378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f13379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f13380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f13381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f13382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f13383j;

    static {
        PackageInfo packageInfo;
        Context context = q8.a.f12647a;
        f13376a = context;
        Pattern patternCompile = Pattern.compile("^[MT]{2}[a-zA-Z0-9]{0,10}$");
        f13380g = Build.VERSION.RELEASE;
        String str = Build.MODEL;
        d = !TextUtils.isEmpty(str) ? str.toUpperCase() : "0";
        if (TextUtils.isEmpty(str)) {
            d.k("PhoneMsgUtil", "No MODEL.");
        }
        String str2 = Build.HARDWARE;
        String upperCase = TextUtils.isEmpty(str2) ? "0" : str2.toUpperCase();
        if (TextUtils.isEmpty(str2)) {
            d.k("PhoneMsgUtil", "No HARDWARE INFO.");
        }
        if ("QCOM".equals(upperCase)) {
            f13378e = 2;
        } else if (patternCompile.matcher(upperCase).find()) {
            f13378e = 1;
        } else {
            f13378e = 0;
        }
        String strValueOf = "";
        f13379f = l.b(HeaderInfoHelper.RO_BUILD_ID);
        f13381h = k.c();
        f13382i = k.b();
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Exception e3) {
            d.i("PhoneMsgUtil", e3.getMessage());
            packageInfo = null;
        }
        if (packageInfo != null) {
            packageInfo.getLongVersionCode();
        }
        if (packageInfo != null) {
            packageInfo.applicationInfo.loadLabel(f13376a.getPackageManager()).toString();
        }
        try {
            UserManager userManager = (UserManager) f13376a.getSystemService("user");
            if (userManager != null) {
                strValueOf = String.valueOf(userManager.getSerialNumberForUser(Process.myUserHandle()));
            }
        } catch (Exception e10) {
            d.i("PhoneMsgUtil", e10.getMessage());
        }
        f13383j = strValueOf;
    }

    public static String a() {
        String strA = l.a(s8.a.f13037e);
        if (TextUtils.isEmpty(strA)) {
            strA = l.a(s8.a.d);
        }
        if (!TextUtils.isEmpty(strA) && !"0".equalsIgnoreCase(strA)) {
            return strA;
        }
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str)) {
            return str.toUpperCase();
        }
        d.k("PhoneMsgUtil", "No OS VERSION.");
        return "0";
    }

    public static String b() {
        if (a.c == -999) {
            synchronized (a.class) {
                try {
                    if (a.c == -999) {
                        a.c = a.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i9 = a.c;
        if (i9 == 1) {
            return s8.a.f13035a;
        }
        if (i9 != 2) {
            return i9 != 3 ? Build.BRAND : s8.a.f13036b;
        }
        return s8.a.c;
    }

    public static void c() {
        TelephonyManager telephonyManager;
        f13377b = "";
        c = "";
        try {
            Context context = f13376a;
            if (context.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE") != 0 || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                return;
            }
            f13377b = telephonyManager.getSimOperator() != null ? telephonyManager.getSimOperator() : "";
            c = telephonyManager.getNetworkOperatorName() != null ? telephonyManager.getNetworkOperatorName() : "";
            if (telephonyManager.getNetworkOperator() != null) {
                telephonyManager.getNetworkOperator();
            }
        } catch (Exception e3) {
            d.i("PhoneMsgUtil", e3.getMessage());
        }
    }
}
