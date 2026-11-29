package com.oplus.systemui.plugins.seedling.engine.taskengine;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class InterruptResult {
    public static final InterruptResult b;
    public static final InterruptResult c;
    public static final InterruptResult d;
    public static final InterruptResult e;
    public static final /* synthetic */ InterruptResult[] f;

    static {
        InterruptResult interruptResult = new InterruptResult("ACCEPTED", 0);
        b = interruptResult;
        InterruptResult interruptResult2 = new InterruptResult("REFUSED", 1);
        c = interruptResult2;
        InterruptResult interruptResult3 = new InterruptResult("IGNORE", 2);
        d = interruptResult3;
        InterruptResult interruptResult4 = new InterruptResult("RESUME", 3);
        e = interruptResult4;
        InterruptResult[] interruptResultArr = {interruptResult, interruptResult2, interruptResult3, interruptResult4};
        f = interruptResultArr;
        kotlin.enums.a.a(interruptResultArr);
    }

    public static InterruptResult valueOf(String str) {
        return (InterruptResult) Enum.valueOf(InterruptResult.class, str);
    }

    public static InterruptResult[] values() {
        return (InterruptResult[]) f.clone();
    }
}
