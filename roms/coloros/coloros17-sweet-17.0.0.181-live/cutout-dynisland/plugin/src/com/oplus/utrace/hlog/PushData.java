package com.oplus.utrace.hlog;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class PushData {
    public static final Companion Companion = new Companion(null);
    private static final int HLOG_UPLOAD_MAX_SIZE = 10;
    private static final String KEY_BEGINTIME = "beginTime";
    private static final String KEY_BUSINESS = "business";
    private static final String KEY_ENDTIME = "endTime";
    private static final String KEY_EXTRAS = "extras";
    private static final String KEY_FORCE = "force";
    private static final String KEY_MAXLOGSIZE = "maxLogSize";
    private static final String KEY_RAW_CONTENT = "rawContent";
    private static final String KEY_TRACEID = "traceId";
    private static final String KEY_TRACEPKG = "tracePkg";
    private static final String KEY_USEWIFI = "useWifi";
    private final long beginTime;
    private final String business;
    private final long endTime;
    private final Map<String, Object> extras;
    private final String rawContent;
    private IHLogReporter reporter;
    private final long traceId;
    private final String tracePkg;
    private final boolean useWifi;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public PushData() {
        this(null, 0L, 0L, 0L, false, null, null, null, 255, null);
    }

    private final String component7() {
        return this.rawContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PushData copy$default(PushData pushData, String str, long j, long j2, long j3, boolean z, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pushData.business;
        }
        if ((i & 2) != 0) {
            j = pushData.traceId;
        }
        if ((i & 4) != 0) {
            j2 = pushData.beginTime;
        }
        if ((i & 8) != 0) {
            j3 = pushData.endTime;
        }
        if ((i & 16) != 0) {
            z = pushData.useWifi;
        }
        if ((i & 32) != 0) {
            str2 = pushData.tracePkg;
        }
        if ((i & 64) != 0) {
            str3 = pushData.rawContent;
        }
        if ((i & 128) != 0) {
            map = pushData.extras;
        }
        long j4 = j3;
        long j5 = j2;
        return pushData.copy(str, j, j5, j4, z, str2, str3, map);
    }

    public final String component1() {
        return this.business;
    }

    public final long component2() {
        return this.traceId;
    }

    public final long component3() {
        return this.beginTime;
    }

    public final long component4() {
        return this.endTime;
    }

    public final boolean component5() {
        return this.useWifi;
    }

    public final String component6() {
        return this.tracePkg;
    }

    public final Map<String, Object> component8() {
        return this.extras;
    }

    public final PushData copy(String business, long j, long j2, long j3, boolean z, String tracePkg, String rawContent, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(tracePkg, "tracePkg");
        Intrinsics.checkNotNullParameter(rawContent, "rawContent");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new PushData(business, j, j2, j3, z, tracePkg, rawContent, extras);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PushData)) {
            return false;
        }
        PushData pushData = (PushData) obj;
        return Intrinsics.areEqual(this.business, pushData.business) && this.traceId == pushData.traceId && this.beginTime == pushData.beginTime && this.endTime == pushData.endTime && this.useWifi == pushData.useWifi && Intrinsics.areEqual(this.tracePkg, pushData.tracePkg) && Intrinsics.areEqual(this.rawContent, pushData.rawContent) && Intrinsics.areEqual(this.extras, pushData.extras);
    }

    public final long getBeginTime() {
        return this.beginTime;
    }

    public final String getBusiness() {
        return this.business;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final Map<String, Object> getExtras() {
        return this.extras;
    }

    public final String getRawContent() throws JSONException {
        String str = this.rawContent;
        if (StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("traceId", this.traceId);
        jSONObject.put(KEY_BEGINTIME, this.beginTime);
        jSONObject.put("endTime", this.endTime);
        jSONObject.put(KEY_FORCE, !this.useWifi ? 1 : 0);
        jSONObject.put("tracePkg", this.tracePkg);
        jSONObject.put(KEY_MAXLOGSIZE, 10);
        jSONObject.put("business", this.business);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject().apply {\n   …ess)\n        }.toString()");
        return string;
    }

    public final IHLogReporter getReporter() {
        return this.reporter;
    }

    public final long getTraceId() {
        return this.traceId;
    }

    public final String getTracePkg() {
        return this.tracePkg;
    }

    public final boolean getUseWifi() {
        return this.useWifi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        int iC = AbstractC0517rj.c(this.endTime, AbstractC0517rj.c(this.beginTime, AbstractC0517rj.c(this.traceId, this.business.hashCode() * 31, 31), 31), 31);
        boolean z = this.useWifi;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return this.extras.hashCode() + AbstractC0517rj.b(AbstractC0517rj.b((iC + r2) * 31, 31, this.tracePkg), 31, this.rawContent);
    }

    public final void setReporter(IHLogReporter iHLogReporter) {
        this.reporter = iHLogReporter;
    }

    public String toString() {
        return "PushData(business=" + this.business + ", traceId=" + this.traceId + ", tracePkg=" + this.tracePkg + ", beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", wifiOnly=" + this.useWifi + ')';
    }

    public PushData(String business, long j, long j2, long j3, boolean z, String tracePkg, String rawContent, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(tracePkg, "tracePkg");
        Intrinsics.checkNotNullParameter(rawContent, "rawContent");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.business = business;
        this.traceId = j;
        this.beginTime = j2;
        this.endTime = j3;
        this.useWifi = z;
        this.tracePkg = tracePkg;
        this.rawContent = rawContent;
        this.extras = extras;
    }

    public /* synthetic */ PushData(String str, long j, long j2, long j3, boolean z, String str2, String str3, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? 0L : j2, (i & 8) == 0 ? j3 : 0L, (i & 16) != 0 ? false : z, (i & 32) != 0 ? "" : str2, (i & 64) == 0 ? str3 : "", (i & 128) != 0 ? kotlin.collections.a.E() : map);
    }
}
