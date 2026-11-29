package com.oplus.drs.core.rt;

import android.app.OplusNotificationManager;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.WindowInsetsController;
import com.android.id.impl.IdProviderImpl;
import com.customer.feedback.sdk.model.RequestData;
import com.google.common.collect.ImmutableList;
import com.heytap.backup.sdk.host.listener.ProgressHelper;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.anim.d0;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.net.domain.DomainSelector$DomainLevel;
import com.oplus.drs.core.upload.upload.ChannelType;
import com.oplus.drs.rom.sdk.comm.DrsSdkCore;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.track.ITrackEventCallBack;
import com.oplus.sauaar.R$id;
import com.oplus.thirdkit.sdk.util.Constants;
import h5.h;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ka.f;
import ka.g;
import kotlin.reflect.w;
import okhttp3.m0;
import org.json.JSONArray;
import org.json.JSONObject;
import retrofit2.e;
import retrofit2.j;
import retrofit2.k;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public class c implements r9.a, e, j {
    public static volatile c d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f7520b;
    public Object c;

    public /* synthetic */ c(int i9, Object obj, Object obj2) {
        this.f7519a = i9;
        this.f7520b = obj;
        this.c = obj2;
    }

    public static String d(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return "empty";
        }
        Iterator it = arrayList.iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            String str = (String) it.next();
            iHashCode = (iHashCode * 31) + (str == null ? 0 : str.hashCode());
        }
        return Integer.toHexString(iHashCode);
    }

    public static int f(int i9) {
        if (i9 <= 0) {
            return 1;
        }
        return ((int) (i9 / 0.75f)) + 1;
    }

    public static JSONObject i(String str) {
        w8.b bVar;
        String str2 = null;
        try {
            Context context = q8.a.f12647a;
            if (context == null) {
                return null;
            }
            w8.b bVarA = w8.b.a(context, "drs_sdk_storage");
            String str3 = "config_fetch_detail_" + str;
            String strC = bVarA.c(str3, null);
            if (strC == null || strC.isEmpty() || "[]".equals(strC)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(strC);
            if (jSONArray.length() == 0) {
                return null;
            }
            int length = jSONArray.length();
            int i9 = 0;
            String str4 = null;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            long j2 = 0;
            while (i9 < jSONArray.length()) {
                JSONObject jSONObject = jSONArray.getJSONObject(i9);
                String strOptString = jSONObject.optString(ProgressHelper.ERROR_TYPE, str2);
                if (strOptString == null || strOptString.isEmpty()) {
                    i10++;
                    bVar = bVarA;
                    long jOptLong = jSONObject.optLong("timestamp", 0L);
                    if (jOptLong > j2) {
                        j2 = jOptLong;
                    }
                } else if ("NO_NETWORK".equals(strOptString)) {
                    i12++;
                    bVar = bVarA;
                } else {
                    i11++;
                    bVar = bVarA;
                    str4 = strOptString;
                }
                i9++;
                bVarA = bVar;
                str2 = null;
            }
            w8.b bVar2 = bVarA;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("total_attempts", length);
            jSONObject2.put("success_count", i10);
            jSONObject2.put("fail_count", i11);
            jSONObject2.put("suspended_count", i12);
            if (j2 > 0) {
                jSONObject2.put("last_success_time", j2);
            }
            String str5 = str4;
            if (str5 != null) {
                jSONObject2.put("last_fail_reason", str5);
            }
            bVar2.f(str3, "[]");
            d.e("ConfigFetchTracker", "Loaded and cleared prev day summary for appId=" + str + ", totalAttempts=" + length);
            return jSONObject2;
        } catch (Throwable th) {
            d.d(5, "ConfigFetchTracker", "loadAndClearPrevDaySummary error", th);
            return null;
        }
    }

    public static void l(String str, g gVar) {
        JSONArray jSONArray;
        try {
            Context context = q8.a.f12647a;
            if (context == null) {
                return;
            }
            w8.b bVarA = w8.b.a(context, "drs_sdk_storage");
            String str2 = "config_fetch_detail_" + str;
            try {
                jSONArray = new JSONArray(bVarA.c(str2, "[]"));
            } catch (Exception unused) {
                jSONArray = new JSONArray();
            }
            jSONArray.put(gVar.a());
            bVarA.f(str2, jSONArray.toString());
        } catch (Throwable th) {
            d.d(5, "ConfigFetchTracker", "persistAttemptDetail error", th);
        }
    }

    @Override // r9.a
    public void a(List list, List list2) {
        List list3;
        switch (this.f7519a) {
            case 5:
                List list4 = list;
                boolean z10 = (list4 == null || list4.isEmpty() || ((list3 = list2) != null && !list3.isEmpty())) ? false : true;
                OTrackEvent oTrackEvent = (OTrackEvent) this.f7520b;
                if (z10) {
                    com.oplus.drs.rom.sdk.comm.log.c.b("DRSTrackImpl", "Direct track success: " + oTrackEvent.getEventGroup() + '/' + oTrackEvent.getEventId(), new Object[0]);
                } else {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRSTrackImpl", "Direct track failed: " + oTrackEvent.getEventGroup() + '/' + oTrackEvent.getEventId(), null, new Object[0]);
                }
                ITrackEventCallBack iTrackEventCallBack = (ITrackEventCallBack) this.c;
                if (iTrackEventCallBack != null) {
                    String eventGroup = oTrackEvent.getEventGroup();
                    kotlin.jvm.internal.j.f(eventGroup, "oTrackEvent.eventGroup");
                    String eventId = oTrackEvent.getEventId();
                    kotlin.jvm.internal.j.f(eventId, "oTrackEvent.eventId");
                    iTrackEventCallBack.onTrackEvent(eventGroup, eventId, z10);
                }
                break;
            default:
                int size = list != null ? list.size() : 0;
                int size2 = list2 != null ? list2.size() : 0;
                ((AtomicBoolean) this.c).set(size > 0 || size2 == 0);
                if (size2 > 0) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_OBUS_StandaloneEventConsumerBootstrap", "SdkDirectTrackProcessor returned: ok=%s, fail=%s", null, Integer.valueOf(size), Integer.valueOf(size2));
                }
                ((CountDownLatch) this.f7520b).countDown();
                break;
        }
    }

    @Override // retrofit2.e
    public Object adapt(retrofit2.c cVar) {
        Executor executor = (Executor) this.c;
        return executor == null ? cVar : new k(executor, cVar);
    }

    public h b() {
        ImmutableList immutableList = (ImmutableList) this.f7520b;
        if (immutableList != null) {
            return new h(immutableList, (h5.b) this.c);
        }
        throw new IllegalStateException("Missing required properties: networkParams");
    }

    public JSONObject c(String str) {
        boolean zBooleanValue;
        try {
            f fVar = (f) ((ConcurrentHashMap) this.f7520b).get(str);
            JSONObject jSONObject = new JSONObject();
            boolean z10 = false;
            if (fVar != null) {
                synchronized (fVar) {
                    try {
                        jSONObject.put("total_attempts", fVar.f10767a.size());
                        String str2 = fVar.d;
                        if (str2 == null) {
                            str2 = "IN_PROGRESS";
                        }
                        jSONObject.put("final_result", str2);
                        jSONObject.put("first_attempt_time", fVar.f10768b);
                        jSONObject.put("final_attempt_time", fVar.c);
                        jSONObject.put("total_duration_ms", fVar.c - fVar.f10768b);
                        JSONArray jSONArray = new JSONArray();
                        Iterator it = fVar.f10767a.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(((g) it.next()).a());
                        }
                        jSONObject.put("attempts_detail", jSONArray);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                jSONObject.put("total_attempts", 0);
                jSONObject.put("final_result", "NO_FETCH");
            }
            try {
                Object objInvoke = DrsSdkCore.class.getMethod("isEnableNetRequest", null).invoke(null, null);
                zBooleanValue = objInvoke instanceof Boolean ? ((Boolean) objInvoke).booleanValue() : false;
            } catch (Throwable unused) {
            }
            jSONObject.put("enable_net_request", zBooleanValue);
            b9.e eVar = x8.b.c;
            if (eVar != null && eVar.h(hg.k.r(hg.k.w()).toString()) != null) {
                z10 = true;
            }
            jSONObject.put("has_domain_config", z10);
            JSONObject jSONObjectI = i(str);
            if (jSONObjectI != null) {
                jSONObject.put("prev_day_summary", jSONObjectI);
            }
            return jSONObject;
        } catch (Throwable th2) {
            d.d(5, "ConfigFetchTracker", "buildConfigFetchInfoJson error", th2);
            return null;
        }
    }

    @Override // retrofit2.j
    public Object convert(Object obj) {
        m0 m0Var = (m0) obj;
        try {
            return ((com.google.gson.b) this.f7520b).d(m0Var.e(), (Type) this.c);
        } catch (Exception e3) {
            e9.a.k("AcIntercept.RespBodyConverter", "convert Exception " + e3.getMessage());
            return null;
        } finally {
            m0Var.close();
        }
    }

    public void e(String str, String str2, String str3, String str4) {
        ((ConcurrentHashMap) this.c).put(str, new ka.h(str2, str3, str4));
        StringBuilder sbL = dc.a.l("cacheHasConfigEventInfo: appId=", str, ", appVersion=", str2, ", channel=");
        sbL.append(str3);
        d.j("ConfigFetchTracker", sbL.toString());
        f fVar = (f) ((ConcurrentHashMap) this.f7520b).get(str);
        if (fVar == null || fVar.d == null) {
            return;
        }
        StringBuilder sbV = androidx.view.e.v("Config fetch already completed when caching, trigger combined event immediately: appId=", str, ", result=");
        sbV.append(fVar.d);
        d.j("ConfigFetchTracker", sbV.toString());
        s(str);
    }

    public Object g(m8.a aVar) {
        return (d0) this.c;
    }

    public Object h(float f3, float f10, Object obj, Object obj2, float f11, float f12, float f13) {
        m8.a aVar = (m8.a) this.f7520b;
        aVar.f11539a = f3;
        aVar.f11540b = f10;
        aVar.c = obj;
        aVar.d = obj2;
        aVar.f11541e = f11;
        aVar.f11542f = f12;
        aVar.f11543g = f13;
        return g(aVar);
    }

    public void j(String str, String str2, ArrayList arrayList, String str3) {
        int size = arrayList.size();
        String strD = d(arrayList);
        boolean zQ = q(str, strD);
        StringBuilder sb2 = new StringBuilder(str2);
        sb2.append(" summary: count=");
        sb2.append(size);
        sb2.append(", fingerprint=");
        sb2.append(strD);
        if (!TextUtils.isEmpty(str3)) {
            sb2.append(", ");
            sb2.append(str3);
        }
        if (zQ) {
            sb2.append(", duplicate=true");
        }
        d.e((String) this.f7520b, sb2.toString());
    }

    public void k(String str) {
        try {
            f fVar = (f) ((ConcurrentHashMap) this.f7520b).get(str);
            if (fVar == null) {
                return;
            }
            synchronized (fVar) {
                fVar.d = Constants.REPAIR_RESULT_SUCCESS;
            }
            d.j("ConfigFetchTracker", "onFetchSuccess: appId=" + str);
            s(str);
        } catch (Throwable th) {
            d.d(5, "ConfigFetchTracker", "onFetchSuccess error", th);
        }
    }

    public void m(String str, g gVar) {
        try {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f7520b;
            f fVar = (f) concurrentHashMap.get(str);
            if (fVar == null) {
                fVar = new f();
                f fVar2 = (f) concurrentHashMap.putIfAbsent(str, fVar);
                if (fVar2 != null) {
                    fVar = fVar2;
                }
            }
            synchronized (fVar) {
                try {
                    fVar.f10767a.add(gVar);
                    if (fVar.f10768b == 0) {
                        fVar.f10768b = gVar.c;
                    }
                    fVar.c = gVar.c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            d.e("ConfigFetchTracker", "recordAttempt: appId=" + str + ", attemptNo=" + gVar.f10769a + ", trigger=" + gVar.f10770b + ", errorType=" + gVar.f10780n);
            l(str, gVar);
        } catch (Throwable th2) {
            d.d(5, "ConfigFetchTracker", "recordAttempt error", th2);
        }
    }

    public void n(ChannelType channelType) {
        t(channelType, new i6.e(13));
        d.j("GateStateManager", "resetCompensationBudget[" + channelType + "]: budget=2");
    }

    public void o(ImmutableList immutableList) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) immutableList);
        if (immutableListCopyOf == null) {
            throw new NullPointerException("Null networkParams");
        }
        this.f7520b = immutableListCopyOf;
    }

    public void p(h5.b bVar) {
        this.c = bVar;
    }

    public boolean q(String str, String str2) {
        synchronized (((HashMap) this.c)) {
            try {
                if (str2.equals((String) ((HashMap) this.c).get(str))) {
                    return true;
                }
                ((HashMap) this.c).put(str, str2);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void r() {
        androidx.appcompat.app.j jVar = (androidx.appcompat.app.j) this.f7520b;
        if (jVar == null || ((w1.e) this.c) == null) {
            return;
        }
        jVar.show();
        ((w1.e) this.c).G();
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) ((androidx.appcompat.app.j) this.f7520b).findViewById(R$id.progress);
        if (effectiveAnimationView != null) {
            effectiveAnimationView.d();
        }
    }

    @Override // retrofit2.e
    public Type responseType() {
        return (Type) this.f7520b;
    }

    public void s(String str) {
        boolean z10;
        int i9;
        ka.h hVar = (ka.h) ((ConcurrentHashMap) this.c).remove(str);
        if (hVar == null) {
            d.e("ConfigFetchTracker", "No cached has_config info for appId=" + str + ", skip combined event (FirstEventTracker may have already generated)");
            return;
        }
        String str2 = hVar.f10784a;
        SimpleDateFormat simpleDateFormat = ka.k.c;
        ka.k kVar = ka.j.f10787a;
        if (kVar.f(str)) {
            d.e("ConfigFetchTracker", "Already tracked today for appId=" + str + ", skip combined event");
            return;
        }
        try {
            if (q8.a.f12647a != null) {
                String strB = v8.b.b();
                String str3 = v8.b.d;
                String strA = v8.b.a();
                try {
                    z10 = !w.f(q8.a.f12648b).g(str);
                } catch (Exception unused) {
                    z10 = false;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(RequestData.TYPE_BRAND, strB);
                jSONObject.put("model", str3);
                jSONObject.put(Fields.OS_VERSION_FIELD, strA);
                String str4 = hVar.f10785b;
                jSONObject.put("app_version", str2);
                jSONObject.put("upload_channel", str4);
                jSONObject.put("obus_sdk_version", hVar.c);
                jSONObject.put(ClientDataEntity.COL_APP_ID, str);
                jSONObject.put("has_config", z10 ? "1" : "0");
                try {
                    JSONObject jSONObjectC = c(str);
                    if (jSONObjectC != null) {
                        jSONObject.put("config_fetch_detail", jSONObjectC.toString());
                    }
                } catch (Exception e3) {
                    d.k("ConfigFetchTracker", "Failed to build config_fetch_detail: " + e3.getMessage());
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object obj = com.oplus.drs.core.ntp.b.f7498a.b().first;
                if (obj != null) {
                    jCurrentTimeMillis = ((Long) obj).longValue();
                    i9 = 1;
                } else {
                    i9 = 2;
                }
                boolean z11 = z10;
                long j2 = jCurrentTimeMillis;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(ClientDataEntity.COL_EVENT_TIME, j2);
                jSONObject2.put("event_time_type", i9);
                jSONObject2.put("event_info", jSONObject);
                h9.c cVarH = hg.k.h("reconciliation_data_config", jSONObject2.toString(), UUID.randomUUID().toString(), j2);
                cVarH.f9577b = 867214L;
                cVarH.f9591r = 0;
                cVarH.f9589p = 0;
                cVarH.f9587n = 1;
                ArrayList arrayList = new ArrayList();
                arrayList.add(cVarH);
                n9.b bVar = x8.b.f13587g;
                if (bVar != null) {
                    bVar.e(arrayList);
                    StringBuilder sb2 = new StringBuilder("Combined event submitted: appId=");
                    sb2.append(str);
                    sb2.append(", hasConfig=");
                    sb2.append(z11 ? "1" : "0");
                    sb2.append(", channel=");
                    sb2.append(str4);
                    sb2.append(", appVersion=");
                    sb2.append(str2);
                    d.j("ConfigFetchTracker", sb2.toString());
                } else {
                    d.i("ConfigFetchTracker", "IngestPipeline is null, cannot submit combined event");
                }
            }
        } catch (Exception e10) {
            d.d(5, "ConfigFetchTracker", "generateCombinedEvent error", e10);
        }
        kVar.g(str);
        d.j("ConfigFetchTracker", "Combined has_config event generated for appId=" + str);
    }

    public boolean t(ChannelType channelType, com.oplus.drs.core.upload.gate.j jVar) {
        AtomicReference atomicReference = (AtomicReference) ((EnumMap) this.f7520b).get(channelType);
        if (atomicReference == null) {
            throw new IllegalArgumentException("Unknown channel type: " + channelType);
        }
        while (true) {
            com.oplus.drs.core.upload.gate.b bVar = (com.oplus.drs.core.upload.gate.b) atomicReference.get();
            com.oplus.drs.core.upload.gate.b bVarC = jVar.c(bVar);
            if (bVarC == null) {
                return false;
            }
            if (atomicReference.compareAndSet(bVar, bVarC)) {
                w8.b bVar2 = (w8.b) ((ra.a) this.c).f12797a;
                String strN = ra.a.n(channelType);
                try {
                    bVar2.e(strN.concat("_last_success_ms"), bVarC.f7574a);
                    bVar2.putInt(strN.concat("_compensation_remain"), bVarC.f7575b);
                    d.e("GateStateStore", "persist[" + channelType + "]: " + bVarC);
                    return true;
                } catch (Throwable th) {
                    d.k("GateStateStore", "persist[" + channelType + "] failed: " + th.getMessage());
                    return true;
                }
            }
            d.e("GateStateManager", "updateState[" + channelType + "]: CAS failed, retrying");
        }
    }

    public String toString() {
        switch (this.f7519a) {
            case 17:
                StringBuilder sb2 = new StringBuilder("DomainResult{domain=");
                String str = (String) this.f7520b;
                if (str != null && str.length() > 20) {
                    str = str.substring(0, 20) + "...";
                }
                sb2.append(str);
                sb2.append(", level=");
                sb2.append((DomainSelector$DomainLevel) this.c);
                sb2.append("}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ c(int i9, boolean z10) {
        this.f7519a = i9;
    }

    public /* synthetic */ c(Object obj, int i9, Object obj2, boolean z10) {
        this.f7519a = i9;
        this.c = obj;
        this.f7520b = obj2;
    }

    public c(String str, v6.a aVar, com.google.android.gms.common.api.d dVar) {
        this.f7519a = 3;
        this.c = str;
        this.f7520b = aVar;
    }

    public c(int i9) {
        this.f7519a = i9;
        switch (i9) {
            case 2:
                this.c = new HashMap(f(3));
                this.f7520b = "ConfigService";
                break;
            case 7:
                this.f7520b = null;
                this.c = null;
                try {
                    this.f7520b = new IdProviderImpl();
                    break;
                } catch (Error | Exception e3) {
                    StringBuilder sb2 = new StringBuilder("1084: ");
                    sb2.append(e3.getMessage() != null ? e3.getMessage() : e3.getLocalizedMessage());
                    Log.e("IDHelper", sb2.toString());
                    try {
                        this.c = new OplusNotificationManager();
                        return;
                    } catch (Error | Exception e10) {
                        StringBuilder sb3 = new StringBuilder("1085: ");
                        sb3.append(e10.getMessage() != null ? e10.getMessage() : e10.getLocalizedMessage());
                        Log.e("IDHelper", sb3.toString());
                        return;
                    }
                }
                break;
            case 10:
                f4.a aVar = f4.a.d;
                this.f7520b = new SparseIntArray();
                this.c = aVar;
                break;
            case 11:
                this.f7520b = new ConcurrentHashMap();
                this.c = new ConcurrentHashMap();
                break;
            case 12:
                this.f7520b = new m8.a();
                this.c = null;
                break;
            default:
                this.c = new AtomicBoolean(false);
                this.f7520b = r8.e.k();
                d.j("RtUploadWorker", "RtUploadWorker attached to uploadWorkerRt");
                break;
        }
    }

    public c(d0 d0Var) {
        this.f7519a = 12;
        this.f7520b = new m8.a();
        this.c = d0Var;
    }

    public c(String str, DomainSelector$DomainLevel domainSelector$DomainLevel) {
        this.f7519a = 17;
        this.f7520b = str;
        this.c = domainSelector$DomainLevel;
    }

    public c(Context context) {
        com.oplus.drs.core.upload.gate.b bVar;
        this.f7519a = 4;
        ra.a aVar = new ra.a();
        aVar.f12797a = w8.b.a(context == null ? q8.a.f12648b : context, "upload_gate_state");
        d.j("GateStateStore", "GateStateStore initialized");
        this.c = aVar;
        this.f7520b = new EnumMap(ChannelType.class);
        for (ChannelType channelType : ChannelType.values()) {
            w8.b bVar2 = (w8.b) ((ra.a) this.c).f12797a;
            String strN = ra.a.n(channelType);
            try {
                bVar = new com.oplus.drs.core.upload.gate.b(bVar2.b(strN.concat("_last_success_ms"), 0L), bVar2.f13530a.getInt(strN.concat("_compensation_remain"), 0));
                d.j("GateStateStore", "load[" + channelType + "]: " + bVar);
            } catch (Throwable th) {
                d.k("GateStateStore", "load[" + channelType + "] failed: " + th.getMessage());
                bVar = new com.oplus.drs.core.upload.gate.b(0L, 0);
            }
            ((EnumMap) this.f7520b).put(channelType, new AtomicReference(bVar));
        }
        StringBuilder sb2 = new StringBuilder("GateStateManager initialized: ");
        StringBuilder sb3 = new StringBuilder("GateStateManager{");
        for (ChannelType channelType2 : ChannelType.values()) {
            sb3.append("\n  ");
            sb3.append(channelType2);
            sb3.append(": ");
            AtomicReference atomicReference = (AtomicReference) ((EnumMap) this.f7520b).get(channelType2);
            if (atomicReference != null) {
                sb3.append((com.oplus.drs.core.upload.gate.b) atomicReference.get());
            } else {
                throw new IllegalArgumentException("Unknown channel type: " + channelType2);
            }
        }
        sb3.append("\n}");
        sb2.append(sb3.toString());
        d.j("GateStateManager", sb2.toString());
    }

    public c(WindowInsetsController windowInsetsController) {
        this.f7519a = 1;
        this.f7520b = windowInsetsController;
    }
}
