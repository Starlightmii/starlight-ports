package com.oplus.ota.util.livenotice;

/* JADX INFO: loaded from: classes2.dex */
enum CardStructure {
    STANDARD(1),
    BANNER(2),
    UPSIDE_DOWN(3);

    private final int mValue;

    CardStructure(int i9) {
        this.mValue = i9;
    }

    public int getValue() {
        return this.mValue;
    }
}
