package com.oplus.drs.core.track;

/* JADX INFO: loaded from: classes.dex */
public enum DataType {
    BIZ(0),
    TECH(1);

    private final int dataType;

    DataType(int i9) {
        this.dataType = i9;
    }

    public int value() {
        return this.dataType;
    }
}
