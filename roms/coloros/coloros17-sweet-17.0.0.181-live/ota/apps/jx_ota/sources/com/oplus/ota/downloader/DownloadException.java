package com.oplus.ota.downloader;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadException extends RuntimeException {
    public static final int EXCEPTION_DOWNLOAD_ERROR = 5;
    public static final int EXCEPTION_DOWNLOAD_SIZE_NOT_MATCH = 3;
    public static final int EXCEPTION_FILE_NOT_EXISTS = 1;
    public static final int EXCEPTION_LINK_ERROR = 9;
    public static final int EXCEPTION_MD5_VERIFY_FAILED = 4;
    public static final int EXCEPTION_OTHER = 7;
    public static final int EXCEPTION_PIECE_INFO_ERROR = 10;
    public static final int EXCEPTION_RENAME_FAILED = 8;
    public static final int EXCEPTION_SERVER_SUPPORT_CODE = 2;
    public static final int EXCEPTION_UPDATE_DB_ERROR = 6;
    private int mCode;
    private int mGKACode;

    public DownloadException(int i9) {
        this.mCode = i9;
    }

    public int getCode() {
        return this.mCode;
    }

    public int getGKACode() {
        return this.mGKACode;
    }

    public void setCode(int i9) {
        this.mCode = i9;
    }

    public void setGKACode(int i9) {
        this.mGKACode = i9;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "DownloadException{mCode=" + this.mCode + " cause:" + getCause() + " msg:" + getMessage() + " mGKACode:" + getGKACode() + '}';
    }

    public DownloadException(int i9, String str) {
        super(str);
        this.mCode = i9;
    }

    public DownloadException(int i9, int i10, String str) {
        super(str);
        this.mCode = i9;
        this.mGKACode = i10;
    }

    public DownloadException(int i9, String str, Throwable th) {
        super(str, th);
        this.mCode = i9;
    }

    public DownloadException(int i9, Throwable th) {
        super(th);
        this.mCode = i9;
    }
}
