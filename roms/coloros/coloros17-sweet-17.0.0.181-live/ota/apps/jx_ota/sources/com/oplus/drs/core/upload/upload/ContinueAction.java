package com.oplus.drs.core.upload.upload;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ContinueAction {
    public static final ContinueAction CONTINUE_NOW;
    public static final ContinueAction FINISH_TASK;
    public static final ContinueAction YIELD_AND_CONTINUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ContinueAction[] f7614a;

    static {
        ContinueAction continueAction = new ContinueAction("CONTINUE_NOW", 0);
        CONTINUE_NOW = continueAction;
        ContinueAction continueAction2 = new ContinueAction("YIELD_AND_CONTINUE", 1);
        YIELD_AND_CONTINUE = continueAction2;
        ContinueAction continueAction3 = new ContinueAction("FINISH_TASK", 2);
        FINISH_TASK = continueAction3;
        f7614a = new ContinueAction[]{continueAction, continueAction2, continueAction3};
    }

    public static ContinueAction valueOf(String str) {
        return (ContinueAction) Enum.valueOf(ContinueAction.class, str);
    }

    public static ContinueAction[] values() {
        return (ContinueAction[]) f7614a.clone();
    }
}
