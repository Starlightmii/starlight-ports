package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
enum ShapeEnum {
    CIRCLE(0),
    SQUARE(1),
    RECTANGLE(2);

    private final int mValue;

    ShapeEnum(int i9) {
        this.mValue = i9;
    }

    public int getValue() {
        return this.mValue;
    }
}
