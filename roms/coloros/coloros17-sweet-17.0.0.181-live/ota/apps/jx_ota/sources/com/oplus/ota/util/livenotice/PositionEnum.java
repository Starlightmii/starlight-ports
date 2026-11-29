package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
enum PositionEnum {
    LEFT(0),
    TOP(1),
    RIGHT(2),
    BOTTOM(3),
    MIDDLE(4);

    private final int mValue;

    PositionEnum(int i9) {
        this.mValue = i9;
    }

    public int getValue() {
        return this.mValue;
    }
}
