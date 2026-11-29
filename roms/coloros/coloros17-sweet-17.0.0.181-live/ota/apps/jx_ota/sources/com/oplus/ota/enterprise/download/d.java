package com.oplus.ota.enterprise.download;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f8022a;

    static {
        int[] iArr = new int[EnterpriseDownloadTask$Result.values().length];
        f8022a = iArr;
        try {
            iArr[EnterpriseDownloadTask$Result.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f8022a[EnterpriseDownloadTask$Result.PAUSED_MANUAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f8022a[EnterpriseDownloadTask$Result.PAUSED_AUTO_JOB.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f8022a[EnterpriseDownloadTask$Result.PAUSED_WAIT_WIFI.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f8022a[EnterpriseDownloadTask$Result.PAUSED_WAIT_NETWORK.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f8022a[EnterpriseDownloadTask$Result.PAUSED_NETWORK_ERR.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f8022a[EnterpriseDownloadTask$Result.CANCELED.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f8022a[EnterpriseDownloadTask$Result.FAILED_NO_SPACE.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f8022a[EnterpriseDownloadTask$Result.FAILED.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f8022a[EnterpriseDownloadTask$Result.FAILED_FILE_DELETE.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
