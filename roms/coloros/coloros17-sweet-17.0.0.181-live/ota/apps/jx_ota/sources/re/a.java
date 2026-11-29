package re;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import com.platform.account.net.utils.d;
import com.platform.account.net.utils.e;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import kotlin.reflect.w;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12807a = com.platform.account.net.utils.b.c("P%Cmq");

    /* JADX WARN: Code duplicated, block: B:47:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0156  */
    /* JADX WARN: Code duplicated, block: B:72:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:86:0x0274 A[Catch: Exception -> 0x0285, TRY_LEAVE, TryCatch #4 {Exception -> 0x0285, blocks: (B:84:0x026e, B:86:0x0274), top: B:101:0x026e, outer: #0 }] */
    public static HashMap a(Context context, me.a aVar) {
        int i9;
        Object objValueOf;
        String str;
        String strEncode;
        String strC;
        String strEncodeToString;
        String string;
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.MODEL);
        sb2.append("/");
        sb2.append(Build.VERSION.RELEASE);
        sb2.append("/");
        String str2 = "";
        if (d.c) {
            objValueOf = "";
        } else {
            try {
                String strE = d.e();
                if (strE.equals("3GNET")) {
                    i9 = 3;
                } else if (strE.equals("3GWAP")) {
                    i9 = 4;
                } else if (strE.equals("UNINET")) {
                    i9 = 5;
                } else if (strE.equals("UNIWAP")) {
                    i9 = 6;
                } else if (strE.equals("CMNET")) {
                    i9 = 7;
                } else if (strE.equals("CMWAP")) {
                    i9 = 8;
                } else if (strE.equals("CTNET")) {
                    i9 = 9;
                } else if (strE.equals("CTWAP")) {
                    i9 = 10;
                } else {
                    i9 = strE.equals("WIFI") ? 2 : 0;
                }
            } catch (Exception e3) {
                ne.a.a("NetInfoHelper", e3.toString());
            }
            objValueOf = Integer.valueOf(i9);
        }
        sb2.append(objValueOf);
        sb2.append("/");
        if (d.c) {
            str = "";
        } else {
            try {
                str = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str)) {
                    str = "0";
                } else {
                    String str3 = Build.BRAND;
                    if (str3.toLowerCase().equals(com.platform.account.net.utils.b.c("gxxg"))) {
                        str = str3;
                    } else if (str.equalsIgnoreCase("unknown")) {
                        str = "0";
                    }
                }
            } catch (Exception e10) {
                ne.a.a("UCDeviceInfoUtil", e10.toString());
            }
        }
        sb2.append(str);
        sb2.append("/");
        sb2.append(com.platform.account.net.utils.b.i());
        sb2.append("/");
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (TextUtils.isEmpty(telephonyManager.getNetworkOperatorName())) {
                strEncode = "";
            } else {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (TextUtils.isEmpty(networkOperatorName)) {
                    strEncode = "";
                } else {
                    if (networkOperatorName.length() > 15) {
                        networkOperatorName = networkOperatorName.substring(0, 15);
                    }
                    try {
                        strEncode = URLEncoder.encode(networkOperatorName, "UTF-8");
                    } catch (Exception e11) {
                        ne.a.a("UCDeviceInfoUtil", e11.toString());
                        strEncode = "";
                        sb2.append(strEncode);
                        sb2.append("/");
                        int i10 = com.platform.account.net.utils.a.f8410a;
                        sb2.append(com.platform.account.net.utils.a.a(context, context.getPackageName()));
                        sb2.append("/");
                        map.put("Ext-System", sb2.toString());
                        StringBuilder sb3 = new StringBuilder("///");
                        sb3.append(d.c ? "0" : "1");
                        sb3.append("/");
                        sb3.append(com.platform.account.net.utils.b.d());
                        map.put("Ext-Mobile", sb3.toString());
                        map.put("accept-language", com.platform.account.net.utils.b.f());
                        map.put("X-From-HT", "true");
                        map.put("X-Client-package", context.getPackageName());
                        map.put("X-Client-Country", com.platform.account.net.utils.b.d());
                        map.put("X-Client-Locale", Locale.getDefault().toString());
                        map.put("X-Client-Timezone", Calendar.getInstance().getTimeZone().getID());
                        map.put("X-Client-HTOSVersion", String.valueOf(d.d));
                        if (d.f8417f) {
                            strC = com.platform.account.net.utils.b.c("Zmidem");
                        } else if (d.f8418g) {
                            strC = com.platform.account.net.utils.b.c("gfmxd}{");
                        } else {
                            strC = com.platform.account.net.utils.b.c("GXXG");
                        }
                        map.put("X-BusinessSystem", strC);
                        map.put("X-Security", w.q(context, aVar));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("uid", String.valueOf(Process.myUid() / 100000));
                        jSONObject.putOpt("usn", aVar.getSerialNumberForUser());
                        jSONObject.putOpt("utype", com.platform.account.net.utils.b.m(context));
                        String str4 = e.f8420a;
                        jSONObject.put("rpname", d.b(com.platform.account.net.utils.b.c("zg&xzgl}k|&fiem"), ""));
                        jSONObject.put("rotaver", d.b(com.platform.account.net.utils.b.c("zg&j}adl&~mz{agf&g|i"), ""));
                        strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(StandardCharsets.UTF_8), 2);
                        map.put("X-System", strEncodeToString);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("wd", com.platform.account.net.utils.b.k(context));
                        jSONObject2.put("ht", com.platform.account.net.utils.b.j(context));
                        jSONObject2.put("devicetype", d.d(context));
                        string = jSONObject2.toString();
                        if (!TextUtils.isEmpty(string)) {
                            str2 = new String(Base64.encode(string.getBytes(), 0), StandardCharsets.UTF_8);
                        }
                        map.put("X-Device", str2);
                        return map;
                    }
                }
            }
        } catch (Exception e12) {
            ne.a.a("UCDeviceInfoUtil", e12.toString());
            strEncode = "";
        }
        sb2.append(strEncode);
        sb2.append("/");
        int i11 = com.platform.account.net.utils.a.f8410a;
        sb2.append(com.platform.account.net.utils.a.a(context, context.getPackageName()));
        sb2.append("/");
        map.put("Ext-System", sb2.toString());
        StringBuilder sb4 = new StringBuilder("///");
        sb4.append(d.c ? "0" : "1");
        sb4.append("/");
        sb4.append(com.platform.account.net.utils.b.d());
        map.put("Ext-Mobile", sb4.toString());
        map.put("accept-language", com.platform.account.net.utils.b.f());
        map.put("X-From-HT", "true");
        map.put("X-Client-package", context.getPackageName());
        map.put("X-Client-Country", com.platform.account.net.utils.b.d());
        map.put("X-Client-Locale", Locale.getDefault().toString());
        map.put("X-Client-Timezone", Calendar.getInstance().getTimeZone().getID());
        map.put("X-Client-HTOSVersion", String.valueOf(d.d));
        if (d.f8417f) {
            strC = com.platform.account.net.utils.b.c("Zmidem");
        } else if (d.f8418g) {
            strC = com.platform.account.net.utils.b.c("gfmxd}{");
        } else {
            strC = com.platform.account.net.utils.b.c("GXXG");
        }
        map.put("X-BusinessSystem", strC);
        map.put("X-Security", w.q(context, aVar));
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("uid", String.valueOf(Process.myUid() / 100000));
            jSONObject3.putOpt("usn", aVar.getSerialNumberForUser());
            jSONObject3.putOpt("utype", com.platform.account.net.utils.b.m(context));
            String str5 = e.f8420a;
            jSONObject3.put("rpname", d.b(com.platform.account.net.utils.b.c("zg&xzgl}k|&fiem"), ""));
            jSONObject3.put("rotaver", d.b(com.platform.account.net.utils.b.c("zg&j}adl&~mz{agf&g|i"), ""));
            strEncodeToString = Base64.encodeToString(jSONObject3.toString().getBytes(StandardCharsets.UTF_8), 2);
        } catch (JSONException e13) {
            ne.a.a("UCHeaderHelperV1", e13.toString());
            strEncodeToString = null;
        }
        map.put("X-System", strEncodeToString);
        try {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("wd", com.platform.account.net.utils.b.k(context));
            jSONObject4.put("ht", com.platform.account.net.utils.b.j(context));
            jSONObject4.put("devicetype", d.d(context));
            string = jSONObject4.toString();
            try {
                if (!TextUtils.isEmpty(string)) {
                    str2 = new String(Base64.encode(string.getBytes(), 0), StandardCharsets.UTF_8);
                }
            } catch (Exception e14) {
                ne.a.a("Base64Helper", e14.toString());
            }
            map.put("X-Device", str2);
        } catch (JSONException unused) {
        }
        return map;
    }

    public static synchronized HashMap b(Context context, me.a aVar) {
        HashMap map;
        if (aVar == null) {
            try {
                aVar = new te.a(25);
            } catch (Throwable th) {
                throw th;
            }
        }
        map = new HashMap();
        map.putAll(a(context, aVar));
        map.put("X-Client-Device", aVar.userDeviceID());
        map.put("X-Client-Registerid", aVar.pushId());
        map.put("Ext-Instant-Version", String.valueOf(aVar.instantVerson()));
        map.put("Ext-App", aVar.extApp());
        return map;
    }
}
