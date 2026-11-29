package com.oplus.drs.track;

import com.heytap.backup.sdk.common.utils.Constants;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0011\u0010\u0015J)\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u0011\u0010\u0018J3\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0019H&¢\u0006\u0004\b\u0011\u0010\u001aJ3\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0011\u0010\u001bJ?\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0011\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH&¢\u0006\u0004\b\u001d\u0010\u0012J\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH&¢\u0006\u0004\b\u001e\u0010\u0012J)\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u001e\u0010\u0015J)\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u001e\u0010\u0018J5\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019H&¢\u0006\u0004\b\u001e\u0010\u001aJ3\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u001e\u0010\u001bJ?\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u001e\u0010\u001cJ%\u0010\"\u001a\u00020\u000b2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u000b0\u001fH&¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000eH&¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000bH&¢\u0006\u0004\b)\u0010\rJ\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000eH&¢\u0006\u0004\b+\u0010&J\u0011\u0010,\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b,\u0010(J\u000f\u0010-\u001a\u00020\u000bH&¢\u0006\u0004\b-\u0010\rJ\u0017\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000eH&¢\u0006\u0004\b/\u0010&J\u0011\u00100\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b0\u0010(J\u000f\u00101\u001a\u00020\u000bH&¢\u0006\u0004\b1\u0010\rJ\u0017\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u0016H&¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0016H&¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000bH&¢\u0006\u0004\b7\u0010\rJ\u0017\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000eH&¢\u0006\u0004\b9\u0010&J\u0017\u0010<\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020:H&¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u000bH&¢\u0006\u0004\b>\u0010\rJ\u0011\u0010?\u001a\u0004\u0018\u00010:H&¢\u0006\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lcom/oplus/drs/track/ITrackApi;", "", "Lcom/oplus/drs/track/TrackConfig;", Constants.MessagerConstants.CONFIG_KEY, "", "init", "(Lcom/oplus/drs/track/TrackConfig;)Z", "", com.heytap.msp.okipc.Constants.ID, "()J", "getMaxCacheSize", "Lkotlin/n;", "flush", "()V", "", "eventGroup", DcsCompatEventConverter.EVT_EVENT_ID, "track", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/oplus/drs/track/ITrackEventCallBack;", "callBack", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/drs/track/ITrackEventCallBack;)V", "Lorg/json/JSONObject;", "properties", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/oplus/drs/track/ITrackEventCallBack;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/oplus/drs/track/ITrackEventCallBack;)V", "trackTimerStart", "trackTimerEnd", "Lkotlin/Function1;", "Lcom/oplus/drs/track/StdId;", "callback", "getStdId", "(Lsf/b;)V", "clientId", "setClientId", "(Ljava/lang/String;)V", "getClientId", "()Ljava/lang/String;", "clearClientId", "userId", "setUserId", "getUserId", "clearUserId", "customClientId", "setCustomClientId", "getCustomClientId", "clearCustomClientId", "customHead", "setCustomHead", "(Lorg/json/JSONObject;)V", "getCustomHead", "()Lorg/json/JSONObject;", "clearCustomHead", "feedbackRegion", "setFeedBackRegion", "Lzb/a;", "process", "setExceptionProcess", "(Lzb/a;)V", "removeExceptionProcess", "getExceptionProcess", "()Lzb/a;", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ITrackApi {
    void clearClientId();

    void clearCustomClientId();

    void clearCustomHead();

    void clearUserId();

    void flush();

    String getClientId();

    String getCustomClientId();

    JSONObject getCustomHead();

    zb.a getExceptionProcess();

    long getMaxCacheSize();

    void getStdId(b callback);

    String getUserId();

    long id();

    boolean init(TrackConfig config);

    void removeExceptionProcess();

    void setClientId(String clientId);

    void setCustomClientId(String customClientId);

    void setCustomHead(JSONObject customHead);

    void setExceptionProcess(zb.a process);

    void setFeedBackRegion(String feedbackRegion);

    void setUserId(String userId);

    void track(String eventGroup, String eventId);

    void track(String eventGroup, String eventId, ITrackEventCallBack callBack);

    void track(String eventGroup, String eventId, Map<String, ? extends Object> properties);

    void track(String eventGroup, String eventId, Map<String, ? extends Object> properties, ITrackEventCallBack callBack);

    void track(String eventGroup, String eventId, JSONObject properties);

    void track(String eventGroup, String eventId, JSONObject properties, ITrackEventCallBack callBack);

    void trackTimerEnd(String eventGroup, String eventId);

    void trackTimerEnd(String eventGroup, String eventId, ITrackEventCallBack callBack);

    void trackTimerEnd(String eventGroup, String eventId, Map<String, ? extends Object> properties);

    void trackTimerEnd(String eventGroup, String eventId, Map<String, ? extends Object> properties, ITrackEventCallBack callBack);

    void trackTimerEnd(String eventGroup, String eventId, JSONObject properties);

    void trackTimerEnd(String eventGroup, String eventId, JSONObject properties, ITrackEventCallBack callBack);

    void trackTimerStart(String eventGroup, String eventId);
}
