package r9;

import android.text.TextUtils;
import com.oplus.drs.core.model.OTrackEvent;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OTrackEvent f12792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f12793b = -1;
    public boolean c = false;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient JSONObject f12794e;

    public b(OTrackEvent oTrackEvent) {
        this.f12792a = oTrackEvent;
        this.d = oTrackEvent != null ? oTrackEvent.uuid : null;
    }

    public final String a() {
        OTrackEvent oTrackEvent = this.f12792a;
        if (oTrackEvent != null) {
            return oTrackEvent.app_id;
        }
        return null;
    }

    public final String b() {
        OTrackEvent oTrackEvent = this.f12792a;
        if (oTrackEvent != null) {
            return oTrackEvent.event_group;
        }
        return null;
    }

    public final long c() {
        OTrackEvent oTrackEvent = this.f12792a;
        if (oTrackEvent != null) {
            return oTrackEvent.event_time;
        }
        return 0L;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IpcRequest{appId=");
        sb2.append(a());
        sb2.append(", key='");
        OTrackEvent oTrackEvent = this.f12792a;
        sb2.append(oTrackEvent != null ? oTrackEvent.app_key : null);
        sb2.append("', secret='");
        sb2.append(TextUtils.isEmpty(oTrackEvent != null ? oTrackEvent.app_secret : null) ? "" : "***");
        sb2.append("', channel='");
        sb2.append(oTrackEvent != null ? oTrackEvent.channel : null);
        sb2.append("', eventGroup='");
        sb2.append(b());
        sb2.append("', eventId='");
        sb2.append(oTrackEvent != null ? oTrackEvent.event_id : null);
        sb2.append("', callinPkg='");
        sb2.append(oTrackEvent != null ? oTrackEvent.pkgName : null);
        sb2.append("', sequenceNumber=");
        sb2.append(this.f12793b);
        sb2.append(", eventTime=");
        sb2.append(c());
        sb2.append(", timeType=");
        return dc.a.g(sb2, oTrackEvent != null ? oTrackEvent.event_time_type : 0, '}');
    }
}
