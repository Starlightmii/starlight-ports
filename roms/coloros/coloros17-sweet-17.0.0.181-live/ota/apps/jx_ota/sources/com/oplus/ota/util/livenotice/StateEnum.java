package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
enum StateEnum {
    DEFAULT(-1),
    OFF(0),
    ON(1),
    DISABLE(2);

    private final int mValue;

    StateEnum(int i9) {
        this.mValue = i9;
    }

    public int getValue() {
        return this.mValue;
    }
}
