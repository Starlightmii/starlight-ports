package com.platform.account.net.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Base64;
import android.view.WindowManager;
import com.allawn.cryptography.util.KeyUtil;
import com.heytap.nearx.tangramconfig.AreaHostServiceKt;
import com.platform.account.net.exception.ReflectException;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f8411a;

    public static String a(String str, String str2, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bArrDecode = TextUtils.isEmpty(str) ? null : Base64.decode(str, 2);
        if (bArrDecode == null || bArrDecode.length == 0) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            throw new AESUtil$SecretKeyNullPointException("Secret Key is null");
        }
        Cipher cipher = Cipher.getInstance("AES/CTR/Nopadding");
        cipher.init(2, new SecretKeySpec(str2.getBytes(), KeyUtil.AES), new IvParameterSpec(bArr));
        return new String(cipher.doFinal(bArrDecode));
    }

    public static String b(String str, String str2, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrDoFinal;
        if (TextUtils.isEmpty(str)) {
            bArrDoFinal = null;
        } else {
            if (TextUtils.isEmpty(str2)) {
                throw new AESUtil$SecretKeyNullPointException("Secret Key is null");
            }
            Cipher cipher = Cipher.getInstance("AES/CTR/Nopadding");
            cipher.init(1, new SecretKeySpec(str2.getBytes(), KeyUtil.AES), new IvParameterSpec(bArr));
            bArrDoFinal = cipher.doFinal(str.getBytes(StandardCharsets.UTF_8));
        }
        return Base64.encodeToString(bArrDoFinal, 2);
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        for (int i9 = 0; i9 < length; i9++) {
            bytes[i9] = (byte) (bytes[i9] ^ 8);
        }
        return new String(bytes);
    }

    public static String d() {
        String strB;
        if (g() >= 22) {
            String str = e.f8420a;
            strB = d.b(c("xmz{a{|&{q{&gxd}{&zmoagf"), "");
        } else {
            String str2 = e.f8420a;
            strB = d.b(c("xmz{a{|&{q{&gxxg&zmoagf"), "CN");
        }
        return AreaHostServiceKt.OC.equalsIgnoreCase(strB) ? "CN" : strB;
    }

    public static String e(Context context) {
        if (!TextUtils.isEmpty(f8411a)) {
            return f8411a;
        }
        try {
            try {
                String strSubstring = (String) new c((Class) Class.forName(e.f8420a)).a(context).f8412a;
                if (!TextUtils.isEmpty(strSubstring) && strSubstring.length() >= 100) {
                    strSubstring = TextUtils.substring(strSubstring, 0, 99);
                }
                f8411a = strSubstring;
                return strSubstring;
            } catch (Exception e3) {
                throw new ReflectException(e3);
            }
        } catch (Exception e10) {
            ne.a.a("UCDeviceInfoUtil", e10.toString());
            return "";
        }
    }

    public static String f() {
        String string = d.c ? "en-US" : "zh-CN";
        if (g() >= 24) {
            Context context = ke.a.f10835a;
            if (context == null) {
                throw new NullPointerException(UCDeviceInfoUtil.CONTEXT_IS_NULL);
            }
            try {
                int identifier = context.getResources().getIdentifier("language_values_exam", "string", "oplus");
                if (identifier != -1) {
                    string = ke.a.f10835a.getResources().getString(identifier);
                }
            } catch (Exception e3) {
                ne.a.a("UCDeviceInfoUtil", e3.toString());
            }
        } else {
            String languageTag = Locale.getDefault().toLanguageTag();
            if ("id-ID".equalsIgnoreCase(languageTag)) {
                string = "in-ID";
            } else {
                Locale localeForLanguageTag = Locale.forLanguageTag(languageTag);
                string = localeForLanguageTag.getLanguage() + "-" + localeForLanguageTag.getCountry();
            }
        }
        ne.a.a("UCDeviceInfoUtil", "languageTag:" + string);
        return string;
    }

    public static int g() {
        try {
            Class<?> cls = Class.forName(e.f8420a);
            return ((Integer) cls.getDeclaredMethod(e.f8421b, null).invoke(cls, null)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static ConcurrentHashMap h(me.a aVar) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (aVar != null) {
            String guid = aVar.getGuid();
            if (TextUtils.isEmpty(guid)) {
                guid = "";
            }
            concurrentHashMap.put("X-Client-GUID", guid);
            String ouid = aVar.getOuid();
            if (TextUtils.isEmpty(ouid)) {
                ouid = "";
            }
            concurrentHashMap.put("X-Client-OUID", ouid);
            String duid = aVar.getDuid();
            if (TextUtils.isEmpty(duid)) {
                duid = "";
            }
            concurrentHashMap.put("X-Client-DUID", duid);
            String auid = aVar.getAuid();
            if (TextUtils.isEmpty(auid)) {
                auid = "";
            }
            concurrentHashMap.put("X-Client-AUID", auid);
            String apid = aVar.getApid();
            concurrentHashMap.put("X-Client-APID", TextUtils.isEmpty(apid) ? "" : apid);
        }
        return concurrentHashMap;
    }

    public static String i() {
        String str = e.f8420a;
        String strB = d.b(c("zg&j}adl&~mz{agf&gxd}{zge"), "");
        return "".equals(strB) ? d.b(c("zg&j}adl&~mz{agf&gxxgzge"), "") : strB;
    }

    public static int j(Context context) {
        int iHeight = ((WindowManager) context.getSystemService("window")).getMaximumWindowMetrics().getBounds().height();
        ne.a.a("DisplayUtil", "realScreenHeight = " + iHeight);
        return iHeight;
    }

    public static int k(Context context) {
        int iWidth = ((WindowManager) context.getSystemService("window")).getMaximumWindowMetrics().getBounds().width();
        ne.a.a("DisplayUtil", "realScreenWidth = " + iWidth);
        return iWidth;
    }

    public static String l() {
        String str = e.f8420a;
        String strB = d.b(g() >= 24 ? e.d : e.c, "CN");
        if (TextUtils.isEmpty(strB)) {
            strB = d.b(c("zg&gxxg&in|mz{idm&zmoagf"), "CN");
            if (AreaHostServiceKt.OC.equalsIgnoreCase(strB)) {
                return "CN";
            }
        } else if (AreaHostServiceKt.OC.equalsIgnoreCase(strB)) {
            return "CN";
        }
        return strB;
    }

    public static String m(Context context) {
        if (Process.myUid() / 100000 == 0) {
            return "P";
        }
        UserManager userManager = (UserManager) context.getSystemService("user");
        return userManager != null ? userManager.isDemoUser() : false ? "D" : "S";
    }

    public static String n(String str) {
        if (str == null) {
            return "0";
        }
        String strReplace = str.replace("\n", "");
        int length = strReplace.length();
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = strReplace.charAt(i9);
            if (cCharAt <= 31 || cCharAt >= 127) {
                try {
                    return URLEncoder.encode(strReplace, "UTF-8");
                } catch (UnsupportedEncodingException e3) {
                    ne.a.a("UCDeviceInfoUtil", e3.toString());
                }
            }
        }
        return strReplace;
    }

    public static boolean o(Context context) {
        String strC = c("gfmxd}{");
        PackageManager packageManager = context.getPackageManager();
        String str = e.f8420a;
        if (!packageManager.hasSystemFeature(c("kge&gfmxd}{&egjadmx`gfm"))) {
            String str2 = Build.BRAND;
            if (!strC.equalsIgnoreCase(str2) && !"Kepler".equalsIgnoreCase(str2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean p(String str) {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Method method = cls.getMethod("getInstance", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(cls, null);
            Method method2 = cls.getMethod("hasFeature", String.class);
            method2.setAccessible(true);
            return ((Boolean) method2.invoke(cls.cast(objInvoke), str)).booleanValue();
        } catch (Exception e3) {
            ne.a.a("UCDeviceInfoUtil", e3.toString());
            return false;
        }
    }
}
