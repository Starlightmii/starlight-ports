package com.oplus.systemui.plugins.seedling.engine.taskengine;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class InterruptAction$InterruptType {
    public static final InterruptAction$InterruptType b;
    public static final InterruptAction$InterruptType c;
    public static final InterruptAction$InterruptType d;
    public static final InterruptAction$InterruptType e;
    public static final /* synthetic */ InterruptAction$InterruptType[] f;

    static {
        InterruptAction$InterruptType interruptAction$InterruptType = new InterruptAction$InterruptType("IMMEDIATELY", 0);
        b = interruptAction$InterruptType;
        InterruptAction$InterruptType interruptAction$InterruptType2 = new InterruptAction$InterruptType("RUN", 1);
        c = interruptAction$InterruptType2;
        InterruptAction$InterruptType interruptAction$InterruptType3 = new InterruptAction$InterruptType("IGNORE", 2);
        d = interruptAction$InterruptType3;
        InterruptAction$InterruptType interruptAction$InterruptType4 = new InterruptAction$InterruptType("REFUSED", 3);
        e = interruptAction$InterruptType4;
        InterruptAction$InterruptType[] interruptAction$InterruptTypeArr = {interruptAction$InterruptType, interruptAction$InterruptType2, interruptAction$InterruptType3, interruptAction$InterruptType4};
        f = interruptAction$InterruptTypeArr;
        kotlin.enums.a.a(interruptAction$InterruptTypeArr);
    }

    public static InterruptAction$InterruptType valueOf(String str) {
        return (InterruptAction$InterruptType) Enum.valueOf(InterruptAction$InterruptType.class, str);
    }

    public static InterruptAction$InterruptType[] values() {
        return (InterruptAction$InterruptType[]) f.clone();
    }
}
