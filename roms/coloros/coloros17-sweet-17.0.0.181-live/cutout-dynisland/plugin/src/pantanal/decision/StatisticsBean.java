package pantanal.decision;

import android.util.ArrayMap;
import com.heytap.log.a;
import com.oplus.channel.server.utils.LogUtil;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.Result;
import kotlin.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class StatisticsBean {
    public static final Companion Companion = new Companion(null);
    private static final String KEY_CARD_TYPE = "cardType";
    private static final String KEY_ENTRY_TYPE = "entryType";
    private static final String KEY_EVENT_CODE = "eventCode";
    private static final String KEY_EXPOSE_ID = "exposeID";
    private static final String KEY_EXPOSURE_DURATION = "exposureTime";
    private static final String KEY_EXTRAS = "extras";
    private static final String KEY_FINAL_RANK = "finalRank";
    private static final String KEY_SERVICE_ID = "serviceId";
    private static final String KEY_TIMESTAMP = "timeStamp";
    private static final String TAG = "StatisticsBean";
    private final int cardType;
    private final int eventCode;
    private final Long exposeDuration;
    private final String exposeId;
    private final ArrayMap<String, Object> extras;
    private final int finalRank;
    private ServiceInfo originServiceInfo;
    private final String serviceId;
    private final long timestamp;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public StatisticsBean(String exposeId, String serviceId, long j, int i, int i2, Long l, int i3, ArrayMap<String, Object> arrayMap, ServiceInfo serviceInfo) {
        Intrinsics.checkNotNullParameter(exposeId, "exposeId");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        this.exposeId = exposeId;
        this.serviceId = serviceId;
        this.timestamp = j;
        this.eventCode = i;
        this.cardType = i2;
        this.exposeDuration = l;
        this.finalRank = i3;
        this.extras = arrayMap;
        this.originServiceInfo = serviceInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StatisticsBean copy$default(StatisticsBean statisticsBean, String str, String str2, long j, int i, int i2, Long l, int i3, ArrayMap arrayMap, ServiceInfo serviceInfo, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = statisticsBean.exposeId;
        }
        if ((i4 & 2) != 0) {
            str2 = statisticsBean.serviceId;
        }
        if ((i4 & 4) != 0) {
            j = statisticsBean.timestamp;
        }
        if ((i4 & 8) != 0) {
            i = statisticsBean.eventCode;
        }
        if ((i4 & 16) != 0) {
            i2 = statisticsBean.cardType;
        }
        if ((i4 & 32) != 0) {
            l = statisticsBean.exposeDuration;
        }
        if ((i4 & 64) != 0) {
            i3 = statisticsBean.finalRank;
        }
        if ((i4 & 128) != 0) {
            arrayMap = statisticsBean.extras;
        }
        if ((i4 & 256) != 0) {
            serviceInfo = statisticsBean.originServiceInfo;
        }
        ArrayMap arrayMap2 = arrayMap;
        ServiceInfo serviceInfo2 = serviceInfo;
        long j2 = j;
        return statisticsBean.copy(str, str2, j2, i, i2, l, i3, arrayMap2, serviceInfo2);
    }

    public final String component1() {
        return this.exposeId;
    }

    public final String component2() {
        return this.serviceId;
    }

    public final long component3() {
        return this.timestamp;
    }

    public final int component4() {
        return this.eventCode;
    }

    public final int component5() {
        return this.cardType;
    }

    public final Long component6() {
        return this.exposeDuration;
    }

    public final int component7() {
        return this.finalRank;
    }

    public final ArrayMap<String, Object> component8() {
        return this.extras;
    }

    public final ServiceInfo component9() {
        return this.originServiceInfo;
    }

    public final StatisticsBean copy(String exposeId, String serviceId, long j, int i, int i2, Long l, int i3, ArrayMap<String, Object> arrayMap, ServiceInfo serviceInfo) {
        Intrinsics.checkNotNullParameter(exposeId, "exposeId");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        return new StatisticsBean(exposeId, serviceId, j, i, i2, l, i3, arrayMap, serviceInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatisticsBean)) {
            return false;
        }
        StatisticsBean statisticsBean = (StatisticsBean) obj;
        return Intrinsics.areEqual(this.exposeId, statisticsBean.exposeId) && Intrinsics.areEqual(this.serviceId, statisticsBean.serviceId) && this.timestamp == statisticsBean.timestamp && this.eventCode == statisticsBean.eventCode && this.cardType == statisticsBean.cardType && Intrinsics.areEqual(this.exposeDuration, statisticsBean.exposeDuration) && this.finalRank == statisticsBean.finalRank && Intrinsics.areEqual(this.extras, statisticsBean.extras) && Intrinsics.areEqual(this.originServiceInfo, statisticsBean.originServiceInfo);
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final int getEventCode() {
        return this.eventCode;
    }

    public final Long getExposeDuration() {
        return this.exposeDuration;
    }

    public final String getExposeId() {
        return this.exposeId;
    }

    public final ArrayMap<String, Object> getExtras() {
        return this.extras;
    }

    public final int getFinalRank() {
        return this.finalRank;
    }

    public final ServiceInfo getOriginServiceInfo() {
        return this.originServiceInfo;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iC = a.c(this.cardType, a.c(this.eventCode, AbstractC0517rj.c(this.timestamp, AbstractC0517rj.b(this.exposeId.hashCode() * 31, 31, this.serviceId), 31), 31), 31);
        Long l = this.exposeDuration;
        int iC2 = a.c(this.finalRank, (iC + (l == null ? 0 : l.hashCode())) * 31, 31);
        ArrayMap<String, Object> arrayMap = this.extras;
        int iHashCode = (iC2 + (arrayMap == null ? 0 : arrayMap.hashCode())) * 31;
        ServiceInfo serviceInfo = this.originServiceInfo;
        return iHashCode + (serviceInfo != null ? serviceInfo.hashCode() : 0);
    }

    public final void setOriginServiceInfo(ServiceInfo serviceInfo) {
        this.originServiceInfo = serviceInfo;
    }

    public final JSONObject toJSONObject(long j) throws JSONException {
        Object objA;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(KEY_EXPOSE_ID, this.exposeId);
        jSONObject.put(KEY_TIMESTAMP, this.timestamp);
        jSONObject.put("serviceId", this.serviceId);
        jSONObject.put(KEY_EVENT_CODE, this.eventCode);
        jSONObject.put(KEY_CARD_TYPE, this.cardType);
        jSONObject.put(KEY_EXPOSURE_DURATION, this.exposeDuration);
        jSONObject.put(KEY_FINAL_RANK, this.finalRank);
        jSONObject.put(KEY_ENTRY_TYPE, j);
        try {
            ArrayMap<String, Object> arrayMap = this.extras;
            if (arrayMap != null) {
                String string = new JSONObject(arrayMap).toString();
                Intrinsics.checkNotNullExpressionValue(string, "JSONObject(it).toString()");
                objA = jSONObject.put(KEY_EXTRAS, string);
            } else {
                objA = null;
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            LogUtil.e(TAG, "toJSONObject error:" + thA);
        }
        return jSONObject;
    }

    public String toString() {
        String str = this.exposeId;
        String str2 = this.serviceId;
        long j = this.timestamp;
        int i = this.eventCode;
        int i2 = this.cardType;
        Long l = this.exposeDuration;
        int i3 = this.finalRank;
        ArrayMap<String, Object> arrayMap = this.extras;
        ServiceInfo serviceInfo = this.originServiceInfo;
        StringBuilder sbM = AbstractC0517rj.m("StatisticsBean(exposeId=", str, ", serviceId=", str2, ", timestamp=");
        sbM.append(j);
        sbM.append(", eventCode=");
        sbM.append(i);
        sbM.append(", cardType=");
        sbM.append(i2);
        sbM.append(", exposeDuration=");
        sbM.append(l);
        sbM.append(", finalRank=");
        sbM.append(i3);
        sbM.append(", extras=");
        sbM.append(arrayMap);
        sbM.append(", originServiceInfo=");
        sbM.append(serviceInfo);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ StatisticsBean(String str, String str2, long j, int i, int i2, Long l, int i3, ArrayMap arrayMap, ServiceInfo serviceInfo, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, i, i2, l, i3, (i4 & 128) != 0 ? null : arrayMap, (i4 & 256) != 0 ? null : serviceInfo);
    }

    public /* synthetic */ StatisticsBean(String str, String str2, long j, int i, int i2, Long l, int i3, ArrayMap arrayMap, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, i, i2, l, i3, (i4 & 128) != 0 ? null : arrayMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StatisticsBean(String exposeId, String serviceId, long j, int i, int i2, Long l, int i3, ArrayMap<String, Object> arrayMap) {
        this(exposeId, serviceId, j, i, i2, l, i3, arrayMap, null);
        Intrinsics.checkNotNullParameter(exposeId, "exposeId");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
    }
}
