package com.oplus.ota.enterprise.download;

import com.oplus.thirdkit.sdk.util.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class EnterpriseDownloadTask$Result {
    public static final EnterpriseDownloadTask$Result CANCELED;
    public static final EnterpriseDownloadTask$Result FAILED;
    public static final EnterpriseDownloadTask$Result FAILED_FILE_DELETE;
    public static final EnterpriseDownloadTask$Result FAILED_NO_SPACE;
    public static final EnterpriseDownloadTask$Result PAUSED_AUTO_JOB;
    public static final EnterpriseDownloadTask$Result PAUSED_MANUAL;
    public static final EnterpriseDownloadTask$Result PAUSED_NETWORK_ERR;
    public static final EnterpriseDownloadTask$Result PAUSED_WAIT_NETWORK;
    public static final EnterpriseDownloadTask$Result PAUSED_WAIT_WIFI;
    public static final EnterpriseDownloadTask$Result SUCCESS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnterpriseDownloadTask$Result[] f8014a;

    static {
        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result = new EnterpriseDownloadTask$Result(Constants.REPAIR_RESULT_SUCCESS, 0);
        SUCCESS = enterpriseDownloadTask$Result;
        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result2 = new EnterpriseDownloadTask$Result(Constants.REPAIR_RESULT_FAILED, 1);
        FAILED = enterpriseDownloadTask$Result2;
        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result3 = new EnterpriseDownloadTask$Result("FAILED_NO_SPACE", 2);
        FAILED_NO_SPACE = enterpriseDownloadTask$Result3;
        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result4 = new EnterpriseDownloadTask$Result("FAILED_FILE_DELETE", 3);
        FAILED_FILE_DELETE = enterpriseDownloadTask$Result4;
        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result5 = new EnterpriseDownloadTask$Result("PAUSED_NETWORK_ERR", 4);
        PAUSED_NETWORK_ERR = enterpriseDownloadTask$Result5;
        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result6 = new EnterpriseDownloadTask$Result("CANCELED", 5);
        CANCELED = enterpriseDownloadTask$Result6;
        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result7 = new EnterpriseDownloadTask$Result("PAUSED_MANUAL", 6);
        PAUSED_MANUAL = enterpriseDownloadTask$Result7;
        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result8 = new EnterpriseDownloadTask$Result("PAUSED_WAIT_WIFI", 7);
        PAUSED_WAIT_WIFI = enterpriseDownloadTask$Result8;
        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result9 = new EnterpriseDownloadTask$Result("PAUSED_WAIT_NETWORK", 8);
        PAUSED_WAIT_NETWORK = enterpriseDownloadTask$Result9;
        EnterpriseDownloadTask$Result enterpriseDownloadTask$Result10 = new EnterpriseDownloadTask$Result("PAUSED_AUTO_JOB", 9);
        PAUSED_AUTO_JOB = enterpriseDownloadTask$Result10;
        f8014a = new EnterpriseDownloadTask$Result[]{enterpriseDownloadTask$Result, enterpriseDownloadTask$Result2, enterpriseDownloadTask$Result3, enterpriseDownloadTask$Result4, enterpriseDownloadTask$Result5, enterpriseDownloadTask$Result6, enterpriseDownloadTask$Result7, enterpriseDownloadTask$Result8, enterpriseDownloadTask$Result9, enterpriseDownloadTask$Result10};
    }

    public static EnterpriseDownloadTask$Result valueOf(String str) {
        return (EnterpriseDownloadTask$Result) Enum.valueOf(EnterpriseDownloadTask$Result.class, str);
    }

    public static EnterpriseDownloadTask$Result[] values() {
        return (EnterpriseDownloadTask$Result[]) f8014a.clone();
    }
}
