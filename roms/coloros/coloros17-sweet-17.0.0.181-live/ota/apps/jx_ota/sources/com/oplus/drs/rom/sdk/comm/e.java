package com.oplus.drs.rom.sdk.comm;

import android.util.Pair;
import androidx.appcompat.app.l0;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.rom.sdk.comm.router.IpcChannelChooser$Transport;
import com.oplus.drs.rom.sdk.comm.router.IpcChannelDispatcher$RtSendOutcome;
import fa.j;
import hd.q;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f7701b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f7702a;

    public e(String str) {
        f fVar = new f();
        fVar.f7712g = false;
        fVar.f7713h = new i6.e(14);
        fVar.f7708a = str;
        this.f7702a = fVar;
    }

    public final void a(OTrackEvent oTrackEvent, a8.d dVar) {
        IpcChannelChooser$Transport ipcChannelChooser$TransportA;
        JSONObject jSONObject;
        f fVar = this.f7702a;
        if (!fVar.f7712g) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsTrackImpl", "commitRealtimeData: not initialized, appId=%s", null, oTrackEvent.app_id);
            dVar.d("DrsTrack not initialized");
            return;
        }
        if (!u4.d.Q(a8.e.s(), "ff_sdk_rt_direct_ipc", true)) {
            fVar.a(oTrackEvent, dVar);
            return;
        }
        try {
            if (fVar.f7709b != null) {
                String str = oTrackEvent.app_key;
                if (str == null || str.isEmpty()) {
                    oTrackEvent.app_key = (String) fVar.f7709b.c;
                }
                String str2 = oTrackEvent.app_secret;
                if (str2 == null || str2.isEmpty()) {
                    oTrackEvent.app_secret = (String) fVar.f7709b.d;
                }
                String str3 = oTrackEvent.channel;
                if (str3 == null || str3.isEmpty()) {
                    oTrackEvent.channel = (String) fVar.f7709b.f10449b;
                }
                if (oTrackEvent.custom_header == null && (jSONObject = (JSONObject) fVar.f7709b.f10448a) != null) {
                    oTrackEvent.custom_header = jSONObject;
                }
            }
            f.b(oTrackEvent);
            String str4 = oTrackEvent.uuid;
            if (str4 == null || str4.isEmpty()) {
                oTrackEvent.uuid = UUID.randomUUID().toString();
            }
            OTrackEvent oTrackEventFromJson = OTrackEvent.fromJson(oTrackEvent.toJson());
            if (oTrackEventFromJson == null) {
                fVar.a(oTrackEvent, dVar);
                return;
            }
            if (u4.d.Q(a8.e.s(), "ff_shared_ntp_in_sdk", true)) {
                Pair pairB = com.oplus.drs.base.ntp.b.f7378a.b();
                oTrackEventFromJson.event_time = ((Long) pairB.first).longValue();
                oTrackEventFromJson.event_time_type = ((Integer) pairB.second).intValue();
            }
            if (fVar.f7710e != null && ((ipcChannelChooser$TransportA = ua.a.c(a8.e.s(), fVar.f7711f).a()) == IpcChannelChooser$Transport.PROVIDER_NEW || ipcChannelChooser$TransportA == IpcChannelChooser$Transport.LOCAL_STANDALONE || ipcChannelChooser$TransportA == IpcChannelChooser$Transport.LOCAL_PROVIDER)) {
                if (fVar.f7710e.v(oTrackEventFromJson, ipcChannelChooser$TransportA) == IpcChannelDispatcher$RtSendOutcome.FALLBACK_FAILED) {
                    dVar.d("RT fast-path failed and DB fallback failed");
                    return;
                } else {
                    dVar.f(0L);
                    return;
                }
            }
            byte[] bytes = ("[" + oTrackEventFromJson.toJson() + "]").getBytes(StandardCharsets.UTF_8);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ScheduledFuture[] scheduledFutureArr = new ScheduledFuture[1];
            bf.b bVar = new bf.b(fVar, scheduledFutureArr, oTrackEvent, dVar, 4);
            ScheduledExecutorService scheduledExecutorService = sa.d.f13051g;
            sa.d dVar2 = sa.c.f13050a;
            sc.b bVar2 = new sc.b(atomicBoolean, scheduledFutureArr, oTrackEventFromJson, dVar, bVar);
            dVar2.getClass();
            if (bytes == null || bytes.length == 0) {
                bVar2.j(null);
            } else {
                dVar2.d("/trackRt", bytes, new k9.a(27)).enqueue(new j(bVar2, 10));
            }
            scheduledFutureArr[0] = f.f7707i.schedule(new l0(18, atomicBoolean, bVar), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e3) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsTrackImpl", "commitRealtimeData exception, fallback to batch", e3, new Object[0]);
            fVar.a(oTrackEvent, dVar);
        }
    }

    public final void b() {
        f fVar = this.f7702a;
        q qVar = fVar.f7710e;
        if (qVar == null) {
            ya.c cVar = fVar.d;
            if (cVar != null) {
                cVar.f();
                return;
            }
            return;
        }
        int i9 = ua.b.f13316a[((ua.a) qVar.c).a().ordinal()];
        if (i9 == 1) {
            ((wa.b) qVar.d).c();
            return;
        }
        w9.a aVar = (w9.a) qVar.f9690i;
        if (i9 == 3) {
            sc.b bVar = (sc.b) qVar.f9687f;
            if (bVar != null) {
                bVar.n();
                return;
            } else {
                if (aVar != null) {
                    aVar.p();
                    return;
                }
                return;
            }
        }
        if (i9 != 4) {
            if (aVar != null) {
                aVar.p();
                return;
            }
            return;
        }
        xa.c cVar2 = (xa.c) qVar.f9688g;
        if (cVar2 != null) {
            cVar2.c();
        } else if (aVar != null) {
            aVar.p();
        }
    }
}
