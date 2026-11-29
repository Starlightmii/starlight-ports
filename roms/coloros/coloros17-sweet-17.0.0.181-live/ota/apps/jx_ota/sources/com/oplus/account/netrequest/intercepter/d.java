package com.oplus.account.netrequest.intercepter;

import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.WindowManager;
import com.allawn.cryptography.util.KeyUtil;
import com.google.common.math.o;
import com.heytap.nearx.tangramconfig.AreaHostServiceKt;
import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import hg.k;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Calendar;
import java.util.Locale;
import java.util.TreeMap;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.MediaType;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.k0;
import okhttp3.m0;
import okhttp3.y;
import okio.Buffer;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {
    public static boolean c;
    public static String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f7203e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f7205b;

    public /* synthetic */ d(int i9) {
        this.f7204a = i9;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x056f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0572  */
    /* JADX WARN: Code duplicated, block: B:175:0x058b  */
    /* JADX WARN: Code duplicated, block: B:176:0x058e  */
    /* JADX WARN: Code duplicated, block: B:188:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:191:0x05da  */
    /* JADX WARN: Code duplicated, block: B:192:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:194:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:201:0x061a  */
    /* JADX WARN: Code duplicated, block: B:209:0x066c  */
    /* JADX WARN: Code duplicated, block: B:210:0x066f  */
    /* JADX WARN: Code duplicated, block: B:212:0x0677  */
    /* JADX WARN: Code duplicated, block: B:219:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:227:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:228:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:239:0x0774  */
    /* JADX WARN: Code duplicated, block: B:244:0x078c A[Catch: NoSuchAlgorithmException -> 0x07aa, TryCatch #19 {NoSuchAlgorithmException -> 0x07aa, blocks: (B:241:0x0777, B:242:0x0789, B:244:0x078c, B:246:0x0790, B:249:0x0796, B:250:0x079b, B:251:0x07a5), top: B:315:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x0790 A[Catch: NoSuchAlgorithmException -> 0x07aa, TryCatch #19 {NoSuchAlgorithmException -> 0x07aa, blocks: (B:241:0x0777, B:242:0x0789, B:244:0x078c, B:246:0x0790, B:249:0x0796, B:250:0x079b, B:251:0x07a5), top: B:315:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x0796 A[Catch: NoSuchAlgorithmException -> 0x07aa, TryCatch #19 {NoSuchAlgorithmException -> 0x07aa, blocks: (B:241:0x0777, B:242:0x0789, B:244:0x078c, B:246:0x0790, B:249:0x0796, B:250:0x079b, B:251:0x07a5), top: B:315:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x07de  */
    /* JADX WARN: Code duplicated, block: B:264:0x088c  */
    /* JADX WARN: Code duplicated, block: B:265:0x088f  */
    /* JADX WARN: Code duplicated, block: B:270:0x08aa A[Catch: Exception -> 0x08b3, TRY_LEAVE, TryCatch #4 {Exception -> 0x08b3, blocks: (B:268:0x0899, B:270:0x08aa), top: B:285:0x0899 }] */
    /* JADX WARN: Code duplicated, block: B:274:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:285:0x0899 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x0777 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x0746 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x079b A[SYNTHETIC] */
    private final k0 a(y yVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i9;
        String str10;
        String strValueOf;
        String string;
        String str11;
        String str12;
        AcNeedEncrypt acNeedEncrypt;
        String strVersion;
        i0 i0Var;
        byte[] byteArray;
        String string2;
        byte[] bArrDigest;
        StringBuilder sb2;
        int i10;
        String strEncodeToString;
        String strW;
        int identifier;
        eg.f fVar = (eg.f) yVar;
        f0 f0Var = fVar.f8760e;
        com.oplus.ota.enterprise.download.b bVarC = f0Var.c();
        String str13 = "" + Build.MODEL;
        Charset charset = StandardCharsets.UTF_8;
        bVarC.a("X-Device-Model", URLEncoder.encode(str13, charset.name()));
        StringBuilder sb3 = new StringBuilder("");
        int iHeight = a.a.f3a;
        Context context = this.f7205b;
        if (iHeight <= 0) {
            iHeight = ((WindowManager) context.getSystemService("window")).getMaximumWindowMetrics().getBounds().height();
            a.a.f3a = iHeight;
        }
        sb3.append(iHeight);
        bVarC.a("X-Device-HT", sb3.toString());
        StringBuilder sb4 = new StringBuilder("");
        int iWidth = a.a.f4b;
        if (iWidth <= 0) {
            iWidth = ((WindowManager) context.getSystemService("window")).getMaximumWindowMetrics().getBounds().width();
            a.a.f4b = iWidth;
        }
        sb4.append(iWidth);
        bVarC.a("X-Device-WD", sb4.toString());
        bVarC.a("X-Device-Brand", URLEncoder.encode("" + Build.BRAND, charset.name()));
        StringBuilder sb5 = new StringBuilder("");
        if (!TextUtils.isEmpty(a.a.c)) {
            str2 = a.a.c;
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            str2 = "Watch";
            a.a.c = "Watch";
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.pc")) {
            str2 = "pc";
            a.a.c = "pc";
        } else {
            try {
                str = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class}, new Object[]{"ro.build.characteristics"});
            } catch (Exception e3) {
                e9.a.k("AcDeviceInfoUtil", "getDeviceCategory padTag null error:" + e3.getMessage());
                str = null;
            }
            if (!TextUtils.isEmpty(str) && str.contains("tablet")) {
                str2 = "pad";
                a.a.c = "pad";
            } else if (4 == ((UiModeManager) context.getSystemService("uimode")).getCurrentModeType()) {
                str2 = "tv";
                a.a.c = "tv";
            } else if (a.a.x("oplus.hardware.type.fold")) {
                str2 = "foldPhone";
                a.a.c = "foldPhone";
            } else {
                str2 = "Mobile";
                a.a.c = "Mobile";
            }
        }
        sb5.append(str2);
        bVarC.a("X-Device-HardwareType", URLEncoder.encode(sb5.toString(), StandardCharsets.UTF_8.name()));
        StringBuilder sb6 = new StringBuilder("");
        boolean z10 = true;
        if (!context.getPackageManager().hasSystemFeature("oplus.feature.largescreen") && !a.a.x("oplus.hardware.type.tablet") && !a.a.x("oplus.hardware.type.fold")) {
            z10 = false;
        }
        sb6.append(z10);
        bVarC.a("X-Device-LSD", sb6.toString());
        if (TextUtils.isEmpty(a.a.d)) {
            if (TextUtils.isEmpty(a.a.d)) {
                try {
                    a.a.d = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class, String.class}, new Object[]{"persist.sys.oplus.region", ""});
                } catch (Exception e10) {
                    e9.a.k("AcDeviceInfoUtil", "getRegionUserSet error:" + e10.getMessage());
                }
            }
            if (TextUtils.isEmpty(a.a.d)) {
                try {
                    a.a.d = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class, String.class}, new Object[]{k.j("xmz{a{|&{q{&gxxg&zmoagf"), ""});
                } catch (Exception e11) {
                    e9.a.k("AcDeviceInfoUtil", "getRegionUserSet error2:" + e11.getMessage());
                }
            }
            if (AreaHostServiceKt.OC.equalsIgnoreCase(a.a.d)) {
                a.a.d = "CN";
            }
            str3 = a.a.d;
        } else {
            str3 = a.a.d;
        }
        bVarC.a("X-Context-Country", str3);
        bVarC.a("X-Context-TimeZone", Calendar.getInstance().getTimeZone().getID());
        if (TextUtils.isEmpty(a.a.f5e)) {
            if (TextUtils.isEmpty("")) {
                try {
                    str6 = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class, String.class}, new Object[]{"ro.oplus.pipeline.region", ""});
                } catch (Exception e12) {
                    e9.a.k("AcDeviceInfoUtil", "getRegionMark error1:" + e12.getMessage());
                    str6 = "";
                }
                Log.i("AcDeviceInfoUtil", "getDeviceRegionMark in 12.1:" + str6);
                str4 = str6;
            } else {
                str4 = "";
            }
            if (TextUtils.isEmpty(str4)) {
                try {
                    str4 = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class, String.class}, new Object[]{"ro.vendor.oplus.regionmark", ""});
                } catch (Exception e13) {
                    e9.a.k("AcDeviceInfoUtil", "getRegionMark error2:" + e13.getMessage());
                }
                Log.i("AcDeviceInfoUtil", "getDeviceRegionMark in pure:" + str4);
            }
            if (TextUtils.isEmpty(str4)) {
                try {
                    str4 = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class, String.class}, new Object[]{k.j("zg&gxxg&zmoagfeizc"), ""});
                } catch (Exception e14) {
                    e9.a.k("AcDeviceInfoUtil", "getRegionMark error3:" + e14.getMessage());
                }
                Log.i("AcDeviceInfoUtil", "getDeviceRegionMark in notpure:" + str4);
            }
            if (TextUtils.isEmpty(str4)) {
                try {
                    str4 = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class, String.class}, new Object[]{"ro.vendor.oplus.aftersale.region", ""});
                } catch (Exception e15) {
                    e9.a.k("AcDeviceInfoUtil", "getRegionMark error4:" + e15.getMessage());
                }
                Log.i("AcDeviceInfoUtil", "getDeviceRegionMark in aftersalePure:" + str4);
            }
            if (TextUtils.isEmpty(str4)) {
                try {
                    str4 = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class, String.class}, new Object[]{k.j("zg&gxxg&in|mz{idm&zmoagf"), ""});
                } catch (Exception e16) {
                    e9.a.k("AcDeviceInfoUtil", "getRegionMark error5:" + e16.getMessage());
                }
                Log.i("AcDeviceInfoUtil", "getDeviceRegionMark in aftersaleNotPure:" + str4);
            }
            String str14 = AreaHostServiceKt.OC.equalsIgnoreCase(str4) ? "CN" : str4;
            a.a.f5e = str14;
            str5 = str14;
        } else {
            str5 = a.a.f5e;
        }
        bVarC.a("X-Context-MaskRegion", str5);
        bVarC.a("X-Context-Locale", Locale.getDefault().toString());
        StringBuilder sb7 = new StringBuilder("");
        if (TextUtils.isEmpty(a.a.f6f)) {
            if (TextUtils.isEmpty(a.a.f6f)) {
                try {
                    a.a.f6f = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class}, new Object[]{"ro.build.version.oplusrom"});
                } catch (Exception e17) {
                    e9.a.k("AcDeviceInfoUtil", "getOplusOsRomVersion error1:" + e17.getMessage());
                }
            }
            if (TextUtils.isEmpty(a.a.f6f)) {
                try {
                    a.a.f6f = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class}, new Object[]{k.j("zg&j}adl&~mz{agf&gxxgzge")});
                } catch (Exception e18) {
                    e9.a.k("AcDeviceInfoUtil", "getOplusOsRomVersion error2:" + e18.getMessage());
                }
            }
            str7 = a.a.f6f;
        } else {
            str7 = a.a.f6f;
        }
        sb7.append(str7);
        bVarC.a("X-Sys-RomVersion", URLEncoder.encode(sb7.toString(), StandardCharsets.UTF_8.name()));
        bVarC.a("X-Sys-OsVersion", Build.VERSION.RELEASE);
        bVarC.a("X-Sys-AndroidVersion", String.valueOf(Build.VERSION.SDK_INT));
        bVarC.a("X-Sys-OsVersionCode", "" + a.a.y());
        bVarC.a("X-Sys-OsBuildTime", "" + Build.TIME);
        StringBuilder sb8 = new StringBuilder("");
        if (TextUtils.isEmpty(a.a.f8h)) {
            try {
                a.a.f8h = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class}, new Object[]{"ro.product.name"});
            } catch (Exception e19) {
                e9.a.k("AcDeviceInfoUtil", "getOsProductName error:" + e19.getMessage());
            }
            str8 = a.a.f8h;
        } else {
            str8 = a.a.f8h;
        }
        sb8.append(str8);
        bVarC.a("X-Sys-RpName", URLEncoder.encode(sb8.toString(), StandardCharsets.UTF_8.name()));
        StringBuilder sb9 = new StringBuilder("");
        if (TextUtils.isEmpty(a.a.f9i)) {
            try {
                a.a.f9i = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class}, new Object[]{"ro.build.version.ota"});
            } catch (Exception e20) {
                e9.a.k("AcDeviceInfoUtil", "getOsOtaVersion error:" + e20.getMessage());
            }
            str9 = a.a.f9i;
        } else {
            str9 = a.a.f9i;
        }
        sb9.append(str9);
        bVarC.a("X-Sys-Rotaver", URLEncoder.encode(sb9.toString(), StandardCharsets.UTF_8.name()));
        StringBuilder sb10 = new StringBuilder("");
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.usercenter.authorities.provider.open", 0);
        sb10.append(providerInfoResolveContentProvider != null ? providerInfoResolveContentProvider.packageName : null);
        bVarC.a("X-App-AcPackage", sb10.toString());
        StringBuilder sb11 = new StringBuilder("");
        ProviderInfo providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.usercenter.authorities.provider.open", 0);
        String str15 = providerInfoResolveContentProvider2 != null ? providerInfoResolveContentProvider2.packageName : null;
        try {
            try {
                if (!TextUtils.isEmpty(str15)) {
                    try {
                        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str15, 0);
                        i9 = packageInfo != null ? packageInfo.versionCode : 0;
                    } catch (Exception e21) {
                        Log.e("AcDeviceInfoUtil", e21.getMessage());
                    }
                    sb11.append(i9);
                    bVarC.a("X-App-AcVersion", sb11.toString());
                    bVarC.a("X-App-OverseaClient", "" + c);
                    if (TextUtils.isEmpty(a.a.f10j)) {
                        str10 = context.getApplicationContext().getApplicationInfo().packageName;
                        a.a.f10j = str10;
                    } else {
                        str10 = a.a.f10j;
                    }
                    bVarC.a("X-App-HostPackage", str10);
                    if (TextUtils.isEmpty(a.a.f11k)) {
                        try {
                            strValueOf = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
                        } catch (PackageManager.NameNotFoundException e22) {
                            Log.e("AcDeviceInfoUtil", e22.getMessage());
                            strValueOf = "";
                        }
                        a.a.f11k = strValueOf;
                    } else {
                        strValueOf = a.a.f11k;
                    }
                    bVarC.a("X-App-HostVersion", strValueOf);
                    string = Settings.Global.getString(context.getContentResolver(), "oplus_system_folding_mode");
                    if (string == null) {
                        string = "";
                    }
                    bVarC.a("X-App-FoldMode", string);
                    StringBuilder sb12 = new StringBuilder("");
                    if (TextUtils.isEmpty(a.a.f12l)) {
                        if (TextUtils.isEmpty(a.a.f12l)) {
                            try {
                                a.a.f12l = (String) hg.c.A("com.oplus.os.OplusBuild", "getDeviceName", new Class[]{Context.class}, new Object[]{context});
                            } catch (Exception e23) {
                                e9.a.k("AcDeviceInfoUtil", "getDeviceName error1:" + e23.getMessage());
                            }
                        }
                        if (TextUtils.isEmpty(a.a.f12l)) {
                            try {
                                a.a.f12l = (String) hg.c.A(k.j("kge&kgdgz&g{&KgdgzJ}adl"), "getDeviceName", new Class[]{Context.class}, new Object[]{context});
                            } catch (Exception e24) {
                                e9.a.k("AcDeviceInfoUtil", "getDeviceName error2:" + e24.getMessage());
                            }
                        }
                        str11 = a.a.f12l;
                    } else {
                        str11 = a.a.f12l;
                    }
                    sb12.append(str11);
                    bVarC.a("X-Safety-DeviceName", URLEncoder.encode(sb12.toString(), StandardCharsets.UTF_8.name()));
                    StringBuilder sb13 = new StringBuilder("");
                    if (TextUtils.isEmpty(a.a.f13m)) {
                        if (TextUtils.isEmpty(a.a.f13m)) {
                            try {
                                a.a.f13m = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class}, new Object[]{"ro.vendor.oplus.market.name"});
                            } catch (Exception e25) {
                                e9.a.k("AcDeviceInfoUtil", "getPhoneMarketName error1:" + e25.getMessage());
                            }
                        }
                        if (TextUtils.isEmpty(a.a.f13m)) {
                            try {
                                a.a.f13m = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class}, new Object[]{k.j("zg&gxxg&eizcm|&fiem")});
                            } catch (Exception e26) {
                                e9.a.k("AcDeviceInfoUtil", "getPhoneMarketName error2:" + e26.getMessage());
                            }
                        }
                        str12 = a.a.f13m;
                    } else {
                        str12 = a.a.f13m;
                    }
                    sb13.append(str12);
                    bVarC.a("X-Safety-MarketName", URLEncoder.encode(sb13.toString(), StandardCharsets.UTF_8.name()));
                    acNeedEncrypt = (AcNeedEncrypt) a8.e.t(f0Var, AcNeedEncrypt.class);
                    if (acNeedEncrypt != null) {
                        strVersion = acNeedEncrypt.version();
                    } else {
                        strVersion = "V1";
                    }
                    bVarC.a("X-Envelope-Version", strVersion);
                    bVarC.a("X-Sign-Key", d);
                    bVarC.a("X-App-AcAppKey", d);
                    bVarC.a("X-Sign-Algorithm", "HMAC1_SK");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    bVarC.a("X-RequestTime", "" + jCurrentTimeMillis);
                    StringBuilder sb14 = new StringBuilder("");
                    String strK = androidx.view.e.k("", jCurrentTimeMillis);
                    TreeMap treeMap = new TreeMap();
                    treeMap.put("signAlgorithm", "HMAC1_SK");
                    i0Var = f0Var.d;
                    if (i0Var != null) {
                        try {
                            Buffer buffer = new Buffer();
                            i0Var.c(buffer);
                            byteArray = buffer.getBuffer().readByteArray();
                            try {
                                buffer.close();
                            } catch (IOException e27) {
                                e = e27;
                                Log.e("AcIntercept.AcHeader", "calculateBodyMd5 Exception " + e.getMessage());
                            }
                        } catch (IOException e28) {
                            e = e28;
                            byteArray = null;
                        }
                    } else {
                        byteArray = null;
                    }
                    if (byteArray != null) {
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            messageDigest.update(byteArray);
                            bArrDigest = messageDigest.digest();
                            sb2 = new StringBuilder("");
                            for (int i11 = 0; i11 < bArrDigest.length; i11++) {
                                i10 = bArrDigest[i11];
                                if (i10 < 0) {
                                    i10 += 256;
                                }
                                if (i10 < 16) {
                                    sb2.append("0");
                                }
                                sb2.append(Integer.toHexString(i10));
                            }
                            string2 = sb2.toString();
                        } catch (NoSuchAlgorithmException e29) {
                            e9.a.k("AcIntercept.MD5", "calcMd5 fail, " + e29.getMessage());
                            string2 = "";
                        }
                        Log.i("AcIntercept.AcHeader", "calculate  bytes.length:" + byteArray.length + ", md5:" + string2);
                    } else {
                        Log.e("AcIntercept.AcHeader", "calculateBodyMd5 readByteArray empty");
                        string2 = "";
                    }
                    treeMap.put("requestBody", string2);
                    treeMap.put("requestTime", strK);
                    StringBuilder sbS = androidx.view.e.s((String) treeMap.entrySet().stream().filter(new g(0)).map(new o(1)).collect(Collectors.joining("&")));
                    sbS.append(d);
                    String string3 = sbS.toString();
                    String str16 = f7203e;
                    Charset charset2 = StandardCharsets.UTF_8;
                    SecretKeySpec secretKeySpec = new SecretKeySpec(str16.getBytes(charset2), "HmacSHA1");
                    Mac mac = Mac.getInstance("HmacSHA1");
                    mac.init(secretKeySpec);
                    strEncodeToString = Base64.encodeToString(mac.doFinal(string3.getBytes(charset2)), 2);
                    sb14.append(strEncodeToString);
                    bVarC.a("X-Sign", sb14.toString());
                    bVarC.a("X-LanguageTag", "" + Locale.getDefault().toLanguageTag());
                    StringBuilder sb15 = new StringBuilder("");
                    if (c) {
                        strW = "en-US";
                    } else {
                        strW = "zh-CN";
                    }
                    if (a.a.y() >= 24) {
                        try {
                            identifier = context.getResources().getIdentifier("language_values_exam", "string", "oplus");
                            if (-1 != identifier) {
                                strW = context.getResources().getString(identifier);
                            }
                        } catch (Exception e30) {
                            e9.a.k("AcDeviceInfoUtil", "getResource Error:" + e30.getMessage());
                            strW = a.a.w();
                        }
                    } else {
                        strW = a.a.w();
                    }
                    sb15.append(strW);
                    bVarC.a("Accept-Language", sb15.toString());
                    return fVar.b(bVarC.b());
                }
                Log.e("AcDeviceInfoUtil", "accountAppPkgName is empty");
                Charset charset3 = StandardCharsets.UTF_8;
                SecretKeySpec secretKeySpec2 = new SecretKeySpec(str16.getBytes(charset3), "HmacSHA1");
                Mac mac2 = Mac.getInstance("HmacSHA1");
                mac2.init(secretKeySpec2);
                strEncodeToString = Base64.encodeToString(mac2.doFinal(string3.getBytes(charset3)), 2);
            } catch (Exception e31) {
                Log.e("AcIntercept.AcHeader", "hmacSHA1Encrypt Exception " + e31.getMessage());
                strEncodeToString = "";
            }
            string = Settings.Global.getString(context.getContentResolver(), "oplus_system_folding_mode");
        } catch (Exception e32) {
            Log.e("AcDeviceInfoUtil", e32.getMessage());
            string = null;
        }
        sb11.append(i9);
        bVarC.a("X-App-AcVersion", sb11.toString());
        bVarC.a("X-App-OverseaClient", "" + c);
        if (TextUtils.isEmpty(a.a.f10j)) {
            str10 = a.a.f10j;
        } else {
            str10 = context.getApplicationContext().getApplicationInfo().packageName;
            a.a.f10j = str10;
        }
        bVarC.a("X-App-HostPackage", str10);
        if (TextUtils.isEmpty(a.a.f11k)) {
            strValueOf = a.a.f11k;
        } else {
            strValueOf = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
            a.a.f11k = strValueOf;
        }
        bVarC.a("X-App-HostVersion", strValueOf);
        if (string == null) {
            string = "";
        }
        bVarC.a("X-App-FoldMode", string);
        StringBuilder sb16 = new StringBuilder("");
        if (TextUtils.isEmpty(a.a.f12l)) {
            str11 = a.a.f12l;
        } else {
            if (TextUtils.isEmpty(a.a.f12l)) {
                a.a.f12l = (String) hg.c.A("com.oplus.os.OplusBuild", "getDeviceName", new Class[]{Context.class}, new Object[]{context});
            }
            if (TextUtils.isEmpty(a.a.f12l)) {
                a.a.f12l = (String) hg.c.A(k.j("kge&kgdgz&g{&KgdgzJ}adl"), "getDeviceName", new Class[]{Context.class}, new Object[]{context});
            }
            str11 = a.a.f12l;
        }
        sb16.append(str11);
        bVarC.a("X-Safety-DeviceName", URLEncoder.encode(sb16.toString(), StandardCharsets.UTF_8.name()));
        StringBuilder sb17 = new StringBuilder("");
        if (TextUtils.isEmpty(a.a.f13m)) {
            str12 = a.a.f13m;
        } else {
            if (TextUtils.isEmpty(a.a.f13m)) {
                a.a.f13m = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class}, new Object[]{"ro.vendor.oplus.market.name"});
            }
            if (TextUtils.isEmpty(a.a.f13m)) {
                a.a.f13m = (String) hg.c.A("android.os.SystemProperties", "get", new Class[]{String.class}, new Object[]{k.j("zg&gxxg&eizcm|&fiem")});
            }
            str12 = a.a.f13m;
        }
        sb17.append(str12);
        bVarC.a("X-Safety-MarketName", URLEncoder.encode(sb17.toString(), StandardCharsets.UTF_8.name()));
        acNeedEncrypt = (AcNeedEncrypt) a8.e.t(f0Var, AcNeedEncrypt.class);
        if (acNeedEncrypt != null) {
            strVersion = acNeedEncrypt.version();
        } else {
            strVersion = "V1";
        }
        bVarC.a("X-Envelope-Version", strVersion);
        bVarC.a("X-Sign-Key", d);
        bVarC.a("X-App-AcAppKey", d);
        bVarC.a("X-Sign-Algorithm", "HMAC1_SK");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        bVarC.a("X-RequestTime", "" + jCurrentTimeMillis2);
        StringBuilder sb18 = new StringBuilder("");
        String strK2 = androidx.view.e.k("", jCurrentTimeMillis2);
        TreeMap treeMap2 = new TreeMap();
        treeMap2.put("signAlgorithm", "HMAC1_SK");
        i0Var = f0Var.d;
        if (i0Var != null) {
            Buffer buffer2 = new Buffer();
            i0Var.c(buffer2);
            byteArray = buffer2.getBuffer().readByteArray();
            buffer2.close();
        } else {
            byteArray = null;
        }
        if (byteArray != null) {
            MessageDigest messageDigest2 = MessageDigest.getInstance("MD5");
            messageDigest2.update(byteArray);
            bArrDigest = messageDigest2.digest();
            sb2 = new StringBuilder("");
            while (i11 < bArrDigest.length) {
                i10 = bArrDigest[i11];
                if (i10 < 0) {
                    i10 += 256;
                }
                if (i10 < 16) {
                    sb2.append("0");
                }
                sb2.append(Integer.toHexString(i10));
            }
            string2 = sb2.toString();
            Log.i("AcIntercept.AcHeader", "calculate  bytes.length:" + byteArray.length + ", md5:" + string2);
        } else {
            Log.e("AcIntercept.AcHeader", "calculateBodyMd5 readByteArray empty");
            string2 = "";
        }
        treeMap2.put("requestBody", string2);
        treeMap2.put("requestTime", strK2);
        StringBuilder sbS2 = androidx.view.e.s((String) treeMap2.entrySet().stream().filter(new g(0)).map(new o(1)).collect(Collectors.joining("&")));
        sbS2.append(d);
        String string4 = sbS2.toString();
        String str17 = f7203e;
        sb18.append(strEncodeToString);
        bVarC.a("X-Sign", sb18.toString());
        bVarC.a("X-LanguageTag", "" + Locale.getDefault().toLanguageTag());
        StringBuilder sb19 = new StringBuilder("");
        if (c) {
            strW = "en-US";
        } else {
            strW = "zh-CN";
        }
        if (a.a.y() >= 24) {
            identifier = context.getResources().getIdentifier("language_values_exam", "string", "oplus");
            if (-1 != identifier) {
                strW = context.getResources().getString(identifier);
            }
        } else {
            strW = a.a.w();
        }
        sb19.append(strW);
        bVarC.a("Accept-Language", sb19.toString());
        return fVar.b(bVarC.b());
    }

    @Override // okhttp3.z
    public final k0 intercept(y yVar) throws IOException {
        i0 i0Var;
        String str;
        switch (this.f7204a) {
            case 0:
                eg.f fVar = (eg.f) yVar;
                f0 f0Var = fVar.f8760e;
                if (isIgnoreIntercept(f0Var)) {
                    e9.a.G("AcIntercept.Code222", "ignore intercept!");
                    return fVar.b(f0Var);
                }
                k0 k0VarB = fVar.b(f0Var);
                if (222 != k0VarB.b()) {
                    e9.a.G("AcIntercept.Code222", "not intercept!, response http code is: " + Integer.valueOf(k0VarB.b()));
                } else {
                    m0 m0Var = k0VarB.f12211g;
                    if (m0Var == null) {
                        e9.a.G("AcIntercept.Code222", "Server Code 222 but body null return.");
                    } else {
                        long jA = m0Var.a();
                        if (jA > 2147483647L) {
                            throw new IOException(androidx.view.e.k("Cannot buffer entire body for content length: ", jA));
                        }
                        BufferedSource bufferedSourceD = m0Var.d();
                        try {
                            byte[] byteArray = bufferedSourceD.readByteArray();
                            kotlin.io.b.a(bufferedSourceD, null);
                            int length = byteArray.length;
                            if (jA != -1 && jA != length) {
                                throw new IOException("Content-Length (" + jA + ") and stream length (" + length + ") disagree");
                            }
                            byte[] bArrDecode = Base64.decode(byteArray, 2);
                            StringBuilder sb2 = new StringBuilder("");
                            for (byte b4 : bArrDecode) {
                                String hexString = Integer.toHexString(b4 & 255);
                                if (hexString.length() == 1) {
                                    hexString = "0".concat(hexString);
                                }
                                sb2.append(hexString);
                            }
                            String string = sb2.toString();
                            if (!TextUtils.isEmpty(string)) {
                                Context context = this.f7205b;
                                synchronized (a8.e.class) {
                                    if (!TextUtils.isEmpty(string)) {
                                        e9.a.G("AcIntercept.Rsa", "setNetRequestRsaPublicKey success:" + Thread.currentThread());
                                        SharedPreferences.Editor editor = (SharedPreferences.Editor) a8.d.p(context).c;
                                        editor.putString("key_rsa_pubkey", string);
                                        editor.commit();
                                        a8.e.f169b = false;
                                    }
                                }
                                e9.a.G("AcIntercept.Code222", "Server Code 222 create newRequest proceed request.");
                                return fVar.b(f0Var.c().b());
                            }
                            e9.a.G("AcIntercept.Code222", "decode key failed then return");
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                kotlin.io.b.a(bufferedSourceD, th);
                                throw th2;
                            }
                        }
                    }
                }
                return k0VarB;
            case 1:
                return a(yVar);
            default:
                eg.f fVar2 = (eg.f) yVar;
                f0 f0Var2 = fVar2.f8760e;
                if (isIgnoreIntercept(f0Var2)) {
                    e9.a.G("AcIntercept.Encrypt", "ignore intercept!");
                    return fVar2.b(f0Var2);
                }
                if (((AcNeedEncrypt) a8.e.t(f0Var2, AcNeedEncrypt.class)) == null) {
                    e9.a.G("AcIntercept.Encrypt", "ignore intercept! AcNeedEncrypt null");
                    return fVar2.b(f0Var2);
                }
                Annotation annotationT = a8.e.t(f0Var2, ch.f.class) != null ? a8.e.t(f0Var2, ch.f.class) : a8.e.t(f0Var2, ch.o.class);
                if (annotationT == null) {
                    e9.a.G("AcIntercept.Encrypt", "ignore intercept! httpMethodAnno null");
                    return fVar2.b(f0Var2);
                }
                if (isDebugSkipInterceptor(f0Var2)) {
                    e9.a.G("AcIntercept.Encrypt", "ignore intercept! debug skip");
                    return fVar2.b(f0Var2);
                }
                byte[] bArr = null;
                if (annotationT instanceof ch.f) {
                    e9.a.G("AcIntercept.Encrypt", "ignore intercept! Get Method Request");
                    com.oplus.ota.enterprise.download.b bVarC = f0Var2.c();
                    bVarC.d("GET", null);
                    return fVar2.b(bVarC.b());
                }
                e9.a.G("AcIntercept.Encrypt", "Post Method Request prepare to encrypt body:" + f0Var2.d);
                if (!(annotationT instanceof ch.o) || (i0Var = f0Var2.d) == null) {
                    return fVar2.b(f0Var2);
                }
                e9.a.G("AcIntercept.Encrypt", "begin encrypt........");
                MediaType mediaType = MediaType.parse("application/json; charset=UTF-8");
                e9.a.G("AcIntercept.Encrypt", "generateEncryptV1Body begin!!!!");
                byte[] bArr2 = a8.a.f162b;
                byte[] bArr3 = a8.a.c;
                try {
                    Buffer buffer = new Buffer();
                    i0Var.c(buffer);
                    String string2 = buffer.readString(StandardCharsets.UTF_8);
                    buffer.close();
                    e9.a.G("AcIntercept.Encrypt", "read body content is:" + string2);
                    String strB = a8.e.B(this.f7205b);
                    if (!TextUtils.isEmpty(strB)) {
                        String upperCase = strB.toUpperCase();
                        int length2 = upperCase.length() / 2;
                        char[] charArray = upperCase.toCharArray();
                        byte[] bArr4 = new byte[length2];
                        int i9 = 0;
                        while (i9 < length2) {
                            int i10 = i9 * 2;
                            bArr4[i9] = (byte) (((byte) "0123456789ABCDEF".indexOf(charArray[i10 + 1])) | (((byte) "0123456789ABCDEF".indexOf(charArray[i10])) << 4));
                            i9++;
                            length2 = length2;
                        }
                        bArr = bArr4;
                    }
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(KeyUtil.RSA).generatePublic(new X509EncodedKeySpec(bArr));
                    Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPPadding");
                    cipher.init(1, publicKeyGeneratePublic);
                    String strEncodeToString = Base64.encodeToString(cipher.doFinal(bArr2), 2);
                    PublicKey publicKeyGeneratePublic2 = KeyFactory.getInstance(KeyUtil.RSA).generatePublic(new X509EncodedKeySpec(bArr));
                    Cipher cipher2 = Cipher.getInstance("RSA/NONE/OAEPPadding");
                    cipher2.init(1, publicKeyGeneratePublic2);
                    str = strEncodeToString + "." + Base64.encodeToString(cipher2.doFinal(bArr3), 2) + "." + a8.a.a(string2, bArr2, bArr3);
                    e9.a.G("AcIntercept.Encrypt", "body is:" + string2 + ",Encrypt result is:" + str);
                    break;
                } catch (Exception e3) {
                    e9.a.G("AcIntercept.Encrypt", "generateEncryptV1Body error：" + e3.getMessage());
                    e3.printStackTrace();
                    str = "";
                }
                i0 i0VarCreate = i0.create(mediaType, str);
                com.oplus.ota.enterprise.download.b bVarC2 = f0Var2.c();
                bVarC2.e(i0VarCreate);
                return fVar2.b(bVarC2.b());
        }
    }
}
