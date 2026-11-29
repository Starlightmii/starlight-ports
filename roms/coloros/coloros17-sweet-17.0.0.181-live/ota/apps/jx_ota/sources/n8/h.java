package n8;

import android.content.Context;
import android.os.Build;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.os.OplusBuild;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static String A() {
        return SystemProperties.get("ro.separate.soft", "UNKNOWN");
    }

    public static String B() {
        return OplusBuild.VERSION.RELEASE;
    }

    public static String C() {
        return SystemProperties.get("ro.vendor.oplus.regionmark", "");
    }

    public static String D() {
        return SystemProperties.get(HeaderInfoHelper.RO_BUILD_ID, "");
    }

    public static String E() {
        return SystemProperties.get("ro.build.display.id.show", D());
    }

    public static String F() {
        return SystemProperties.get("ro.vendor.build.security_patch", "");
    }

    public static String G() {
        String str = SystemProperties.get("persist.sys.sota_fwk.version", "-1");
        l.c("DeviceProperty", "frameworkVer = " + str);
        return TextUtils.isEmpty(str) ? "-1" : str;
    }

    public static boolean H() {
        return SystemProperties.getBoolean("persist.sys.sota.reboot", false);
    }

    public static boolean I() {
        return !SystemProperties.get("ro.oplus.image.my_stock.type", "").contains("domestic");
    }

    public static boolean J() {
        return OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.fold_remap_display_disabled");
    }

    public static boolean K(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", -1) == 0;
    }

    public static boolean L(Context context) {
        return 1 == Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", 0);
    }

    public static boolean M() {
        return (c().equals("oneplus-exp") && g.m0().contains("15")) ? false : true;
    }

    public static boolean N() {
        return SystemProperties.getBoolean("oplus.opex.modulemerge", false);
    }

    public static boolean O() {
        return OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.tablet");
    }

    public static void P(String str) {
        SystemProperties.set("persist.sys.oplusupgrade.version_type", str);
    }

    public static void Q(boolean z10) {
        SystemProperties.set("persist.sys.sota.reboot", z10 + "");
    }

    public static String a() {
        return androidx.view.e.D("Android ", Build.VERSION.RELEASE);
    }

    public static String b() {
        return SystemProperties.get("persist.sys.oplus.otaversion.before", "");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String c() {
        String str = hd.b.A;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = SystemProperties.get("ro.product.brand");
        l.c("DeviceProperty", "ota brand feature is null, device brand = " + str2);
        str2.getClass();
        byte b4 = -1;
        switch (str2.hashCode()) {
            case -934971466:
                if (str2.equals("realme")) {
                    b4 = 0;
                }
                break;
            case 2432928:
                if (str2.equals("OPPO")) {
                    b4 = 1;
                }
                break;
            case 343319808:
                if (str2.equals("OnePlus")) {
                    b4 = 2;
                }
                break;
        }
        switch (b4) {
            case 0:
                return "realme";
            case 1:
            default:
                return "oppo";
            case 2:
                boolean zI = I();
                dc.a.q("isExpVersion = ", "DeviceProperty", zI);
                return zI ? "oneplus-exp" : "oneplus";
        }
    }

    public static String d() {
        return SystemProperties.get("ro.oplus.company_id", "");
    }

    public static String e() {
        return SystemProperties.get("ro.oplus.components.list");
    }

    public static String f() {
        return SystemProperties.get("ro.oplus.image.customize.name", "");
    }

    public static String g() {
        return SystemProperties.get("ro.oplus.image.customize.type", "");
    }

    public static String h() {
        return SystemProperties.get("ro.product.brand", "");
    }

    public static String i() {
        return SystemProperties.get("ro.oplus.image.my_stock.type", "");
    }

    public static String j() {
        if (J()) {
            return "flip";
        }
        if (O()) {
            return "tablet";
        }
        return OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold") ? "nonFlipFold" : "phone";
    }

    public static String k() {
        return SystemProperties.get("ro.build.version.oplusrom.display", "");
    }

    public static String l() {
        return SystemProperties.get("ro.product.first_api_level", "");
    }

    public static String m(Context context) {
        return hd.f.a(context);
    }

    public static String n() {
        return SystemProperties.get("ro.build.version.security_patch", "");
    }

    public static String o() {
        return SystemProperties.get("ro.vendor.oplus.market.name", "").replace((char) 65288, '(').replace((char) 65289, ')');
    }

    public static String p() {
        return SystemProperties.get("ro.build.oplus_nv_id", "");
    }

    public static String q() {
        return SystemProperties.get("ro.build.version.oplusrom.confidential", "");
    }

    public static String r() {
        String str = SystemProperties.get("persist.sys.channel.info", "");
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = SystemProperties.get("ro.oplus.pipeline.carrier", "");
        return !TextUtils.isEmpty(str2) ? str2 : "default";
    }

    public static int s() {
        return SystemProperties.getInt("ro.oplus.ml.auto_ab_enable", 0);
    }

    public static boolean t() {
        return SystemProperties.getBoolean("ro.oplusupgrade.alpha.version", false);
    }

    public static int u() {
        return SystemProperties.getInt("persist.sys.oplusupgrade.user.type", 0);
    }

    public static int v() {
        return SystemProperties.getInt("ro.oplusupgrade.user.type", 0);
    }

    public static String w(int i9) {
        String strD = D();
        String strSubstring = (TextUtils.isEmpty(strD) || strD.indexOf(95) < 0) ? "" : strD.substring(strD.indexOf(95) + 1);
        if (!TextUtils.isEmpty(strSubstring) && strSubstring.indexOf(40) >= 0) {
            strSubstring = strSubstring.substring(0, strSubstring.indexOf(40));
        }
        return i9 > 0 ? androidx.view.e.l(strSubstring, "Patch".concat(String.format("%02d", Integer.valueOf(i9)))) : strSubstring;
    }

    public static String x() {
        return SystemProperties.get("ro.build.version.ota", "");
    }

    public static String y() {
        return SystemProperties.get("ro.oplus.pipeline_key", "");
    }

    public static String z() {
        return SystemProperties.get("ro.product.name", "");
    }
}
