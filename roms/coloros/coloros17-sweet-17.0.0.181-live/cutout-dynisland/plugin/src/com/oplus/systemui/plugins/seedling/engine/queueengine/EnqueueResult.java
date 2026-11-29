package com.oplus.systemui.plugins.seedling.engine.queueengine;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class EnqueueResult {
    public static final EnqueueResult b;
    public static final EnqueueResult c;
    public static final EnqueueResult d;
    public static final /* synthetic */ EnqueueResult[] e;

    static {
        EnqueueResult enqueueResult = new EnqueueResult("IMPACTED", 0);
        b = enqueueResult;
        EnqueueResult enqueueResult2 = new EnqueueResult("MERGED", 1);
        c = enqueueResult2;
        EnqueueResult enqueueResult3 = new EnqueueResult("IGNORE", 2);
        d = enqueueResult3;
        EnqueueResult[] enqueueResultArr = {enqueueResult, enqueueResult2, enqueueResult3};
        e = enqueueResultArr;
        kotlin.enums.a.a(enqueueResultArr);
    }

    public static EnqueueResult valueOf(String str) {
        return (EnqueueResult) Enum.valueOf(EnqueueResult.class, str);
    }

    public static EnqueueResult[] values() {
        return (EnqueueResult[]) e.clone();
    }
}
