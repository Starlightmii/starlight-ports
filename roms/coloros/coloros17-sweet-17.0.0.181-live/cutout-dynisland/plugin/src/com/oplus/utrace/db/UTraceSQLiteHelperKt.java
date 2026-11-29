package com.oplus.utrace.db;

import com.oplus.utrace.lib.SpanType;
import com.oplus.utrace.lib.UTraceRecordV2;

/* JADX INFO: loaded from: classes2.dex */
public final class UTraceSQLiteHelperKt {
    public static final String COL_CONTAINS_HEAD = "containsHead";
    public static final String COL_END_TIME = "endTime";
    public static final String COL_FLAGS = "flags";
    public static final String COL_HAS_ERROR = "hasError";
    public static final String COL_INFO = "info";
    public static final String COL_PARENT_ID = "parentId";
    public static final String COL_SPAN_ID = "spanId";
    public static final String COL_SPAN_NAME = "spanName";
    public static final String COL_SPAN_NUM = "spanNum";
    public static final String COL_SPAN_TYPE = "spanType";
    public static final String COL_START_TIME = "startTime";
    public static final String COL_STATUS = "status";
    public static final String COL_STATUS_CODE = "statusCode";
    public static final String COL_TAGS = "tags";
    public static final String COL_TRACE_ID = "traceId";
    public static final String COL_TYPE = "type";
    public static final String CONFIG_TABLE_NAME = "traceConfig";
    private static final String CREATE_CONFIG_TABLE = "create table traceConfig(traceId varchar(30) primary key,tags varchar(200),flags varchar(200))";
    private static final String CREATE_TRACE_TABLE = "create table trace(id integer primary key autoincrement,traceId varchar(30),spanId varchar(40),spanName varchar(30),parentId varchar(30),startTime integer DEFAULT 0,endTime integer DEFAULT 0,info varchar(200),statusCode integer DEFAULT 0,status integer DEFAULT " + UTraceRecordV2.Status.START.getValue() + ",hasError integer DEFAULT " + UTraceRecordV2.StatusError.NO_ERROR.getValue() + ",type integer DEFAULT " + UTraceRecordV2.RecordType.NONE.getValue() + ",spanType integer DEFAULT " + SpanType.CodeSpans.getValue() + ",tags varchar(200))";
    public static final String EXT_DB = ".db";
    private static final String TAG = "UTrace.Lib.SQLiteHelper";
    public static final String TRACE_DB_NAME = "utrace.db";
    public static final String TRACE_TABLE_NAME = "trace";
}
