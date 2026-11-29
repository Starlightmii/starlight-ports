package com.oplus.ota.query;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult {
    public static final QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult QUERY_ERROR;
    public static final QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult QUERY_SUCCESS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult[] f8064a;

    static {
        QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult queryFlowControlDownloadRunnable$QueryFlowControlDownloadResult = new QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult("QUERY_SUCCESS", 0);
        QUERY_SUCCESS = queryFlowControlDownloadRunnable$QueryFlowControlDownloadResult;
        QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult queryFlowControlDownloadRunnable$QueryFlowControlDownloadResult2 = new QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult("QUERY_ERROR", 1);
        QUERY_ERROR = queryFlowControlDownloadRunnable$QueryFlowControlDownloadResult2;
        f8064a = new QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult[]{queryFlowControlDownloadRunnable$QueryFlowControlDownloadResult, queryFlowControlDownloadRunnable$QueryFlowControlDownloadResult2};
    }

    public static QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult valueOf(String str) {
        return (QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult) Enum.valueOf(QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult.class, str);
    }

    public static QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult[] values() {
        return (QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult[]) f8064a.clone();
    }
}
