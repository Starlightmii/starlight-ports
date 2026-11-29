package com.pantanal.server.content.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class UTraceUtils$ErrorType {
    public static final UTraceUtils$ErrorType b;
    public static final UTraceUtils$ErrorType c;
    public static final UTraceUtils$ErrorType d;
    public static final /* synthetic */ UTraceUtils$ErrorType[] e;

    static {
        UTraceUtils$ErrorType uTraceUtils$ErrorType = new UTraceUtils$ErrorType("CAUGHT", 0);
        b = uTraceUtils$ErrorType;
        UTraceUtils$ErrorType uTraceUtils$ErrorType2 = new UTraceUtils$ErrorType("DEVICE", 1);
        UTraceUtils$ErrorType uTraceUtils$ErrorType3 = new UTraceUtils$ErrorType("COMPATIBILITY", 2);
        UTraceUtils$ErrorType uTraceUtils$ErrorType4 = new UTraceUtils$ErrorType("IPC", 3);
        c = uTraceUtils$ErrorType4;
        UTraceUtils$ErrorType uTraceUtils$ErrorType5 = new UTraceUtils$ErrorType("ILLEGAL_CALL", 4);
        UTraceUtils$ErrorType uTraceUtils$ErrorType6 = new UTraceUtils$ErrorType("ILLEGAL_ARGS", 5);
        UTraceUtils$ErrorType uTraceUtils$ErrorType7 = new UTraceUtils$ErrorType("SWITCH", 6);
        UTraceUtils$ErrorType uTraceUtils$ErrorType8 = new UTraceUtils$ErrorType("PROCEDURE", 7);
        d = uTraceUtils$ErrorType8;
        e = new UTraceUtils$ErrorType[]{uTraceUtils$ErrorType, uTraceUtils$ErrorType2, uTraceUtils$ErrorType3, uTraceUtils$ErrorType4, uTraceUtils$ErrorType5, uTraceUtils$ErrorType6, uTraceUtils$ErrorType7, uTraceUtils$ErrorType8, new UTraceUtils$ErrorType("USER_SETTING", 8)};
    }

    public static UTraceUtils$ErrorType valueOf(String str) {
        return (UTraceUtils$ErrorType) Enum.valueOf(UTraceUtils$ErrorType.class, str);
    }

    public static UTraceUtils$ErrorType[] values() {
        return (UTraceUtils$ErrorType[]) e.clone();
    }
}
