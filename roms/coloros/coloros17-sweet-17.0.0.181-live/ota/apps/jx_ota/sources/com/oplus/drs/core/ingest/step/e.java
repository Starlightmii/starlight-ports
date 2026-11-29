package com.oplus.drs.core.ingest.step;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.customer.feedback.sdk.model.RequestData;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import hg.k;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import v8.j;
import v8.l;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {
    public static JSONObject d(r9.b bVar) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        OTrackEvent oTrackEvent = bVar.f12792a;
        Map<String, Object> map = oTrackEvent != null ? oTrackEvent.event_info : null;
        if (map == null || !map.containsKey(DcsCompatEventConverter.EVT_LOG_MAP)) {
            JSONObject jSONObject3 = (map == null || map.isEmpty()) ? new JSONObject() : k.E(map);
            v8.d.j("PrepareStep", "buildDcsEventInfo: appId=" + bVar.a() + ", eventGroup=" + bVar.b() + ", source=framework_provider, keys=" + h(jSONObject3.keys()));
            return jSONObject3;
        }
        Object obj = map.get(DcsCompatEventConverter.EVT_LOG_MAP);
        if (obj == null) {
            jSONObject = new JSONObject();
        } else {
            if (obj instanceof JSONObject) {
                jSONObject2 = new JSONObject(obj.toString());
            } else if (obj instanceof Map) {
                jSONObject = k.E((Map) obj);
            } else {
                String strTrim = String.valueOf(obj).trim();
                if (strTrim.isEmpty()) {
                    jSONObject = new JSONObject();
                } else if (strTrim.startsWith("Bundle[")) {
                    v8.d.k("PrepareStep", "buildDcsEventInfo: logMap is Bundle.toString() format, falling back to empty event_info.");
                    jSONObject = new JSONObject();
                } else {
                    try {
                        if (strTrim.startsWith("[")) {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put(DcsCompatEventConverter.EVT_LOG_MAP, new JSONArray(strTrim));
                            jSONObject = jSONObject4;
                        } else if (strTrim.startsWith("{")) {
                            jSONObject2 = new JSONObject(strTrim);
                        } else {
                            v8.d.k("PrepareStep", "buildDcsEventInfo: logMap is not JSON: " + strTrim.substring(0, Math.min(100, strTrim.length())));
                            jSONObject = new JSONObject();
                        }
                    } catch (Exception unused) {
                        v8.d.k("PrepareStep", "buildDcsEventInfo: logMap is not valid JSON: " + strTrim.substring(0, Math.min(100, strTrim.length())));
                        jSONObject = new JSONObject();
                    }
                }
            }
            jSONObject = jSONObject2;
        }
        v8.d.j("PrepareStep", "buildDcsEventInfo: appId=" + bVar.a() + ", eventGroup=" + bVar.b() + ", source=dcs_apk_ipc, parsedKeys=" + h(jSONObject.keys()));
        return jSONObject;
    }

    public static String e() {
        StringBuilder sb2 = new StringBuilder();
        try {
            boolean z10 = v8.k.f13407b.contains(v8.k.a().toUpperCase()) || v8.k.c.contains(v8.k.a().toUpperCase());
            if (z10) {
                String strF = f("ro.build.version.ota");
                if (TextUtils.isEmpty(strF)) {
                    strF = f(HeaderInfoHelper.RO_BUILD_ID);
                }
                if (!TextUtils.isEmpty(strF)) {
                    String strValueOf = String.valueOf(strF.hashCode());
                    sb2.append("ota_version_hash=");
                    sb2.append(strValueOf);
                }
            } else {
                String strF2 = f("ro.build.version.ota");
                if (TextUtils.isEmpty(strF2)) {
                    strF2 = f(HeaderInfoHelper.RO_BUILD_ID);
                }
                if (!TextUtils.isEmpty(strF2)) {
                    sb2.append("ota_version=");
                    sb2.append(strF2);
                }
            }
            if (sb2.length() > 0) {
                sb2.append(Constants.DataMigration.SPLIT_TAG);
            }
            sb2.append("multi_user_id=");
            sb2.append(v8.b.f13383j);
            String strF3 = f("ro.oplus.image.my_carrier.type");
            if (!TextUtils.isEmpty(strF3)) {
                sb2.append(";my_carrier=");
                sb2.append(strF3);
            }
            String strF4 = f("persist.sys.channel.info");
            if (!TextUtils.isEmpty(strF4)) {
                sb2.append(";sys_channel=");
                sb2.append(strF4);
            }
            if (!z10) {
                String strF5 = f("persist.sys.oplus.sota_ver_curr");
                if (!TextUtils.isEmpty(strF5)) {
                    sb2.append(";sota_version=");
                    sb2.append(strF5);
                }
            }
        } catch (Exception e3) {
            v8.d.d(5, "PrepareStep", "generateOsProperties error", e3);
        }
        return sb2.toString();
    }

    public static String f(String str) {
        try {
            return l.b(str);
        } catch (Exception e3) {
            v8.d.d(5, "PrepareStep", "getSystemProperty error: ".concat(str), e3);
            return "";
        }
    }

    public static boolean g(String str) {
        return !TextUtils.isEmpty(str) && str.length() >= 10;
    }

    public static String h(Iterator it) {
        StringBuilder sb2 = new StringBuilder("[");
        boolean z10 = true;
        while (it.hasNext()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append((String) it.next());
            z10 = false;
        }
        sb2.append("]");
        return sb2.toString();
    }

    public static String i(String str) {
        if (str == null || str.length() <= 8) {
            return "***";
        }
        return str.substring(0, 4) + "****" + str.substring(str.length() - 4);
    }

    public static boolean j(String str, String str2) {
        b9.e eVar;
        a9.a aVar;
        List list;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (eVar = x8.b.c) != null && (aVar = (a9.a) eVar.f2629i.get(str)) != null && (list = aVar.f174b) != null && !list.isEmpty()) {
                return new HashSet(list).contains(str2);
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x012f  */
    /* JADX WARN: Code duplicated, block: B:73:0x014b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0152 A[Catch: all -> 0x012c, TryCatch #4 {all -> 0x012c, blocks: (B:49:0x00e7, B:60:0x010e, B:62:0x0114, B:66:0x0130, B:74:0x014c, B:76:0x0152, B:89:0x019e, B:91:0x01d8, B:80:0x016f, B:85:0x0189, B:88:0x0194, B:72:0x0146, B:58:0x0108, B:68:0x0138, B:51:0x00ef, B:54:0x00fa), top: B:151:0x00e7, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:80:0x016f A[Catch: all -> 0x012c, TRY_LEAVE, TryCatch #4 {all -> 0x012c, blocks: (B:49:0x00e7, B:60:0x010e, B:62:0x0114, B:66:0x0130, B:74:0x014c, B:76:0x0152, B:89:0x019e, B:91:0x01d8, B:80:0x016f, B:85:0x0189, B:88:0x0194, B:72:0x0146, B:58:0x0108, B:68:0x0138, B:51:0x00ef, B:54:0x00fa), top: B:151:0x00e7, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0186  */
    /* JADX WARN: Code duplicated, block: B:84:0x0188  */
    /* JADX WARN: Code duplicated, block: B:87:0x0193  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d8 A[Catch: all -> 0x012c, TRY_LEAVE, TryCatch #4 {all -> 0x012c, blocks: (B:49:0x00e7, B:60:0x010e, B:62:0x0114, B:66:0x0130, B:74:0x014c, B:76:0x0152, B:89:0x019e, B:91:0x01d8, B:80:0x016f, B:85:0x0189, B:88:0x0194, B:72:0x0146, B:58:0x0108, B:68:0x0138, B:51:0x00ef, B:54:0x00fa), top: B:151:0x00e7, inners: #1, #2 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0152, please report this as an issue */
    @Override // com.oplus.drs.core.ingest.step.a
    public final g a(n9.a aVar) {
        String strJ;
        boolean z10;
        String strF;
        boolean z11;
        String str;
        String str2;
        int i9;
        JSONObject jSONObject;
        Map<String, Object> map;
        String str3;
        boolean zC = aVar.c();
        HashMap map2 = aVar.d;
        int i10 = 5;
        if (zC) {
            for (h9.c cVar : map2.values()) {
                String str4 = cVar.f9582i;
                if (str4 != null && cVar.f9579f != null) {
                    try {
                        long jD = y8.b.f13659a.d(str4);
                        JSONObject jSONObject2 = new JSONObject(cVar.f9579f);
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("event_info");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        jSONObjectOptJSONObject.put("drs_client_seq_no", jD);
                        jSONObject2.put("event_info", jSONObjectOptJSONObject);
                        cVar.f9579f = jSONObject2.toString();
                    } catch (Exception e3) {
                        v8.d.d(5, "PrepareStep", "applySequenceNumber error", e3);
                    }
                }
                if (cVar.d != null && (str3 = cVar.f9582i) != null) {
                    try {
                        JSONObject jSONObject3 = new JSONObject(cVar.d);
                        jSONObject3.put("valid_callin_pkg", j(str3, jSONObject3.optString("app_package", null)) ? 1 : 0);
                        cVar.d = jSONObject3.toString();
                    } catch (Exception e10) {
                        v8.d.d(5, "PrepareStep", "applyCallingPackageValidation error", e10);
                    }
                }
                String str5 = cVar.f9579f;
                int length = str5 != null ? str5.length() : 0;
                String str6 = cVar.d;
                cVar.x = length + (str6 != null ? str6.length() : 0);
            }
            return g.c;
        }
        for (final r9.b bVar : aVar.f11881b) {
            h9.c cVar2 = (h9.c) map2.get(bVar.d);
            if (cVar2 == null) {
                v8.d.k("PrepareStep", "record not found for " + bVar.d);
            } else {
                OTrackEvent oTrackEvent = bVar.f12792a;
                if (oTrackEvent != null) {
                    try {
                        if (g(oTrackEvent.duid)) {
                            z10 = false;
                            if (g(oTrackEvent.ouid)) {
                                z11 = false;
                            } else {
                                strF = j.f(q8.a.f12648b);
                                if (!g(strF)) {
                                    strF = null;
                                }
                                if (g(strF)) {
                                    oTrackEvent.ouid = strF;
                                    v8.d.j("PrepareStep", "Filled missing OUID from cache: " + i(strF));
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            }
                            if (z10) {
                                StringBuilder sb2 = new StringBuilder("Device IDs filled for appId=");
                                sb2.append(bVar.a());
                                sb2.append(", DUID=");
                                if (z10) {
                                    str = "YES";
                                } else {
                                    str = "NO";
                                }
                                sb2.append(str);
                                sb2.append(", OUID=");
                                sb2.append(z11 ? "YES" : "NO");
                                v8.d.j("PrepareStep", sb2.toString());
                            } else {
                                StringBuilder sb3 = new StringBuilder("Device IDs filled for appId=");
                                sb3.append(bVar.a());
                                sb3.append(", DUID=");
                                if (z10) {
                                    str = "YES";
                                } else {
                                    str = "NO";
                                }
                                sb3.append(str);
                                sb3.append(", OUID=");
                                sb3.append(z11 ? "YES" : "NO");
                                v8.d.j("PrepareStep", sb3.toString());
                            }
                            str2 = "fillMissingDeviceIds: appId=" + bVar.a() + ", duid=" + oTrackEvent.duid + ", ouid=" + oTrackEvent.ouid + ", duidFilled=" + z10 + ", ouidFilled=" + z11;
                            if (v8.d.c()) {
                                v8.d.d(3, "PrepareStep", str2, null);
                            }
                        } else {
                            try {
                                strJ = j8.b.j();
                                if (!g(strJ)) {
                                    strJ = j.e(q8.a.f12648b);
                                    if (!g(strJ)) {
                                        strJ = null;
                                    }
                                }
                            } catch (Throwable th) {
                                v8.d.d(i10, "PrepareStep", "getCachedValidDuid error", th);
                            }
                            if (g(strJ)) {
                                oTrackEvent.duid = strJ;
                                v8.d.j("PrepareStep", "Filled missing DUID from cache: " + i(strJ));
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (g(oTrackEvent.ouid)) {
                                try {
                                    strF = j.f(q8.a.f12648b);
                                    if (!g(strF)) {
                                        strF = null;
                                    }
                                } catch (Throwable th2) {
                                    v8.d.d(i10, "PrepareStep", "getCachedValidOuid error", th2);
                                }
                                if (g(strF)) {
                                    oTrackEvent.ouid = strF;
                                    v8.d.j("PrepareStep", "Filled missing OUID from cache: " + i(strF));
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            } else {
                                z11 = false;
                            }
                            if (z10 || z11) {
                                StringBuilder sb4 = new StringBuilder("Device IDs filled for appId=");
                                sb4.append(bVar.a());
                                sb4.append(", DUID=");
                                if (z10) {
                                    str = "YES";
                                } else {
                                    str = "NO";
                                }
                                sb4.append(str);
                                sb4.append(", OUID=");
                                sb4.append(z11 ? "YES" : "NO");
                                v8.d.j("PrepareStep", sb4.toString());
                            }
                            str2 = "fillMissingDeviceIds: appId=" + bVar.a() + ", duid=" + oTrackEvent.duid + ", ouid=" + oTrackEvent.ouid + ", duidFilled=" + z10 + ", ouidFilled=" + z11;
                            if (v8.d.c()) {
                                v8.d.d(3, "PrepareStep", str2, null);
                            }
                        }
                    } catch (Throwable th3) {
                        v8.d.d(5, "PrepareStep", "fillMissingDeviceIds error", th3);
                    }
                }
                bVar.f12793b = y8.b.f13659a.d(bVar.a());
                bVar.c = !j(bVar.a(), oTrackEvent != null ? oTrackEvent.pkgName : null);
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put(ClientDataEntity.COL_EVENT_TIME, bVar.c());
                    jSONObject4.put("event_time_type", oTrackEvent != null ? oTrackEvent.event_time_type : 0);
                    jSONObject4.put("sequence_id", oTrackEvent != null ? oTrackEvent.sequence_id : null);
                    jSONObject4.put("session_id", oTrackEvent != null ? oTrackEvent.session_id : null);
                    if ((oTrackEvent != null ? oTrackEvent.source_sdk : null) == TrackType.DCS) {
                        jSONObject = d(bVar);
                    } else {
                        jSONObject = bVar.f12794e;
                        if (jSONObject == null) {
                            if (oTrackEvent == null || (map = oTrackEvent.event_info) == null) {
                                jSONObject = new JSONObject();
                                bVar.f12794e = jSONObject;
                            } else {
                                jSONObject = k.E(map);
                                bVar.f12794e = jSONObject;
                            }
                        }
                    }
                    jSONObject.put("drs_client_seq_no", bVar.f12793b);
                    jSONObject4.put("event_info", jSONObject);
                    i9 = 5;
                } catch (Exception e11) {
                    i9 = 5;
                    v8.d.d(5, "PrepareStep", "buildBodyJson error", e11);
                }
                cVar2.f9579f = jSONObject4.toString();
                cVar2.d = new JSONObject(new HashMap<String, Object>(this, bVar) { // from class: com.oplus.drs.core.ingest.step.PrepareStep$1
                    final /* synthetic */ e this$0;
                    final /* synthetic */ r9.b val$request;

                    {
                        int i11;
                        JSONObject jSONObject5;
                        PackageInfo packageInfoG;
                        int i12 = 2;
                        int i13 = 0;
                        this.this$0 = this;
                        this.val$request = bVar;
                        Context context = q8.a.f12647a;
                        OTrackEvent oTrackEvent2 = bVar.f12792a;
                        put("client_id", oTrackEvent2 != null ? oTrackEvent2.client_id : null);
                        put("client_type", 1);
                        OTrackEvent oTrackEvent3 = bVar.f12792a;
                        put(Fields.OUID_FIELD, oTrackEvent3 != null ? oTrackEvent3.ouid : null);
                        put("duid", oTrackEvent3 != null ? oTrackEvent3.duid : null);
                        put(RequestData.TYPE_BRAND, v8.b.b());
                        put("model", v8.b.d);
                        put("platform", Integer.valueOf(v8.b.f13378e));
                        put(Fields.OS_VERSION_FIELD, v8.b.a());
                        put("rom_version", v8.b.f13379f);
                        put(Fields.ANDROID_VERSION_FIELD, v8.b.f13380g);
                        TrackType trackType = oTrackEvent3 != null ? oTrackEvent3.source_sdk : null;
                        TrackType trackType2 = TrackType.DCS;
                        put("sdk_package_name", trackType == trackType2 ? "dcs" : "track");
                        put("sdk_version", Integer.valueOf(oTrackEvent3 != null ? oTrackEvent3.sdk_version : 0));
                        put("channel", oTrackEvent3 != null ? oTrackEvent3.channel : null);
                        if (v8.b.c == null) {
                            v8.b.c();
                        }
                        String str7 = v8.b.c;
                        String lowerCase = (str7 == null ? "" : str7).toLowerCase();
                        lowerCase.getClass();
                        switch (lowerCase) {
                            case "chn-ct":
                            case "china net":
                            case "中国电信":
                            case "chinanet":
                                i11 = 2;
                                break;
                            case "cmcc":
                            case "chinamobile":
                            case "china mobile":
                            case "中国移动":
                                i11 = 0;
                                break;
                            case "chinaunicom":
                            case "中国联通":
                            case "china unicom":
                                i11 = 1;
                                break;
                            default:
                                i11 = 99;
                                break;
                        }
                        if (i11 == 99) {
                            if (v8.b.f13377b == null) {
                                v8.b.c();
                            }
                            String str8 = v8.b.f13377b;
                            switch (str8 == null ? "" : str8) {
                                case "46000":
                                case "46002":
                                case "46004":
                                case "46007":
                                case "46008":
                                    i12 = 0;
                                    break;
                                case "46001":
                                case "46006":
                                case "46009":
                                    i12 = 1;
                                    break;
                                case "46003":
                                case "46005":
                                case "46011":
                                    break;
                                default:
                                    i12 = 99;
                                    break;
                            }
                            i11 = i12;
                        }
                        put("carrier", Integer.valueOf(i11));
                        String str9 = oTrackEvent3 != null ? oTrackEvent3.feedback_region : null;
                        if (TextUtils.isEmpty(str9)) {
                            str9 = oTrackEvent3 != null ? oTrackEvent3.region : null;
                        }
                        put("region", TextUtils.isEmpty(str9) ? v8.k.a() : str9);
                        put("region_mark", v8.b.f13381h);
                        put("multi_user_id", v8.b.f13383j);
                        put(ClientDataEntity.COL_APP_ID, bVar.a());
                        put("app_uuid", oTrackEvent3 != null ? oTrackEvent3.app_uuid : null);
                        put("app_package", oTrackEvent3 != null ? oTrackEvent3.pkgName : null);
                        put("app_version", oTrackEvent3 != null ? oTrackEvent3.pkgVersionName : null);
                        put("user_id", oTrackEvent3 != null ? oTrackEvent3.user_id : null);
                        put("cloud_config_product_version", "");
                        put("region_code", v8.b.f13382i);
                        put("app_version_code", Integer.valueOf(oTrackEvent3 != null ? oTrackEvent3.pkgVersionCode : 0));
                        put("track_type", -1);
                        put("event_access", oTrackEvent3 != null ? oTrackEvent3.event_access : null);
                        put("custom_client_id", oTrackEvent3 != null ? oTrackEvent3.custom_client_id : null);
                        if ((oTrackEvent3 != null ? oTrackEvent3.source_sdk : null) == trackType2) {
                            String str10 = oTrackEvent3 != null ? oTrackEvent3.user_token : null;
                            if (!TextUtils.isEmpty(str10)) {
                                put("usertoken", str10);
                            }
                        }
                        this.getClass();
                        JSONObject jSONObject6 = new JSONObject();
                        if (oTrackEvent3 != null) {
                            try {
                                jSONObject5 = oTrackEvent3.custom_header;
                            } catch (Exception e12) {
                                v8.d.d(5, "PrepareStep", "buildCustomHead error", e12);
                            }
                        } else {
                            jSONObject5 = null;
                        }
                        if (jSONObject5 != null && jSONObject5.length() > 0) {
                            Iterator<String> itKeys = jSONObject5.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                jSONObject6.put(next, jSONObject5.get(next));
                            }
                        }
                        if ((oTrackEvent3 != null ? oTrackEvent3.source_sdk : null) == TrackType.DCS) {
                            String strE = e.e();
                            if (!TextUtils.isEmpty(strE)) {
                                jSONObject6.put("os_properties", strE);
                            }
                        }
                        put("custom_head", jSONObject6);
                        put("valid_callin_pkg", Integer.valueOf(!this.val$request.c ? 1 : 0));
                        put("drs_pkg", context != null ? context.getPackageName() : "");
                        if (context != null && (packageInfoG = j.g(context)) != null) {
                            i13 = packageInfoG.versionCode;
                        }
                        put("drs_version_code", Integer.valueOf(i13));
                        put("drs_version_name", context != null ? j.j(context) : "");
                    }
                }).toString();
                cVar2.x = cVar2.d.length() + cVar2.f9579f.length();
                cVar2.f9596w = oTrackEvent != null ? oTrackEvent.duid : null;
                cVar2.f9583j = oTrackEvent != null ? oTrackEvent.app_key : null;
                i10 = i9;
            }
        }
        return g.c;
    }

    @Override // com.oplus.drs.core.ingest.step.a
    public final String b() {
        return "Prepare";
    }
}
