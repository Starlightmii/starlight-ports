package com.platform.account.net.utils;

import android.app.UiModeManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Base64;
import com.allawn.cryptography.util.KeyUtil;
import com.platform.usercenter.tools.device.UCDeviceTypeFactory;
import com.platform.usercenter.tools.security.RsaCoder;
import java.io.UnsupportedEncodingException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import okhttp3.f0;
import retrofit2.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Method f8414a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f8415b = null;
    public static boolean c = false;
    public static int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f8416e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f8417f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f8418g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f8419h = "CN";

    public static boolean a(String str, String str2) {
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(KeyUtil.RSA).generatePublic(new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDpgSW5VkZ6/xvh+wMXezrOokNdiupuvuMj4RVJy44byWDupl4H37z907A26RVdFzMeyLUQB4rsDIaXdxCODlljWW+/K96uF5MsDtOFUBw7VlOclIjcYTv/YDQEul8JoXoOuy1Yf3b5sbTpTuVTcl97tAuLJ8PoGe2K7N3B1eUQqQIDAQAB", 2)));
            Signature signature = Signature.getInstance(RsaCoder.SIGN_ALGORITHMS);
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(str.getBytes(StandardCharsets.UTF_8));
            return signature.verify(Base64.decode(str2, 2));
        } catch (Exception e3) {
            ne.a.a("RsaCoder", e3.toString());
            return false;
        }
    }

    public static String b(String str, String str2) {
        try {
            if (f8414a == null) {
                synchronized (d.class) {
                    try {
                        if (f8414a == null) {
                            f8414a = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (String) f8414a.invoke(null, str, str2);
        } catch (Throwable th2) {
            ne.a.a("SystemPropertyUtils", th2.toString());
            return str2;
        }
    }

    public static Annotation c(f0 f0Var, Class cls) {
        Method method;
        if (f0Var == null || (method = ((n) n.class.cast(f0Var.f12104e.get(n.class))).f12885a) == null) {
            return null;
        }
        for (Annotation annotation : method.getDeclaredAnnotations()) {
            if (annotation.annotationType().equals(cls)) {
                return annotation;
            }
        }
        return null;
    }

    public static String d(Context context) {
        if (!TextUtils.isEmpty(f8415b)) {
            return f8415b;
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            f8415b = "Watch";
        } else {
            try {
                if (((UiModeManager) context.getSystemService("uimode")).getCurrentModeType() == 4) {
                    f8415b = "tv";
                } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.pc")) {
                    f8415b = "pc";
                } else {
                    String strB = b("ro.build.characteristics", "");
                    boolean zBooleanValue = false;
                    if ((strB == null || strB.isEmpty()) ? false : strB.contains("tablet")) {
                        f8415b = "pad";
                    } else {
                        try {
                            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
                            Method method = cls.getMethod("getInstance", null);
                            method.setAccessible(true);
                            Object objInvoke = method.invoke(cls, null);
                            Method method2 = cls.getMethod("hasFeature", String.class);
                            method2.setAccessible(true);
                            zBooleanValue = ((Boolean) method2.invoke(cls.cast(objInvoke), "oplus.hardware.type.fold")).booleanValue();
                        } catch (Exception e3) {
                            ne.a.a(UCDeviceTypeFactory.TAG, e3.toString());
                        }
                        if (zBooleanValue) {
                            f8415b = "foldPhone";
                        } else {
                            f8415b = "Mobile";
                        }
                    }
                }
            } catch (Exception e10) {
                ne.a.a(UCDeviceTypeFactory.TAG, e10.toString());
            }
        }
        return f8415b;
    }

    public static String e() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) ke.a.f10835a.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return "0";
            }
            String upperCase = activeNetworkInfo.getTypeName().toUpperCase();
            if (!"MOBILE".equalsIgnoreCase(upperCase)) {
                return upperCase;
            }
            String extraInfo = activeNetworkInfo.getExtraInfo();
            return !TextUtils.isEmpty(extraInfo) ? extraInfo.toUpperCase() : upperCase;
        } catch (Exception e3) {
            ne.a.a("NetInfoHelper", e3.toString());
            return "0";
        }
    }

    public static String f(String str) {
        if (str == null) {
            ne.a.a("MD5Util", "md5Hex s is null");
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            if (bArrDigest != null && bArrDigest.length > 0) {
                return ByteString.of(bArrDigest).hex();
            }
            return null;
        } catch (UnsupportedEncodingException e3) {
            throw new AssertionError(e3);
        } catch (NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }
}
