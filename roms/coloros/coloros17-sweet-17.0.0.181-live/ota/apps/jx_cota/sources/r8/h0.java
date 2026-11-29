package r8;

import android.operator.OplusOperatorManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.oplus.wrapper.os.SystemProperties;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayMap f8558a = new ArrayMap();

    public static String a() {
        ArrayList<String> stringArrayList;
        try {
            Bundle cotaInfo = OplusOperatorManager.getInstance().getCotaInfo("getCotaModuleVersion");
            if (cotaInfo == null || (stringArrayList = cotaInfo.getStringArrayList("modules_version_code")) == null || stringArrayList.isEmpty()) {
                return "";
            }
            int size = stringArrayList.size();
            int i7 = 0;
            while (i7 < size) {
                String str = stringArrayList.get(i7);
                i7++;
                String[] strArrSplit = str.split("=");
                if (strArrSplit.length >= 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1]) && "my_carrier".equals(strArrSplit[0])) {
                    return strArrSplit[1];
                }
            }
            return "";
        } catch (Exception e10) {
            g0.b("OplusOperatorInterface", e10.getMessage());
            return "";
        }
    }

    public static String b() {
        try {
            String string = OplusOperatorManager.getInstance().getCotaInfo("getRollbackStatus").getString("rollback_status");
            g0.b("OplusOperatorInterface", "rollback_status:" + string);
            return TextUtils.isEmpty(string) ? "default" : string;
        } catch (Exception e10) {
            g0.b("OplusOperatorInterface", e10.getMessage());
            return "default";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static ArrayList c() {
        char c5;
        int i7;
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList<>();
        try {
            Bundle cotaInfo = OplusOperatorManager.getInstance().getCotaInfo("getCotaModuleInfos");
            if (cotaInfo != null) {
                arrayList2 = cotaInfo.getStringArrayList("module_infos");
            }
        } catch (Exception e10) {
            g0.b("OplusOperatorInterface", e10.getMessage());
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            arrayList = new ArrayList();
            List arrayList3 = new ArrayList();
            int size = arrayList2.size();
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                c5 = 1;
                if (i10 >= size) {
                    break;
                }
                String str = arrayList2.get(i10);
                i10++;
                String[] strArrSplit = str.split(":");
                if (!TextUtils.isEmpty(strArrSplit[0]) && strArrSplit[0].equals("components")) {
                    arrayList3 = Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, 1, strArrSplit.length));
                    break;
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                v vVar = new v();
                vVar.f8649b = "";
                vVar.f8650c = "";
                vVar.d = new HashMap();
                vVar.f8651e = "";
                vVar.f8652f = "";
                vVar.f8653g = "";
                vVar.f8654h = "";
                vVar.f8655i = "";
                vVar.j = "";
                vVar.f8656k = z10;
                vVar.f8657l = new ArrayList();
                vVar.f8651e = str2;
                vVar.f8654h = "full";
                int size2 = arrayList2.size();
                int i11 = z10 ? 1 : 0;
                ?? r5 = z10;
                while (i11 < size2) {
                    String str3 = arrayList2.get(i11);
                    i11++;
                    String[] strArrSplit2 = str3.split(":");
                    ?? r16 = r5;
                    char c10 = c5;
                    if (!TextUtils.isEmpty(strArrSplit2[r5]) && strArrSplit2[r16 == true ? 1 : 0].equals("component_info") && !TextUtils.isEmpty(strArrSplit2[c10]) && strArrSplit2[c10].equals(str2)) {
                        int i12 = 2;
                        while (i12 < strArrSplit2.length) {
                            String[] strArrSplit3 = strArrSplit2[i12].split("=");
                            Iterator it2 = it;
                            ArrayList<String> arrayList4 = arrayList2;
                            if (strArrSplit3.length >= 2 && !TextUtils.isEmpty(strArrSplit3[r16 == true ? 1 : 0]) && !TextUtils.isEmpty(strArrSplit3[c10])) {
                                if (strArrSplit3[r16 == true ? 1 : 0].equals("brand")) {
                                    vVar.f8649b = strArrSplit3[c10];
                                }
                                if (strArrSplit3[r16 == true ? 1 : 0].equals("product")) {
                                    vVar.f8650c = strArrSplit3[c10];
                                }
                                if (strArrSplit3[r16 == true ? 1 : 0].equals("version_code")) {
                                    vVar.f8652f = strArrSplit3[c10];
                                }
                                if (strArrSplit3[r16 == true ? 1 : 0].equals("version_name")) {
                                    vVar.f8653g = strArrSplit3[c10];
                                }
                                vVar.f8654h = "diff";
                                if (strArrSplit3[r16 == true ? 1 : 0].equals("android_api")) {
                                    vVar.f8655i = strArrSplit3[c10];
                                }
                                if (strArrSplit3[r16 == true ? 1 : 0].equals("coloros_api")) {
                                    vVar.j = strArrSplit3[c10];
                                }
                            }
                            i12++;
                            it = it2;
                            arrayList2 = arrayList4;
                        }
                    }
                    Iterator it3 = it;
                    ArrayList<String> arrayList5 = arrayList2;
                    if (TextUtils.isEmpty(strArrSplit2[r16 == true ? 1 : 0]) || !strArrSplit2[r16 == true ? 1 : 0].equals("channel_info")) {
                        if (TextUtils.isEmpty(strArrSplit2[r16 == true ? 1 : 0]) && strArrSplit2[r16 == true ? 1 : 0].equals("module_info") && strArrSplit2.length >= 2 && !TextUtils.isEmpty(strArrSplit2[c10]) && strArrSplit2[c10].equals(str2)) {
                            f8.d dVar = new f8.d();
                            vVar.f8657l.add(dVar);
                            int i13 = 2;
                            while (i13 < strArrSplit2.length) {
                                String[] strArrSplit4 = strArrSplit2[i13].split("=");
                                if (strArrSplit4.length < 2 || TextUtils.isEmpty(strArrSplit4[r16 == true ? 1 : 0]) || TextUtils.isEmpty(strArrSplit4[c10])) {
                                    i7 = i13;
                                } else {
                                    if (strArrSplit4[r16 == true ? 1 : 0].equals("module_name")) {
                                        String str4 = strArrSplit4[c10];
                                        ka.i.e(str4, "<set-?>");
                                        dVar.f5735e = str4;
                                    }
                                    i7 = i13;
                                    if (strArrSplit4[r16 == true ? 1 : 0].equals("module_type")) {
                                        String str5 = strArrSplit4[c10];
                                        ka.i.e(str5, "<set-?>");
                                        dVar.d = str5;
                                    }
                                    if (strArrSplit4[r16 == true ? 1 : 0].equals("version_code")) {
                                        String str6 = strArrSplit4[c10];
                                        ka.i.e(str6, "<set-?>");
                                        dVar.f5737g = str6;
                                    }
                                    if (strArrSplit4[r16 == true ? 1 : 0].equals("version_name")) {
                                        String str7 = strArrSplit4[c10];
                                        ka.i.e(str7, "<set-?>");
                                        dVar.f5738h = str7;
                                    }
                                    if (strArrSplit4[r16 == true ? 1 : 0].equals("package_name")) {
                                        String str8 = strArrSplit4[c10];
                                        ka.i.e(str8, "<set-?>");
                                        dVar.f5736f = str8;
                                    }
                                }
                                i13 = i7 + 1;
                            }
                        }
                    } else if (strArrSplit2.length >= 2) {
                        if (!TextUtils.isEmpty(strArrSplit2[c10]) && strArrSplit2[c10].equals(str2)) {
                            for (int i14 = 2; i14 < strArrSplit2.length; i14++) {
                                String[] strArrSplit5 = strArrSplit2[i14].split("=");
                                if (!TextUtils.isEmpty(strArrSplit5[r16 == true ? 1 : 0]) && !TextUtils.isEmpty(strArrSplit5[c10])) {
                                    if (strArrSplit5[r16 == true ? 1 : 0].equals("domain_type")) {
                                        vVar.f8648a = Integer.parseInt(strArrSplit5[c10]);
                                    } else {
                                        vVar.d.put(strArrSplit5[r16 == true ? 1 : 0], strArrSplit5[c10]);
                                    }
                                }
                            }
                        }
                        if (TextUtils.isEmpty(strArrSplit2[r16 == true ? 1 : 0])) {
                        }
                    }
                    r5 = r16 == true ? 1 : 0;
                    c5 = c10;
                    it = it3;
                    arrayList2 = arrayList5;
                }
                Iterator it4 = it;
                ArrayList<String> arrayList6 = arrayList2;
                ?? r17 = r5;
                char c11 = c5;
                if (TextUtils.isEmpty(vVar.f8653g)) {
                    ArrayList arrayList7 = vVar.f8657l;
                    int size3 = arrayList7.size();
                    int i15 = r17 == true ? 1 : 0;
                    while (i15 < size3) {
                        Object obj = arrayList7.get(i15);
                        i15++;
                        f8.d dVar2 = (f8.d) obj;
                        if (dVar2.f5735e.equals(vVar.f8651e)) {
                            vVar.f8652f = dVar2.f5737g;
                            vVar.f8653g = dVar2.f5738h;
                            break;
                        }
                    }
                    if (vVar.f8651e.equals("my_carrier")) {
                        String strA = a();
                        if (TextUtils.isEmpty(vVar.f8652f) && !TextUtils.isEmpty(strA)) {
                            vVar.f8652f = strA;
                            vVar.f8654h = "diff";
                        }
                        String strE = a.E();
                        if (TextUtils.isEmpty(vVar.f8653g) && !TextUtils.isEmpty(strE)) {
                            vVar.f8653g = strE;
                        }
                    }
                }
                g0.a("OplusOperatorInterface", "domainInfo: " + vVar);
                f8558a.put(vVar.f8651e, Integer.valueOf(vVar.f8648a));
                arrayList.add(vVar);
                z10 = r17 == true ? 1 : 0;
                c5 = c11;
                it = it4;
                arrayList2 = arrayList6;
            }
        }
        return arrayList;
    }

    public static String d(f8.d dVar) {
        ArrayList<String> stringArrayList;
        String str = "/data/cota/custom_backup.img";
        try {
            Bundle cotaInfo = OplusOperatorManager.getInstance().getCotaInfo("getCotaModuleImagePaths");
            if (cotaInfo != null && (stringArrayList = cotaInfo.getStringArrayList("modules_image_path")) != null && !stringArrayList.isEmpty()) {
                int size = stringArrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    String str2 = stringArrayList.get(i7);
                    i7++;
                    String[] strArrSplit = str2.split("=");
                    if (strArrSplit.length >= 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1]) && dVar.f5735e.equals(strArrSplit[0])) {
                        str = strArrSplit[1];
                        break;
                    }
                }
            }
        } catch (Exception e10) {
            g0.b("OplusOperatorInterface", e10.getMessage());
        }
        g0.a("OplusOperatorInterface", "getCustomDiffBaseImagePath:" + str);
        return str;
    }

    public static int e(String str) {
        try {
            return SystemProperties.getInt("sys.cotaimg.verify.".concat(str), 0);
        } catch (Exception e10) {
            z2.i.a(e10, new StringBuilder("Exception:"), "OplusOperatorInterface");
            return 0;
        }
    }

    public static boolean f() {
        try {
            boolean z10 = OplusOperatorManager.getInstance().getCotaInfo("isCotaRollbackFinish").getBoolean("rollback_finish");
            g0.b("OplusOperatorInterface", "rollback_finish:" + z10);
            return z10;
        } catch (Exception e10) {
            g0.b("OplusOperatorInterface", e10.getMessage());
            return false;
        }
    }

    public static boolean g() {
        try {
            String string = OplusOperatorManager.getInstance().getCotaInfo("get_enterprise_control_flag").getString("flag", "0");
            g0.a("OplusOperatorInterface", "isForceFlagExists flag:" + string);
            return "2".equals(string);
        } catch (Exception e10) {
            g0.b("OplusOperatorInterface", e10.getMessage());
            return false;
        }
    }

    public static void h(int i7) {
        v vVar;
        r rVarC = s.c(i7);
        if (rVarC == null || (vVar = rVarC.I) == null) {
            return;
        }
        j(vVar.f8656k ? "reboot" : "notreboot", "use_bind_service", vVar);
    }

    public static void i(int i7, f8.d dVar) {
        v vVar;
        r rVarC = s.c(i7);
        if (rVarC == null || (vVar = rVarC.I) == null) {
            return;
        }
        String str = vVar.f8656k ? "reboot" : "notreboot";
        try {
            v vVarClone = vVar.clone();
            ArrayList arrayList = vVarClone.f8657l;
            arrayList.clear();
            arrayList.add(dVar);
            g0.a("OplusOperatorInterface", "mount cota module domain info " + vVarClone);
            j(str, "use_observer", vVarClone);
        } catch (CloneNotSupportedException e10) {
            g0.b("OplusOperatorInterface", e10.getMessage());
        }
    }

    public static void j(String str, String str2, v vVar) {
        ArrayList<String> arrayList = new ArrayList<>();
        String str3 = vVar.f8651e;
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add("components:" + str3);
            StringBuilder sbB = n.f.b("component_info:" + str3, ":brand=");
            sbB.append(vVar.f8649b);
            StringBuilder sbB2 = n.f.b(sbB.toString(), ":product=");
            sbB2.append(vVar.f8650c);
            String string = sbB2.toString();
            StringBuilder sb = new StringBuilder(okio.a.k("channel_info:", str3));
            HashMap map = vVar.d;
            for (String str4 : map.keySet()) {
                StringBuilder sbT = a0.c.t(":", str4, "=");
                sbT.append((String) map.get(str4));
                sb.append(sbT.toString());
            }
            sb.append(":domain_type=" + Integer.toString(vVar.f8648a));
            arrayList.add(sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            StringBuilder sbB3 = n.f.b(a0.c.q(sb2, ":component=", str3), ":android_api=");
            sbB3.append(vVar.f8655i);
            StringBuilder sbB4 = n.f.b(sbB3.toString(), ":coloros_api=");
            sbB4.append(vVar.j);
            StringBuilder sbB5 = n.f.b(sbB4.toString(), ":version_code=");
            sbB5.append(vVar.f8652f);
            StringBuilder sbB6 = n.f.b(sbB5.toString(), ":version_name=");
            sbB6.append(vVar.f8653g);
            arrayList.add(sbB6.toString());
            ArrayList arrayList2 = vVar.f8657l;
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                f8.d dVar = (f8.d) obj;
                StringBuilder sbB7 = n.f.b(okio.a.k("module_info:", str3), ":module_path=");
                sbB7.append(dVar.f5734c);
                StringBuilder sbB8 = n.f.b(sbB7.toString(), ":module_name=");
                sbB8.append(dVar.f5735e);
                StringBuilder sbB9 = n.f.b(sbB8.toString(), ":module_type=");
                sbB9.append(dVar.d);
                StringBuilder sbB10 = n.f.b(sbB9.toString(), ":version_code=");
                sbB10.append(dVar.f5737g);
                StringBuilder sbB11 = n.f.b(sbB10.toString(), ":version_name=");
                sbB11.append(dVar.f5738h);
                StringBuilder sbB12 = n.f.b(sbB11.toString(), ":package_name=");
                sbB12.append(dVar.f5736f);
                arrayList.add(sbB12.toString());
            }
        }
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("mount_args", str);
            bundle.putString("callback_type", str2);
            bundle.putStringArrayList("module_infos", arrayList);
            bundle.putString("action", "cotaModuleListMount");
            OplusOperatorManager.getInstance().handleCotaCmd(bundle);
        } catch (Exception e10) {
            g0.b("OplusOperatorInterface", e10.getMessage());
        } finally {
            g0.a("OplusOperatorInterface", "mount cota module list async");
        }
    }

    public static void k(String str) {
        String str2 = "0";
        try {
            String string = OplusOperatorManager.getInstance().getCotaInfo("get_enterprise_control_flag").getString("flag", "0");
            g0.a("OplusOperatorInterface", "getEnterpriseControlFlag flag:" + string);
            str2 = string;
        } catch (Exception e10) {
            g0.b("OplusOperatorInterface", e10.getMessage());
        }
        if (str2.equals(str)) {
            g0.a("OplusOperatorInterface", "flag is the same, no need to save");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("flag", str);
        bundle.putString("action", "set_enterprise_control_flag");
        OplusOperatorManager.getInstance().handleCotaCmd(bundle);
    }

    public static void l(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("cota_iskeeplive", z10);
        bundle.putString("action", "cotaKeepLive");
        OplusOperatorManager.getInstance().handleCotaCmd(bundle);
    }
}
