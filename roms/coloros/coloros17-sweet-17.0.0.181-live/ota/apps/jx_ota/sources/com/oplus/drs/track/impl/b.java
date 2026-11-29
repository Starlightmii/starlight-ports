package com.oplus.drs.track.impl;

import ag.e;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.rom.sdk.comm.DrsSdkCore;
import com.oplus.drs.track.ITrackApi;
import com.oplus.drs.track.ITrackEventCallBack;
import com.oplus.drs.track.TrackConfig;
import com.oplus.drs.track.init.PendingTrackEvent$EventType;
import com.oplus.drs.track.init.g;
import com.oplus.drs.track.init.h;
import hg.k;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import jc.i;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.coroutines.f;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlin.text.o;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.internal.l;
import kotlinx.coroutines.l1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements ITrackApi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7804b;
    public final kotlinx.coroutines.internal.c c;
    public volatile boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f7805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f7806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public JSONObject f7807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f7808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Pair f7809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f7810j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile String f7811k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile String f7812l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile String f7813m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile String f7814n;

    public b(String str, long j2) {
        this.f7803a = j2;
        this.f7804b = str;
        e eVar = g0.f11138a;
        e1 e1Var = l.f11177a;
        l1 l1Var = new l1(null);
        e1Var.getClass();
        this.c = a0.a(f.c(l1Var, e1Var));
        this.f7805e = LazyKt.lazy(new sf.a() { // from class: com.oplus.drs.track.impl.BaseTrackImpl$kvStore$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final w8.b mo43invoke() {
                return w8.b.a(a8.e.s(), "drs_track_" + this.this$0.f7803a);
            }
        });
        this.f7806f = LazyKt.lazy(new sf.a() { // from class: com.oplus.drs.track.impl.BaseTrackImpl$collector$2
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final zb.b mo43invoke() {
                Context contextS = a8.e.s();
                long j3 = this.this$0.f7803a;
                zb.b bVar = new zb.b();
                if (ac.b.f219b == null) {
                    ac.b.f219b = contextS;
                }
                bVar.f13811a = j3;
                return bVar;
            }
        });
        this.f7808h = "";
        this.f7809i = new Pair("", "");
        this.f7810j = 536870912L;
    }

    public final boolean a() {
        if (this.d) {
            return true;
        }
        com.oplus.drs.rom.sdk.comm.log.c.g(this.f7804b, androidx.view.e.n(new StringBuilder("OBus-SDK not init, "), this.f7803a, " init() first"), null, new Object[0]);
        return false;
    }

    public final void b(PendingTrackEvent$EventType pendingTrackEvent$EventType, String str, String str2, JSONObject jSONObject, ITrackEventCallBack iTrackEventCallBack) {
        Object objM48constructorimpl;
        JSONObject jSONObject2;
        ConcurrentLinkedDeque concurrentLinkedDeque = g.f7829a;
        if (jSONObject != null) {
            try {
                objM48constructorimpl = Result.m48constructorimpl(new JSONObject(jSONObject.toString()));
            } catch (Throwable th) {
                objM48constructorimpl = Result.m48constructorimpl(d.a(th));
            }
            JSONObject jSONObject3 = (JSONObject) (Result.m53isFailureimpl(objM48constructorimpl) ? null : objM48constructorimpl);
            if (jSONObject3 != null) {
                jSONObject = jSONObject3;
            }
            jSONObject2 = jSONObject;
        } else {
            jSONObject2 = null;
        }
        g.b(new h(pendingTrackEvent$EventType, this.f7803a, str, str2, jSONObject2, iTrackEventCallBack));
    }

    public final w8.b c() {
        Object value = this.f7805e.getValue();
        j.f(value, "<get-kvStore>(...)");
        return (w8.b) value;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void clearClientId() {
        if (a()) {
            this.f7812l = "";
            try {
                c().f("client_id", "");
                Result.m48constructorimpl(n.f10928a);
            } catch (Throwable th) {
                Result.m48constructorimpl(d.a(th));
            }
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void clearCustomClientId() {
        if (a()) {
            this.f7813m = "";
            try {
                c().f("custom_client_id", "");
                Result.m48constructorimpl(n.f10928a);
            } catch (Throwable th) {
                Result.m48constructorimpl(d.a(th));
            }
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void clearCustomHead() {
        if (a()) {
            this.f7807g = null;
            try {
                c().f("custom_head_json", "");
                Result.m48constructorimpl(n.f10928a);
            } catch (Throwable th) {
                Result.m48constructorimpl(d.a(th));
            }
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void clearUserId() {
        if (a()) {
            this.f7811k = "";
            try {
                c().f("user_id", "");
                Result.m48constructorimpl(n.f10928a);
            } catch (Throwable th) {
                Result.m48constructorimpl(d.a(th));
            }
        }
    }

    public abstract void d(i iVar);

    public abstract void e(OTrackEvent oTrackEvent, ITrackEventCallBack iTrackEventCallBack);

    @Override // com.oplus.drs.track.ITrackApi
    public final String getClientId() {
        if (this.f7812l == null) {
            this.f7812l = c().c("client_id", "");
        }
        String str = this.f7812l;
        return str == null ? "" : str;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final String getCustomClientId() {
        if (this.f7813m == null) {
            this.f7813m = c().c("custom_client_id", "");
        }
        String str = this.f7813m;
        return str == null ? "" : str;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final JSONObject getCustomHead() {
        Object objM48constructorimpl;
        if (this.f7807g == null) {
            String raw = c().c("custom_head_json", "");
            j.f(raw, "raw");
            JSONObject jSONObject = null;
            if (!o.h0(raw)) {
                try {
                    objM48constructorimpl = Result.m48constructorimpl(new JSONObject(raw));
                } catch (Throwable th) {
                    objM48constructorimpl = Result.m48constructorimpl(d.a(th));
                }
                jSONObject = (JSONObject) (Result.m53isFailureimpl(objM48constructorimpl) ? null : objM48constructorimpl);
            }
            this.f7807g = jSONObject;
        }
        JSONObject jSONObject2 = this.f7807g;
        return jSONObject2 == null ? new JSONObject() : jSONObject2;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final zb.a getExceptionProcess() {
        Object value = this.f7806f.getValue();
        j.f(value, "<get-collector>(...)");
        ac.f fVar = ((zb.b) value).f13812b;
        if (fVar != null) {
            return fVar.f229b;
        }
        return null;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final long getMaxCacheSize() {
        return this.f7810j;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void getStdId(sf.b callback) {
        j.g(callback, "callback");
        if (!a()) {
            callback.invoke(null);
            return;
        }
        e eVar = g0.f11138a;
        a0.p(this.c, ag.d.c, null, new BaseTrackImpl$getStdId$1(callback, null), 2);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final String getUserId() {
        if (this.f7811k == null) {
            this.f7811k = c().c("user_id", "");
        }
        String str = this.f7811k;
        return str == null ? "" : str;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final long id() {
        return this.f7803a;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final boolean init(TrackConfig config) {
        Object objM48constructorimpl;
        Object objM48constructorimpl2;
        String string;
        j.g(config, "config");
        synchronized (this) {
            Object obj = null;
            if (this.d) {
                com.oplus.drs.rom.sdk.comm.log.c.g(this.f7804b, "OBus-SDK has init before.", null, new Object[0]);
                return true;
            }
            try {
                com.oplus.drs.rom.sdk.comm.b appConfig = DrsSdkCore.getAppConfig();
                if (appConfig == null) {
                    throw new RuntimeException("static init first");
                }
                String first = config.getKeyAndSecret().getFirst();
                String second = config.getKeyAndSecret().getSecond();
                JSONObject jSONObject = new JSONObject();
                if (first == null || first.length() == 0) {
                    throw new IllegalArgumentException("appKey can't be empty");
                }
                if (second == null || second.length() == 0) {
                    throw new IllegalArgumentException("appSecret can't be empty");
                }
                JSONObject customHead = config.getCustomHead();
                if (customHead != null) {
                    jSONObject = customHead;
                }
                String channel = config.getChannel();
                String str = channel != null ? channel : "";
                config.getMaxCacheSize();
                i iVar = new i();
                iVar.f10448a = jSONObject;
                iVar.f10449b = str;
                iVar.c = first;
                iVar.d = second;
                d(iVar);
                this.f7807g = config.getCustomHead();
                this.f7808h = config.getChannel();
                this.f7810j = config.getMaxCacheSize();
                this.f7809i = config.getKeyAndSecret();
                this.f7814n = appConfig.f7686a;
                DrsSdkCore.setFeedbackRegion(appConfig.f7687b);
                try {
                    c().f("channel", this.f7808h);
                    w8.b bVarC = c();
                    JSONObject jSONObject2 = this.f7807g;
                    if (jSONObject2 == null || (string = jSONObject2.toString()) == null) {
                        string = "";
                    }
                    bVarC.f("custom_head_json", string);
                    w8.b bVarC2 = c();
                    String str2 = this.f7814n;
                    if (str2 == null) {
                        str2 = "";
                    }
                    bVarC2.f("region", str2);
                    Result.m48constructorimpl(n.f10928a);
                } catch (Throwable th) {
                    Result.m48constructorimpl(d.a(th));
                }
                this.d = true;
                com.oplus.drs.rom.sdk.comm.log.c.e(this.f7804b, "DrsSdk " + this.f7803a + " init success.", new Object[0]);
                nb.c.b();
                if (appConfig.f7695l) {
                    com.oplus.drs.track.legacy.d.b(a8.e.s(), appConfig, config, this.f7803a);
                } else {
                    com.oplus.drs.rom.sdk.comm.log.c.e(this.f7804b, "Legacy data migration disabled by config, skip startIfNeeded.", new Object[0]);
                }
                Context contextS = a8.e.s();
                try {
                    objM48constructorimpl = Result.m48constructorimpl(com.oplus.drs.rom.sdk.comm.util.c.e(contextS));
                } catch (Throwable th2) {
                    objM48constructorimpl = Result.m48constructorimpl(d.a(th2));
                }
                if (Result.m53isFailureimpl(objM48constructorimpl)) {
                    objM48constructorimpl = null;
                }
                String str3 = (String) objM48constructorimpl;
                try {
                    objM48constructorimpl2 = Result.m48constructorimpl(com.oplus.drs.rom.sdk.comm.util.c.h(contextS));
                } catch (Throwable th3) {
                    objM48constructorimpl2 = Result.m48constructorimpl(d.a(th3));
                }
                if (!Result.m53isFailureimpl(objM48constructorimpl2)) {
                    obj = objM48constructorimpl2;
                }
                x8.b.a(str3, (String) obj);
                x8.b.e(String.valueOf(this.f7803a));
                return true;
            } catch (Exception e3) {
                com.oplus.drs.rom.sdk.comm.log.c.c(this.f7804b, "DrsSdk inti failed", e3, new Object[0]);
                return false;
            }
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void removeExceptionProcess() {
        Object value = this.f7806f.getValue();
        j.f(value, "<get-collector>(...)");
        zb.b bVar = (zb.b) value;
        bVar.f13812b = null;
        ac.e eVarA = ac.e.a();
        synchronized (eVarA) {
            eVarA.c.remove(bVar);
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setClientId(String clientId) {
        j.g(clientId, "clientId");
        if (a()) {
            this.f7812l = clientId;
            try {
                c().f("client_id", clientId);
                Result.m48constructorimpl(n.f10928a);
            } catch (Throwable th) {
                Result.m48constructorimpl(d.a(th));
            }
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setCustomClientId(String customClientId) {
        j.g(customClientId, "customClientId");
        if (a()) {
            this.f7813m = customClientId;
            try {
                c().f("custom_client_id", customClientId);
                Result.m48constructorimpl(n.f10928a);
            } catch (Throwable th) {
                Result.m48constructorimpl(d.a(th));
            }
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setCustomHead(JSONObject customHead) {
        j.g(customHead, "customHead");
        if (a()) {
            this.f7807g = customHead;
            try {
                c().f("custom_head_json", customHead.toString());
                Result.m48constructorimpl(n.f10928a);
            } catch (Throwable th) {
                Result.m48constructorimpl(d.a(th));
            }
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setExceptionProcess(zb.a process) {
        j.g(process, "process");
        Object value = this.f7806f.getValue();
        j.f(value, "<get-collector>(...)");
        ((zb.b) value).a(process);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setFeedBackRegion(String feedbackRegion) {
        j.g(feedbackRegion, "feedbackRegion");
        DrsSdkCore.setFeedbackRegion(feedbackRegion);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setUserId(String userId) {
        j.g(userId, "userId");
        if (a()) {
            this.f7811k = userId;
            try {
                c().f("user_id", userId);
                Result.m48constructorimpl(n.f10928a);
            } catch (Throwable th) {
                Result.m48constructorimpl(d.a(th));
            }
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        track(eventGroup, eventId, new JSONObject(), (ITrackEventCallBack) null);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        track(eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerStart(String eventGroup, String eventId) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        if (!a()) {
            b(PendingTrackEvent$EventType.TRACK_TIMER_START, eventGroup, eventId, null, null);
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(eventGroup);
        String str = String.format("%s can't be empty", Arrays.copyOf(new Object[]{"eventGroup"}, 1));
        if (zIsEmpty) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str.toString());
            com.oplus.drs.rom.sdk.comm.log.c.c("Preconditions", illegalArgumentException.getLocalizedMessage(), illegalArgumentException, new Object[0]);
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(eventId);
        String str2 = String.format("%s can't be empty", Arrays.copyOf(new Object[]{DcsCompatEventConverter.EVT_EVENT_ID}, 1));
        if (zIsEmpty2) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(str2.toString());
            com.oplus.drs.rom.sdk.comm.log.c.c("Preconditions", illegalArgumentException2.getLocalizedMessage(), illegalArgumentException2, new Object[0]);
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        track(eventGroup, eventId, new JSONObject(), iTrackEventCallBack);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        track(eventGroup, eventId, new JSONObject(), iTrackEventCallBack);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, JSONObject jSONObject) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        track(eventGroup, eventId, jSONObject, (ITrackEventCallBack) null);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, JSONObject jSONObject) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        track(eventGroup, eventId, jSONObject, (ITrackEventCallBack) null);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, Map properties) throws JSONException {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        j.g(properties, "properties");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : properties.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        track(eventGroup, eventId, jSONObject);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, Map map) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        track(eventGroup, eventId, new JSONObject(map));
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, JSONObject jSONObject, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        track(eventGroup, eventId, jSONObject, iTrackEventCallBack);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, Map map, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        trackTimerEnd(eventGroup, eventId, new JSONObject(map), iTrackEventCallBack);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    /* JADX WARN: Code duplicated, block: B:55:0x0105  */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:58:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:0x010e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0110  */
    /* JADX WARN: Code duplicated, block: B:61:0x0112  */
    /* JADX WARN: Code duplicated, block: B:62:0x0114  */
    /* JADX WARN: Code duplicated, block: B:63:0x0116  */
    /* JADX WARN: Code duplicated, block: B:65:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x011f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0123  */
    /* JADX WARN: Code duplicated, block: B:72:0x0126  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    /* JADX WARN: Code duplicated, block: B:74:0x012c  */
    /* JADX WARN: Code duplicated, block: B:75:0x012f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0151  */
    /* JADX WARN: Code duplicated, block: B:82:0x0157  */
    /* JADX WARN: Code duplicated, block: B:87:0x016c  */
    /* JADX WARN: Code duplicated, block: B:92:0x017c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0186  */
    /* JADX WARN: Code duplicated, block: B:97:0x018c  */
    /* JADX WARN: Code duplicated, block: B:98:0x018f  */
    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, JSONObject jSONObject, ITrackEventCallBack iTrackEventCallBack) {
        String strC;
        String strC2;
        String str;
        Context contextS;
        Object objM48constructorimpl;
        String str2;
        Object objM48constructorimpl2;
        NetworkInfo networkInfo;
        String str3;
        OTrackEvent oTrackEventA;
        Context contextS2;
        String str4;
        String str5;
        PackageInfo packageInfoV;
        int i9;
        int type;
        int subtype;
        byte b4;
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        if (!a()) {
            b(PendingTrackEvent$EventType.TRACK, eventGroup, eventId, jSONObject, iTrackEventCallBack);
            return;
        }
        t9.b bVar = new t9.b(eventGroup, eventId, k.B(jSONObject), String.valueOf(this.f7803a), TrackType.OBUS, 4020800);
        String userId = getUserId();
        String customClientId = getCustomClientId();
        String clientId = getClientId();
        JSONObject customHead = getCustomHead();
        if (!o.h0(this.f7808h)) {
            strC = this.f7808h;
        } else {
            strC = c().c("channel", "");
        }
        String str6 = strC;
        String str7 = this.f7814n;
        try {
            try {
                if (str7 != null && !o.h0(str7)) {
                    strC2 = this.f7814n;
                    if (strC2 == null) {
                        str = "";
                    }
                    String feedbackRegion = DrsSdkCore.getFeedbackRegion();
                    j.f(feedbackRegion, "getFeedbackRegion()");
                    contextS = a8.e.s();
                    objM48constructorimpl = Result.m48constructorimpl(com.oplus.drs.rom.sdk.comm.util.c.e(contextS));
                    if (Result.m53isFailureimpl(objM48constructorimpl)) {
                        objM48constructorimpl = null;
                    }
                    str2 = (String) objM48constructorimpl;
                    objM48constructorimpl2 = Result.m48constructorimpl(com.oplus.drs.rom.sdk.comm.util.c.h(contextS));
                    String str8 = (String) (Result.m53isFailureimpl(objM48constructorimpl2) ? null : objM48constructorimpl2);
                    bVar.f13177z = userId;
                    bVar.A = customClientId;
                    bVar.f13174v = clientId;
                    bVar.f13175w = 0;
                    if (k.d == null) {
                        k.M(contextS);
                    }
                    networkInfo = k.d;
                    str3 = "UNKNOWN";
                    if (networkInfo != null && (networkInfo.isAvailable() || networkInfo.isConnected())) {
                        type = networkInfo.getType();
                        if (type == 1) {
                            subtype = -101;
                        } else if (type == 0) {
                            subtype = networkInfo.getSubtype();
                        } else {
                            subtype = 0;
                        }
                        if (subtype != -101) {
                            b4 = -101;
                        } else if (subtype != 20) {
                            switch (subtype) {
                                case 1:
                                case 2:
                                case 4:
                                case 7:
                                case 11:
                                    b4 = 1;
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                case 8:
                                case 9:
                                case 10:
                                case 12:
                                case 14:
                                case 15:
                                    b4 = 2;
                                    break;
                                case 13:
                                    b4 = 3;
                                    break;
                                default:
                                    b4 = 0;
                                    break;
                            }
                        } else {
                            b4 = 4;
                        }
                        if (b4 != -101) {
                            str3 = "WIFI";
                        } else if (b4 != 1) {
                            str3 = "2G";
                        } else if (b4 != 2) {
                            str3 = "3G";
                        } else if (b4 != 3) {
                            str3 = "4G";
                        } else if (b4 == 4) {
                            str3 = "5G";
                        }
                    }
                    bVar.f13176y = str3;
                    bVar.f13164l = (String) this.f7809i.getFirst();
                    bVar.f13165m = (String) this.f7809i.getSecond();
                    bVar.f13167o = str6;
                    bVar.f13166n = customHead;
                    bVar.B = str;
                    bVar.C = feedbackRegion;
                    if (str2 == null) {
                        str2 = "";
                    }
                    bVar.f13171s = str2;
                    bVar.f13172t = str8 != null ? str8 : "";
                    oTrackEventA = bVar.a();
                    contextS2 = a8.e.s();
                    str4 = oTrackEventA.pkgName;
                    if (str4 != null || str4.length() == 0) {
                        oTrackEventA.pkgName = contextS2.getPackageName();
                    }
                    str5 = oTrackEventA.pkgVersionName;
                    if (str5 != null || str5.length() == 0) {
                        oTrackEventA.pkgVersionName = hg.c.w(contextS2);
                    }
                    if (oTrackEventA.pkgVersionCode == 0) {
                        packageInfoV = hg.c.v(contextS2);
                        if (packageInfoV != null) {
                            i9 = packageInfoV.versionCode;
                        } else {
                            i9 = 0;
                        }
                        oTrackEventA.pkgVersionCode = i9;
                    }
                    e(oTrackEventA, iTrackEventCallBack);
                }
                strC2 = c().c("region", "");
                objM48constructorimpl = Result.m48constructorimpl(com.oplus.drs.rom.sdk.comm.util.c.e(contextS));
            } catch (Throwable th) {
                objM48constructorimpl = Result.m48constructorimpl(d.a(th));
            }
            objM48constructorimpl2 = Result.m48constructorimpl(com.oplus.drs.rom.sdk.comm.util.c.h(contextS));
        } catch (Throwable th2) {
            objM48constructorimpl2 = Result.m48constructorimpl(d.a(th2));
        }
        str = strC2;
        String feedbackRegion2 = DrsSdkCore.getFeedbackRegion();
        j.f(feedbackRegion2, "getFeedbackRegion()");
        contextS = a8.e.s();
        if (Result.m53isFailureimpl(objM48constructorimpl)) {
            objM48constructorimpl = null;
        }
        str2 = (String) objM48constructorimpl;
        String str9 = (String) (Result.m53isFailureimpl(objM48constructorimpl2) ? null : objM48constructorimpl2);
        bVar.f13177z = userId;
        bVar.A = customClientId;
        bVar.f13174v = clientId;
        bVar.f13175w = 0;
        if (k.d == null) {
            k.M(contextS);
        }
        networkInfo = k.d;
        str3 = "UNKNOWN";
        if (networkInfo != null) {
            type = networkInfo.getType();
            if (type == 1) {
                subtype = -101;
            } else if (type == 0) {
                subtype = networkInfo.getSubtype();
            } else {
                subtype = 0;
            }
            if (subtype != -101) {
                b4 = -101;
            } else if (subtype != 20) {
                switch (subtype) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        b4 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        b4 = 2;
                        break;
                    case 13:
                        b4 = 3;
                        break;
                    default:
                        b4 = 0;
                        break;
                }
            } else {
                b4 = 4;
            }
            if (b4 != -101) {
                str3 = "WIFI";
            } else if (b4 != 1) {
                str3 = "2G";
            } else if (b4 != 2) {
                str3 = "3G";
            } else if (b4 != 3) {
                str3 = "4G";
            } else if (b4 == 4) {
                str3 = "5G";
            }
        }
        bVar.f13176y = str3;
        bVar.f13164l = (String) this.f7809i.getFirst();
        bVar.f13165m = (String) this.f7809i.getSecond();
        bVar.f13167o = str6;
        bVar.f13166n = customHead;
        bVar.B = str;
        bVar.C = feedbackRegion2;
        if (str2 == null) {
            str2 = "";
        }
        bVar.f13171s = str2;
        bVar.f13172t = str9 != null ? str9 : "";
        oTrackEventA = bVar.a();
        contextS2 = a8.e.s();
        str4 = oTrackEventA.pkgName;
        if (str4 != null) {
            oTrackEventA.pkgName = contextS2.getPackageName();
        } else {
            oTrackEventA.pkgName = contextS2.getPackageName();
        }
        str5 = oTrackEventA.pkgVersionName;
        if (str5 != null) {
            oTrackEventA.pkgVersionName = hg.c.w(contextS2);
        } else {
            oTrackEventA.pkgVersionName = hg.c.w(contextS2);
        }
        if (oTrackEventA.pkgVersionCode == 0) {
            packageInfoV = hg.c.v(contextS2);
            if (packageInfoV != null) {
                i9 = packageInfoV.versionCode;
            } else {
                i9 = 0;
            }
            oTrackEventA.pkgVersionCode = i9;
        }
        e(oTrackEventA, iTrackEventCallBack);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, Map map, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        track(eventGroup, eventId, new JSONObject(map), iTrackEventCallBack);
    }
}
