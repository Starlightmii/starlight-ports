package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
enum LabelType {
    TEXT(0),
    ICON_LABEL(1),
    LABEL(2),
    TEXT_LABEL(3),
    STROKE_LABEL(4);

    private final int mValue;

    LabelType(int i9) {
        this.mValue = i9;
    }

    public int getValue() {
        return this.mValue;
    }
}
