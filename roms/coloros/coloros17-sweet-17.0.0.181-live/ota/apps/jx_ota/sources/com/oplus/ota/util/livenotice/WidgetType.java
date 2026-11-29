package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
enum WidgetType {
    PROGRESS_PIC(0),
    PROGRESS_NUM(1);

    private final int mValue;

    WidgetType(int i9) {
        this.mValue = i9;
    }

    public int getValue() {
        return this.mValue;
    }
}
