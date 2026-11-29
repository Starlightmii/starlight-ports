package com.oplus.drs.rom.sdk.comm;

import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import hd.q;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import jc.i;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ScheduledExecutorService f7707i = Executors.newSingleThreadScheduledExecutor(new com.heytap.nearx.tangramconfig.datasource.task.a(1));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f7709b;
    public oa.b c;
    public ya.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f7710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TrackType f7711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i6.e f7713h;

    public static void b(OTrackEvent oTrackEvent) {
        try {
            String str = oTrackEvent.pkgName;
            if (str == null || str.isEmpty()) {
                oTrackEvent.pkgName = a8.e.s().getPackageName();
            }
            String str2 = oTrackEvent.duid;
            if (str2 == null || str2.isEmpty()) {
                oTrackEvent.duid = com.oplus.drs.rom.sdk.comm.util.c.e(a8.e.s());
            }
            String str3 = oTrackEvent.ouid;
            if (str3 == null || str3.isEmpty()) {
                oTrackEvent.ouid = com.oplus.drs.rom.sdk.comm.util.c.h(a8.e.s());
            }
            if (c(oTrackEvent.duid) || c(oTrackEvent.ouid)) {
                com.oplus.drs.rom.sdk.comm.util.c.d(a8.e.s());
                if (c(oTrackEvent.duid)) {
                    oTrackEvent.duid = com.oplus.drs.rom.sdk.comm.util.c.e(a8.e.s());
                }
                if (c(oTrackEvent.ouid)) {
                    oTrackEvent.ouid = com.oplus.drs.rom.sdk.comm.util.c.h(a8.e.s());
                }
            }
            String str4 = "fillFieldsForRuleCheck: appId=" + oTrackEvent.app_id + ", duid=" + oTrackEvent.duid + ", ouid=" + oTrackEvent.ouid;
            if (v8.d.c()) {
                v8.d.d(3, "DRS_SDK_COMMON_DrsTrackImpl", str4, null);
            }
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_DrsTrackImpl", "fillFieldsForRuleCheck failed: %s", null, th.getMessage());
        }
    }

    public static boolean c(String str) {
        return str == null || str.isEmpty() || "0000".equals(str);
    }

    public static String d(String str) {
        if (str == null || str.isEmpty()) {
            return "(empty)";
        }
        if (str.length() <= 8) {
            return str;
        }
        return "***" + str.substring(str.length() - 8);
    }

    public final void a(OTrackEvent oTrackEvent, c cVar) {
        long jI;
        ya.c cVar2;
        JSONObject jSONObject;
        if (!this.f7712g) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsTrackImpl", "DrsTrack not initialized, appId=%s", null, oTrackEvent.app_id);
            cVar.d("DrsTrack not initialized");
            return;
        }
        try {
            if (this.f7709b != null) {
                String str = oTrackEvent.app_key;
                if (str == null || str.isEmpty()) {
                    oTrackEvent.app_key = (String) this.f7709b.c;
                }
                String str2 = oTrackEvent.app_secret;
                if (str2 == null || str2.isEmpty()) {
                    oTrackEvent.app_secret = (String) this.f7709b.d;
                }
                String str3 = oTrackEvent.channel;
                if (str3 == null || str3.isEmpty()) {
                    oTrackEvent.channel = (String) this.f7709b.f10449b;
                }
                if (oTrackEvent.custom_header == null && (jSONObject = (JSONObject) this.f7709b.f10448a) != null) {
                    oTrackEvent.custom_header = jSONObject;
                }
            }
            String str4 = oTrackEvent.duid;
            b(oTrackEvent);
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_DrsTrackImpl", "commitData prefilter check, appId=%s, group=%s, eventId=%s, duidBefore=%s, duidAfter=%s", oTrackEvent.app_id, oTrackEvent.event_group, oTrackEvent.event_id, d(str4), d(oTrackEvent.duid));
            ScheduledExecutorService scheduledExecutorService = va.f.f13445h;
            va.f fVar = va.d.f13439a;
            fVar.getClass();
            if (!fVar.l(oTrackEvent.app_id, oTrackEvent.event_group, oTrackEvent.event_id, oTrackEvent.duid)) {
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_DrsTrackImpl", "Event filtered before cache, appId=%s, group=%s, eventId=%s, duid=%s", oTrackEvent.app_id, oTrackEvent.event_group, oTrackEvent.event_id, d(oTrackEvent.duid));
                cVar.f(0L);
                return;
            }
            q qVar = this.f7710e;
            if (qVar != null) {
                jI = qVar.i(oTrackEvent);
            } else {
                long jL = this.c.l(oTrackEvent);
                if (jL > 0 && (cVar2 = this.d) != null) {
                    cVar2.f();
                }
                jI = jL;
            }
            if (jI > 0) {
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_DrsTrackImpl", "Data committed successfully: id=%s", Long.valueOf(jI));
                cVar.f(jI);
            } else {
                com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsTrackImpl", "Failed to commit event", null, new Object[0]);
                cVar.d("Failed to write event to cache");
            }
        } catch (Exception e3) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsTrackImpl", "Commit event exception", e3, new Object[0]);
            cVar.d("Exception: " + e3.getMessage());
        }
    }
}
