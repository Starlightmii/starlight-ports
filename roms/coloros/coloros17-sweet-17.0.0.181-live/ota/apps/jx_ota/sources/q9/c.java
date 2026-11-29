package q9;

import android.text.TextUtils;
import com.oppo.obus.common.report.core.entity.v32.Message;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONObject;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a8.b f12655a = new a8.b(16);

    public static List a(ArrayList arrayList, String str, long j2) {
        int i9;
        a aVarB;
        if (arrayList.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            String str2 = bVar.d;
            List arrayList3 = (List) linkedHashMap.get(str2);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(str2, arrayList3);
            }
            arrayList3.add(bVar);
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            List<b> list = (List) ((Map.Entry) it2.next()).getValue();
            if (!list.isEmpty()) {
                boolean z10 = ((b) list.get(0)).f12653e != null && ((b) list.get(0)).f12653e.f9603i == 0;
                JSONObject jSONObject = ((b) list.get(0)).f12652b;
                String strF = f("$client_id", jSONObject);
                int iOptInt = jSONObject.optInt("$client_type", 0);
                f("$custom_client_id", jSONObject);
                String strF2 = f("$ouid", jSONObject);
                String strF3 = f("$duid", jSONObject);
                String strF4 = f("$brand", jSONObject);
                String strF5 = f("$model", jSONObject);
                int iOptInt2 = jSONObject.optInt("$platform", 0);
                String strF6 = f("$os_version", jSONObject);
                String strF7 = f("$rom_version", jSONObject);
                String strF8 = f("$android_version", jSONObject);
                String strF9 = f("$sdk_package_name", jSONObject);
                int iOptInt3 = jSONObject.optInt("$sdk_version", 0);
                String strF10 = f("$channel", jSONObject);
                int iOptInt4 = jSONObject.optInt("$carrier", 0);
                String strF11 = f("$region", jSONObject);
                String strF12 = f("$region_mark", jSONObject);
                String strF13 = f("$multi_user_id", jSONObject);
                String strF14 = f("$app_id", jSONObject);
                String strF15 = f("$app_uuid", jSONObject);
                String strF16 = f("$app_package", jSONObject);
                String strF17 = f("$app_version", jSONObject);
                String strF18 = f("$user_id", jSONObject);
                String strF19 = f("$cloud_config_product_version", jSONObject);
                String strF20 = f("$region_code", jSONObject);
                try {
                    String strF21 = f("$app_version_code", jSONObject);
                    i9 = !TextUtils.isEmpty(strF21) ? Integer.parseInt(strF21) : 0;
                } catch (Exception unused) {
                    i9 = 0;
                }
                boolean z11 = z10;
                je.c cVar = new je.c(String.valueOf(iOptInt), strF, strF2, strF3, strF18, strF4, strF5, String.valueOf(iOptInt2), strF6, strF7, strF8, strF9, String.valueOf(iOptInt3), strF10, String.valueOf(iOptInt4), str, f("$event_access", jSONObject), strF11, strF20, strF12, strF13, strF14, strF15, strF16, strF17, Long.valueOf(i9), Integer.valueOf(jSONObject.optInt("$track_type", 0)), strF19, j2);
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                int i10 = 0;
                for (b bVar2 : list) {
                    if ((arrayList5.size() >= 100 || bVar2.f12654f + i10 + 1000 > 921600) && !arrayList5.isEmpty()) {
                        a aVarB2 = b(arrayList5, arrayList6, cVar, z11);
                        if (aVarB2 != null) {
                            arrayList4.add(aVarB2);
                        }
                        arrayList5 = new ArrayList();
                        arrayList6 = new ArrayList();
                        i10 = 0;
                    }
                    arrayList5.add(bVar2);
                    arrayList6.add(Long.valueOf(bVar2.f12651a));
                    i10 += bVar2.f12654f;
                }
                if (!arrayList5.isEmpty() && (aVarB = b(arrayList5, arrayList6, cVar, z11)) != null) {
                    arrayList4.add(aVarB);
                }
                arrayList2.addAll(arrayList4);
            }
        }
        return arrayList2;
    }

    public static a b(ArrayList arrayList, ArrayList arrayList2, je.c cVar, boolean z10) {
        if (arrayList.isEmpty()) {
            return null;
        }
        String str = "$event_id";
        String str2 = "$event_group";
        if (z10) {
            ArrayList arrayList3 = new ArrayList();
            for (Iterator it = arrayList.iterator(); it.hasNext(); it = it) {
                b bVar = (b) it.next();
                JSONObject jSONObject = bVar.f12652b;
                Map mapD = d(jSONObject);
                String strF = f("$custom_client_id", jSONObject);
                int i9 = (int) bVar.f12653e.f9598b;
                JSONObject jSONObject2 = bVar.c;
                HashMap mapE = e(jSONObject2);
                mapE.remove(str2);
                mapE.remove(str);
                mapE.remove("$app_id");
                long jOptLong = jSONObject2.optLong("$event_time", 0L);
                arrayList3.add(new je.b(strF, mapD, new je.a(f("$sequence_id", jSONObject2), jSONObject2.optInt("$event_time_type", 1), jOptLong, f("$session_id", jSONObject2), mapE, Integer.valueOf(i9), null, null)));
                str = str;
                str2 = str2;
            }
            if (arrayList3.isEmpty()) {
                return null;
            }
            Message message = new Message();
            message.setCommonHead(cVar);
            message.setDatas(arrayList3);
            return new a(null, message, new ArrayList(arrayList2));
        }
        String str3 = "$event_id";
        String str4 = "$event_group";
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            b bVar2 = (b) it2.next();
            JSONObject jSONObject3 = bVar2.f12652b;
            Map mapD2 = d(jSONObject3);
            String strF2 = f("$custom_client_id", jSONObject3);
            JSONObject jSONObject4 = bVar2.c;
            HashMap mapE2 = e(jSONObject4);
            String str5 = str4;
            String strF3 = f(str5, jSONObject4);
            String str6 = str3;
            String strF4 = f(str6, jSONObject4);
            long jOptLong2 = jSONObject4.optLong("$event_time", 0L);
            arrayList4.add(new je.b(strF2, mapD2, new je.a(f("$sequence_id", jSONObject4), jSONObject4.optInt("$event_time_type", 1), jOptLong2, f("$session_id", jSONObject4), mapE2, null, strF3, strF4)));
            str4 = str5;
            str3 = str6;
        }
        if (arrayList4.isEmpty()) {
            return null;
        }
        Message message2 = new Message();
        message2.setCommonHead(cVar);
        message2.setDatas(arrayList4);
        return new a(message2, null, new ArrayList(arrayList2));
    }

    public static String c(JSONObject jSONObject) {
        byte[] bArrDigest;
        TreeSet treeSet = new TreeSet();
        treeSet.add("$access");
        treeSet.add("$post_time");
        String strG = g(jSONObject, treeSet);
        if (TextUtils.isEmpty(strG)) {
            return "";
        }
        byte[] bytes = strG.getBytes(StandardCharsets.UTF_8);
        MessageDigest messageDigest = (MessageDigest) f12655a.get();
        if (messageDigest == null || bytes == null) {
            bArrDigest = new byte[0];
        } else {
            messageDigest.reset();
            bArrDigest = messageDigest.digest(bytes);
        }
        if (bArrDigest == null || bArrDigest.length == 0) {
            return "";
        }
        char[] charArray = "0123456789abcdef".toCharArray();
        char[] cArr = new char[bArrDigest.length * 2];
        int i9 = 0;
        for (byte b4 : bArrDigest) {
            int i10 = i9 + 1;
            cArr[i9] = charArray[(b4 & 255) >>> 4];
            i9 += 2;
            cArr[i10] = charArray[b4 & 15];
        }
        return new String(cArr);
    }

    public static Map d(JSONObject jSONObject) {
        if (!jSONObject.has("$custom_head")) {
            return Collections.emptyMap();
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("$custom_head");
            if (jSONObjectOptJSONObject == null) {
                return Collections.emptyMap();
            }
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject.get(next));
            }
            return map;
        } catch (Exception e3) {
            d.d(5, "LegacyUploadJsonAdapter", "extractCustomHead error", e3);
            return Collections.emptyMap();
        }
    }

    public static HashMap e(JSONObject jSONObject) {
        if (!jSONObject.has("$event_info")) {
            return new HashMap();
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("$event_info");
            if (jSONObjectOptJSONObject == null) {
                return new HashMap();
            }
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, String.valueOf(jSONObjectOptJSONObject.get(next)));
            }
            return map;
        } catch (Exception e3) {
            d.d(5, "LegacyUploadJsonAdapter", "extractEventInfo error", e3);
            return new HashMap();
        }
    }

    public static String f(String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(str, null);
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        return strOptString;
    }

    public static String g(JSONObject jSONObject, TreeSet treeSet) {
        if (jSONObject == null) {
            return "";
        }
        TreeSet<String> treeSet2 = new TreeSet();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (treeSet == null || !treeSet.contains(next)) {
                treeSet2.add(next);
            }
        }
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append('{');
        boolean z10 = true;
        for (String str : treeSet2) {
            Object objOpt = jSONObject.opt(str);
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(str);
            sb2.append(':');
            sb2.append(h(objOpt));
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    public static String h(Object obj) {
        if (obj == null || obj == JSONObject.NULL) {
            return "null";
        }
        if (obj instanceof JSONObject) {
            return g((JSONObject) obj, null);
        }
        if (!(obj instanceof JSONArray)) {
            return String.valueOf(obj);
        }
        JSONArray jSONArray = (JSONArray) obj;
        StringBuilder sb2 = new StringBuilder("[");
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            if (i9 > 0) {
                sb2.append(',');
            }
            sb2.append(h(jSONArray.opt(i9)));
        }
        sb2.append(']');
        return sb2.toString();
    }
}
