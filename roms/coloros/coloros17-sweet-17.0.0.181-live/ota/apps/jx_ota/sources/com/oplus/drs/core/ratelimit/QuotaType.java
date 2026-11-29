package com.oplus.drs.core.ratelimit;

/* JADX INFO: loaded from: classes.dex */
public enum QuotaType {
    INGEST(0),
    UPLOAD(1);

    public final int value;

    QuotaType(int i9) {
        this.value = i9;
    }

    public static QuotaType fromValue(int i9) {
        for (QuotaType quotaType : values()) {
            if (quotaType.value == i9) {
                return quotaType;
            }
        }
        return INGEST;
    }
}
