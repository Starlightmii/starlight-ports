package com.oplus.drs.track.routing.remote;

import android.util.Log;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.track.ITrackEventCallBack;
import java.util.List;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.oplus.drs.rom.sdk.comm.c, r9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OTrackEvent f7879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ITrackEventCallBack f7880b;

    public /* synthetic */ b(OTrackEvent oTrackEvent, ITrackEventCallBack iTrackEventCallBack) {
        this.f7879a = oTrackEvent;
        this.f7880b = iTrackEventCallBack;
    }

    @Override // r9.a
    public void a(List list, List list2) {
        List list3;
        List list4 = list;
        boolean z10 = (list4 == null || list4.isEmpty() || ((list3 = list2) != null && !list3.isEmpty())) ? false : true;
        OTrackEvent oTrackEvent = this.f7879a;
        if (z10) {
            Log.d("DirectTrackApiImpl", "Direct track event success: eventGroup=" + oTrackEvent.getEventGroup() + ", eventId=" + oTrackEvent.getEventId());
        } else {
            Log.e("DirectTrackApiImpl", "Direct track event failed: eventGroup=" + oTrackEvent.getEventGroup() + ", eventId=" + oTrackEvent.getEventId());
        }
        ITrackEventCallBack iTrackEventCallBack = this.f7880b;
        if (iTrackEventCallBack != null) {
            String eventGroup = oTrackEvent.getEventGroup();
            j.f(eventGroup, "oTrackEvent.eventGroup");
            String eventId = oTrackEvent.getEventId();
            j.f(eventId, "oTrackEvent.eventId");
            iTrackEventCallBack.onTrackEvent(eventGroup, eventId, z10);
        }
    }

    @Override // com.oplus.drs.rom.sdk.comm.c
    public void d(String str) {
        OTrackEvent oTrackEvent = this.f7879a;
        com.oplus.drs.rom.sdk.comm.log.c.c("DRSTrackImpl", "Track event failed: eventGroup=%s, eventId=%s, errorCode=%d, message=%s", null, oTrackEvent.getEventGroup(), oTrackEvent.getEventId(), -1, str);
        ITrackEventCallBack iTrackEventCallBack = this.f7880b;
        if (iTrackEventCallBack != null) {
            String eventGroup = oTrackEvent.getEventGroup();
            j.f(eventGroup, "oTrackEvent.eventGroup");
            String eventId = oTrackEvent.getEventId();
            j.f(eventId, "oTrackEvent.eventId");
            iTrackEventCallBack.onTrackEvent(eventGroup, eventId, false);
        }
    }

    @Override // com.oplus.drs.rom.sdk.comm.c
    public void f(long j2) {
        OTrackEvent oTrackEvent = this.f7879a;
        com.oplus.drs.rom.sdk.comm.log.c.b("DRSTrackImpl", "Track event success: eventGroup=%s, eventId=%s, dataId=%d", oTrackEvent.getEventGroup(), oTrackEvent.getEventId(), Long.valueOf(j2));
        ITrackEventCallBack iTrackEventCallBack = this.f7880b;
        if (iTrackEventCallBack != null) {
            String eventGroup = oTrackEvent.getEventGroup();
            j.f(eventGroup, "oTrackEvent.eventGroup");
            String eventId = oTrackEvent.getEventId();
            j.f(eventId, "oTrackEvent.eventId");
            iTrackEventCallBack.onTrackEvent(eventGroup, eventId, true);
        }
    }
}
