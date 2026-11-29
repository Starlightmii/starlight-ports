package com.oplus.utrace.lib;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.utrace.utils.Logs;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.b;
import kotlin.collections.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class UTraceRecordV2 {
    public static final Companion Companion = new Companion(null);
    private static final String KEY_CURRENT = "current";
    private static final String KEY_END_TIME = "endTime";
    private static final String KEY_HAS_ERROR = "hasError";
    private static final String KEY_INFO = "info";
    private static final String KEY_PARENT = "parent";
    private static final String KEY_SPAN_NAME = "spanName";
    private static final String KEY_SPAN_TYPE = "spanType";
    private static final String KEY_START_TIME = "startTime";
    private static final String KEY_STATUS = "status";
    private static final String KEY_STATUS_CODE = "statusCode";
    private static final String KEY_TAGS = "tags";
    private static final String KEY_TRACE_ID = "traceID";
    private static final String KEY_TYPE = "type";
    private NodeID current;
    private long endTime;
    private int hasError;
    private String info;
    private NodeID parent;
    private String spanName;
    private int spanType;
    private long startTime;
    private int status;
    private int statusCode;
    private Map<String, String> tags;
    private String traceID;
    private int type;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UTraceRecordV2 fromJSONString(String str) {
            Object objA;
            NodeID nodeID;
            Map mapE;
            String str2 = "";
            String jsonString = str;
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            try {
                if (StringsKt.isBlank(jsonString)) {
                    jsonString = null;
                }
                if (jsonString != null) {
                    JSONObject jSONObject = new JSONObject(jsonString);
                    String traceID = jSONObject.optString(UTraceRecordV2.KEY_TRACE_ID, "");
                    String strOptString = jSONObject.optString(UTraceRecordV2.KEY_CURRENT, "");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(KEY_CURRENT, \"\")");
                    NodeID nodeID2 = new NodeID(strOptString);
                    if (jSONObject.has(UTraceRecordV2.KEY_PARENT)) {
                        String strOptString2 = jSONObject.optString(UTraceRecordV2.KEY_PARENT, "");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "json.optString(KEY_PARENT, \"\")");
                        nodeID = new NodeID(strOptString2);
                    } else {
                        nodeID = null;
                    }
                    String spanName = jSONObject.optString("spanName", "");
                    long jOptLong = jSONObject.optLong("startTime", 0L);
                    long jOptLong2 = jSONObject.optLong("endTime", 0L);
                    int iOptInt = jSONObject.optInt("status", 0);
                    String info = jSONObject.optString("info", "");
                    int iOptInt2 = jSONObject.optInt("hasError", StatusError.NO_ERROR.getValue());
                    int iOptInt3 = jSONObject.optInt("statusCode", 0);
                    int iOptInt4 = jSONObject.optInt("type", RecordType.NONE.getValue());
                    int iOptInt5 = jSONObject.optInt("spanType", SpanType.CodeSpans.getValue());
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tags");
                    if (jSONObjectOptJSONObject != null) {
                        Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(KEY_TAGS)");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
                        while (itKeys.hasNext()) {
                            String key = itKeys.next();
                            Iterator<String> it = itKeys;
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            String strOptString3 = jSONObjectOptJSONObject.optString(key, str2);
                            Intrinsics.checkNotNullExpressionValue(strOptString3, "it.optString(key, \"\")");
                            linkedHashMap.put(key, strOptString3);
                            itKeys = it;
                            str2 = str2;
                        }
                        mapE = a.N(linkedHashMap);
                    } else {
                        mapE = null;
                    }
                    Intrinsics.checkNotNullExpressionValue(traceID, "traceID");
                    Intrinsics.checkNotNullExpressionValue(spanName, "spanName");
                    Intrinsics.checkNotNullExpressionValue(info, "info");
                    if (mapE == null) {
                        mapE = a.E();
                    }
                    objA = new UTraceRecordV2(traceID, nodeID2, nodeID, spanName, jOptLong, jOptLong2, iOptInt, info, iOptInt2, iOptInt3, iOptInt4, iOptInt5, mapE);
                } else {
                    objA = null;
                }
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Logs.INSTANCE.e("UTraceRecordV2", "jsonString parse to json error: " + thA.getMessage(), thA);
            }
            return (UTraceRecordV2) (objA instanceof Result.Failure ? null : objA);
        }

        public final UTraceRecordV2 fromLegacyObj(UTraceRecord legacy) {
            Intrinsics.checkNotNullParameter(legacy, "legacy");
            return new UTraceRecordV2(legacy.getTraceID(), legacy.getCurrent(), legacy.getParent(), legacy.getSpanName(), legacy.getStartTime(), legacy.getEndTime(), legacy.getStatus(), legacy.getInfo(), legacy.getHasError(), 0, RecordType.NONE.getValue(), SpanType.CodeSpans.getValue(), a.E());
        }

        private Companion() {
        }
    }

    public enum RecordType {
        NONE(0),
        START(1),
        END(2),
        ERROR(3),
        SPAN_TAG(4),
        TRACE_TAG(5),
        TRACE_FLAG(6);

        public static final Companion Companion = new Companion(null);
        private int value;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0017  */
            /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
            public final RecordType find(int i) {
                for (RecordType recordType : RecordType.values()) {
                    if (recordType.getValue() == i) {
                        if (recordType == null) {
                            return RecordType.NONE;
                        }
                        return recordType;
                    }
                }
                recordType = null;
                if (recordType == null) {
                    return RecordType.NONE;
                }
                return recordType;
            }

            private Companion() {
            }
        }

        RecordType(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }

        public final void setValue(int i) {
            this.value = i;
        }
    }

    public enum Status {
        START(0),
        END_GO_AHEAD(1),
        END_COMPLETE(2),
        END_RETURN(3);

        private int value;

        Status(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }

        public final void setValue(int i) {
            this.value = i;
        }
    }

    public enum StatusError {
        NO_ERROR(0),
        ERROR(1);

        private int value;

        StatusError(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }

        public final void setValue(int i) {
            this.value = i;
        }
    }

    public UTraceRecordV2() {
        this(null, null, null, null, 0L, 0L, 0, null, 0, 0, 0, 0, null, 8191, null);
    }

    public final String component1() {
        return this.traceID;
    }

    public final int component10() {
        return this.statusCode;
    }

    public final int component11() {
        return this.type;
    }

    public final int component12() {
        return this.spanType;
    }

    public final Map<String, String> component13() {
        return this.tags;
    }

    public final NodeID component2() {
        return this.current;
    }

    public final NodeID component3() {
        return this.parent;
    }

    public final String component4() {
        return this.spanName;
    }

    public final long component5() {
        return this.startTime;
    }

    public final long component6() {
        return this.endTime;
    }

    public final int component7() {
        return this.status;
    }

    public final String component8() {
        return this.info;
    }

    public final int component9() {
        return this.hasError;
    }

    public final UTraceRecordV2 copy(String traceID, NodeID current, NodeID nodeID, String spanName, long j, long j2, int i, String info, int i2, int i3, int i4, int i5, Map<String, String> tags) {
        Intrinsics.checkNotNullParameter(traceID, "traceID");
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(spanName, "spanName");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(tags, "tags");
        return new UTraceRecordV2(traceID, current, nodeID, spanName, j, j2, i, info, i2, i3, i4, i5, tags);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UTraceRecordV2)) {
            return false;
        }
        UTraceRecordV2 uTraceRecordV2 = (UTraceRecordV2) obj;
        return Intrinsics.areEqual(this.traceID, uTraceRecordV2.traceID) && Intrinsics.areEqual(this.current, uTraceRecordV2.current) && Intrinsics.areEqual(this.parent, uTraceRecordV2.parent) && Intrinsics.areEqual(this.spanName, uTraceRecordV2.spanName) && this.startTime == uTraceRecordV2.startTime && this.endTime == uTraceRecordV2.endTime && this.status == uTraceRecordV2.status && Intrinsics.areEqual(this.info, uTraceRecordV2.info) && this.hasError == uTraceRecordV2.hasError && this.statusCode == uTraceRecordV2.statusCode && this.type == uTraceRecordV2.type && this.spanType == uTraceRecordV2.spanType && Intrinsics.areEqual(this.tags, uTraceRecordV2.tags);
    }

    public final NodeID getCurrent() {
        return this.current;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final int getHasError() {
        return this.hasError;
    }

    public final String getInfo() {
        return this.info;
    }

    public final NodeID getParent() {
        return this.parent;
    }

    public final String getSpanName() {
        return this.spanName;
    }

    public final int getSpanType() {
        return this.spanType;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final Map<String, String> getTags() {
        return this.tags;
    }

    public final String getTraceID() {
        return this.traceID;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean hasError() {
        return this.hasError == StatusError.ERROR.getValue();
    }

    public int hashCode() {
        int iHashCode = (this.current.hashCode() + (this.traceID.hashCode() * 31)) * 31;
        NodeID nodeID = this.parent;
        return this.tags.hashCode() + com.heytap.log.a.c(this.spanType, com.heytap.log.a.c(this.type, com.heytap.log.a.c(this.statusCode, com.heytap.log.a.c(this.hasError, AbstractC0517rj.b(com.heytap.log.a.c(this.status, AbstractC0517rj.c(this.endTime, AbstractC0517rj.c(this.startTime, AbstractC0517rj.b((iHashCode + (nodeID == null ? 0 : nodeID.hashCode())) * 31, 31, this.spanName), 31), 31), 31), 31, this.info), 31), 31), 31), 31);
    }

    public final void setCurrent(NodeID nodeID) {
        Intrinsics.checkNotNullParameter(nodeID, "<set-?>");
        this.current = nodeID;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setHasError(int i) {
        this.hasError = i;
    }

    public final void setInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.info = str;
    }

    public final void setParent(NodeID nodeID) {
        this.parent = nodeID;
    }

    public final void setSpanName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.spanName = str;
    }

    public final void setSpanType(int i) {
        this.spanType = i;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setTags(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.tags = map;
    }

    public final void setTraceID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.traceID = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final String toJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(KEY_TRACE_ID, this.traceID);
        jSONObject.put(KEY_CURRENT, this.current.toJsonString());
        NodeID nodeID = this.parent;
        jSONObject.put(KEY_PARENT, nodeID != null ? nodeID.toJsonString() : null);
        jSONObject.put("spanName", this.spanName);
        jSONObject.put("startTime", this.startTime);
        jSONObject.put("endTime", this.endTime);
        jSONObject.put("status", this.status);
        jSONObject.put("info", this.info);
        jSONObject.put("hasError", this.hasError);
        jSONObject.put("statusCode", this.statusCode);
        jSONObject.put("type", this.type);
        jSONObject.put("spanType", this.spanType);
        jSONObject.put("tags", new JSONObject(this.tags));
        Logs.INSTANCE.d("UTraceRecordV2", "toJsonString, " + jSONObject);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "resultJson.toString()");
        return string;
    }

    public final UTraceRecord toLegacyObj() {
        return new UTraceRecord(this.traceID, this.current, this.parent, this.spanName, this.startTime, this.endTime, this.status, this.info, this.hasError);
    }

    public String toString() {
        return "UTraceRecordV2(traceID=" + this.traceID + ", current=" + this.current + ", parent=" + this.parent + ", spanName=" + this.spanName + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", status=" + this.status + ", info=" + this.info + ", hasError=" + this.hasError + ", statusCode=" + this.statusCode + ", type=" + this.type + ", spanType=" + this.spanType + ", tags=" + this.tags + ')';
    }

    public UTraceRecordV2(String traceID, NodeID current, NodeID nodeID, String spanName, long j, long j2, int i, String info, int i2, int i3, int i4, int i5, Map<String, String> tags) {
        Intrinsics.checkNotNullParameter(traceID, "traceID");
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(spanName, "spanName");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.traceID = traceID;
        this.current = current;
        this.parent = nodeID;
        this.spanName = spanName;
        this.startTime = j;
        this.endTime = j2;
        this.status = i;
        this.info = info;
        this.hasError = i2;
        this.statusCode = i3;
        this.type = i4;
        this.spanType = i5;
        this.tags = tags;
    }

    public /* synthetic */ UTraceRecordV2(String str, NodeID nodeID, NodeID nodeID2, String str2, long j, long j2, int i, String str3, int i2, int i3, int i4, int i5, Map map, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? "" : str, (i6 & 2) != 0 ? new NodeID() : nodeID, (i6 & 4) != 0 ? null : nodeID2, (i6 & 8) != 0 ? "" : str2, (i6 & 16) != 0 ? 0L : j, (i6 & 32) == 0 ? j2 : 0L, (i6 & 64) != 0 ? 0 : i, (i6 & 128) == 0 ? str3 : "", (i6 & 256) != 0 ? StatusError.NO_ERROR.getValue() : i2, (i6 & 512) == 0 ? i3 : 0, (i6 & 1024) != 0 ? RecordType.NONE.getValue() : i4, (i6 & 2048) != 0 ? SpanType.CodeSpans.getValue() : i5, (i6 & 4096) != 0 ? a.E() : map);
    }
}
