package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
enum DividerType {
    SOLID(0),
    DASHED(1),
    PIC(2),
    PROGRESS(3);

    private final int mValue;

    DividerType(int i9) {
        this.mValue = i9;
    }

    public int getValue() {
        return this.mValue;
    }
}
