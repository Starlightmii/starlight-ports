package com.oplus.drs.core.track;

/* JADX INFO: loaded from: classes.dex */
public enum EventNetType {
    NET_TYPE_ALL_NET(1),
    NET_TYPE_WIFI(2);

    private final int level;

    EventNetType(int i9) {
        this.level = i9;
    }

    public static EventNetType getEnum(int i9) {
        for (EventNetType eventNetType : values()) {
            if (eventNetType.level == i9) {
                return eventNetType;
            }
        }
        return NET_TYPE_ALL_NET;
    }

    public int value() {
        return this.level;
    }
}
