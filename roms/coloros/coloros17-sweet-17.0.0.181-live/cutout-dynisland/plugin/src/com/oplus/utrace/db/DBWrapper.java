package com.oplus.utrace.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.oplus.systemui.livealert.notification.source.e;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.utrace.lib.NodeID;
import com.oplus.utrace.lib.UTraceRecordV2;
import com.oplus.utrace.utils.Logs;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class DBWrapper implements Handler.Callback {
    private static final int DEFAULT_CACHE_SIZE = 200;
    private static final long DEFAULT_FLUSH_DELAY = 1000;
    private static final int MSG_FLUSH = 100;
    private final List<UTraceRecordV2> cache;
    private final int cacheSize;
    private SQLiteDatabase db;
    private final long flushDelay;
    private final Handler handler;
    public static final Companion Companion = new Companion(null);
    private static final String[] RECORD_COLUMNS = {UTraceSQLiteHelperKt.COL_SPAN_ID, UTraceSQLiteHelperKt.COL_SPAN_NAME, UTraceSQLiteHelperKt.COL_PARENT_ID, "startTime", "endTime", UTraceSQLiteHelperKt.COL_INFO, "status", UTraceSQLiteHelperKt.COL_HAS_ERROR, UTraceSQLiteHelperKt.COL_STATUS_CODE, UTraceSQLiteHelperKt.COL_TYPE, UTraceSQLiteHelperKt.COL_SPAN_TYPE, UTraceSQLiteHelperKt.COL_TAGS};

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DBWrapper(SQLiteDatabase db, Looper looper, long j, int i) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.db = db;
        this.flushDelay = j;
        this.cacheSize = i;
        this.cache = new ArrayList();
        this.handler = new Handler(looper, this);
    }

    private final UTraceRecordV2 correctRecord(UTraceRecordV2 uTraceRecordV2, int i, int i2, long j, long j2, int i3, String str, int i4, Map<String, String> map) {
        if (i == UTraceRecordV2.RecordType.END.getValue()) {
            uTraceRecordV2.setStatus(i2);
            uTraceRecordV2.setEndTime(j2);
        }
        if (i == UTraceRecordV2.RecordType.ERROR.getValue()) {
            uTraceRecordV2.setHasError(i3);
            uTraceRecordV2.setInfo(str);
            uTraceRecordV2.setStatusCode(i4);
        }
        if (i == UTraceRecordV2.RecordType.SPAN_TAG.getValue()) {
            uTraceRecordV2.setTags(a.L(uTraceRecordV2.getTags(), map));
        }
        if (uTraceRecordV2.getStartTime() > j && j > 0) {
            uTraceRecordV2.setStartTime(j);
        }
        if (uTraceRecordV2.getEndTime() < j2) {
            uTraceRecordV2.setEndTime(j2);
        }
        return uTraceRecordV2;
    }

    private final Pair<Long, Long> correctStartAndEndTime(long j, long j2) {
        long jCurrentTimeMillis;
        if (j == 0 && j2 == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
            j = jCurrentTimeMillis;
        } else {
            if (j == 0) {
                j = j2;
            }
            if (j2 == 0) {
                jCurrentTimeMillis = j;
            } else {
                jCurrentTimeMillis = j;
                j = j2;
            }
        }
        return new Pair<>(Long.valueOf(jCurrentTimeMillis), Long.valueOf(j));
    }

    private final UTraceRecordV2 cursorToRecord(String str, Cursor cursor, HashMap<String, UTraceRecordV2> map) {
        String str2;
        String str3;
        UTraceRecordV2 uTraceRecordV2CorrectRecord;
        String spanId = cursor.getString(cursor.getColumnIndex(UTraceSQLiteHelperKt.COL_SPAN_ID));
        String spanName = cursor.getString(cursor.getColumnIndex(UTraceSQLiteHelperKt.COL_SPAN_NAME));
        String string = cursor.getString(cursor.getColumnIndex(UTraceSQLiteHelperKt.COL_PARENT_ID));
        long j = cursor.getLong(cursor.getColumnIndex("startTime"));
        long j2 = cursor.getLong(cursor.getColumnIndex("endTime"));
        String info = cursor.getString(cursor.getColumnIndex(UTraceSQLiteHelperKt.COL_INFO));
        int i = cursor.getInt(cursor.getColumnIndex(UTraceSQLiteHelperKt.COL_STATUS_CODE));
        int i2 = cursor.getInt(cursor.getColumnIndex("status"));
        int i3 = cursor.getInt(cursor.getColumnIndex(UTraceSQLiteHelperKt.COL_HAS_ERROR));
        int iUpdateType = cursor.getInt(cursor.getColumnIndex(UTraceSQLiteHelperKt.COL_TYPE));
        int i4 = cursor.getInt(cursor.getColumnIndex(UTraceSQLiteHelperKt.COL_SPAN_TYPE));
        String string2 = cursor.getString(cursor.getColumnIndex(UTraceSQLiteHelperKt.COL_TAGS));
        Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(cursor.getColumnIndex(COL_TAGS))");
        Map<String, String> map2 = parseMap(string2);
        if (iUpdateType == UTraceRecordV2.RecordType.NONE.getValue()) {
            iUpdateType = UTraceSQLiteHelper.Companion.updateType(i2, i3);
        }
        Pair<Long, Long> pairCorrectStartAndEndTime = correctStartAndEndTime(j, j2);
        long jLongValue = ((Number) pairCorrectStartAndEndTime.a()).longValue();
        long jLongValue2 = ((Number) pairCorrectStartAndEndTime.b()).longValue();
        UTraceRecordV2 uTraceRecordV2 = map != null ? map.get(spanId) : null;
        if (uTraceRecordV2 == null) {
            Intrinsics.checkNotNullExpressionValue(spanId, "spanId");
            Intrinsics.checkNotNullExpressionValue(spanName, "spanName");
            Intrinsics.checkNotNullExpressionValue(info, "info");
            uTraceRecordV2CorrectRecord = getNewRecord(str, spanId, string, spanName, jLongValue, jLongValue2, i2, info, i3, i, iUpdateType, i4, map2);
            str2 = spanId;
            str3 = UTraceSQLiteHelperKt.COL_SPAN_ID;
        } else {
            str2 = spanId;
            if (StringsKt.isBlank(uTraceRecordV2.getSpanName())) {
                Intrinsics.checkNotNullExpressionValue(spanName, "spanName");
                if (!StringsKt.isBlank(spanName)) {
                    uTraceRecordV2.setSpanName(spanName);
                }
            }
            Intrinsics.checkNotNullExpressionValue(info, "info");
            int i5 = iUpdateType;
            str3 = UTraceSQLiteHelperKt.COL_SPAN_ID;
            uTraceRecordV2CorrectRecord = correctRecord(uTraceRecordV2, i5, i2, jLongValue, jLongValue2, i3, info, i, map2);
        }
        if (map != 0) {
            Intrinsics.checkNotNullExpressionValue(str2, str3);
            map.put(str2, uTraceRecordV2CorrectRecord);
        }
        return uTraceRecordV2CorrectRecord;
    }

    private final void flushSpans() {
        Object objA;
        if (this.cache.isEmpty()) {
            return;
        }
        Logs.INSTANCE.d("UTrace.Lib.DBWrapper", "flushSpans() cache.size=" + this.cache.size() + " db=" + DBWrapperKt.getName(this.db));
        try {
            DBWrapperKt.withTransaction(this.db, new Function1<SQLiteDatabase, Unit>() { // from class: com.oplus.utrace.db.DBWrapper$flushSpans$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SQLiteDatabase sQLiteDatabase) {
                    invoke2(sQLiteDatabase);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SQLiteDatabase it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    List list = this.$this_runCatching.cache;
                    DBWrapper dBWrapper = this.$this_runCatching;
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        dBWrapper.insertSpan2DB((UTraceRecordV2) it2.next());
                    }
                }
            });
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.e("UTrace.Lib.DBWrapper", "flushSpans: " + thA.getMessage() + ", db=" + DBWrapperKt.getName(this.db), thA);
        }
        this.cache.clear();
    }

    private final UTraceRecordV2 getNewRecord(String str, String str2, String str3, String str4, long j, long j2, int i, String str5, int i2, int i3, int i4, int i5, Map<String, String> map) {
        Logs.INSTANCE.d("UTrace.Lib.DBWrapper", AbstractC0517rj.k(AbstractC0517rj.m("getNewRecord parent=parentId current=", str2, " traceId=", str, " status="), i, i4, " type="));
        NodeID.CREATOR creator = NodeID.CREATOR;
        return new UTraceRecordV2(str, creator.parseComposedSpanId(str2), str3 != null ? creator.parseComposedSpanId(str3) : null, str4, j, j2, i, str5, i2, i3, i4, i5, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void insertSpan2DB(UTraceRecordV2 uTraceRecordV2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("traceId", uTraceRecordV2.getTraceID());
        contentValues.put(UTraceSQLiteHelperKt.COL_SPAN_ID, uTraceRecordV2.getCurrent().getSpanID(true));
        contentValues.put(UTraceSQLiteHelperKt.COL_SPAN_NAME, uTraceRecordV2.getSpanName());
        NodeID parent = uTraceRecordV2.getParent();
        contentValues.put(UTraceSQLiteHelperKt.COL_PARENT_ID, parent != null ? parent.getSpanID(true) : null);
        contentValues.put("startTime", Long.valueOf(uTraceRecordV2.getStartTime()));
        contentValues.put("endTime", Long.valueOf(uTraceRecordV2.getEndTime()));
        contentValues.put("status", Integer.valueOf(uTraceRecordV2.getStatus()));
        contentValues.put(UTraceSQLiteHelperKt.COL_INFO, uTraceRecordV2.getInfo());
        contentValues.put(UTraceSQLiteHelperKt.COL_STATUS_CODE, Integer.valueOf(uTraceRecordV2.getStatusCode()));
        contentValues.put(UTraceSQLiteHelperKt.COL_HAS_ERROR, Integer.valueOf(uTraceRecordV2.getHasError()));
        contentValues.put(UTraceSQLiteHelperKt.COL_TYPE, Integer.valueOf(uTraceRecordV2.getType()));
        contentValues.put(UTraceSQLiteHelperKt.COL_SPAN_TYPE, Integer.valueOf(uTraceRecordV2.getSpanType()));
        contentValues.put(UTraceSQLiteHelperKt.COL_TAGS, new JSONObject(uTraceRecordV2.getTags()).toString());
        this.db.insert(UTraceSQLiteHelperKt.TRACE_TABLE_NAME, null, contentValues);
    }

    private final void internalDeleteTrace(final String str) {
        Object objA;
        Logs.INSTANCE.d("UTrace.Lib.DBWrapper", "internalDeleteTrace() traceId=" + str);
        try {
            objA = Integer.valueOf(this.db.delete(UTraceSQLiteHelperKt.TRACE_TABLE_NAME, "traceId=?", new String[]{str}));
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.e("UTrace.Lib.DBWrapper", "internalDeleteTrace() " + thA.getMessage(), thA);
        }
        this.cache.removeIf(new e(11, new Function1<UTraceRecordV2, Boolean>() { // from class: com.oplus.utrace.db.DBWrapper.internalDeleteTrace.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(UTraceRecordV2 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it.getTraceID(), str));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean internalDeleteTrace$lambda$14(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [org.json.JSONObject] */
    private final Map<String, String> parseMap(String str) {
        Object objA;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            objA = 0;
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                objA = new JSONObject(str);
                Iterator<String> itKeys = objA.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    String string = objA.getString(key);
                    Intrinsics.checkNotNullExpressionValue(string, "it.getString(key)");
                    linkedHashMap.put(key, string);
                }
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.e("UTrace.Lib.DBWrapper", "parseMap error: " + thA.getMessage());
        }
        return linkedHashMap;
    }

    public static /* synthetic */ List queryAllSpans$default(DBWrapper dBWrapper, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return dBWrapper.queryAllSpans(str, z);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0155  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    private final void queryAllSpansFromCache(String str, HashMap<String, UTraceRecordV2> map) {
        String str2;
        String str3;
        String str4;
        Object objA;
        Throwable thA;
        int i;
        ArrayList arrayList;
        HashMap<String, UTraceRecordV2> map2;
        DBWrapper dBWrapper = this;
        String str5 = str;
        HashMap<String, UTraceRecordV2> map3 = map;
        String str6 = "UTrace.Lib.DBWrapper";
        String str7 = "queryAllSpansFromCache() traceId=";
        try {
            Logs.INSTANCE.d("UTrace.Lib.DBWrapper", "queryAllSpansFromCache() traceId=" + str5 + " reading from cache ...");
            List<UTraceRecordV2> list = dBWrapper.cache;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((UTraceRecordV2) obj).getTraceID(), str5)) {
                    arrayList2.add(obj);
                }
            }
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                UTraceRecordV2 uTraceRecordV2 = (UTraceRecordV2) arrayList2.get(i2);
                String spanID = uTraceRecordV2.getCurrent().getSpanID(true);
                Pair<Long, Long> pairCorrectStartAndEndTime = dBWrapper.correctStartAndEndTime(uTraceRecordV2.getStartTime(), uTraceRecordV2.getEndTime());
                long jLongValue = ((Number) pairCorrectStartAndEndTime.a()).longValue();
                long jLongValue2 = ((Number) pairCorrectStartAndEndTime.b()).longValue();
                UTraceRecordV2 uTraceRecordV3 = map3.get(spanID);
                if (uTraceRecordV3 == null) {
                    NodeID parent = uTraceRecordV2.getParent();
                    String str8 = str7;
                    try {
                        arrayList = arrayList2;
                        try {
                            i = size;
                            str2 = str6;
                            str4 = str8;
                            try {
                                str3 = str5;
                                try {
                                    map3.put(spanID, dBWrapper.getNewRecord(str5, spanID, parent != null ? parent.getSpanID(true) : null, uTraceRecordV2.getSpanName(), jLongValue, jLongValue2, uTraceRecordV2.getStatus(), uTraceRecordV2.getInfo(), uTraceRecordV2.getHasError(), uTraceRecordV2.getStatusCode(), uTraceRecordV2.getType(), uTraceRecordV2.getSpanType(), uTraceRecordV2.getTags()));
                                    map2 = map3;
                                } catch (Throwable th) {
                                    th = th;
                                    objA = b.a(th);
                                    thA = Result.a(objA);
                                    if (thA != null) {
                                        Logs logs = Logs.INSTANCE;
                                        StringBuilder sbO = com.heytap.log.a.o(str4, str3, " failure: ");
                                        sbO.append(thA.getMessage());
                                        logs.e(str2, sbO.toString(), thA);
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                str3 = str5;
                                objA = b.a(th);
                                thA = Result.a(objA);
                                if (thA != null) {
                                    Logs logs2 = Logs.INSTANCE;
                                    StringBuilder sbO2 = com.heytap.log.a.o(str4, str3, " failure: ");
                                    sbO2.append(thA.getMessage());
                                    logs2.e(str2, sbO2.toString(), thA);
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            str2 = str6;
                            str3 = str5;
                            str4 = str8;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        str2 = str6;
                        str3 = str5;
                        str4 = str8;
                    }
                } else {
                    str2 = str6;
                    str4 = str7;
                    i = size;
                    arrayList = arrayList2;
                    str3 = str5;
                    map2 = map;
                    map2.put(spanID, correctRecord(uTraceRecordV3, uTraceRecordV2.getType(), uTraceRecordV2.getStatus(), jLongValue, jLongValue2, uTraceRecordV2.getHasError(), uTraceRecordV2.getInfo(), uTraceRecordV2.getStatusCode(), uTraceRecordV2.getTags()));
                }
                dBWrapper = this;
                str5 = str3;
                map3 = map2;
                i2 = i3;
                arrayList2 = arrayList;
                size = i;
                str6 = str2;
                str7 = str4;
            }
            str2 = str6;
            str3 = str5;
            str4 = str7;
            objA = Unit.a;
        } catch (Throwable th5) {
            th = th5;
            str2 = str6;
            str3 = str5;
            str4 = str7;
        }
        thA = Result.a(objA);
        if (thA != null) {
            Logs logs3 = Logs.INSTANCE;
            StringBuilder sbO3 = com.heytap.log.a.o(str4, str3, " failure: ");
            sbO3.append(thA.getMessage());
            logs3.e(str2, sbO3.toString(), thA);
        }
    }

    private final void queryAllSpansFromDB(String str, HashMap<String, UTraceRecordV2> map) {
        Object objA;
        try {
            Logs.INSTANCE.d("UTrace.Lib.DBWrapper", "queryAllSpansFromDB() traceId=" + str + " reading from db ...");
            Cursor it = this.db.query(UTraceSQLiteHelperKt.TRACE_TABLE_NAME, RECORD_COLUMNS, "traceId=?", new String[]{str}, null, null, null);
            while (it.moveToNext()) {
                try {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    cursorToRecord(str, it, map);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC0423o8.g(it, th);
                        throw th2;
                    }
                }
            }
            Unit unit = Unit.a;
            it.close();
            objA = Unit.a;
        } catch (Throwable th3) {
            objA = b.a(th3);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs logs = Logs.INSTANCE;
            StringBuilder sbO = com.heytap.log.a.o("queryAllSpansFromDB() traceId=", str, " failure: ");
            sbO.append(thA.getMessage());
            logs.e("UTrace.Lib.DBWrapper", sbO.toString(), thA);
        }
    }

    public final void deleteTrace(String traceId) {
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        internalDeleteTrace(traceId);
    }

    public final void flushSpansSync() {
        this.handler.removeMessages(100);
        flushSpans();
    }

    public final SQLiteDatabase getDb() {
        return this.db;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what != 100) {
            return true;
        }
        Logs.INSTANCE.d("UTrace.Lib.DBWrapper", "MSG_FLUSH do flushSpans() db=" + DBWrapperKt.getName(this.db));
        flushSpans();
        return true;
    }

    public final void insertSpan(UTraceRecordV2 record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.cache.add(record);
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            logs.d("UTrace.Lib.DBWrapper", "insertSpan() traceId=" + record.getTraceID() + " cache.size=" + this.cache.size() + " record=" + record + " db=" + DBWrapperKt.getName(this.db));
        }
        if (this.cache.size() >= this.cacheSize) {
            flushSpans();
            this.handler.removeMessages(100);
        } else if (this.cache.size() == 1) {
            this.handler.sendEmptyMessageDelayed(100, this.flushDelay);
        }
    }

    public final List<UTraceRecordV2> queryAllSpans(String traceId, boolean z) {
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        HashMap<String, UTraceRecordV2> map = new HashMap<>();
        queryAllSpansFromDB(traceId, map);
        queryAllSpansFromCache(traceId, map);
        if (z) {
            internalDeleteTrace(traceId);
        }
        Collection<UTraceRecordV2> collectionValues = map.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "records.values");
        List<UTraceRecordV2> listR0 = L6.r0(collectionValues);
        Logs logs = Logs.INSTANCE;
        if (logs.getDebuggable()) {
            StringBuilder sbO = com.heytap.log.a.o("queryAllSpans() traceId=", traceId, " result.size=");
            sbO.append(listR0.size());
            sbO.append(" result=");
            ArrayList arrayList = new ArrayList(I6.W(listR0));
            for (UTraceRecordV2 uTraceRecordV2 : listR0) {
                StringBuilder sb = new StringBuilder();
                sb.append(uTraceRecordV2.getParent());
                sb.append('|');
                sb.append(uTraceRecordV2.getCurrent());
                arrayList.add(sb.toString());
            }
            sbO.append(arrayList);
            logs.d("UTrace.Lib.DBWrapper", sbO.toString());
        }
        return listR0;
    }

    public final void restoreAllSpans(Function1<? super Integer, Unit> before, Function2<? super String, ? super UTraceRecordV2, Unit> receiveSpans) {
        Object objA;
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(receiveSpans, "receiveSpans");
        try {
            Logs.INSTANCE.d("UTrace.Lib.DBWrapper", "restoreAllSpans() enter");
            Cursor it = this.db.query(UTraceSQLiteHelperKt.TRACE_TABLE_NAME, null, null, null, null, null, null);
            try {
                before.invoke(Integer.valueOf(it.getCount()));
                while (it.moveToNext()) {
                    String traceId = it.getString(it.getColumnIndex("traceId"));
                    Intrinsics.checkNotNullExpressionValue(traceId, "traceId");
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    receiveSpans.invoke(traceId, cursorToRecord(traceId, it, null));
                }
                Unit unit = Unit.a;
                it.close();
                objA = Unit.a;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0423o8.g(it, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objA = b.a(th3);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.e("UTrace.Lib.DBWrapper", "restoreAllSpans() failure: " + thA.getMessage(), thA);
        }
    }

    public final void setDb(SQLiteDatabase sQLiteDatabase) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "<set-?>");
        this.db = sQLiteDatabase;
    }

    public /* synthetic */ DBWrapper(SQLiteDatabase sQLiteDatabase, Looper looper, long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(sQLiteDatabase, looper, (i2 & 4) != 0 ? 1000L : j, (i2 & 8) != 0 ? 200 : i);
    }
}
