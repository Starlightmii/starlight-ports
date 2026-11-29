package defpackage;

import android.app.OplusActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.oplusos.romupdate.service.UpdateService;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class eg {
    public static void a(Context context) {
        if (context == null) {
            return;
        }
        OplusActivityManager oplusActivityManager = new OplusActivityManager();
        ArrayList arrayList = new ArrayList();
        arrayList.add(context.getPackageName());
        try {
            oplusActivityManager.addBackgroundRestrictedInfo(context.getPackageName(), arrayList);
        } catch (Exception unused) {
            nb.b("Utils", "addBackgroundRestrictedInfo failed!!");
        }
    }

    public static String b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                int i = b & 255;
                if ((i >> 4) == 0) {
                    sb.append("0");
                    sb.append(Integer.toHexString(i));
                } else {
                    sb.append(Integer.toHexString(i));
                }
            }
            return sb.toString();
        } catch (Exception e) {
            nb.b("Utils", "md5 digest error when calc buf md5" + e.getMessage());
            return null;
        }
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            nb.a("Utils", "otaVersion is empty ,return null");
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String upperCase = Integer.toHexString(b & 255).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    sb.append("0");
                }
                sb.append(upperCase);
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static boolean d(Context context) {
        Exception exc;
        int i;
        try {
            Cursor cursorQuery = context.getContentResolver().query(j5.a, new String[]{"filterName"}, null, null, null);
            i = 0;
            while (cursorQuery != null) {
                try {
                    try {
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        i++;
                    } catch (Throwable th) {
                        try {
                            cursorQuery.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (Exception e) {
                    exc = e;
                    nb.a("Utils", "query db error when check to see if it's empty or not:" + exc);
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            exc = e2;
            i = 0;
        }
        nb.a("Utils", "db cursorcount:" + i);
        return i == 0;
    }

    public static boolean e(Context context) {
        NetworkInfo[] allNetworkInfo;
        if (context == null) {
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null && (allNetworkInfo = connectivityManager.getAllNetworkInfo()) != null) {
            for (NetworkInfo networkInfo : allNetworkInfo) {
                if (networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    return true;
                }
            }
        }
        nb.a("Utils", "no network");
        return false;
    }

    public static void f(String str) {
        try {
            String[] strArrSplit = str.split("\\}");
            for (int i = 0; i < strArrSplit.length; i++) {
                if (strArrSplit[i].contains("\"imei\"")) {
                    int iIndexOf = strArrSplit[i].indexOf("\"imei\"");
                    int iIndexOf2 = strArrSplit[i].indexOf(",", iIndexOf);
                    String str2 = strArrSplit[i];
                    strArrSplit[i] = str2.replace(str2.substring(iIndexOf, iIndexOf2), "");
                }
                if (strArrSplit[i].contains("\"guid\"")) {
                    int iIndexOf3 = strArrSplit[i].indexOf("\"guid\"");
                    int iIndexOf4 = strArrSplit[i].indexOf(",", iIndexOf3);
                    String str3 = strArrSplit[i];
                    strArrSplit[i] = str3.replace(str3.substring(iIndexOf3, iIndexOf4), "");
                }
                if (strArrSplit[i].contains("\"otaVersion\"")) {
                    int iIndexOf5 = strArrSplit[i].indexOf("\"otaVersion\"");
                    int iIndexOf6 = strArrSplit[i].indexOf(",", iIndexOf5);
                    String str4 = strArrSplit[i];
                    strArrSplit[i] = str4.replace(str4.substring(iIndexOf5, iIndexOf6), "");
                }
                if (strArrSplit[i].contains("\"romVersion\"")) {
                    int iIndexOf7 = strArrSplit[i].indexOf("\"romVersion\"");
                    int iIndexOf8 = strArrSplit[i].indexOf(",", iIndexOf7);
                    String str5 = strArrSplit[i];
                    strArrSplit[i] = str5.replace(str5.substring(iIndexOf7, iIndexOf8), "");
                }
                if (strArrSplit[i].contains("\"operator\"")) {
                    int iIndexOf9 = strArrSplit[i].indexOf("\"operator\"");
                    int iIndexOf10 = strArrSplit[i].indexOf(",", iIndexOf9);
                    String str6 = strArrSplit[i];
                    strArrSplit[i] = str6.replace(str6.substring(iIndexOf9, iIndexOf10), "");
                }
                if (strArrSplit[i].contains("\"registrationId\"") && !"1".equals(g8.r())) {
                    int iIndexOf11 = strArrSplit[i].indexOf("\"registrationId\"");
                    int iIndexOf12 = strArrSplit[i].indexOf(",", iIndexOf11);
                    String str7 = strArrSplit[i];
                    strArrSplit[i] = str7.replace(str7.substring(iIndexOf11, iIndexOf12), "");
                }
                if (strArrSplit[i].contains("\"nvCarrier\"")) {
                    int iIndexOf13 = strArrSplit[i].indexOf("\"nvCarrier\"");
                    int iIndexOf14 = strArrSplit[i].indexOf(",", iIndexOf13);
                    String str8 = strArrSplit[i];
                    strArrSplit[i] = str8.replace(str8.substring(iIndexOf13, iIndexOf14), "");
                }
                nb.a("Utils", strArrSplit[i] + "}");
            }
        } catch (Exception e) {
            nb.a("Utils", "logPrint has some error: " + e.getMessage());
        }
    }

    public static void g(UpdateService updateService) {
        String[] strArr = {"filterName"};
        ArrayList<String> arrayList = new ArrayList<>();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = updateService.getContentResolver().query(j5.a, strArr, null, null, null);
                while (cursorQuery != null && cursorQuery.moveToNext()) {
                    arrayList.add(cursorQuery.getString(cursorQuery.getColumnIndex("filterName")));
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e) {
                nb.a("Utils", "query db error in update receiver");
                e.printStackTrace();
                if (cursorQuery != null) {
                }
            }
            if (!arrayList.isEmpty()) {
                Intent intent = new Intent("oplus.intent.action.ROM_UPDATE_CONFIG_SUCCESS");
                intent.putStringArrayListExtra("ROM_UPDATE_CONFIG_LIST", arrayList);
                intent.setFlags(1073741824);
                updateService.sendBroadcast(intent, "oplus.permission.OPLUS_COMPONENT_SAFE");
            }
            nb.c("Utils", "send broadcast success after ota");
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    public static void h(Context context, String str) {
        Intent intent = new Intent("oplus.intent.action.DEEP_SLEEP_ESPECIAL_TRAFFIC_REQ");
        intent.setPackage("com.oplus.battery");
        intent.putExtra("req", "stop");
        intent.putExtra("pkg", context.getPackageName());
        intent.putExtra("job", str);
        context.sendBroadcast(intent, "oplus.permission.OPLUS_COMPONENT_SAFE");
    }

    public static void i(Context context, String str) {
        Intent intent = new Intent("oplus.intent.action.DEEP_SLEEP_ESPECIAL_TRAFFIC_REQ");
        intent.setPackage("com.oplus.battery");
        intent.putExtra("req", "start");
        intent.putExtra("pkg", context.getPackageName());
        intent.putExtra("job", str);
        context.sendBroadcast(intent, "oplus.permission.OPLUS_COMPONENT_SAFE");
    }

    public static String j(Object obj) {
        bc bcVar = new bc(1);
        obj.getClass();
        return bcVar.i(obj, obj.getClass());
    }
}
