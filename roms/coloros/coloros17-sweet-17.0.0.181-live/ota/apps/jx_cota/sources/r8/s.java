package r8;

import android.text.TextUtils;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayMap f8632a = new ArrayMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayMap f8633b = new ArrayMap();

    public static r a() {
        ArrayMap arrayMap = f8633b;
        synchronized (arrayMap) {
            try {
                r rVar = (r) arrayMap.get(0);
                if (rVar != null) {
                    return rVar;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static r b() {
        ArrayMap arrayMap = f8633b;
        synchronized (arrayMap) {
            try {
                r rVar = (r) arrayMap.get(1);
                if (rVar != null) {
                    return rVar;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static r c(int i7) {
        ArrayMap arrayMap = f8633b;
        synchronized (arrayMap) {
            try {
                if (arrayMap.get(Integer.valueOf(i7)) == null) {
                    return null;
                }
                return (r) arrayMap.get(Integer.valueOf(i7));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ArrayList d() {
        ArrayList arrayListC;
        synchronized (f8632a) {
            try {
                arrayListC = h0.c();
                int size = arrayListC.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayListC.get(i7);
                    i7++;
                    v vVar = (v) obj;
                    r rVar = new r(vVar.f8648a);
                    rVar.I = vVar;
                    f8632a.put(Integer.valueOf(vVar.f8648a), rVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayListC;
    }

    public static r e(int i7) {
        ArrayMap arrayMap = f8632a;
        synchronized (arrayMap) {
            try {
                if (arrayMap.get(Integer.valueOf(i7)) == null) {
                    r rVar = new r(i7);
                    ArrayList arrayListC = h0.c();
                    int size = arrayListC.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayListC.get(i10);
                        i10++;
                        v vVar = (v) obj;
                        if (vVar.f8648a == i7) {
                            rVar.I = vVar;
                            break;
                        }
                    }
                    f8632a.put(Integer.valueOf(i7), rVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (r) f8632a.get(Integer.valueOf(i7));
    }

    public static r f() {
        ArrayMap arrayMap = f8633b;
        synchronized (arrayMap) {
            try {
                r rVar = (r) arrayMap.get(2);
                if (rVar != null) {
                    return rVar;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static r g(JSONObject jSONObject) {
        r rVar;
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        synchronized (f8633b) {
            try {
                rVar = new r();
                jSONObject.optString("cardNum");
                rVar.f8608a = jSONObject.optString("downUrl");
                rVar.f8610c = jSONObject.optString("allMd5");
                rVar.d = jSONObject.optString("patchMd5");
                rVar.f8611e = jSONObject.optString("patchSize");
                rVar.f8612f = jSONObject.optString("newCotaVersion");
                rVar.f8613g = jSONObject.optString("cotaVersionType");
                rVar.f8614h = jSONObject.optString("operator");
                rVar.f8615i = jSONObject.optInt("oneClickRevert");
                rVar.j = jSONObject.optString("upgradeString");
                rVar.f8616k = jSONObject.optLong("requestTime");
                rVar.f8617l = jSONObject.optInt("forceUpgrade");
                rVar.f8618m = jSONObject.optInt("forceReboot");
                rVar.f8619n = jSONObject.optString("resOrderName");
                rVar.f8620o = jSONObject.optString("userNickName");
                rVar.f8621p = jSONObject.optInt("isEnterprise", 0);
                rVar.f8622q = jSONObject.optLong("randomOffset");
                rVar.f8623r = jSONObject.optString("cotaPackageName");
                rVar.f8624s = jSONObject.optString("cotaVersionName");
                rVar.f8625t = jSONObject.optInt("clickTime", 3);
                rVar.f8626u = jSONObject.optInt("checkCycle", 24);
                jSONObject.optLong("randomOffset");
                int i7 = 8;
                int iOptInt = jSONObject.optInt("popupCycle", 8);
                if (iOptInt > 0) {
                    i7 = iOptInt;
                }
                rVar.f8627v = i7;
                rVar.f8630y = jSONObject.optBoolean("forceDownload", false);
                rVar.f8631z = jSONObject.optBoolean("freeDownload", false);
                rVar.f8628w = jSONObject.optBoolean("refuseDownload", true);
                rVar.f8629x = jSONObject.optInt("clickTime", 3);
                rVar.A = jSONObject.optInt("silentDownload", 0) == 1;
                rVar.B = jSONObject.optInt("waitingForWifi", 0);
                rVar.C = jSONObject.optLong("randomOffset", a.X(-43200, 43200));
                String strOptString = jSONObject.optString("channel");
                rVar.D = strOptString;
                if (!"".equals(strOptString)) {
                    String strReplaceAll = rVar.D.replaceAll("\\{", "").replaceAll("\\}", "");
                    if (strReplaceAll.contains(",")) {
                        String[] strArrSplit = strReplaceAll.split(",");
                        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                            if (strArrSplit[i10].contains(":")) {
                                String[] strArrSplit2 = strArrSplit[i10].split(":");
                                rVar.E.put(strArrSplit2[0].replaceAll("\\\"", ""), strArrSplit2[1].replaceAll("\\\"", ""));
                            }
                        }
                    }
                }
                boolean zOptBoolean = jSONObject.optBoolean("preConfigClientId");
                rVar.F = zOptBoolean;
                if (zOptBoolean && (jSONArrayOptJSONArray = jSONObject.optJSONArray("clientIdInfo")) != null) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        rVar.G.add(jSONArrayOptJSONArray.getString(i11));
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pipelineKeys");
                if (jSONArrayOptJSONArray2 != null) {
                    int length = jSONArrayOptJSONArray2.length();
                    for (int i12 = 0; i12 < length; i12++) {
                        rVar.H.add(jSONArrayOptJSONArray2.getString(i12));
                    }
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("freeSimcard");
                if (jSONArrayOptJSONArray3 != null) {
                    for (int i13 = 0; i13 < jSONArrayOptJSONArray3.length(); i13++) {
                        z zVar = new z();
                        zVar.f8693a = "";
                        zVar.f8694b = "";
                        zVar.f8695c = "";
                        zVar.d = "";
                        zVar.f8696e = "";
                        zVar.f8697f = "";
                        zVar.f8698g = false;
                        JSONObject jSONObject3 = jSONArrayOptJSONArray3.getJSONObject(i13);
                        zVar.f8693a = jSONObject3.optString("mcc");
                        zVar.f8694b = jSONObject3.optString("mnc");
                        zVar.f8695c = jSONObject3.optString("spn");
                        zVar.f8696e = jSONObject3.optString("gid1");
                        zVar.f8697f = jSONObject3.optString("gid2");
                        zVar.d = jSONObject3.optString("imsi");
                        zVar.f8698g = jSONObject3.optBoolean("invert");
                        rVar.J.add(zVar);
                    }
                }
                if (jSONObject.has("domainType")) {
                    int iOptInt2 = jSONObject.optInt("domainType", 0);
                    v vVar = new v(iOptInt2);
                    rVar.I = vVar;
                    vVar.f8651e = jSONObject.optString("componentType");
                    rVar.I.f8652f = jSONObject.optString("newCotaVersion");
                    rVar.I.f8653g = jSONObject.optString("cotaVersionName");
                    rVar.I.f8654h = jSONObject.optString("respCotaType");
                    rVar.I.f8655i = jSONObject.optString("androidVersion");
                    rVar.I.j = jSONObject.optString("osVersion");
                    rVar.I.f8656k = jSONObject.optBoolean("rebootLoad");
                    if (jSONObject.has("channelInfo")) {
                        try {
                            jSONObject2 = jSONObject.getJSONObject("channelInfo");
                        } catch (JSONException unused) {
                            g0.a("CotaInfoUtil", "array channel info is null.");
                            jSONObject2 = null;
                        }
                        if (jSONObject2 != null) {
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                rVar.I.d.put(next, jSONObject2.optString(next));
                            }
                        }
                    }
                    if (jSONObject.has("moduleList")) {
                        try {
                            f8.e eVar = new f8.e(jSONObject.getJSONArray("moduleList"), iOptInt2);
                            z7.e eVarK = z7.e.k();
                            synchronized (eVarK.j) {
                                eVarK.j.put(iOptInt2, eVar);
                            }
                            rVar.I.f8657l.addAll(eVar.f5749a);
                        } catch (JSONException e10) {
                            g0.b("CotaInfoUtil", "parse moduleList error:" + e10);
                        }
                    } else {
                        f8.d dVar = new f8.d();
                        dVar.d = "component";
                        String strOptString2 = jSONObject.optString("componentType");
                        ka.i.e(strOptString2, "<set-?>");
                        dVar.f5735e = strOptString2;
                        String str = rVar.I.f8652f;
                        ka.i.e(str, "<set-?>");
                        dVar.f5737g = str;
                        String str2 = rVar.I.f8653g;
                        ka.i.e(str2, "<set-?>");
                        dVar.f5738h = str2;
                        String strOptString3 = jSONObject.optString("downUrl");
                        ka.i.e(strOptString3, "<set-?>");
                        dVar.f5739i = strOptString3;
                        if ("null".equals(jSONObject.optString("patchSize")) || TextUtils.isEmpty(jSONObject.optString("patchSize"))) {
                            dVar.f5741l = 0L;
                        } else {
                            dVar.f5741l = Long.parseLong(jSONObject.optString("patchSize"));
                        }
                        String strOptString4 = jSONObject.optString("allMd5");
                        ka.i.e(strOptString4, "<set-?>");
                        dVar.f5744o = strOptString4;
                        String strOptString5 = jSONObject.optString("patchMd5");
                        ka.i.e(strOptString5, "<set-?>");
                        dVar.f5743n = strOptString5;
                        rVar.I.f8657l.add(dVar);
                    }
                    Long lValueOf = 0L;
                    ArrayList arrayList = rVar.I.f8657l;
                    int size = arrayList.size();
                    int i14 = 0;
                    while (i14 < size) {
                        Object obj = arrayList.get(i14);
                        i14++;
                        lValueOf = Long.valueOf(lValueOf.longValue() + ((f8.d) obj).f5741l);
                    }
                    if (lValueOf.longValue() > 0) {
                        rVar.f8611e = Long.toString(lValueOf.longValue());
                    }
                    if (rVar.I.f8657l.size() == 1) {
                        f8.d dVar2 = (f8.d) rVar.I.f8657l.get(0);
                        if (TextUtils.isEmpty(rVar.f8608a)) {
                            rVar.f8608a = dVar2.f5739i;
                        }
                        if (TextUtils.isEmpty(rVar.f8610c)) {
                            rVar.f8610c = dVar2.f5744o;
                        }
                        if (TextUtils.isEmpty(rVar.d)) {
                            rVar.d = dVar2.f5743n;
                        }
                        if (TextUtils.isEmpty(rVar.f8612f)) {
                            rVar.f8612f = dVar2.f5737g;
                        }
                        rVar.f8609b = dVar2.j;
                    }
                    g0.a("CotaInfoUtil", "parseCotaInfo domian info " + rVar.I);
                    f8633b.put(Integer.valueOf(iOptInt2), rVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }
}
