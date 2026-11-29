package com.platform.usercenter.common.util;

import a8.e;
import android.content.Context;
import android.os.Looper;
import cc.d;
import com.google.gson.b;
import com.google.gson.c;
import com.google.gson.h;
import com.heytap.mcssdk.mode.CommandMessage;
import com.platform.usercenter.account.ams.apis.beans.AcEnvInfo;
import com.platform.usercenter.account.ams.apis.beans.AcEnvInfoPkg;
import com.platform.usercenter.account.ams.ipc.BasicInfoBean;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR#\u0010%\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001bR\u0018\u0010'\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001bR\u0018\u0010(\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/platform/usercenter/common/util/AcEnvUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "getEnvParams", "(Landroid/content/Context;)Ljava/lang/String;", "Lcom/platform/usercenter/account/ams/ipc/BasicInfoBean;", "getBasicInfo", "(Landroid/content/Context;)Lcom/platform/usercenter/account/ams/ipc/BasicInfoBean;", "getPkgName", "getPkgVersion", "", "getPkgVersionCode", "(Landroid/content/Context;)I", "appId", CommandMessage.APP_KEY, "pkgSign", "deviceId", "getEnvInfo", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "accountPkgName", "accountPkgSign", "getEnvInfoPkg", "TAG", "Ljava/lang/String;", "", "ENV_MAX_LENGTH", "J", "Lcom/google/gson/b;", "kotlin.jvm.PlatformType", "gson$delegate", "Lkotlin/Lazy;", "getGson", "()Lcom/google/gson/b;", "gson", "pkgName", "pkgVersion", "pkgVerCode", "Ljava/lang/Integer;", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AcEnvUtil {
    private static final long ENV_MAX_LENGTH = 1048576;
    private static final String TAG = "AcEnvUtil";
    private static String pkgName;
    private static Integer pkgVerCode;
    private static String pkgVersion;
    public static final AcEnvUtil INSTANCE = new AcEnvUtil();

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    private static final Lazy gson = LazyKt.lazy(new sf.a() { // from class: com.platform.usercenter.common.util.AcEnvUtil$gson$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final b mo43invoke() {
            c cVar = new c();
            cVar.f6951j = false;
            return cVar.a();
        }
    });

    private AcEnvUtil() {
    }

    public static final BasicInfoBean getBasicInfo(Context context) {
        j.g(context, "context");
        String pkgName2 = getPkgName(context);
        String pkgVersion2 = getPkgVersion(context);
        String sdkVersion = AcAppHelper.getSdkVersionName();
        j.f(sdkVersion, "sdkVersion");
        return new BasicInfoBean(pkgName2, pkgVersion2, sdkVersion, null, null, null, 56, null);
    }

    private final String getEnvParams(Context context) {
        h hVarA;
        String envJson = null;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            a.a.q("cannot run on main thread");
        } else {
            d dVar = d.c;
            synchronized (dVar) {
                try {
                    if (dVar.f2913a == null || System.currentTimeMillis() - dVar.f2914b > 20000) {
                        dVar.b(context);
                        h hVarA2 = dVar.a();
                        for (e eVar : dVar.f2913a) {
                            try {
                                eVar.k(context);
                            } catch (Exception e3) {
                                a.a.q(e3.toString());
                            }
                        }
                        hVarA = hVarA2;
                    } else {
                        hVarA = dVar.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int length = hVarA.toString().getBytes().length;
            hVarA.toString();
            System.currentTimeMillis();
            try {
                String strEncode = URLEncoder.encode(hVarA.toString(), "UTF-8");
                int length2 = strEncode.getBytes().length;
                envJson = strEncode;
            } catch (Exception e10) {
                a.a.q(e10.toString());
            }
            System.currentTimeMillis();
        }
        if (envJson == null || envJson.length() == 0) {
            return "";
        }
        j.f(envJson, "envJson");
        Charset UTF_8 = StandardCharsets.UTF_8;
        j.f(UTF_8, "UTF_8");
        byte[] bytes = envJson.getBytes(UTF_8);
        j.f(bytes, "this as java.lang.String).getBytes(charset)");
        return ((long) bytes.length) > ENV_MAX_LENGTH ? "" : envJson;
    }

    private final b getGson() {
        return (b) gson.getValue();
    }

    public static final String getPkgName(Context context) {
        j.g(context, "context");
        String str = pkgName;
        if (str != null && str.length() != 0) {
            return str;
        }
        String packageName = context.getPackageName();
        pkgName = packageName;
        j.f(packageName, "{\n            val temp =…           temp\n        }");
        return packageName;
    }

    public static final String getPkgVersion(Context context) {
        j.g(context, "context");
        String str = pkgVersion;
        if (str != null && str.length() != 0) {
            return str;
        }
        String versionName = AcApkInfoHelper.getVersionName(context, getPkgName(context));
        pkgVersion = versionName;
        j.f(versionName, "{\n            val pkgNam…           temp\n        }");
        return versionName;
    }

    public static final int getPkgVersionCode(Context context) {
        j.g(context, "context");
        if (pkgVerCode != null) {
            return 0;
        }
        int versionCode = AcApkInfoHelper.getVersionCode(context, getPkgName(context));
        pkgVerCode = Integer.valueOf(versionCode);
        return versionCode;
    }

    public final String getEnvInfo(Context context, String appId, String appKey, String pkgSign, String deviceId) {
        j.g(context, "context");
        j.g(appId, "appId");
        j.g(appKey, "appKey");
        j.g(pkgSign, "pkgSign");
        j.g(deviceId, "deviceId");
        try {
            String strJ = getGson().j(new AcEnvInfo(appId, appKey, context.getPackageName(), pkgSign, deviceId, getEnvParams(context)));
            j.f(strJ, "gson.toJson(\n           …          )\n            )");
            return strJ;
        } catch (Exception e3) {
            AcLogUtil.e(TAG, "getEnvInfo error, ", e3);
            return "";
        }
    }

    public final String getEnvInfoPkg(Context context, String appId, String deviceId, String accountPkgName, String accountPkgSign) {
        j.g(context, "context");
        j.g(appId, "appId");
        j.g(deviceId, "deviceId");
        j.g(accountPkgName, "accountPkgName");
        j.g(accountPkgSign, "accountPkgSign");
        try {
            String strJ = getGson().j(new AcEnvInfoPkg(appId, deviceId, accountPkgName, accountPkgSign, getEnvParams(context)));
            j.f(strJ, "gson.toJson(\n           …          )\n            )");
            return strJ;
        } catch (Exception e3) {
            AcLogUtil.e(TAG, "getEnvInfoPkg error, ", e3);
            return "";
        }
    }
}
