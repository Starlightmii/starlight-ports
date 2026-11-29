package com.oplus.drs.core.net.util;

/* JADX INFO: loaded from: classes.dex */
public enum SerializationMode$Mode {
    PROTOBUF("Protobuf"),
    JSON("JSON");

    private final String name;

    SerializationMode$Mode(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.name;
    }
}
