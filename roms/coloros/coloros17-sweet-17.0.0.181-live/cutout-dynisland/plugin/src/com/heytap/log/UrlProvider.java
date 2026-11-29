package com.heytap.log;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.log.env.oversea.oversea.AreaEnv;
import com.heytap.log.util.b;
import com.heytap.log.util.c;
import com.heytap.log.util.d;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.utrace.hlog.HLogUtils;
import com.oplus.utrace.hlog.HLogUtils$buildLogger$idProvider$1;
import com.oplus.utrace.lib.HLogConst;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public abstract class UrlProvider {
    public static final int[] a = {97, 100, 102, 64, 115, 102, 83, 115, 40, 82, 92, 116, 127, 40, 32, 83, 92, 93, 85, 58, 68, 80, 44, 44};
    public static String b = "";
    public static String c;

    public static String a() {
        try {
            String strA = TextUtils.isEmpty(null) ? com.heytap.log.util.a.a() : null;
            if (TextUtils.isEmpty(strA)) {
                return "";
            }
            Object obj = com.heytap.log.util.a.a;
            boolean zContains = false;
            if (!(TextUtils.isEmpty(strA) ? false : !com.heytap.log.util.a.d().equalsIgnoreCase(strA))) {
                return com.heytap.log.env.cn.cn.a.a();
            }
            if (TextUtils.isEmpty(strA) ? false : c.m(com.heytap.log.util.a.j).equalsIgnoreCase(strA)) {
                return AreaEnv.getIndiaHost();
            }
            if (!TextUtils.isEmpty(strA)) {
                zContains = com.heytap.log.util.a.h.contains(strA.toUpperCase());
            }
            return zContains ? AreaEnv.getSingaporeHost() : "";
        } catch (Throwable th) {
            Log.e("NearX-HLog", "makeUploadUrl-->" + th);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0047  */
    public static String b(String str, int i, String str2, Settings settings) {
        String strBuildLogger$lambda$9;
        int[] iArr = a;
        String duid = "";
        if (settings == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder((a() + "/usertrace/log/business/levelConfigStatusReport").replace(HLogConst.KEY_BUSINESS, settings.k));
        sb.append("?traceId=");
        sb.append(str);
        sb.append("&imei=");
        if (settings.g != null) {
            strBuildLogger$lambda$9 = HLogUtils.buildLogger$lambda$9();
            if (TextUtils.isEmpty(strBuildLogger$lambda$9)) {
                strBuildLogger$lambda$9 = "";
            }
        } else {
            strBuildLogger$lambda$9 = "";
        }
        try {
            if (TextUtils.isEmpty(b)) {
                b = "222%23" + c.b(iArr, strBuildLogger$lambda$9);
            }
            if (!TextUtils.isEmpty(b) && !"222%23".equals(b)) {
                strBuildLogger$lambda$9 = b;
            }
        } catch (Exception unused) {
        }
        sb.append(strBuildLogger$lambda$9);
        sb.append("&openId=");
        HLogUtils$buildLogger$idProvider$1 hLogUtils$buildLogger$idProvider$1 = settings.f;
        if (hLogUtils$buildLogger$idProvider$1 != null) {
            String guid = hLogUtils$buildLogger$idProvider$1.getGuid() == null ? "" : hLogUtils$buildLogger$idProvider$1.getGuid();
            String ouid = hLogUtils$buildLogger$idProvider$1.getOuid() == null ? "" : hLogUtils$buildLogger$idProvider$1.getOuid();
            duid = hLogUtils$buildLogger$idProvider$1.getDuid() != null ? hLogUtils$buildLogger$idProvider$1.getDuid() : "";
            Log.e("HLog", guid + "/" + ouid + "/" + duid);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(guid);
            sb2.append("/");
            sb2.append(ouid);
            duid = a.j(sb2, "/", duid);
        }
        try {
            if (TextUtils.isEmpty(c)) {
                c = "222%23" + c.b(iArr, duid);
            }
            if (!TextUtils.isEmpty(c) && !"222%23".equals(c)) {
                duid = c;
            }
        } catch (Exception unused2) {
            Log.e("com.heytap.log.UrlProvider", "encry information error !");
        }
        a.y(sb, duid, "&levelStatusCode=", i, "&levelStatusMsg=");
        sb.append(str2);
        sb.append("&subBusiness=");
        return sb.toString().replaceAll(" ", "_");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x012a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0134  */
    /* JADX WARN: Code duplicated, block: B:53:0x0162 A[Catch: all -> 0x0169, TRY_LEAVE, TryCatch #3 {all -> 0x0169, blocks: (B:51:0x015c, B:53:0x0162), top: B:87:0x015c }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0192  */
    /* JADX WARN: Code duplicated, block: B:63:0x0195 A[Catch: Exception -> 0x01a9, TryCatch #2 {Exception -> 0x01a9, blocks: (B:59:0x0186, B:63:0x0195, B:66:0x019f), top: B:85:0x0186 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x019d  */
    /* JADX WARN: Code duplicated, block: B:66:0x019f A[Catch: Exception -> 0x01a9, TRY_LEAVE, TryCatch #2 {Exception -> 0x01a9, blocks: (B:59:0x0186, B:63:0x0195, B:66:0x019f), top: B:85:0x0186 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:81:0x0137 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String c(String str, String str2, String str3, int i, String str4, String str5, Settings settings, String str6, String str7) {
        int i2;
        String strG;
        int i3;
        String str8;
        Object objInvoke;
        Class<?> cls;
        Method methodF;
        if (settings == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder((a() + "/usertrace/log/business/upload").replace(HLogConst.KEY_BUSINESS, str));
        sb.append("?traceId=");
        sb.append(str2);
        sb.append("&businessVersion=");
        sb.append(com.heytap.log.util.a.c(com.heytap.log.util.a.e));
        sb.append("&protocolVersion=3&errorCode=");
        sb.append(i);
        sb.append("&subType=&brand=");
        sb.append(c.i());
        sb.append("&model=");
        sb.append(Build.MODEL);
        sb.append("&osVersion=");
        int iIntValue = 0;
        if (d.b.equalsIgnoreCase(TextUtils.isEmpty(c.f) ? c.i() : c.f)) {
            i2 = c.g;
            if (i2 >= 0) {
                iIntValue = i2;
            } else {
                str8 = "get" + d.g + "VERSION";
                objInvoke = null;
                cls = Class.forName("com.oplus.os.OplusBuild");
                if (cls != null) {
                    methodF = c.f(cls, str8, null);
                    if (methodF != null) {
                        methodF.setAccessible(true);
                        objInvoke = methodF.invoke(null, null);
                    }
                }
                iIntValue = ((Integer) objInvoke).intValue();
                if (iIntValue == 0) {
                    strG = c.g();
                    if (strG.startsWith("V1.4")) {
                        i3 = 3;
                    } else if (strG.startsWith("V2.0")) {
                        i3 = 4;
                    } else if (strG.startsWith("V2.1")) {
                        i3 = 5;
                    } else {
                        c.g = iIntValue;
                    }
                    iIntValue = i3;
                } else {
                    c.g = iIntValue;
                }
            }
        } else if (d.d.equalsIgnoreCase(TextUtils.isEmpty(c.f) ? c.i() : c.f)) {
            i2 = c.g;
            if (i2 >= 0) {
                iIntValue = i2;
            } else {
                try {
                    str8 = "get" + d.g + "VERSION";
                    objInvoke = null;
                    try {
                        cls = Class.forName("com.oplus.os.OplusBuild");
                    } catch (Throwable unused) {
                        cls = null;
                    }
                    if (cls != null && !TextUtils.isEmpty(str8)) {
                        try {
                            methodF = c.f(cls, str8, null);
                            if (methodF != null) {
                                methodF.setAccessible(true);
                                objInvoke = methodF.invoke(null, null);
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                    iIntValue = ((Integer) objInvoke).intValue();
                } catch (Exception e) {
                    Log.e("DeviceUtil", "getBrandOSVersion : " + e.toString());
                }
                if (iIntValue == 0) {
                    try {
                        strG = c.g();
                        if (strG.startsWith("V1.4")) {
                            i3 = 3;
                        } else if (strG.startsWith("V2.0")) {
                            i3 = 4;
                        } else if (strG.startsWith("V2.1")) {
                            i3 = 5;
                        } else {
                            c.g = iIntValue;
                        }
                        iIntValue = i3;
                    } catch (Exception e2) {
                        Log.e("DeviceUtil", "getBrandOSVersion : " + e2.toString());
                    }
                } else {
                    c.g = iIntValue;
                }
            }
        } else if (d.e.equalsIgnoreCase(TextUtils.isEmpty(c.f) ? c.i() : c.f)) {
            Log.v("BrandPBuild", " getOSVERSION " + b.a);
            for (int i4 = 13; i4 >= 0; i4--) {
                StringBuilder sbL = AbstractC0517rj.l(i4, " VERSIONS[ ", "]");
                String[] strArr = c.c;
                sbL.append(strArr[i4]);
                Log.v("BrandPBuild", sbL.toString());
                String str9 = b.a;
                if (!TextUtils.isEmpty(str9) && !TextUtils.isEmpty(strArr[i4])) {
                    if (!str9.startsWith(strArr[i4])) {
                        if (!str9.startsWith(d.h + strArr[i4])) {
                            if (str9.startsWith(d.i + strArr[i4])) {
                            }
                        }
                    }
                    iIntValue = i4 + 1;
                    break;
                }
            }
        } else {
            iIntValue = -1;
        }
        sb.append(String.valueOf(iIntValue));
        sb.append("&romVersion=");
        sb.append(c.g());
        sb.append("&androidVersion=");
        a.z(sb, Build.VERSION.RELEASE, "&imei=", str6, "&openId=");
        sb.append(str7);
        sb.append("&tracePkg=");
        sb.append(str5);
        if (!TextUtils.isEmpty(str3)) {
            sb.append("&fileName=");
            sb.append(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append("&errorMsg=");
            sb.append(str4);
        }
        return sb.toString().replaceAll(" ", "_");
    }
}
