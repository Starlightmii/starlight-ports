package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class EventResult {
    public static final EventResult b;
    public static final EventResult c;
    public static final EventResult d;
    public static final EventResult e;
    public static final /* synthetic */ EventResult[] f;

    static {
        EventResult eventResult = new EventResult("ACCEPTED", 0);
        b = eventResult;
        EventResult eventResult2 = new EventResult("REFUSED", 1);
        c = eventResult2;
        EventResult eventResult3 = new EventResult("IGNORE", 2);
        d = eventResult3;
        EventResult eventResult4 = new EventResult("TRY_AGAIN", 3);
        e = eventResult4;
        EventResult[] eventResultArr = {eventResult, eventResult2, eventResult3, eventResult4};
        f = eventResultArr;
        kotlin.enums.a.a(eventResultArr);
    }

    public static EventResult valueOf(String str) {
        return (EventResult) Enum.valueOf(EventResult.class, str);
    }

    public static EventResult[] values() {
        return (EventResult[]) f.clone();
    }
}
