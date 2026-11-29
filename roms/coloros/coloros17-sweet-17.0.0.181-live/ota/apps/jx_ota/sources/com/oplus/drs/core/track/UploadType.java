package com.oplus.drs.core.track;

/* JADX INFO: loaded from: classes.dex */
public enum UploadType {
    TIMING(1),
    REALTIME(2),
    HASH(3);

    private final int uploadType;

    UploadType(int i9) {
        this.uploadType = i9;
    }

    public int value() {
        return this.uploadType;
    }
}
