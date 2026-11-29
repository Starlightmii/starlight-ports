package p9;

import aa.g;
import androidx.view.e;
import com.heytap.msp.okipc.IPCRawResponse;
import com.heytap.msp.okipc.server.IPCServerCall;
import com.heytap.msp.okipc.server.UncontrollHandler;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.core.provider.DrsTrackProvider;
import com.oplus.drs.core.reconciliation.ValidationReason;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import fa.f;
import hg.k;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import ka.j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import re.c;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public final class a implements UncontrollHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12564a;

    public /* synthetic */ a(int i9) {
        this.f12564a = i9;
    }

    public static ValidationReason a(String str) {
        if (str == null || str.isEmpty()) {
            return ValidationReason.OTHER;
        }
        int iIndexOf = str.indexOf(124);
        if (iIndexOf > 0) {
            str = str.substring(0, iIndexOf);
        }
        if ("client_data_too_large".equals(str)) {
            return ValidationReason.CLIENT_DATA_TOO_LARGE;
        }
        if ("client_missing_required_field".equals(str)) {
            return ValidationReason.MISSING_REQUIRED_FIELD;
        }
        if ("client_db_write_failed".equals(str)) {
            return ValidationReason.CLIENT_DB_WRITE_FAILED;
        }
        if ("client_storage_full".equals(str)) {
            return ValidationReason.CLIENT_STORAGE_FULL;
        }
        if ("client_expired_clean".equals(str)) {
            return ValidationReason.CLIENT_EXPIRED_CLEAN;
        }
        if ("client_capacity_clean".equals(str)) {
            return ValidationReason.CLIENT_CAPACITY_CLEAN;
        }
        if ("client_ipc_retry_exhausted".equals(str)) {
            return ValidationReason.CLIENT_IPC_RETRY_EXHAUSTED;
        }
        if ("client_ipc_timeout".equals(str)) {
            return ValidationReason.CLIENT_IPC_TIMEOUT;
        }
        return "client_ipc_service_unavailable".equals(str) ? ValidationReason.CLIENT_IPC_SERVICE_UNAVAILABLE : ValidationReason.OTHER;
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

    public static JSONObject c(byte[] bArr) throws JSONException {
        if (bArr == null || bArr.length == 0) {
            return new JSONObject();
        }
        String strTrim = new String(bArr, StandardCharsets.UTF_8).trim();
        if (strTrim.isEmpty()) {
            return new JSONObject();
        }
        if (strTrim.startsWith("{")) {
            return new JSONObject(strTrim);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", strTrim);
        return jSONObject;
    }

    public static void d(IPCServerCall iPCServerCall, String str) {
        int i9;
        String str2;
        if ("quota_global_exceeded".equals(str)) {
            i9 = 607;
            str2 = "quota_exceeded";
        } else {
            i9 = 601;
            str2 = "server_busy";
        }
        StringBuilder sb2 = new StringBuilder("{\"success\":[],\"fails\":[{\"code\":");
        sb2.append(i9);
        sb2.append(",\"message\":\"");
        sb2.append(str2);
        sb2.append(", reason=");
        iPCServerCall.respond(new IPCRawResponse(e.p(sb2, str, "\"}]}").getBytes(StandardCharsets.UTF_8)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.msp.okipc.server.UncontrollHandler
    public final void handle(IPCServerCall iPCServerCall) {
        int i9;
        int i10;
        Object[] objArr;
        TrackType trackType;
        boolean z10 = true;
        boolean z11 = false;
        z11 = false;
        switch (this.f12564a) {
            case 0:
                try {
                    JSONObject jSONObjectC = c(iPCServerCall.request().body);
                    String strOptString = jSONObjectC.optString("appId", "");
                    int iOptInt = jSONObjectC.optInt(DrsTrackProvider.ARG_EVENT_VERSION, 0);
                    int iOptInt2 = jSONObjectC.optInt(DrsTrackProvider.ARG_SAMPLE_VERSION, 0);
                    String strOptString2 = jSONObjectC.optString("duid", "");
                    boolean zOptBoolean = jSONObjectC.optBoolean(DrsTrackProvider.ARG_FORCE_FULL, false);
                    d.j("EventRulesHandler", "handle getEventRules ipc request, appId=" + strOptString + ", eventVersion=" + iOptInt + ", sampleVersion=" + iOptInt2 + ", forceFull=" + zOptBoolean);
                    iPCServerCall.respond(new IPCRawResponse(k.b(strOptString, iOptInt, iOptInt2, strOptString2, zOptBoolean).getBytes(StandardCharsets.UTF_8)));
                } catch (Throwable th) {
                    d.i("EventRulesHandler", "handle getEventRules ipc exception: " + th.getMessage());
                    iPCServerCall.respond(th);
                    return;
                }
                break;
            case 1:
                byte[] bArr = iPCServerCall.request().body;
                if (bArr == null || bArr.length == 0) {
                    d.k("ExceptionDataHandler", "handle: empty body for exception data.");
                    iPCServerCall.respond(new IPCRawResponse(new byte[0]));
                } else {
                    String str = new String(bArr, StandardCharsets.UTF_8);
                    t9.a aVarA = t9.a.a(str);
                    if (aVarA == null) {
                        d.i("ExceptionDataHandler", "handle: parse ExceptionInfo failed, raw=".concat(str));
                        iPCServerCall.respond(new IPCRawResponse(new byte[0]));
                    } else {
                        d.j("ExceptionDataHandler", "handle: receive exception from IPC, appId=" + aVarA.f13152a + ", group=" + aVarA.f13153b + ", id=" + aVarA.c + ", time=" + aVarA.d + ", reason=" + aVarA.f13154e);
                        String str2 = aVarA.f13152a;
                        f fVarP = s4.a.p();
                        if (fVarP != null) {
                            try {
                                long j2 = aVarA.d;
                                String str3 = aVarA.f13154e;
                                if (str3 == null || !str3.contains("|")) {
                                    i9 = 1;
                                } else {
                                    try {
                                        String strTrim = str3.substring(str3.indexOf(124) + 1).trim();
                                        try {
                                            i10 = Integer.parseInt(strTrim);
                                            objArr = true;
                                        } catch (NumberFormatException unused) {
                                            i10 = 1;
                                            objArr = false;
                                        }
                                        if (objArr == false) {
                                            try {
                                                for (String str4 : strTrim.split(",")) {
                                                    if (str4.startsWith("count=")) {
                                                        i10 = Integer.parseInt(str4.substring(6));
                                                    }
                                                    break;
                                                }
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                    } catch (Throwable unused3) {
                                        i10 = 1;
                                    }
                                    i9 = i10;
                                }
                                if (str3 == null || (!str3.startsWith("client_prefilter_status_drop") && !str3.startsWith("client_prefilter_sample_drop"))) {
                                    z10 = false;
                                }
                                String str5 = "OTHER";
                                if (z10) {
                                    fVarP.e(i9, j2, str2);
                                    if (str3 != null) {
                                        if (str3.startsWith("client_prefilter_status_drop")) {
                                            str5 = "SDK_PREFILTER_STATUS_DROP";
                                        } else if (str3.startsWith("client_prefilter_sample_drop")) {
                                            str5 = "SDK_PREFILTER_SAMPLE_DROP";
                                        }
                                    }
                                    String str6 = str5;
                                    fVarP.h(i9, j2, str2, str6);
                                    d.j("ExceptionDataHandler", "Prefilter drop recorded as RECEIVED+FILTERED: appId=" + str2 + ", count=" + i9 + ", reason=" + str6);
                                } else if (str3 != null && (str3.startsWith("client_expired_clean") || str3.startsWith("client_capacity_clean") || str3.startsWith("client_storage_full"))) {
                                    if (str3 != null) {
                                        if (str3.startsWith("client_expired_clean")) {
                                            str5 = "SDK_EXPIRED_CLEAN";
                                        } else if (str3.startsWith("client_capacity_clean") || str3.startsWith("client_storage_full")) {
                                            str5 = "SDK_CAPACITY_CLEAN";
                                        }
                                    }
                                    String str7 = str5;
                                    fVarP.i(i9, j2, str2, str7);
                                    d.j("ExceptionDataHandler", "Exception recorded as CLEARED (no received): appId=" + str2 + ", count=" + i9 + ", reason=" + str7);
                                } else {
                                    fVarP.e(i9, j2, str2);
                                    ValidationReason validationReasonA = a(str3);
                                    fVarP.q(i9, j2, str2, validationReasonA.name());
                                    d.j("ExceptionDataHandler", "Exception recorded as VALIDATION_FAILED: appId=" + str2 + ", count=" + i9 + ", reason=" + validationReasonA.name());
                                }
                            } catch (Exception e3) {
                                d.d(5, "ExceptionDataHandler", "handle: record reconciliation for exception failed", e3);
                            }
                        }
                        iPCServerCall.respond(new IPCRawResponse(new byte[0]));
                    }
                }
                break;
            case 2:
                String str8 = new String(iPCServerCall.request().body);
                d.j("GrayConfigHandler", "receive call from client. pkg name: ".concat(str8));
                MinCommonConfig minCommonConfig = x8.b.c.f2627g;
                if (minCommonConfig != null && minCommonConfig.getGrayPkgs() != null) {
                    d.e("GrayConfigHandler", "config list: " + x8.b.c.f2627g.getGrayPkgs());
                    if (!x8.b.c.f2627g.getGrayPkgs().contains(str8) && !x8.b.c.f2627g.getGrayPkgs().contains("ALL")) {
                        z10 = false;
                    }
                    z11 = z10;
                }
                d.j("GrayConfigHandler", "from config, pkg use drs: " + z11);
                iPCServerCall.respond(new IPCRawResponse(z11 ? "true".getBytes(StandardCharsets.UTF_8) : "false".getBytes(StandardCharsets.UTF_8)));
                break;
            case 3:
                b9.e eVar = x8.b.c;
                MinCommonConfig minCommonConfig2 = eVar != null ? eVar.f2627g : null;
                int iIntValue = minCommonConfig2 != null ? minCommonConfig2.getIpcFreq().intValue() : 0;
                if (iIntValue <= 0) {
                    iPCServerCall.respond(new IPCRawResponse("".getBytes(StandardCharsets.UTF_8)));
                } else {
                    iPCServerCall.respond(new IPCRawResponse(String.valueOf(iIntValue).getBytes(StandardCharsets.UTF_8)));
                }
                break;
            case 4:
                iPCServerCall.respond(new IPCRawResponse(String.valueOf(com.oplus.drs.base.ntp.b.f7378a.b().first).getBytes(StandardCharsets.UTF_8)));
                break;
            default:
                byte[] bArr2 = iPCServerCall.request().body;
                if (bArr2 == null || bArr2.length == 0) {
                    d.j("TrackBatchHandler", "handle: empty body.");
                    iPCServerCall.respond(new IPCRawResponse("{\"success\":[],\"fails\":[]}".getBytes(StandardCharsets.UTF_8)));
                } else {
                    String strH = k9.a.h();
                    if (strH != null) {
                        d.k("TrackBatchHandler", "handle[new]: system busy, reason=".concat(strH));
                        try {
                            c.X(new String(bArr2, StandardCharsets.UTF_8), strH);
                            break;
                        } catch (Throwable unused4) {
                        }
                        d(iPCServerCall, strH);
                    } else if (((AtomicInteger) g.h().c).get() > 200) {
                        d.k("TrackBatchHandler", "handle[new]: preprocess queue overloaded, pending=" + ((AtomicInteger) g.h().c).get());
                        try {
                            c.X(new String(bArr2, StandardCharsets.UTF_8), "preprocess_queue_full");
                            break;
                        } catch (Throwable unused5) {
                        }
                        d(iPCServerCall, "preprocess_queue_full");
                    } else {
                        Charset charset = StandardCharsets.UTF_8;
                        String str9 = new String(bArr2, charset);
                        String callingPkg = iPCServerCall.request().getCallingPkg();
                        String strHeader = iPCServerCall.request().headers.header("X-Request-Id");
                        try {
                            ArrayList<OTrackEvent> arrayListB = b(str9, callingPkg);
                            if (arrayListB.isEmpty()) {
                                iPCServerCall.respond(new IPCRawResponse("{\"success\":[],\"fails\":[]}".getBytes(charset)));
                            } else {
                                List listP = o9.e.p(arrayListB);
                                ArrayList arrayList = (ArrayList) listP;
                                if (arrayList.isEmpty()) {
                                    d.j("TrackBatchHandler", "handle[new]: all events forwarded to DCS, skip preprocess");
                                }
                                if (!arrayListB.isEmpty() && !t8.a.a()) {
                                    for (OTrackEvent oTrackEvent : arrayListB) {
                                        if (oTrackEvent != null && (trackType = oTrackEvent.source_sdk) != null) {
                                            if (trackType == TrackType.OBUS) {
                                                t8.a.f(oTrackEvent.app_id);
                                            } else if (trackType == TrackType.DCS) {
                                                t8.a.e(null, oTrackEvent.app_id);
                                                if (!t8.a.a()) {
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                try {
                                    for (OTrackEvent oTrackEvent2 : arrayListB) {
                                        SimpleDateFormat simpleDateFormat = ka.k.c;
                                        j.f10787a.h(oTrackEvent2, callingPkg);
                                    }
                                } catch (Throwable th2) {
                                    d.d(5, "TrackBatchHandler", "FirstEventTracker error, continue", th2);
                                }
                                if (!arrayList.isEmpty()) {
                                    g gVarH = g.h();
                                    ((AtomicInteger) gVarH.c).incrementAndGet();
                                    aa.d dVar = new aa.d(strHeader, listP);
                                    aa.e eVar2 = (aa.e) gVarH.f195b;
                                    eVar2.sendMessage(eVar2.obtainMessage(3, dVar));
                                }
                                StringBuilder sb2 = new StringBuilder(256);
                                sb2.append("{\"success\":[");
                                for (int i11 = 0; i11 < arrayListB.size(); i11++) {
                                    OTrackEvent oTrackEvent3 = (OTrackEvent) arrayListB.get(i11);
                                    if (i11 > 0) {
                                        sb2.append(',');
                                    }
                                    sb2.append("{\"id\":\"");
                                    String str10 = oTrackEvent3.uuid;
                                    if (str10 != null) {
                                        int length = str10.length();
                                        for (int i12 = 0; i12 < length; i12++) {
                                            char cCharAt = str10.charAt(i12);
                                            if (cCharAt == '\t') {
                                                sb2.append("\\t");
                                            } else if (cCharAt == '\n') {
                                                sb2.append("\\n");
                                            } else if (cCharAt == '\r') {
                                                sb2.append("\\r");
                                            } else if (cCharAt == '\"') {
                                                sb2.append("\\\"");
                                            } else if (cCharAt != '\\') {
                                                sb2.append(cCharAt);
                                            } else {
                                                sb2.append("\\\\");
                                            }
                                        }
                                    }
                                    sb2.append("\"}");
                                }
                                sb2.append("],\"fails\":[]}");
                                iPCServerCall.respond(new IPCRawResponse(sb2.toString().getBytes(StandardCharsets.UTF_8)));
                            }
                        } catch (Exception e10) {
                            try {
                                c.Z(str9);
                                break;
                            } catch (Throwable unused6) {
                            }
                            d.d(5, "TrackBatchHandler", "handle[new]: parse error", e10);
                            iPCServerCall.respond(e10);
                            return;
                        }
                    }
                }
                break;
        }
    }
}
