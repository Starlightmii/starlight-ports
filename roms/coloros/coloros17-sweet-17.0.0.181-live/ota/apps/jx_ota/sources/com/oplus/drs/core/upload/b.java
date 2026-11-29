package com.oplus.drs.core.upload;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.drs.core.db.service.i;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import v8.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f7547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.gson.b f7548b;
    public final /* synthetic */ int c;

    public b(i iVar, com.google.gson.b bVar, int i9) {
        this.c = i9;
        this.f7547a = iVar;
        this.f7548b = bVar;
    }

    public static void a(JSONObject jSONObject) {
        Context context;
        String strF;
        try {
            String strOptString = jSONObject.optString("duid", "");
            String strOptString2 = jSONObject.optString(Fields.OUID_FIELD, "");
            boolean z10 = true;
            boolean z11 = TextUtils.isEmpty(strOptString) || strOptString.length() < 10;
            if (!TextUtils.isEmpty(strOptString2) && strOptString2.length() >= 10) {
                z10 = false;
            }
            if ((z11 || z10) && (context = q8.a.f12648b) != null) {
                if (z11) {
                    String strJ = j8.b.j();
                    if (strJ == null || strJ.length() < 10) {
                        strJ = j.e(context);
                    }
                    if (strJ != null && strJ.length() >= 10) {
                        jSONObject.put("duid", strJ);
                        v8.d.j("DRS-Upload", "backfillDeviceIds: duid filled from cache");
                    }
                }
                if (z10 && (strF = j.f(context)) != null && strF.length() >= 10) {
                    jSONObject.put(Fields.OUID_FIELD, strF);
                    v8.d.j("DRS-Upload", "backfillDeviceIds: ouid filled from cache");
                }
                String str = "backfillDeviceIds: appId=" + jSONObject.optString(ClientDataEntity.COL_APP_ID, "") + ", duid=" + jSONObject.optString("duid", "") + ", ouid=" + jSONObject.optString(Fields.OUID_FIELD, "") + ", duidFilled=" + z11 + ", ouidFilled=" + z10;
                if (v8.d.c()) {
                    v8.d.d(3, "DRS-Upload", str, null);
                }
            }
        } catch (Throwable th) {
            v8.d.d(5, "DRS-Upload", "backfillDeviceIds error", th);
        }
    }

    public static Map c(String str) {
        if (str == null || str.isEmpty()) {
            return Collections.emptyMap();
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("custom_head");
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
        } catch (JSONException e3) {
            v8.d.k("DRS-Upload", "Failed to extract custom_head from header json, err=" + e3);
            return Collections.emptyMap();
        }
    }

    public static String d(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty("custom_client_id")) {
            try {
                String strOptString = new JSONObject(str).optString("custom_client_id", null);
                if (TextUtils.isEmpty(strOptString)) {
                    return null;
                }
                return strOptString;
            } catch (JSONException e3) {
                v8.d.k("DRS-Upload", "Failed to parse header json for key=custom_client_id, err=" + e3);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x011d  */
    public final je.b b(String str, h9.c cVar, String str2) {
        String strD;
        int i9;
        byte[] bArr = cVar.f9580g;
        if (bArr == null || bArr.length <= 16) {
            throw new CorruptedRecordException("Invalid encrypted body for recordId: " + cVar.f9576a);
        }
        try {
            String str3 = new String(j9.a.a(str2, bArr), StandardCharsets.UTF_8);
            try {
                JSONObject jSONObject = new JSONObject(str3);
                Integer numValueOf = (!"149700".equals(cVar.f9582i) && cVar.f9577b == 0 && cVar.f9591r == 0 && ((i9 = cVar.f9595v) == 1 || i9 == 2)) ? null : Integer.valueOf((int) cVar.f9577b);
                long jOptLong = jSONObject.optLong(ClientDataEntity.COL_EVENT_TIME, cVar.f9590q);
                int iOptInt = jSONObject.optInt("event_time_type", 0);
                String strOptString = (!jSONObject.has("sequence_id") || jSONObject.isNull("sequence_id")) ? cVar.f9581h : jSONObject.optString("sequence_id");
                String strOptString2 = jSONObject.optString("session_id", null);
                HashMap map = new HashMap();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event_info");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object objOpt = jSONObjectOptJSONObject.opt(next);
                        if (objOpt != null) {
                            if (!JSONObject.NULL.equals(objOpt)) {
                                map.put(next, objOpt);
                            }
                        }
                    }
                }
                String strOptString3 = jSONObject.optString("event_group", null);
                if (strOptString3 != null) {
                    map.put("event_group", strOptString3);
                }
                String strOptString4 = jSONObject.optString("event_id", null);
                if (strOptString4 != null) {
                    map.put("event_id", strOptString4);
                }
                String strOptString5 = jSONObject.optString("event_access", null);
                if (strOptString5 != null) {
                    map.put("event_access", strOptString5);
                }
                Map mapC = c(cVar.f9578e);
                i iVar = this.f7547a;
                if (mapC == null || mapC.isEmpty()) {
                    long j2 = cVar.c;
                    if (j2 <= 0 || iVar == null || (mapC = c((String) i.h(new com.oplus.drs.core.db.service.g(iVar, j2)))) == null || mapC.isEmpty()) {
                        mapC = Collections.emptyMap();
                    }
                }
                HashMap map2 = (mapC == null || mapC.isEmpty()) ? new HashMap() : new HashMap(mapC);
                if (TextUtils.isEmpty("custom_client_id")) {
                    strD = null;
                } else {
                    strD = d(cVar.f9578e);
                    if (TextUtils.isEmpty(strD)) {
                        long j3 = cVar.c;
                        if (j3 <= 0 || iVar == null) {
                            strD = null;
                        } else {
                            strD = d((String) i.h(new com.oplus.drs.core.db.service.g(iVar, j3)));
                            if (TextUtils.isEmpty(strD)) {
                                strD = null;
                            }
                        }
                    }
                }
                if (TextUtils.isEmpty(strD)) {
                    strD = null;
                }
                return new je.b(strD, map2, new je.a(strOptString, iOptInt, jOptLong, strOptString2, map, numValueOf, numValueOf == null ? cVar.f9584k : null, numValueOf == null ? cVar.f9585l : null));
            } catch (JSONException e3) {
                if (v8.d.f13390f) {
                    StringBuilder sb2 = new StringBuilder("Failed to parse bodyJson for recordId: ");
                    sb2.append(cVar.f9576a);
                    sb2.append(", appId=");
                    sb2.append(str);
                    v8.d.d(5, "DRS-Upload", androidx.view.e.p(sb2, ", rawBody=", str3), e3);
                } else {
                    v8.d.d(5, "DRS-Upload", "Failed to parse bodyJson for recordId: " + cVar.f9576a + ", appId=" + str + ", bodySize=" + str3.length(), e3);
                }
                throw new CorruptedRecordException("Invalid body json for recordId: " + cVar.f9576a, e3);
            }
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new CorruptedRecordException("Failed to decrypt recordId: " + cVar.f9576a, e11);
        }
    }
}
