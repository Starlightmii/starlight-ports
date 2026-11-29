package com.oplus.utrace.hlog;

/* JADX INFO: loaded from: classes2.dex */
public final class HLogUploaderTaskKt {
    public static final long DEFAULT_MAX_FILE_SIZE = 8388608;
    public static final long DELAY_UPLOAD = 30000;
    public static final boolean KEEP_LOGS_ON_FINISH = false;
    private static final int MSG_FINISH = 202;
    private static final int MSG_UPLOAD = 201;
    private static final String TAG = "UTrace.Sdk.HLogUploaderTask";
}
