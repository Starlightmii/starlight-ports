package com.customer.feedback.sdk.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.view.e;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.provider.UrlProvider;
import e9.a;
import hg.c;
import hg.k;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class HeaderInfoHelper {
    private static String APP_CODE = null;
    private static final int BUILD_DISPLAY_SPLIT_SIZE = 3;
    public static final boolean IS_BASE64 = false;
    private static final String PRODUCT_EXP_VERSION = "ro.vendor.oplus.exp.version";
    public static final String RO_BUILD_ID = "ro.build.display.id";
    private static final String SDK_VERSION = "17.10.0";
    public static final String SYS_BUILD_ID = "sys.build.display.id";
    private static final String TAG = "HeaderInfoHelper";

    public static String getAppCode(Context context) {
        String str = APP_CODE;
        if (str != null && !TextUtils.isEmpty(str) && !APP_CODE.equals("0") && !APP_CODE.equals("")) {
            return specCode(APP_CODE);
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                int i9 = bundle.getInt("feedback_product_code");
                if (i9 == 0) {
                    i9 = bundle.getInt("upgrade_product_code");
                }
                return specCode(i9);
            }
            try {
                throw new Exception("You should set meta-data with upgrade_product_code first ");
            } catch (Exception e3) {
                LogUtil.e(TAG, "exceptionInfo：" + e3);
                return "0";
            }
        } catch (PackageManager.NameNotFoundException e10) {
            LogUtil.e(TAG, "exceptionInfo：" + e10);
            return "0";
        }
    }

    public static String getAppVersion(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static String getBrand() {
        return Build.BRAND;
    }

    private static String getBuildNumber(String str) {
        String str2 = Build.DISPLAY;
        boolean zEquals = TextUtils.equals(str, "CN");
        if (zEquals) {
            String strN = a.n(PRODUCT_EXP_VERSION, "");
            if (!TextUtils.isEmpty(strN)) {
                return strN;
            }
        }
        String strN2 = a.n("ro.build.time.fix", "");
        if (!TextUtils.isEmpty(strN2)) {
            return strN2;
        }
        String strN3 = a.n(SYS_BUILD_ID, null);
        if (!TextUtils.isEmpty(strN3)) {
            return strN3;
        }
        if (zEquals) {
            String[] strArrSplit = str2.split("_");
            if (strArrSplit.length >= 3) {
                if (TextUtils.equals(str, "MX")) {
                    return strArrSplit[0] + "_" + strArrSplit[1];
                }
                String str3 = strArrSplit[0] + "_" + strArrSplit[1] + "_" + strArrSplit[2];
                if (strArrSplit.length <= 3) {
                    return str3;
                }
                StringBuilder sbU = e.u(str3, "_");
                sbU.append(strArrSplit[3]);
                return sbU.toString();
            }
        }
        return str2;
    }

    public static String getCommonLanguage(String str) {
        String str2;
        if (str == null) {
            return "";
        }
        if (str.startsWith("ar")) {
            return "ar_EG";
        }
        if (TextUtils.isEmpty(str) || !str.contains("#")) {
            return str;
        }
        if (str.startsWith("zh") || str.startsWith("yue")) {
            str2 = "zh_CN";
            if (!str.contains("Hans") && str.contains("Hant")) {
                str2 = str.contains("TW") ? "zh_TW" : "zh_HK";
            }
        } else {
            str2 = str;
        }
        LogUtil.d(TAG, "getCommonLanguage -> " + str + " | " + str2);
        return str2;
    }

    public static String getCountry(Context context) {
        return Locale.getDefault().getCountry();
    }

    private static String getEncryptString(String str) {
        return TextUtils.isEmpty(str) ? str : " not empty";
    }

    public static String getFirmwareVersion(Context context) {
        return Build.DISPLAY;
    }

    public static Map<String, String> getHeader(Context context, boolean z10) {
        return getHeader(context);
    }

    public static String getIAdd() {
        return "empty";
    }

    public static String getLanguage(Context context) {
        return a.o() == null ? "" : a.o().toString();
    }

    public static String getModel() {
        String str = Build.MODEL;
        return !TextUtils.isEmpty(str) ? str : "";
    }

    public static String getNetType(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager == null ? null : connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                String strTrim = activeNetworkInfo.getTypeName().toLowerCase().trim();
                if (strTrim != null && strTrim.equals("mobile")) {
                    strTrim = activeNetworkInfo.getExtraInfo().toLowerCase();
                }
                if (strTrim != null) {
                    strTrim = sanitizeHeaderValue(strTrim);
                }
                return strTrim == null ? "null" : strTrim;
            }
        } catch (Exception e3) {
            LogUtil.e(TAG, "exceptionInfo：" + e3);
        }
        return "null";
    }

    public static String getRegion(Context context) {
        try {
            String strN = a.n("persist.sys.oem.region", "NOTHING");
            String strN2 = a.n(p000if.a.f9956a, "NOTHING");
            if (strN2.equals("NOTHING")) {
                strN2 = a.n("persist.sys.oplus.region", "NOTHING");
            }
            boolean zEquals = "NOTHING".equals(strN2);
            boolean zEquals2 = "NOTHING".equals(strN);
            if (zEquals ^ zEquals2) {
                return zEquals2 ? strN2 : strN;
            }
            return "CN";
        } catch (Exception e3) {
            LogUtil.e(TAG, "exceptionInfo：" + e3);
            return "CN";
        }
    }

    public static String getRomVersion() {
        String str = Build.VERSION.RELEASE;
        return !TextUtils.isEmpty(str) ? str : "";
    }

    public static String getSdkVersion(Context context) {
        return SDK_VERSION;
    }

    public static String getStandardLanguage(Context context, String str) {
        if ("bo_CN".equalsIgnoreCase(str)) {
            return str;
        }
        try {
            int identifier = context.getResources().getIdentifier("language_values_exam", "string", "oplus");
            if (identifier <= 0) {
                return "";
            }
            String string = context.getResources().getString(identifier);
            return !TextUtils.isEmpty(string) ? string.replace("-", "_") : string;
        } catch (Exception e3) {
            LogUtil.w(TAG, "get standard language mark failed: " + e3.getMessage());
            return "";
        }
    }

    public static String getSysBuildID() {
        String strN = a.n(SYS_BUILD_ID, "");
        if (TextUtils.isEmpty(strN)) {
            strN = a.n(RO_BUILD_ID, "");
        }
        try {
            return strN.length() > 31 ? strN.substring(0, 31) : strN;
        } catch (Exception e3) {
            LogUtil.e(TAG, "catch exception when split string:" + e3.getMessage());
            return strN;
        }
    }

    public static String getTimezone() {
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("ZZZZ");
        simpleDateFormat.setTimeZone(timeZone);
        return simpleDateFormat.format(Calendar.getInstance().getTime());
    }

    public static String getVersion() {
        if (!TextUtils.isEmpty(o9.e.d)) {
            return "V" + o9.e.d;
        }
        String strA = kf.a.a("ro.build.version.oplusrom", "");
        if (TextUtils.isEmpty(strA)) {
            strA = kf.a.a(kf.a.f10838a, "");
        }
        return strA == null ? "" : strA;
    }

    public static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    private static String intIP2StringIP(int i9) {
        return (i9 & 255) + "." + ((i9 >> 8) & 255) + "." + ((i9 >> 16) & 255) + "." + ((i9 >> 24) & 255);
    }

    private static String sanitizeHeaderValue(String str) {
        return str == null ? "" : str.replace("\r", "").replace("\n", "");
    }

    public static void setAppCode(String str) {
        APP_CODE = str;
    }

    private static String specCode(int i9) {
        return specCode(String.valueOf(i9));
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static Map<String, String> getHeader(Context context) {
        HashMap map = new HashMap();
        String str = feedbacka.feedbacks;
        String appCode = getAppCode(context);
        String appVersion = TextUtils.isEmpty(feedbacka.feedbackm) ? getAppVersion(context) : feedbacka.feedbackm;
        String model = getModel();
        String romVersion = getRomVersion();
        String version = getVersion();
        String region = getRegion(context);
        String language = getLanguage(context);
        String standardLanguage = getStandardLanguage(context, language);
        String country = getCountry(context);
        String sdkVersion = getSdkVersion(context);
        String firmwareVersion = getFirmwareVersion(context);
        String netType = getNetType(context);
        String iAdd = getIAdd();
        String str2 = feedbacka.feedbackj;
        String str3 = feedbacka.feedbacki;
        String restUrl = UrlProvider.getRestUrl();
        String str4 = feedbacka.feedbackr;
        String sysBuildID = getSysBuildID();
        String buildNumber = getBuildNumber(region);
        String str5 = feedbacka.d;
        String strValueOf = String.valueOf(c.b() ? 1 : 0);
        map.put("FB-PC", sanitizeHeaderValue(a.m(appCode)));
        map.put("FB-PV", sanitizeHeaderValue(a.m(appVersion)));
        map.put("FB-PVC", sanitizeHeaderValue(String.valueOf(getVersionCode(context))));
        map.put("FB-SVC", sanitizeHeaderValue(String.valueOf(17010000)));
        try {
            map.put("FB-IMEI", sanitizeHeaderValue(URLEncoder.encode(k.l(context, str), "UTF-8")));
        } catch (UnsupportedEncodingException e3) {
            LogUtil.e(TAG, "IMEI  encode error-> " + e3.getMessage());
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("FB-VAID", sanitizeHeaderValue(a.m(str)));
        }
        map.put("FB-MODEL", sanitizeHeaderValue(a.m(model)));
        map.put("FB-VERSION", sanitizeHeaderValue(a.m(romVersion)));
        byte[] bArr = a.f8716k;
        map.put("FB-".concat(new String(new byte[]{bArr[0], bArr[1], bArr[2], bArr[3], bArr[4], bArr[5], bArr[6]}, StandardCharsets.UTF_8)), sanitizeHeaderValue(a.m(version)));
        map.put("FB-WIDTH", sanitizeHeaderValue(a.m("320")));
        map.put("FB-OPERATOR", sanitizeHeaderValue(a.m("")));
        map.put("FB-IP", sanitizeHeaderValue(a.m(iAdd)));
        map.put("FB-APPNAME", sanitizeHeaderValue(a.m(str5)));
        map.put("FB-REGION", sanitizeHeaderValue(a.m(region)));
        map.put("FB-LANGUAGE", sanitizeHeaderValue(getCommonLanguage(language)));
        map.put("FB-SLANGUAGE", sanitizeHeaderValue(getCommonLanguage(standardLanguage)));
        map.put("FB-COUNTRY", sanitizeHeaderValue(a.m(country)));
        map.put("FB-TIMEZONE", sanitizeHeaderValue(a.m(getTimezone())));
        map.put("FB-BRAND", sanitizeHeaderValue(a.m(getBrand())));
        map.put("FB-FIRMWARE", sanitizeHeaderValue(a.m(firmwareVersion)));
        map.put("FB-NETTYPE", sanitizeHeaderValue(a.m(netType)));
        map.put("FB-UID", sanitizeHeaderValue(a.m(str2)));
        map.put("FB-UNAME", sanitizeHeaderValue(a.m(str3)));
        map.put("FB-ENCODE", sanitizeHeaderValue("0"));
        map.put("FB-SDKVER", sanitizeHeaderValue(sdkVersion));
        map.put("FB-RESTURL", sanitizeHeaderValue(restUrl));
        map.put("FB-MULTIAPPFLAG", sanitizeHeaderValue(str4));
        try {
            map.put("FB-SYSBUILDID", sanitizeHeaderValue(URLEncoder.encode(k.l(context, sysBuildID), "UTF-8")));
        } catch (UnsupportedEncodingException e10) {
            LogUtil.e(TAG, "SYSBUILDID  encode error-> " + e10.getMessage());
        }
        map.put("FB-PRODUCTVER", sanitizeHeaderValue(buildNumber));
        map.put("FB-SUPPORT_LOGKIT", sanitizeHeaderValue(strValueOf));
        HashMap map2 = feedbacka.f4905f;
        if (!map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                LogUtil.v(TAG, "extra data key is:" + ((String) entry.getKey()));
                map.put((String) entry.getKey(), sanitizeHeaderValue((String) entry.getValue()));
            }
        }
        StringBuilder sbL = dc.a.l("\nFB-PC=", appCode, "\nFB-PV=", appVersion, "\nFB-SVC=17010000\nFB-DEVICE=");
        sbL.append(getEncryptString(str));
        sbL.append("\nFB-VID=");
        dc.a.s(sbL, getEncryptString(str), "\nFB-MODEL=", model, "\nFB-VERSION=");
        dc.a.s(sbL, romVersion, "\nFB-OsVERSION=", version, "\nFB-WIDTH=320\nFB-OPERATOR=\nFB-IADD=");
        dc.a.s(sbL, getEncryptString(iAdd), "\nFB-Region=", region, "\nFB-Language=");
        dc.a.s(sbL, language, "\nFB-SLanguage=", standardLanguage, "\nFB-CT=");
        sbL.append(country);
        sbL.append("\nFB-TIMEZONE=");
        sbL.append(getTimezone());
        sbL.append("\nFB-BRAND=");
        sbL.append(getBrand());
        sbL.append("\nFB-FIRMWARE=");
        dc.a.s(sbL, getEncryptString(firmwareVersion), "\nFB-NETTYPE=", netType, "\nFB-UID=");
        dc.a.s(sbL, getEncryptString(str2), "\nFB-UNAME=", str3, "\nFB-SDKVER=");
        dc.a.s(sbL, sdkVersion, "\nFB-SYSBUILDID=", sysBuildID, "\nFB-MULTIAPPFLAG=");
        dc.a.s(sbL, str4, "\nFB-RESTURL=", restUrl, "\nFB-PRODUCTVER");
        sbL.append(buildNumber);
        sbL.append("\nFB-SUPPORT_LOGKIT");
        sbL.append(strValueOf);
        LogUtil.v(TAG, sbL.toString());
        return map;
    }

    private static String specCode(String str) {
        str.getClass();
        switch (str) {
            case "1":
                return "001";
            case "2":
                return "002";
            case "3":
                return "003";
            case "4":
                return "004";
            default:
                return str.concat("");
        }
    }
}
