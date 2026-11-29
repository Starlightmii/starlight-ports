package rb;

import com.oplus.drs.rom.sdk.comm.log.c;
import com.oplus.drs.track.ITrackApi;
import com.oplus.drs.track.ITrackEventCallBack;
import com.oplus.drs.track.TrackConfig;
import java.util.Map;
import kotlin.jvm.internal.j;
import org.json.JSONObject;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ITrackApi {
    @Override // com.oplus.drs.track.ITrackApi
    public final void clearClientId() {
        c.f("empty", "empty impl", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void clearCustomClientId() {
        c.f("empty", "empty impl", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void clearCustomHead() {
        c.f("empty", "empty impl", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void clearUserId() {
        c.f("empty", "empty impl", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void flush() {
        c.f("empty", "empty impl", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final String getClientId() {
        c.f("empty", "empty impl, get getClientId", new Object[0]);
        return null;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final String getCustomClientId() {
        c.f("empty", "empty impl", new Object[0]);
        return null;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final JSONObject getCustomHead() {
        c.f("empty", "empty impl", new Object[0]);
        return new JSONObject();
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final zb.a getExceptionProcess() {
        c.f("empty", "empty impl", new Object[0]);
        return null;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final long getMaxCacheSize() {
        return 33554432L;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void getStdId(b callback) {
        j.g(callback, "callback");
        c.f("empty", "empty impl, get StdId", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final String getUserId() {
        c.f("empty", "empty impl", new Object[0]);
        return null;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final long id() {
        return kotlin.random.c.Default.nextLong();
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final boolean init(TrackConfig config) {
        j.g(config, "config");
        return true;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void removeExceptionProcess() {
        c.f("empty", "empty impl", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setClientId(String clientId) {
        j.g(clientId, "clientId");
        c.f("empty", "empty impl, set StdId", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setCustomClientId(String customClientId) {
        j.g(customClientId, "customClientId");
        c.f("empty", "empty impl", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setCustomHead(JSONObject customHead) {
        j.g(customHead, "customHead");
        c.f("empty", "empty impl", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setExceptionProcess(zb.a process) {
        j.g(process, "process");
        c.f("empty", "empty impl", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setFeedBackRegion(String feedbackRegion) {
        j.g(feedbackRegion, "feedbackRegion");
        c.f("empty", "empty impl", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setUserId(String userId) {
        j.g(userId, "userId");
        c.f("empty", "empty impl", new Object[0]);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        c.f("empty", "empty impl, track group=%s, eventId=%s", eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        c.f("empty", "empty impl, track time end, group=%s, eventId=%s", eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerStart(String eventGroup, String eventId) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        c.f("empty", "empty impl, track time start, group=%s, eventId=%s", eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        c.f("empty", "empty impl, track group=%s, eventId=%s", eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        c.f("empty", "empty impl, track time end, group=%s, eventId=%s", eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, JSONObject jSONObject) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        c.f("empty", "empty impl, track group=%s, eventId=%s", eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, Map properties) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        j.g(properties, "properties");
        c.f("empty", "empty impl, track group=%s, eventId=%s", eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, JSONObject jSONObject) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        c.f("empty", "empty impl, track time end, group=%s, eventId=%s", eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, JSONObject jSONObject, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        c.f("empty", "empty impl, track group=%s, eventId=%s", eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, Map map) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        c.f("empty", "empty impl, track time end, group=%s, eventId=%s", eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, Map map, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        c.f("empty", "empty impl, track group=%s, eventId=%s", eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, JSONObject jSONObject, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        c.f("empty", "empty impl, track time end, group=%s, eventId=%s", eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, Map map, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        c.f("empty", "empty impl, track time end, group=%s, eventId=%s", eventGroup, eventId);
    }
}
