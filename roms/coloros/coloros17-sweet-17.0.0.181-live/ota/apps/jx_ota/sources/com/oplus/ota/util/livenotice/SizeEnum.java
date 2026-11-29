package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
enum SizeEnum {
    MINI(0),
    SMALL(1),
    REGULAR(2),
    LARGE(3);

    private final int mValue;

    SizeEnum(int i9) {
        this.mValue = i9;
    }

    public int getValue() {
        return this.mValue;
    }
}
