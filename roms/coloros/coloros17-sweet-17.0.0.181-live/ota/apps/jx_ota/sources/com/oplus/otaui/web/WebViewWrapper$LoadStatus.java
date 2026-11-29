package com.oplus.otaui.web;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class WebViewWrapper$LoadStatus {
    public static final WebViewWrapper$LoadStatus LOADING;
    public static final WebViewWrapper$LoadStatus LOAD_ERROR;
    public static final WebViewWrapper$LoadStatus LOAD_SUCCESS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ WebViewWrapper$LoadStatus[] f8332a;

    static {
        WebViewWrapper$LoadStatus webViewWrapper$LoadStatus = new WebViewWrapper$LoadStatus("LOADING", 0);
        LOADING = webViewWrapper$LoadStatus;
        WebViewWrapper$LoadStatus webViewWrapper$LoadStatus2 = new WebViewWrapper$LoadStatus("LOAD_SUCCESS", 1);
        LOAD_SUCCESS = webViewWrapper$LoadStatus2;
        WebViewWrapper$LoadStatus webViewWrapper$LoadStatus3 = new WebViewWrapper$LoadStatus("LOAD_ERROR", 2);
        LOAD_ERROR = webViewWrapper$LoadStatus3;
        f8332a = new WebViewWrapper$LoadStatus[]{webViewWrapper$LoadStatus, webViewWrapper$LoadStatus2, webViewWrapper$LoadStatus3};
    }

    public static WebViewWrapper$LoadStatus valueOf(String str) {
        return (WebViewWrapper$LoadStatus) Enum.valueOf(WebViewWrapper$LoadStatus.class, str);
    }

    public static WebViewWrapper$LoadStatus[] values() {
        return (WebViewWrapper$LoadStatus[]) f8332a.clone();
    }
}
