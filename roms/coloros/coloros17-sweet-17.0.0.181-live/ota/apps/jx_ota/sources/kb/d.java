package kb;

import com.oplus.drs.track.ITrackApi;
import com.oplus.drs.track.ITrackApiDelegate;
import com.oplus.drs.track.ITrackEventCallBack;
import com.oplus.drs.track.TrackApi;
import com.oplus.drs.track.TrackConfig;
import java.util.Map;
import kotlin.jvm.internal.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements ITrackApi, ITrackApiDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ITrackApi f10791a;

    public d(ITrackApi delegate) {
        j.g(delegate, "delegate");
        this.f10791a = delegate;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void clearClientId() {
        this.f10791a.clearClientId();
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void clearCustomClientId() {
        this.f10791a.clearCustomClientId();
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void clearCustomHead() {
        this.f10791a.clearCustomHead();
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void clearUserId() {
        this.f10791a.clearUserId();
    }

    @Override // com.oplus.drs.track.ITrackApiDelegate
    public ITrackApi delegator() {
        return this.f10791a;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void flush() {
        this.f10791a.flush();
    }

    @Override // com.oplus.drs.track.ITrackApi
    public String getClientId() {
        return this.f10791a.getClientId();
    }

    @Override // com.oplus.drs.track.ITrackApi
    public String getCustomClientId() {
        return this.f10791a.getCustomClientId();
    }

    @Override // com.oplus.drs.track.ITrackApi
    public JSONObject getCustomHead() {
        return this.f10791a.getCustomHead();
    }

    public final ITrackApi getDelegate$obus_sdk_release() {
        return this.f10791a;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public zb.a getExceptionProcess() {
        return this.f10791a.getExceptionProcess();
    }

    @Override // com.oplus.drs.track.ITrackApi
    public long getMaxCacheSize() {
        return this.f10791a.getMaxCacheSize();
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void getStdId(sf.b callback) {
        j.g(callback, "callback");
        this.f10791a.getStdId(callback);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public String getUserId() {
        return this.f10791a.getUserId();
    }

    @Override // com.oplus.drs.track.ITrackApi
    public long id() {
        return this.f10791a.id();
    }

    public boolean init(TrackApi.Config config) {
        j.g(config, "config");
        return init(config.toTrackConfig$obus_sdk_release());
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void removeExceptionProcess() {
        this.f10791a.removeExceptionProcess();
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void setClientId(String clientId) {
        j.g(clientId, "clientId");
        this.f10791a.setClientId(clientId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void setCustomClientId(String customClientId) {
        j.g(customClientId, "customClientId");
        this.f10791a.setCustomClientId(customClientId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void setCustomHead(JSONObject customHead) {
        j.g(customHead, "customHead");
        this.f10791a.setCustomHead(customHead);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void setExceptionProcess(zb.a process) {
        j.g(process, "process");
        this.f10791a.setExceptionProcess(process);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void setFeedBackRegion(String feedbackRegion) {
        j.g(feedbackRegion, "feedbackRegion");
        this.f10791a.setFeedBackRegion(feedbackRegion);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void setUserId(String userId) {
        j.g(userId, "userId");
        this.f10791a.setUserId(userId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void track(String eventGroup, String eventId) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        this.f10791a.track(eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void trackTimerEnd(String eventGroup, String eventId) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        this.f10791a.trackTimerEnd(eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void trackTimerStart(String eventGroup, String eventId) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        this.f10791a.trackTimerStart(eventGroup, eventId);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public boolean init(TrackConfig config) {
        j.g(config, "config");
        return this.f10791a.init(config);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void track(String eventGroup, String eventId, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        this.f10791a.track(eventGroup, eventId, iTrackEventCallBack);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void trackTimerEnd(String eventGroup, String eventId, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        this.f10791a.trackTimerEnd(eventGroup, eventId, iTrackEventCallBack);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void track(String eventGroup, String eventId, JSONObject jSONObject) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        this.f10791a.track(eventGroup, eventId, jSONObject);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void trackTimerEnd(String eventGroup, String eventId, JSONObject jSONObject) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        this.f10791a.trackTimerEnd(eventGroup, eventId, jSONObject);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void track(String eventGroup, String eventId, Map<String, ? extends Object> properties) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        j.g(properties, "properties");
        this.f10791a.track(eventGroup, eventId, properties);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void trackTimerEnd(String eventGroup, String eventId, Map<String, ? extends Object> map) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        this.f10791a.trackTimerEnd(eventGroup, eventId, map);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void track(String eventGroup, String eventId, JSONObject jSONObject, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        this.f10791a.track(eventGroup, eventId, jSONObject, iTrackEventCallBack);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void trackTimerEnd(String eventGroup, String eventId, JSONObject jSONObject, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        this.f10791a.trackTimerEnd(eventGroup, eventId, jSONObject, iTrackEventCallBack);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void track(String eventGroup, String eventId, Map<String, ? extends Object> map, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        this.f10791a.track(eventGroup, eventId, map, iTrackEventCallBack);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public void trackTimerEnd(String eventGroup, String eventId, Map<String, ? extends Object> map, ITrackEventCallBack iTrackEventCallBack) {
        j.g(eventGroup, "eventGroup");
        j.g(eventId, "eventId");
        this.f10791a.trackTimerEnd(eventGroup, eventId, map, iTrackEventCallBack);
    }
}
