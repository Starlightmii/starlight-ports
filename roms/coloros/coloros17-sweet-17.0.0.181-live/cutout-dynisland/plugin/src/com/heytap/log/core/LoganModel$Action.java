package com.heytap.log.core;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class LoganModel$Action {
    public static final LoganModel$Action b;
    public static final LoganModel$Action c;
    public static final LoganModel$Action d;
    public static final /* synthetic */ LoganModel$Action[] e;

    static {
        LoganModel$Action loganModel$Action = new LoganModel$Action("WRITE", 0);
        b = loganModel$Action;
        LoganModel$Action loganModel$Action2 = new LoganModel$Action("SEND", 1);
        c = loganModel$Action2;
        LoganModel$Action loganModel$Action3 = new LoganModel$Action("FLUSH", 2);
        d = loganModel$Action3;
        e = new LoganModel$Action[]{loganModel$Action, loganModel$Action2, loganModel$Action3};
    }

    public static LoganModel$Action valueOf(String str) {
        return (LoganModel$Action) Enum.valueOf(LoganModel$Action.class, str);
    }

    public static LoganModel$Action[] values() {
        return (LoganModel$Action[]) e.clone();
    }
}
