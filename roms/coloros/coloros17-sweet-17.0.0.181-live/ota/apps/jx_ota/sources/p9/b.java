package p9;

import android.text.TextUtils;
import com.heytap.msp.okipc.IPCRawResponse;
import com.heytap.msp.okipc.server.IPCServerCall;
import com.heytap.msp.okipc.server.UncontrollHandler;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import o9.e;
import org.json.JSONArray;
import org.json.JSONObject;
import re.c;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public final class b implements UncontrollHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicLong f12565a = new AtomicLong(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f12566b = "{\"accepted\":true}".getBytes(StandardCharsets.UTF_8);

    public static String a(List list) {
        ea.b bVar;
        ea.a aVarB;
        if (list.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OTrackEvent oTrackEvent = (OTrackEvent) it.next();
            if (oTrackEvent != null && !TextUtils.isEmpty(oTrackEvent.app_id)) {
                Integer num = (Integer) map.get(oTrackEvent.app_id);
                map.put(oTrackEvent.app_id, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            int iIntValue = ((Integer) entry.getValue()).intValue();
            String str2 = (TextUtils.isEmpty(str) || iIntValue <= 0 || (bVar = x8.b.f13588h) == null || (aVarB = bVar.b(iIntValue, str)) == null || aVarB.c()) ? null : "quota_app_exceeded";
            if (str2 != null) {
                d.k("RtTrackHandler", "trackRt quota rejected, appId=" + ((String) entry.getKey()) + ", size=" + entry.getValue() + ", reason=" + str2);
                return str2;
            }
        }
        return null;
    }

    public static ArrayList b(String str, String str2) {
        OTrackEvent oTrackEventFromJson;
        String strTrim = str.trim();
        ArrayList arrayList = new ArrayList();
        if (strTrim.startsWith("[")) {
            JSONArray jSONArray = new JSONArray(strTrim);
            int length = jSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                if (jSONObjectOptJSONObject != null && (oTrackEventFromJson = OTrackEvent.fromJson(jSONObjectOptJSONObject.toString())) != null) {
                    oTrackEventFromJson.pkgName = str2;
                    arrayList.add(oTrackEventFromJson);
                }
            }
        } else {
            OTrackEvent oTrackEventFromJson2 = OTrackEvent.fromJson(new JSONObject(strTrim).toString());
            if (oTrackEventFromJson2 != null) {
                oTrackEventFromJson2.pkgName = str2;
                arrayList.add(oTrackEventFromJson2);
            }
        }
        return arrayList;
    }

    @Override // com.heytap.msp.okipc.server.UncontrollHandler
    public final void handle(IPCServerCall iPCServerCall) {
        TrackType trackType;
        byte[] bArr = iPCServerCall.request().body;
        if (bArr == null || bArr.length == 0) {
            iPCServerCall.respond(new IPCRawResponse(f12566b));
            return;
        }
        if (bArr.length > 921600) {
            iPCServerCall.respond(new IllegalArgumentException("trackRt body too large: " + bArr.length));
            return;
        }
        try {
            String callingPkg = iPCServerCall.request().getCallingPkg();
            if (TextUtils.isEmpty(callingPkg)) {
                iPCServerCall.respond(new IllegalArgumentException("trackRt callingPkg empty"));
                return;
            }
            String strH = k9.a.h();
            if (strH != null) {
                try {
                    c.X(new String(bArr, StandardCharsets.UTF_8), strH);
                } catch (Throwable unused) {
                }
                iPCServerCall.respond(new IllegalStateException("system busy: ".concat(strH)));
                return;
            }
            ArrayList arrayListB = b(new String(bArr, StandardCharsets.UTF_8), callingPkg);
            if (arrayListB.isEmpty()) {
                iPCServerCall.respond(new IPCRawResponse(f12566b));
                return;
            }
            List listP = e.p(arrayListB);
            ArrayList<OTrackEvent> arrayList = (ArrayList) listP;
            if (arrayList.isEmpty()) {
                d.j("RtTrackHandler", "trackRt: all events forwarded to DCS, skip DRS pipeline");
                iPCServerCall.respond(new IPCRawResponse(f12566b));
                return;
            }
            if (!arrayList.isEmpty() && !t8.a.a()) {
                for (OTrackEvent oTrackEvent : arrayList) {
                    if (oTrackEvent != null && (trackType = oTrackEvent.source_sdk) != null) {
                        if (trackType == TrackType.OBUS) {
                            t8.a.f(oTrackEvent.app_id);
                            break;
                        } else if (trackType == TrackType.DCS) {
                            t8.a.e(null, oTrackEvent.app_id);
                            if (t8.a.a()) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            String strA = a(listP);
            if (strA != null) {
                try {
                    c.W(strA, listP);
                } catch (Throwable th) {
                    d.d(5, "ReconciliationRecorderExt", "recordBackpressureBlockedSafe error", th);
                }
                iPCServerCall.respond(new IllegalStateException("quota limited: " + strA));
                return;
            }
            long jAddAndGet = f12565a.addAndGet(arrayList.size());
            if (jAddAndGet % 500 == 0) {
                d.j("RtTrackHandler", "trackRt cumulative events=" + jAddAndGet);
            }
            boolean zQ = u4.d.Q(q8.a.f12648b, "ff_core_rt_handler_route", true);
            k9.a aVar = r9.c.f12795a;
            if (!zQ) {
                aVar.s(listP);
                iPCServerCall.respond(new IPCRawResponse(f12566b));
                return;
            }
            com.oplus.drs.core.rt.b bVar = com.oplus.drs.core.rt.b.c;
            if (bVar != null) {
                bVar.a(listP);
                iPCServerCall.respond(new IPCRawResponse(f12566b));
                return;
            }
            d.k("RtTrackHandler", "RtIngestWorker not ready, fallback to NR pipeline, size=" + arrayList.size());
            aVar.s(listP);
            iPCServerCall.respond(new IPCRawResponse(f12566b));
        } catch (Exception e3) {
            d.d(5, "RtTrackHandler", "handle error", e3);
            iPCServerCall.respond(e3);
        }
    }
}
