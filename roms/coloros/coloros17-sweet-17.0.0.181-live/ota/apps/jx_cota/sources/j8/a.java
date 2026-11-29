package j8;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.oplus.wrapper.os.SystemProperties;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import r8.g0;
import r8.y;
import v1.h;
import z2.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    static {
        Collections.unmodifiableList(Arrays.asList("otaVersion", "romVersion", "pipelineKey", "region"));
    }

    public static HashMap a(Context context) {
        String strI;
        HashMap map = new HashMap();
        try {
            map.put("model", SystemProperties.get("ro.product.name", ""));
            map.put("osVersion", h.g(context));
            map.put("androidVersion", "Android" + Build.VERSION.RELEASE);
            map.put("androidApilevel", Build.VERSION.SDK_INT + "");
            map.put("brand", h.d());
            String str = SystemProperties.get("ro.oplus.pipeline.carrier", "");
            if (TextUtils.isEmpty(str)) {
                str = SystemProperties.get("ro.vendor.oplus.operator", "");
            }
            map.put("operator", str);
            y yVarG = y.g(context);
            try {
                strI = r8.a.I(context);
            } catch (Exception e10) {
                g0.b("QueryHeaderUtil", "getGUID Exception:" + e10.getMessage());
                strI = "";
            }
            yVarG.getClass();
            map.put("guid", y.b(strI));
            int i7 = 0;
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 16384);
                if (packageInfo != null) {
                    i7 = packageInfo.versionCode;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            map.put("clientVersionCode", String.valueOf(i7));
            map.put("clientPackage", context.getPackageName());
            map.put("encryptFlag", "2");
            map.put("nvCarrier", SystemProperties.get("ro.build.oplus_nv_id", ""));
            map.put("checkFlag", "2001");
            map.put("domainType", h.e(context));
            g0.a("QueryHeader", " header=" + map.toString());
            map.put("otaVersion", SystemProperties.get("ro.build.version.ota", ""));
            map.put("romVersion", SystemProperties.get("ro.build.display.id", ""));
            String str2 = SystemProperties.get("ro.oplus.pipeline.carrier");
            if (TextUtils.isEmpty(str2)) {
                str2 = SystemProperties.get("ro.oplus.pipeline.region");
            }
            map.put("pipelineKey", str2);
            String str3 = SystemProperties.get("persist.sys.remove.region.apk", "false");
            if ("false".equals(str3)) {
                str3 = SystemProperties.get("persist.sys.oplus.region");
            }
            map.put("region", str3);
            map.put("deviceId", h.f(context));
            y.g(context).getClass();
            map.put("cipherInfo", y.f());
            map.toString();
            StringBuilder sb = new StringBuilder("cipherInfo: ");
            y.g(context).getClass();
            sb.append(y.f());
            g0.a("QueryHeader", sb.toString());
        } catch (Exception e11) {
            i.a(e11, new StringBuilder(" buildQueryHeader HashMapException."), "QueryHeader");
        }
        return map;
    }
}
