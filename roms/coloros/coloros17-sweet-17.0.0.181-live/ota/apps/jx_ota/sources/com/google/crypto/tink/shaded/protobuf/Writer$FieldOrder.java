package com.google.crypto.tink.shaded.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Writer$FieldOrder {
    public static final Writer$FieldOrder ASCENDING;
    public static final Writer$FieldOrder DESCENDING;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Writer$FieldOrder[] f6803a;

    static {
        Writer$FieldOrder writer$FieldOrder = new Writer$FieldOrder("ASCENDING", 0);
        ASCENDING = writer$FieldOrder;
        Writer$FieldOrder writer$FieldOrder2 = new Writer$FieldOrder("DESCENDING", 1);
        DESCENDING = writer$FieldOrder2;
        f6803a = new Writer$FieldOrder[]{writer$FieldOrder, writer$FieldOrder2};
    }

    public static Writer$FieldOrder valueOf(String str) {
        return (Writer$FieldOrder) Enum.valueOf(Writer$FieldOrder.class, str);
    }

    public static Writer$FieldOrder[] values() {
        return (Writer$FieldOrder[]) f6803a.clone();
    }
}
