package com.oplus.ota.shelf;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.OplusPackageManager;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.oplus.ota.db.PackageListInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static JSONObject a(int i9, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sotaVersion", str);
            jSONObject.put("moduleName", str2);
            jSONObject.put("moduleVersion", i9);
            return jSONObject;
        } catch (JSONException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static String b(String str, String str2) {
        cd.a aVar;
        String strP;
        if (Stream.of((Object[]) new String[]{str, str2}).anyMatch(new com.oplus.account.netrequest.intercepter.g(12))) {
            return str;
        }
        Matcher matcher = cd.a.f2932f.matcher(str2);
        if (matcher.matches()) {
            cd.a aVar2 = new cd.a(str2);
            aVar2.f2933a = matcher.group(1);
            String strGroup = matcher.group(2);
            aVar2.f2934b = strGroup;
            Integer.parseInt(strGroup);
            aVar2.c = matcher.group(3);
            String strGroup2 = matcher.group(4);
            aVar2.d = strGroup2;
            Integer.parseInt(strGroup2);
            matcher.group(5);
            matcher.group(6);
            matcher.group(7);
            matcher.group(8);
            aVar = aVar2;
        } else {
            n8.l.d("SotaVersion", n8.g.J("\"%s\" mismatch sota version PTN %s", str2, matcher.pattern().pattern()));
            aVar = null;
        }
        if (aVar == null) {
            return str;
        }
        int iLastIndexOf = str.lastIndexOf(41);
        if (iLastIndexOf == -1) {
            StringBuilder sbU = androidx.view.e.u(str, "(");
            sbU.append(aVar.f2933a);
            sbU.append(aVar.f2934b);
            sbU.append(aVar.c);
            strP = androidx.view.e.p(sbU, aVar.d, ")");
        } else {
            String strSubstring = str.substring(0, iLastIndexOf);
            String strSubstring2 = str.substring(iLastIndexOf);
            StringBuilder sbS = androidx.view.e.s(strSubstring);
            sbS.append(aVar.f2933a);
            sbS.append(aVar.f2934b);
            sbS.append(aVar.c);
            strP = androidx.view.e.p(sbS, aVar.d, strSubstring2);
        }
        n8.l.d("ShelfOtaUtils", n8.g.J("combineOtaVersionWithSota(%s, %s) >> %s", str, str2, strP));
        return "\u200e" + strP;
    }

    public static int c(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (TextUtils.isEmpty(str2)) {
            return 1;
        }
        ArrayList arrayListV = v(str);
        ArrayList arrayListV2 = v(str2);
        return (arrayListV2.containsAll(arrayListV) && arrayListV2.size() == arrayListV.size()) ? 1 : -1;
    }

    public static int d(String str) {
        String strI = ic.f.f9938f.i("new_shelf_apk_list_array");
        if (!TextUtils.isEmpty(strI) && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(strI);
                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                    String strOptString = jSONObjectOptJSONObject.optString("moduleName");
                    int iOptInt = jSONObjectOptJSONObject.optInt("moduleVersion");
                    if (str.equals(strOptString)) {
                        return iOptInt;
                    }
                }
            } catch (JSONException e3) {
                n8.l.c("ShelfOtaUtils", "apkArray parser error" + e3.toString());
            }
        }
        return 0;
    }

    public static int e(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (PackageManager.NameNotFoundException e3) {
            n8.l.e("ShelfOtaUtils", n8.g.J("getAppVersionCode(%s) got ex", str), e3);
            return 0;
        }
    }

    public static String f() {
        return SystemProperties.get("persist.sys.oplus.sota_ver_curr", "new");
    }

    public static int g(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 1073758208).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            n8.l.d("ShelfOtaUtils", "Package not found: " + str);
            return 0;
        }
    }

    public static String h(Context context, String str) {
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(str, 1073741952);
        } catch (PackageManager.NameNotFoundException e3) {
            n8.l.d("ShelfOtaUtils", "" + e3);
            applicationInfo = null;
        }
        if (applicationInfo != null) {
            return applicationInfo.getBaseCodePath();
        }
        return null;
    }

    public static String i() {
        return SystemProperties.get("persist.sys.oplus.sota_ver_last", "new");
    }

    public static int j(Context context, String str, String str2) {
        int i9;
        try {
            i9 = context.getPackageManager().getApplicationInfo(str, 128).metaData.getInt(str2);
        } catch (PackageManager.NameNotFoundException unused) {
            n8.l.g("ShelfOtaUtils", "PackageManager.NameNotFoundException: ".concat(str));
            i9 = -1;
        }
        n8.l.c("ShelfOtaUtils", "getMetaData: " + str + ", " + i9);
        return i9;
    }

    public static ArrayList k() {
        ArrayList arrayList = new ArrayList();
        String strI = ic.f.f9938f.i("shelf_multi_install_list");
        if (TextUtils.isEmpty(strI)) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(strI);
            if (jSONArray.length() != 0) {
                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                    JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(i9);
                    if (jSONArrayOptJSONArray != null) {
                        arrayList.add(jSONArrayOptJSONArray.join(":").replaceAll("\"", ""));
                    }
                }
            }
        } catch (JSONException unused) {
            n8.l.c("ShelfOtaUtils", "getShelfMultiInstallList JSONException!");
        }
        return arrayList;
    }

    public static String l(String str) {
        String str2 = (String) ic.f.f9938f.l("", "new_shelf_apex_list_array");
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str2);
                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                    if (str.equals(jSONObjectOptJSONObject.optString("moduleName"))) {
                        return jSONObjectOptJSONObject.optString("sotaVersion");
                    }
                }
            } catch (JSONException e3) {
                n8.l.c("ShelfOtaUtils", "opexArray parser error" + e3.toString());
            }
        }
        return "";
    }

    public static String m(String str) {
        String strI = ic.f.f9938f.i("new_shelf_apk_list_array");
        if (!TextUtils.isEmpty(strI) && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(strI);
                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                    if (str.equals(jSONObjectOptJSONObject.optString("moduleName"))) {
                        return jSONObjectOptJSONObject.optString("sotaVersion");
                    }
                }
            } catch (JSONException e3) {
                n8.l.c("ShelfOtaUtils", "apkArray parser error" + e3.toString());
            }
        }
        return "";
    }

    public static String n(String str) {
        String str2 = (String) ic.f.f9938f.l("", "new_shelf_opex_list_array");
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str2);
                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                    if (str.equals(jSONObjectOptJSONObject.optString("moduleName"))) {
                        return jSONObjectOptJSONObject.optString("sotaVersion");
                    }
                }
            } catch (JSONException e3) {
                n8.l.c("ShelfOtaUtils", "opexArray parser error" + e3.toString());
            }
        }
        return "";
    }

    public static JSONArray o(Context context) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("apk");
        if (n8.h.N()) {
            jSONArray.put("opex");
        }
        if (j(context, "com.oplus.romupdate", "romupdate_compatible_version") == 1) {
            jSONArray.put("rus");
        }
        if (j(context, "com.oplus.sau", "sau_support_sota_apex") == 1 && !n8.h.I()) {
            jSONArray.put("apex");
        }
        return jSONArray;
    }

    public static boolean p() {
        PackageListInfo packageListInfoD = ic.b.f9933g.d();
        return (packageListInfoD == null || packageListInfoD.f7943a.isEmpty()) ? false : true;
    }

    public static boolean q() {
        PackageListInfo packageListInfoC = ic.b.f9933g.c();
        if (packageListInfoC == null) {
            return false;
        }
        int size = packageListInfoC.f7943a.size();
        for (int i9 = 0; i9 < size; i9++) {
            int iIntValue = ((Integer) packageListInfoC.c.get(i9)).intValue();
            if (iIntValue == 30 || iIntValue == 31 || iIntValue == 40 || iIntValue == 41 || iIntValue == 50 || iIntValue == 60) {
                return true;
            }
        }
        return false;
    }

    public static boolean r() {
        if (ic.i.f9941f.e(0, "ota_update_type") != 1) {
            return false;
        }
        n8.l.c("ShelfOtaUtils", "isShelfUpdate");
        return true;
    }

    public static Boolean s() {
        ArrayList arrayListA = d.a();
        if (arrayListA == null || arrayListA.isEmpty()) {
            return Boolean.TRUE;
        }
        List list = (List) arrayListA.stream().filter(new com.oplus.account.netrequest.intercepter.g(2)).collect(Collectors.toList());
        return (list == null || list.isEmpty()) ? Boolean.TRUE : Boolean.FALSE;
    }

    public static ArrayList t() {
        String strI = ic.f.f9938f.i("sota_apex_install_result_form_sau");
        if (strI != null && !strI.isEmpty()) {
            return (ArrayList) new com.google.gson.b().d(strI, new f().f12770b);
        }
        n8.l.c("ShelfOtaUtils", "saveShelfInfoList shelfInfoListStr is empty so return null");
        return null;
    }

    public static int u(Context context, int i9, String str) {
        boolean z10;
        try {
            if (context.getPackageManager().getApplicationInfo(str, 128) != null) {
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
                    if (applicationInfo == null) {
                        z10 = false;
                    } else {
                        n8.l.c("ShelfOtaUtils", "isEnablePkg: " + str + ", " + applicationInfo.enabled);
                        z10 = applicationInfo.enabled;
                    }
                } catch (PackageManager.NameNotFoundException e3) {
                    StringBuilder sbV = androidx.view.e.v("Package not found: ", str, ", ");
                    sbV.append(e3.getMessage());
                    n8.l.d("ShelfOtaUtils", sbV.toString());
                }
                if (!z10) {
                    OplusPackageManager oplusPackageManager = OplusPackageManager.getOplusPackageManager(context);
                    if (oplusPackageManager != null) {
                        try {
                            if (oplusPackageManager.getOplusFreezePackageState(str, 0) == 2) {
                                n8.l.c("ShelfOtaUtils", "Pkg: " + str + "is frozen, return enable");
                            }
                        } catch (RemoteException e10) {
                            StringBuilder sbV2 = androidx.view.e.v("Check frozen state failed for ", str, ": ");
                            sbV2.append(e10.getMessage());
                            n8.l.d("ShelfOtaUtils", sbV2.toString());
                        }
                    }
                    n8.l.c("ShelfOtaUtils", str + " has disabled!");
                    return -1009;
                }
                if (d(str) > e(context, str)) {
                    return i9;
                }
                n8.l.c("ShelfOtaUtils", str + " is Low Version!");
                return -1013;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            n8.l.g("ShelfOtaUtils", "PackageManager.NameNotFoundException: " + str);
        }
        n8.l.c("ShelfOtaUtils", str + " has uninstall!");
        return -1010;
    }

    public static ArrayList v(String str) {
        JSONArray jSONArray = new JSONArray(str);
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            arrayList.add(jSONArray.optString(i9));
        }
        return arrayList;
    }

    public static void w(Context context) {
        n8.l.c("ShelfOtaUtils", "revokeFileUri");
        PackageListInfo packageListInfoO = ic.b.f9933g.o();
        if (packageListInfoO != null) {
            for (int i9 = 0; i9 < packageListInfoO.f7943a.size(); i9++) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append((String) packageListInfoO.f7943a.get(i9));
                sb2.append("_");
                File file = new File(androidx.view.e.D("/data/sota_package/.app/", androidx.view.e.p(sb2, (String) packageListInfoO.f7944b.get(i9), ".apk")));
                if (file.exists()) {
                    context.revokeUriPermission("com.oplus.sau", FileProvider.b(context, "com.oplus.ota.fileprovider", file), 1);
                }
            }
        }
    }

    public static void x(String str) {
        n8.l.c("ShelfOtaUtils", "setShelfInstallSuccess");
        try {
            SystemProperties.set("persist.sys.oplus.sota_ver_last", f());
            SystemProperties.set("persist.sys.oplus.sota_ver_curr", str);
            SystemProperties.set("persist.sys.oplus.ota_ver_display", b(n8.g.a(), SystemProperties.get("persist.sys.oplus.sota_ver_curr", "")));
        } catch (Exception e3) {
            n8.l.e("ShelfOtaUtils", "set prop failed: " + e3.getMessage(), e3);
        }
        ic.i.v().r(1, "ota_update_type");
    }

    public static void y(String str) {
        SystemProperties.set("persist.sys.sota.state", str);
    }
}
