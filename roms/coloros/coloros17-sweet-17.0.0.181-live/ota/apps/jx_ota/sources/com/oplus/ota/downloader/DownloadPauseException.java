package com.oplus.ota.downloader;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadPauseException extends RuntimeException {
    public static final int EXCEPTION_CONNECT_ERROR = 50;
    public static final int EXCEPTION_IO_EXCEPTION = 52;
    public static final int EXCEPTION_PAUSE = 51;
    public static final int EXCEPTION_PROTOCOL = 53;
    private int mCode;

    public DownloadPauseException(int i9) {
        this.mCode = i9;
    }

    public int getCode() {
        return this.mCode;
    }

    public void setCode(int i9) {
        this.mCode = i9;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "DownloadPauseException{mCode=" + this.mCode + " cause:" + getCause() + " msg:" + getMessage() + '}';
    }

    public DownloadPauseException(int i9, String str) {
        super(str);
        this.mCode = i9;
    }

    public DownloadPauseException(int i9, String str, Throwable th) {
        super(str, th);
        this.mCode = i9;
    }

    public DownloadPauseException(int i9, Throwable th) {
        super(th);
        this.mCode = i9;
    }
}
