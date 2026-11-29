package com.oplus.drs.core.ingest.step;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class StepResult$Action {
    public static final StepResult$Action ABORT;
    public static final StepResult$Action COMPLETE;
    public static final StepResult$Action CONTINUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ StepResult$Action[] f7479a;

    static {
        StepResult$Action stepResult$Action = new StepResult$Action("CONTINUE", 0);
        CONTINUE = stepResult$Action;
        StepResult$Action stepResult$Action2 = new StepResult$Action("COMPLETE", 1);
        COMPLETE = stepResult$Action2;
        StepResult$Action stepResult$Action3 = new StepResult$Action("ABORT", 2);
        ABORT = stepResult$Action3;
        f7479a = new StepResult$Action[]{stepResult$Action, stepResult$Action2, stepResult$Action3};
    }

    public static StepResult$Action valueOf(String str) {
        return (StepResult$Action) Enum.valueOf(StepResult$Action.class, str);
    }

    public static StepResult$Action[] values() {
        return (StepResult$Action[]) f7479a.clone();
    }
}
