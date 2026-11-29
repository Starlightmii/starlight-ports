package jc;

import com.oplus.ota.download.DownloadResult;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f10415a;

    static {
        int[] iArr = new int[DownloadResult.values().length];
        f10415a = iArr;
        try {
            iArr[DownloadResult.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f10415a[DownloadResult.PAUSED_MANUAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f10415a[DownloadResult.PAUSED_AUTO_JOB.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f10415a[DownloadResult.PAUSED_WAIT_WIFI.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f10415a[DownloadResult.PAUSED_WAIT_NETWORK.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f10415a[DownloadResult.PAUSED_NETWORK_ERR.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f10415a[DownloadResult.PAUSED_OTHER.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f10415a[DownloadResult.PAUSED_IO_EXCEPTION.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f10415a[DownloadResult.PAUSED_PROTOCOL.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f10415a[DownloadResult.CANCELED.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f10415a[DownloadResult.FAILED_NO_SPACE.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f10415a[DownloadResult.FAILED.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            f10415a[DownloadResult.FAILED_FILE_DELETE.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            f10415a[DownloadResult.FAILED_HASH_MISMATCH_ERROR.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            f10415a[DownloadResult.FAILED_DOWNLOAD_OPERATION_EXECUTION_ERROR.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            f10415a[DownloadResult.FAILED_VERIFY_PACKAGE.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            f10415a[DownloadResult.FAILED_DOWNLOAD_INTERRUPTED_ERROR.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            f10415a[DownloadResult.FAILED_MD5_MISMATCH_ERROR.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            f10415a[DownloadResult.FAILED_SERVER_SUPPORT_CODE.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            f10415a[DownloadResult.FAILED_DOWNLOAD_SIZE_NOT_MATCH.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            f10415a[DownloadResult.FAILED_EXCEPTION_DOWNLOAD_ERROR.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            f10415a[DownloadResult.FAILED_UPDATE_DB_ERROR.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            f10415a[DownloadResult.EXCEPTION_RENAME_FAILED.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            f10415a[DownloadResult.EXCEPTION_URL_ERROR.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            f10415a[DownloadResult.EXCEPTION_PIECE_INFO_ERROR.ordinal()] = 25;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            f10415a[DownloadResult.FLOW_CONTROL_SINGLE_PIECE_DOWNLOAD_FINISH.ordinal()] = 26;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            f10415a[DownloadResult.FAILED_DOWNLOAD_FILENAME_ILLEGAL.ordinal()] = 27;
        } catch (NoSuchFieldError unused27) {
        }
    }
}
