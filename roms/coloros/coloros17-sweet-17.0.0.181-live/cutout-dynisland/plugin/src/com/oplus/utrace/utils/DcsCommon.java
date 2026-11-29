package com.oplus.utrace.utils;

/* JADX INFO: loaded from: classes2.dex */
public final class DcsCommon {
    public static final String APP_ID = "123701";
    public static final String EVENT_ID_CAUGHT_EXCEPTION = "1001";
    public static final String EVENT_ID_CODE_TRACE = "3000";
    public static final String EVENT_ID_HLOG_REPORTER = "1000";
    public static final String EVENT_ID_INTENT_TRACE = "4000";
    public static final DcsCommon INSTANCE = new DcsCommon();
    public static final String LOG_TAG_INTERNAL = "UTRACE_INTERNAL";
    public static final String LOG_TAG_TRACE = "DCS_PRE";
    public static final String LOG_TAG_ULOG = "ULOG";

    private DcsCommon() {
    }
}
