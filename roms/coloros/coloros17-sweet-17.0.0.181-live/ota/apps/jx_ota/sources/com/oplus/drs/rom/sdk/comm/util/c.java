package com.oplus.drs.rom.sdk.comm.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.oplus.drs.rom.sdk.comm.DrsSdkCore;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f7728a = {79, 112, 108, 117, 115, 68, 82, 83, 79, 112, 101, 110, 73, 68, 75, 101};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f7729b = TimeUnit.HOURS.toMillis(3);
    public static String c = "0000";
    public static String d = "0000";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f7730e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static w8.b f7731f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f7732g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f7733h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile CountDownLatch f7734i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f7735j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static long f7736k = 0;

    public static void a(OpenIdUtils$IdKind openIdUtils$IdKind) {
        CountDownLatch countDownLatch = f7734i;
        if (countDownLatch == null || countDownLatch.getCount() == 0 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_OpenIdUtils", "awaitFirstRefresh: waiting for StdIDSDK, kind=%s", openIdUtils$IdKind.name());
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_OpenIdUtils", "awaitFirstRefresh: done=%s, %s", Boolean.valueOf(countDownLatch.await(3000L, TimeUnit.MILLISECONDS)), b());
        } catch (InterruptedException unused) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_OpenIdUtils", "awaitFirstRefresh interrupted", null, new Object[0]);
            Thread.currentThread().interrupt();
        }
    }

    public static String b() {
        StringBuilder sb2 = new StringBuilder("idState{duidValid=");
        sb2.append(!l(d));
        sb2.append(", ouidValid=");
        sb2.append(!l(c));
        sb2.append(", ouidStatus=");
        sb2.append(f7730e);
        sb2.append(", failCount=");
        sb2.append(f7735j);
        sb2.append(", cooldownUntilMs=");
        return androidx.view.e.n(sb2, f7736k, "}");
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str) || "0000".equals(str)) {
            return str;
        }
        try {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            byte[] bArr = new byte[bytes.length];
            for (int i9 = 0; i9 < bytes.length; i9++) {
                bArr[i9] = (byte) (bytes[i9] ^ f7728a[i9 % 16]);
            }
            return "ENC:" + Base64.encodeToString(bArr, 2);
        } catch (Exception unused) {
            return str;
        }
    }

    public static void d(Context context) {
        if (l(d) || l(c)) {
            a(OpenIdUtils$IdKind.DUID);
            if ((l(d) || l(c)) && Looper.myLooper() != Looper.getMainLooper()) {
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_OpenIdUtils", "ensureStdIdReady: sync refresh, %s", b());
                j(context);
            }
        }
    }

    public static String e(Context context) {
        return f(context, OpenIdUtils$IdKind.DUID);
    }

    public static String f(Context context, OpenIdUtils$IdKind openIdUtils$IdKind) {
        if (context != null && l(g(openIdUtils$IdKind))) {
            i(context);
        }
        if (l(g(openIdUtils$IdKind))) {
            a(openIdUtils$IdKind);
        }
        m(openIdUtils$IdKind);
        return g(openIdUtils$IdKind);
    }

    public static String g(OpenIdUtils$IdKind openIdUtils$IdKind) {
        int i9 = b.f7727a[openIdUtils$IdKind.ordinal()];
        if (i9 != 1) {
            return i9 != 2 ? "0000" : c;
        }
        return d;
    }

    public static String h(Context context) {
        return f(context, OpenIdUtils$IdKind.OUID);
    }

    public static void i(Context context) {
        if (context == null) {
            return;
        }
        if (f7731f == null) {
            f7731f = w8.b.a(context, "drs_sdk_storage");
        }
        if (f7731f != null) {
            m(OpenIdUtils$IdKind.DUID);
            m(OpenIdUtils$IdKind.OUID);
        }
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_OpenIdUtils", "init: netRequestEnabled=%s, inCooldown=%s, %s", Boolean.valueOf(DrsSdkCore.isEnableNetRequest()), Boolean.valueOf(k()), b());
        if (!DrsSdkCore.isEnableNetRequest() || (!l(d) && (!l(c) || !f7730e))) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_OpenIdUtils", "maybeRefreshAsync: no need, %s", b());
            return;
        }
        if (k()) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_OpenIdUtils", "maybeRefreshAsync skipped: in cooldown, cooldownUntilMs=%s", null, Long.valueOf(f7736k));
            return;
        }
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_OpenIdUtils", "maybeRefreshAsync: needRefresh=true, mainThread=%s, %s", Boolean.valueOf(Looper.myLooper() == Looper.getMainLooper()), b());
        if (Looper.myLooper() != Looper.getMainLooper()) {
            j(context);
        } else {
            f7734i = new CountDownLatch(1);
            f.a(new ad.c(context, 1));
        }
    }

    public static void j(Context context) {
        if (context == null) {
            return;
        }
        if (k()) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_OpenIdUtils", "initInternal skipped: in cooldown, cooldownUntilMs=%s", null, Long.valueOf(f7736k));
            return;
        }
        Object obj = f7732g;
        synchronized (obj) {
            try {
                if (f7733h) {
                    return;
                }
                boolean z10 = true;
                f7733h = true;
                try {
                    try {
                        if (DrsSdkCore.isEnableNetRequest()) {
                            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_OpenIdUtils", "refreshFromStdIdSdk start: %s", b());
                            q(context);
                            if (l(d) || (f7730e && l(c))) {
                                z10 = false;
                            }
                            if (z10) {
                                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_OpenIdUtils", "refreshFromStdIdSdk success: %s", b());
                                f7735j = 0;
                                f7736k = 0L;
                            } else {
                                com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_OpenIdUtils", "refreshFromStdIdSdk invalid: %s", null, b());
                                p();
                            }
                        } else {
                            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_OpenIdUtils", "refreshFromStdIdSdk skipped: netRequest disabled, %s", b());
                        }
                        synchronized (obj) {
                            f7733h = false;
                        }
                    } catch (Throwable th) {
                        synchronized (f7732g) {
                            f7733h = false;
                            throw th;
                        }
                    }
                } catch (Exception e3) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_OpenIdUtils", "initInternal error", e3, new Object[0]);
                    p();
                    synchronized (f7732g) {
                        f7733h = false;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean k() {
        return f7736k > 0 && System.currentTimeMillis() < f7736k;
    }

    public static boolean l(String str) {
        return TextUtils.isEmpty(str) || "0000".equals(str);
    }

    public static void m(OpenIdUtils$IdKind openIdUtils$IdKind) {
        boolean zContains;
        String str;
        if (f7731f == null || !l(g(openIdUtils$IdKind))) {
            return;
        }
        w8.b bVar = f7731f;
        String str2 = openIdUtils$IdKind.cacheKey;
        SharedPreferences sharedPreferences = bVar.f13530a.f13531a;
        if (sharedPreferences == null) {
            zContains = false;
        } else {
            try {
                zContains = sharedPreferences.contains(str2);
            } catch (Throwable unused) {
                zContains = false;
            }
        }
        if (zContains) {
            String strC = f7731f.c(openIdUtils$IdKind.cacheKey, "");
            if (TextUtils.isEmpty(strC) || "0000".equals(strC) || !strC.startsWith("ENC:")) {
                str = strC;
            } else {
                try {
                    byte[] bArrDecode = Base64.decode(strC.substring(4), 2);
                    byte[] bArr = new byte[bArrDecode.length];
                    for (int i9 = 0; i9 < bArrDecode.length; i9++) {
                        bArr[i9] = (byte) (bArrDecode[i9] ^ f7728a[i9 % 16]);
                    }
                    str = new String(bArr, StandardCharsets.UTF_8);
                } catch (Exception unused2) {
                    str = strC;
                }
            }
            int i10 = b.f7727a[openIdUtils$IdKind.ordinal()];
            if (i10 == 1) {
                d = str;
            } else if (i10 == 2) {
                c = str;
            }
            if (!TextUtils.isEmpty(strC) && !strC.startsWith("ENC:")) {
                o(openIdUtils$IdKind, str);
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_OpenIdUtils", "cache migrated to encrypted: %s", openIdUtils$IdKind.name());
            }
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_OpenIdUtils", "cache hit: %s, %s", openIdUtils$IdKind.name(), b());
        }
    }

    public static String n(String str) {
        if (str == null) {
            return "null";
        }
        if (str.isEmpty()) {
            return "empty";
        }
        if ("0000".equals(str)) {
            return "0000";
        }
        int length = str.length();
        if (length > 4) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str.substring(0, 4));
            sb2.append("****(len=");
            return dc.a.h(sb2, length, ")");
        }
        return str + "(len=" + length + ")";
    }

    public static void o(OpenIdUtils$IdKind openIdUtils$IdKind, String str) {
        if (f7731f == null || l(str)) {
            return;
        }
        try {
            f7731f.f(openIdUtils$IdKind.cacheKey, c(str));
        } catch (Throwable unused) {
        }
    }

    public static void p() {
        int i9 = f7735j + 1;
        f7735j = i9;
        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_OpenIdUtils", "StdID refresh failed, failCount=%s/%s, %s", null, Integer.valueOf(i9), 3, b());
        if (f7735j >= 3) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = f7729b;
            f7736k = jCurrentTimeMillis + j2;
            f7735j = 0;
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_OpenIdUtils", "StdID refresh failed %s times, enter cooldown %s ms until=%s", null, 3, Long.valueOf(j2), Long.valueOf(f7736k));
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b9 A[Catch: Exception -> 0x00bc, TRY_LEAVE, TryCatch #0 {Exception -> 0x00bc, blocks: (B:30:0x0095, B:32:0x00b9), top: B:38:0x0095 }] */
    public static void q(Context context) {
        boolean zF;
        boolean zEqualsIgnoreCase;
        String str;
        s4.a.D(context);
        try {
            zF = s4.a.F();
        } catch (RuntimeException unused) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_OpenIdUtils", "isSupported() threw, re-init and retry", null, new Object[0]);
            s4.a.D(context);
            zF = s4.a.F();
        }
        if (!zF) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_OpenIdUtils", "refreshFromStdIdSdk: StdIDSDK not supported", null, new Object[0]);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            com.oplus.ota.enterprise.download.b bVarA = s4.a.A(4);
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
            String str2 = (String) bVarA.d;
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_OpenIdUtils", "fetchDuidAlone: duid=%s, cost=%sms", n(str2), Long.valueOf(jCurrentTimeMillis3));
            if (!TextUtils.isEmpty(str2)) {
                d = str2;
            }
        } catch (Exception e3) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_OpenIdUtils", "fetchDuidAlone error", e3, new Object[0]);
        }
        if (u4.d.f13269e) {
            if (!u4.d.f13271g) {
                HashMap mapA0 = o9.e.a0(32);
                zEqualsIgnoreCase = "TRUE".equalsIgnoreCase(mapA0.get("OUID_STATUS") == null ? "FALSE" : (String) mapA0.get("OUID_STATUS"));
            }
            f7730e = zEqualsIgnoreCase;
            if (zEqualsIgnoreCase) {
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                try {
                    com.oplus.ota.enterprise.download.b bVarA2 = s4.a.A(8);
                    long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis4;
                    str = (String) bVarA2.c;
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_OpenIdUtils", "fetchOuidAlone: ouid=%s, cost=%sms", n(str), Long.valueOf(jCurrentTimeMillis5));
                    if (!TextUtils.isEmpty(str)) {
                        c = str;
                    }
                } catch (Exception e10) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_OpenIdUtils", "fetchOuidAlone error", e10, new Object[0]);
                }
            }
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_OpenIdUtils", "refreshFromStdIdSdk: final spent=%sms, %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), b());
            o(OpenIdUtils$IdKind.DUID, d);
            o(OpenIdUtils$IdKind.OUID, c);
        }
        Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_NO_ACCOUNT_LOGIN);
        zEqualsIgnoreCase = false;
        f7730e = zEqualsIgnoreCase;
        if (zEqualsIgnoreCase) {
            long jCurrentTimeMillis6 = System.currentTimeMillis();
            com.oplus.ota.enterprise.download.b bVarA3 = s4.a.A(8);
            long jCurrentTimeMillis7 = System.currentTimeMillis() - jCurrentTimeMillis6;
            str = (String) bVarA3.c;
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_OpenIdUtils", "fetchOuidAlone: ouid=%s, cost=%sms", n(str), Long.valueOf(jCurrentTimeMillis7));
            if (!TextUtils.isEmpty(str)) {
                c = str;
            }
        }
        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_OpenIdUtils", "refreshFromStdIdSdk: final spent=%sms, %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), b());
        o(OpenIdUtils$IdKind.DUID, d);
        o(OpenIdUtils$IdKind.OUID, c);
    }
}
